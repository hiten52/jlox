package com.jlox;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.Charset;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;

public class Lox {
    private static final Interpreter interpreter = new Interpreter();
    static boolean hadError = false;
    static boolean hadRuntimeError = false;

    public static void main(String[] args) throws IOException {
        if (args.length == 2 && args[0].equals("--ast")) {
            runFile(args[1], true);
        } else if (args.length > 1 || (args.length == 1 && args[0].equals("--ast"))) {
            System.err.println("Usage: jlox [script | --ast script]");
            System.exit(64);
        } else if (args.length == 1) {
            System.out.println(args[0]);
            runFile(args[0], false);
        } else {
            runPrompt();
        }
    }

    private static void runFile(String path, boolean printAst) throws IOException {
        byte[] bytes = Files.readAllBytes(Paths.get(path));
        run(new String(bytes, Charset.defaultCharset()), printAst);
        if (hadError)
            System.exit(65);
        if (hadRuntimeError)
            System.exit(70);
    }

    private static void runPrompt() throws IOException {
        InputStreamReader input = new InputStreamReader(System.in);
        BufferedReader reader = new BufferedReader(input);

        for (;;) {
            System.out.print("> ");
            String line = reader.readLine();
            if (line == null)
                break;
            run(line, false);
            hadError = false;
        }
    }

    private static void run(String source, boolean printAst) {
        Scanner scanner = new Scanner(source);
        List<Token> tokens = scanner.scanTokens();

        Parser parser = new Parser(tokens);
        List<Stmt> statements = parser.parse();

        if (hadError)
            return;

        if (printAst) {
            AstPrinter printer = new AstPrinter();
            for (Stmt statement : statements) {
                System.out.println(printer.print(statement));
            }
        } else {
            Resolver resolver = new Resolver(interpreter);
            resolver.resolve(statements);

            if (hadError)
                return;

            interpreter.interpret(statements);
        }
    }

    static void error(int line, String message) {
        report(line, "", message);
    }

    private static void report(int line, String where, String message) {
        System.err.println("[line " + line + "] Error" + where + ": " + message);
        hadError = true;
    }

    static void error(Token token, String message) {
        if (token.type == TokenType.EOF) {
            report(token.line, " at end", message);
        } else {
            report(token.line, " at '" + token.lexeme + "'", message);
        }
    }

    static void runtimeError(RuntimeError error) {
        System.err.println(error.getMessage() +
                "\n[line " + error.token.line + "]");
        hadRuntimeError = true;
    }
}
