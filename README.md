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

- Java 11+
- Maven (or use the included Maven wrapper)

## Build

```bash
./mvnw package -q
```

## Run

Run a script file:

```bash
java -cp target/jlox-1.0.jar com.jlox.Lox script.lox
```

Start the interactive REPL:

```bash
java -cp target/jlox-1.0.jar com.jlox.Lox
```

Or use the Python helper:

```bash
python runLox.py          # runs script.lox
python runLox.py -i       # starts the REPL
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