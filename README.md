# jlox

A tree-walk interpreter for the [Lox programming language](https://craftinginterpreters.com/the-lox-language.html), written in Java. Based on the book [Crafting Interpreters](https://craftinginterpreters.com/) by Robert Nystrom.

## Language Features

- Variables (`var`)
- Arithmetic (`+`, `-`, `*`, `/`), comparison (`<`, `>`, `<=`, `>=`, `==`, `!=`), and logical (`and`, `or`, `!`) operators
- Control flow: `if`/`else`, `while`, `for`
- First-class functions and closures
- Classes with `init` constructors, instance fields, methods, and `this`
- Single inheritance with `class Child < Parent`, method overrides, and `super.method()`
- `print` statement
- `return` statements
- Block scoping
- Native `clock()` function

## Prerequisites

- JDK 11+ (`java` on your PATH, or set `JAVA_HOME`)
- Python 3 for the helper commands

## Run

From the project root, run a script with the launcher. It compiles jlox automatically using the included Maven wrapper.

```sh
python runLox.py path/to/program.lox
```

Running `python runLox.py` with no arguments runs `script.lox` from the project directory, if present. To start the interactive REPL, use:

```sh
python runLox.py -i
```

## Print a Syntax Tree

Use `ast` to parse a script and print one tree per top-level statement without running the script.

```sh
python runLox.py ast path/to/program.lox
```

## Package a JAR

To create `target/jlox-1.0.jar` as a separate artifact:

```sh
python runLox.py build
```

## Run Tests

```sh
./mvnw test       # macOS and Linux
.\mvnw.cmd test   # Windows PowerShell
```

## Regenerate AST Classes

Run the Java generator from the project root after changing the node definitions in `GenerateAst.java`. This overwrites `Expr.java` and `Stmt.java`.

```sh
java src/main/java/com/tool/GenerateAst.java src/main/java/com/jlox
```

## Example

```lox
class Cake {
  init(flavor) {
    this.flavor = flavor;
  }

  describe() {
    return this.flavor + " cake";
  }
}

class BirthdayCake < Cake {
  describe() {
    return super.describe() + " with candles";
  }
}

var cake = BirthdayCake("Chocolate");
print cake.describe(); // Chocolate cake with candles
```

## Project Structure

```
src/main/java/com/jlox/    Interpreter source
  Scanner.java              Lexer — turns source into tokens
  Parser.java               Recursive descent parser — tokens to AST
  Resolver.java             Resolves lexical scopes before execution
  AstPrinter.java           Prints parsed syntax trees
  Interpreter.java          Tree-walk evaluator
  Environment.java          Variable scope chain
  LoxFunction.java          Runtime function representation
  LoxClass.java             Class construction and method lookup
  LoxInstance.java          Instance fields and bound methods
  Expr.java / Stmt.java     Generated AST node classes
src/main/java/com/tool/
  GenerateAst.java          Utility to generate Expr/Stmt classes
src/test/                   JUnit 5 tests
```
