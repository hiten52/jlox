import argparse
import os
from pathlib import Path
import subprocess
import sys

ROOT = Path(__file__).resolve().parent
CLASSES = ROOT / "target/classes"


def main():
    parser = argparse.ArgumentParser(
        description="Build jlox, run a Lox script, start the REPL, or print a syntax tree.",
        usage="%(prog)s [build | -i | script | ast script]",
    )
    parser.add_argument("-i", "--interactive", action="store_true", help="start the REPL")
    parser.add_argument("command", nargs="?", help="build, ast, or a script path")
    parser.add_argument("ast_script", nargs="?", metavar="script", help="script to parse with ast")
    args = parser.parse_args()

    if args.interactive and args.command is not None:
        parser.error("-i must be used on its own")

    print_ast = args.command == "ast"
    if print_ast and args.ast_script is None:
        parser.error("ast requires a script path")
    if not print_ast and args.ast_script is not None:
        parser.error("only ast accepts a second argument")

    wrapper = [str(ROOT / "mvnw.cmd")] if os.name == "nt" else ["sh", str(ROOT / "mvnw")]
    if args.command == "build":
        return subprocess.run(wrapper + ["package"], cwd=ROOT).returncode

    java_home = os.environ.get("JAVA_HOME")
    java = "java"
    if java_home:
        executable = "java.exe" if os.name == "nt" else "java"
        java = str(Path(java_home) / "bin" / executable)

    command = [java, "-cp", str(CLASSES), "com.jlox.Lox"]
    if not args.interactive:
        script_arg = args.ast_script if print_ast else args.command
        script = Path(script_arg) if script_arg is not None else ROOT / "script.lox"
        if not script.is_file():
            parser.error(f"script not found: {script}")
        if print_ast:
            command.append("--ast")
        command.append(str(script.resolve()))

    build = subprocess.run(
        wrapper + ["-q", "compile"],
        cwd=ROOT,
        stdin=subprocess.DEVNULL,
        stdout=subprocess.PIPE,
        stderr=subprocess.STDOUT,
        text=True,
        errors="replace",
    )
    if build.returncode != 0:
        print(build.stdout, file=sys.stderr, end="")
        return build.returncode

    return subprocess.run(command).returncode


if __name__ == "__main__":
    try:
        sys.exit(main())
    except KeyboardInterrupt:
        sys.exit(130)
    except OSError as error:
        print(f"jlox: {error}", file=sys.stderr)
        sys.exit(1)
