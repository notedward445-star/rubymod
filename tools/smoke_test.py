"""Boots a dev server, then checks ore generation and drops over RCON. Results show as GitHub annotations."""
import os, re, socket, struct, subprocess, sys, time

os.makedirs("run", exist_ok=True)
open("run/eula.txt", "w").write("eula=true\n")
open("run/server.properties", "w").write("enable-rcon=true\nrcon.password=test\nrcon.port=25575\nlevel-seed=1\nonline-mode=false\n")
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
# Count generated ore in a few chunks by replacing it.
for x in (-64, -32, 0, 32):
    for z in (-32, 0):
        run(f"fill {x} -20 {z} {x+15} 44 {z+15} minecraft:glass replace rubymod:ruby_ore")
        run(f"fill {x} -20 {z} {x+15} 44 {z+15} minecraft:glass replace rubymod:deepslate_ruby_ore")
# Drop rules.
run("setblock 0 200 0 rubymod:ruby_ore")
for tool in ("golden_pickaxe", "diamond_pickaxe", "netherite_pickaxe"):
    run(f"loot spawn 0 205 0 mine 0 200 0 minecraft:{tool}")
run("loot spawn 0 205 0 mine 0 200 0 rubymod:ruby_pickaxe")
run("place feature rubymod:ruby_surface_cluster 0 150 0")
send(2, "stop")
server.wait(timeout=180)
sys.exit(1 if bad else 0)
