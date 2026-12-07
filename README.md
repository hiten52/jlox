# jlox

A tree-walk interpreter for the [Lox programming language](https://craftinginterpreters.com/the-lox-language.html), written in Java. Based on the book [Crafting Interpreters](https://craftinginterpreters.com/) by Robert Nystrom.

## Language Features

- Variables (`var`)
- Arithmetic (`+`, `-`, `*`, `/`), comparison (`<`, `>`, `<=`, `>=`, `==`, `!=`), and logical (`and`, `or`, `!`) operators
- Control flow: `if`/`else`, `while`, `for`
- First-class functions and closures
- `print` statement
- `return` statements
- Block scoping
- Native `clock()` function

## Prerequisites

- JDK 11+ (`java` on your PATH, or set `JAVA_HOME`)
- Python 3 for the helper commands

## Run

The helper compiles jlox automatically using the included Maven wrapper. Run a script file:

```sh
python runLox.py path/to/program.lox
```

Running `python runLox.py` with no arguments runs `script.lox` from the project directory, if present. Start the interactive REPL with:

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

```bash
./mvnw test
```

## Example

```lox
fun makeCounter() {
  var i = 0;
  fun count() {
    i = i + 1;
    print i;
  }
  return count;
}

var counter = makeCounter();
counter(); // 1
counter(); // 2
```

## Project Structure

```
src/main/java/com/jlox/    Interpreter source
  Scanner.java              Lexer — turns source into tokens
  Parser.java               Recursive descent parser — tokens to AST
  Interpreter.java          Tree-walk evaluator
  Environment.java          Variable scope chain
  LoxFunction.java          Runtime function representation
  Expr.java / Stmt.java     Generated AST node classes
src/main/java/com/tool/
  GenerateAst.java          Utility to generate Expr/Stmt classes
src/test/                   JUnit 5 tests
```
