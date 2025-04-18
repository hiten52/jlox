import subprocess
import os
import sys

try:
    # Check for '-i' flag
    interactive_mode = "-i" in sys.argv

    # Build classpath
    jar_path = os.path.join("target", "jlox-1.0.jar")

    # Base Java command
    cmd = ["java", "-cp", jar_path, "com.jlox.Lox"]

    # Add script path only if not in interactive mode
    if not interactive_mode:
        script_path = os.path.join(".", "script.lox")
        cmd.append(script_path)

    # Run Java process
    subprocess.run(cmd)

    # Pause at the end
    input("Press Enter to continue...")

except KeyboardInterrupt:
    print("\nquit")
