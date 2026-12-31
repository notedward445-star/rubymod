"""Boots a dev server, then checks ore generation and drops over RCON. Results show as GitHub annotations."""
import os, re, socket, struct, subprocess, sys, time

os.makedirs("run", exist_ok=True)
open("run/eula.txt", "w").write("eula=true\n")
open("run/server.properties", "w").write("enable-rcon=true\nrcon.password=test\nrcon.port=25575\nlevel-seed=1\nonline-mode=false\n")
CHESTS = {"chests/abandoned_mineshaft": 0.06, "chests/village/village_toolsmith": 0.077, "chests/village/village_weaponsmith": 0.077, "chests/pillager_outpost": 0.066, "chests/simple_dungeon": 0.066, "chests/stronghold_corridor": 0.066, "chests/stronghold_crossing": 0.066, "chests/stronghold_library": 0.066, "chests/end_city_treasure": 0.066, "chests/woodland_mansion": 0.066}
pack = "run/world/datapacks/rolls"
os.makedirs(pack + "/data/rolls/function", exist_ok=True)
open(pack + "/pack.mcmeta", "w").write('{"pack":{"description":"test","min_format":121,"max_format":121}}')
for i, table in enumerate(CHESTS):
    open(f"{pack}/data/rolls/function/t{i}.mcfunction", "w").write(f"loot spawn 0 205 0 loot minecraft:{table}\n" * 3000)
open(pack + "/data/rolls/function/mine.mcfunction", "w").write("loot spawn 0 205 0 mine 0 200 0 minecraft:golden_pickaxe\n" * 3000)
server = subprocess.Popen(["./gradlew", "runServer", "--no-daemon"], stdout=open("server.log", "w"), stderr=subprocess.STDOUT)

def note(kind, text):
    print(f"::{kind}::{text}", flush=True)

def log():
    return open("server.log", errors="replace").read()

for _ in range(120):
    if "RCON running" in log() or server.poll() is not None:
        break
    time.sleep(5)
bad = [l for l in log().splitlines() if re.search(r"rubymod|ruby_", l) and re.search(r"ERROR|Exception|Couldn't|Failed", l)]
for line in bad[:8]:
    note("error", line[:400])
if "RCON running" not in log():
    for line in [l for l in log().splitlines() if re.search(r"ERROR|Exception|Caused by", l)][:8]:
        note("error", line[:400])
    server.kill()
    sys.exit("server did not start")

sock = socket.create_connection(("127.0.0.1", 25575), timeout=120)

def send(kind, body):
    data = struct.pack("<ii", 1, kind) + body.encode() + b"\0\0"
    sock.sendall(struct.pack("<i", len(data)) + data)
    size = struct.unpack("<i", sock.recv(4, socket.MSG_WAITALL))[0]
    return sock.recv(size, socket.MSG_WAITALL)[8:-2].decode(errors="replace")

send(3, "test")

def run(command):
    reply = send(2, command)
    note("notice", f"{command} -> {reply}")
    return reply

run("forceload add -64 -64 63 63")
time.sleep(60)
# Count generated ore by height in 64 chunks by replacing it.
bands = {(-64, 11): 0, (12, 19): 0, (20, 31): 0, (32, 63): 0}
for x in range(-64, 64, 16):
    for z in range(-64, 64, 16):
        for low, high in bands:
            reply = send(2, f"fill {x} {low} {z} {x+15} {high} {z+15} minecraft:glass replace rubymod:ruby_ore")
            found = re.search(r"filled (\d+)", reply)
            bands[(low, high)] += int(found.group(1)) if found else 0
            if not found and "No blocks" not in reply:
                note("error", reply)
                bad.append(reply)
note("notice", "ore by height in 64 chunks: " + ", ".join(f"y{l}..{h}={n}" for (l, h), n in bands.items()))
if bands[(-64, 11)] or not bands[(12, 19)]:
    note("error", "ore height rule is broken")
    bad.append("height")
# Bonus ruby: 3000 mines should average 1.25 rubies.
send(2, "setblock 0 200 0 rubymod:ruby_ore")
send(2, "kill @e[type=item]")
send(2, "function rolls:mine")
reply = send(2, "execute if items entity @e[type=item] contents rubymod:ruby")
found = re.search(r"Count: (\d+)", reply)
average = int(found.group(1)) / 3000 if found else 0
note("notice", f"rubies per ore mined without Fortune: {average:.3f} (want 1.25)")
if abs(average - 1.25) > 0.04:
    note("error", "bonus ruby rate is wrong")
    bad.append("bonus")
# Chest odds.
odds = []
for i, (table, chance) in enumerate(CHESTS.items()):
    send(2, "kill @e[type=item]")
    send(2, f"function rolls:t{i}")
    reply = send(2, "execute if items entity @e[type=item] contents rubymod:ruby")
    found = re.search(r"Count: (\d+)", reply)
    percent = int(found.group(1)) / 30 if found else 0
    odds.append(f"{table.split('/')[-1]} {percent:.1f}% (want {chance * 100:.1f})")
    if abs(percent - chance * 100) > 2:
        bad.append(table)
note("notice", "chest odds: " + ", ".join(odds))
send(2, "kill @e[type=item]")
# Same count inside a badlands (mesa) biome.
for px, pz in ((0, 0), (10000, 0), (-10000, 0), (0, 10000), (0, -10000), (20000, 20000), (-20000, -20000), (30000, -10000)):
    located = send(2, f"execute positioned {px} 64 {pz} run locate biome minecraft:badlands")
    if "Could not find" not in located:
        break
where = re.search(r"(-?\d+), \S+?, (-?\d+)", located)
if not where:
    note("warning", "mesa locate reply: " + located)
if where:
    bx, bz = (int(v) // 16 * 16 for v in where.groups())
    send(2, f"forceload add {bx-64} {bz-64} {bx+63} {bz+63}")
    time.sleep(60)
    total = 0
    for x in range(bx - 64, bx + 64, 16):
        for z in range(bz - 64, bz + 64, 16):
            found = re.search(r"filled (\d+)", send(2, f"fill {x} 12 {z} {x+15} 63 {z+15} minecraft:glass replace rubymod:ruby_ore"))
            total += int(found.group(1)) if found else 0
    note("notice", f"mesa: ore blocks y12..63 in 64 chunks around {bx},{bz}: {total}")
# Drop rules.
send(2, "setblock 0 200 0 rubymod:ruby_ore")
results = []
for tool in ("minecraft:golden_pickaxe", "minecraft:iron_pickaxe", "minecraft:diamond_pickaxe",
             "minecraft:netherite_pickaxe", "rubymod:ruby_pickaxe"):
    results.append(f"{tool}: " + send(2, f"loot spawn 0 205 0 mine 0 200 0 {tool}"))
results.append("surface cluster: " + send(2, "place feature rubymod:ruby_surface_cluster 0 150 0"))
note("notice", " | ".join(results))
for line, wanted in zip(results, (1, 0, 0, 0, 1)):
    if (wanted == 0 and "Dropped 0 " not in line) or (wanted and "Dropped 0 " in line):
        note("error", "wrong drop: " + line)
        bad.append(line)
send(2, "stop")
server.wait(timeout=180)
sys.exit(1 if bad else 0)
