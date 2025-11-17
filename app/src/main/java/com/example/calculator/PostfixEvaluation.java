package com.example.calculator;

import java.util.*;

public class PostfixEvaluation {

    // Precedence map
    private static final Map<String, Integer> PRECEDENCE = Map.of(
            "+", 1,
            "-", 1,
            "*", 2,
            "/", 2,
            "^", 3
    );

    // Associativity: true => right-assoc (only ^), false => left-assoc
    private static boolean isRightAssociative(String op) {
        return "^".equals(op);
    }

    private static boolean isOperator(String t) {
        return PRECEDENCE.containsKey(t);
    }

    // Tokenize infix input: numbers (including decimals), operators, parentheses.
    // Converts unary minus into (0 <number>) by inserting a "0" token before unary '-'.
    private static List<String> tokenize(String expr) {
        List<String> tokens = new ArrayList<>();
        StringBuilder number = new StringBuilder();
        String prev = null; // previous non-space token (to detect unary -)

        int n = expr.length();
        for (int i = 0; i < n; i++) {
            char c = expr.charAt(i);

            // build number (digits and decimal point)
            if (Character.isDigit(c) || c == '.') {
                number.append(c);
                continue;
            }

            // flush number if present
            if (number.length() > 0) {
                tokens.add(number.toString());
                number.setLength(0);
                prev = "num";
            }

            if (Character.isWhitespace(c)) {
                continue;
            }

            String s = String.valueOf(c);

            if (c == '+' || c == '*' || c == '/' || c == '^') {
                tokens.add(s);
                prev = s;
                continue;
            }

            if (c == '-') {
                // unary minus if at start or after an operator or '('
                if (prev == null || isOperator(prev) || "(".equals(prev)) {
                    // unary => treat as (0 - <number or parenthesis...>)
                    tokens.add("0");
                }
                tokens.add("-");
                prev = "-";
                continue;
            }

            if (c == '(' || c == ')') {
                tokens.add(s);
                prev = s;
                continue;
            }

            // invalid character
            throw new IllegalArgumentException("Invalid character in expression: '" + c + "'");
        }

        // flush trailing number
        if (number.length() > 0) {
            tokens.add(number.toString());
        }

        return tokens;
    }

    // Shunting Yard: convert token list (infix) to postfix (list)
    public static String infixToPostfix(String infix) {
        List<String> tokens = tokenize(infix);
        StringBuilder output = new StringBuilder();
        Deque<String> opStack = new ArrayDeque<>();

        for (String token : tokens) {
            // number -> output
            if (token.matches("-?\\d+(\\.\\d+)?")) {
                output.append(token).append(' ');
            }
            // operator
            else if (isOperator(token)) {
                while (!opStack.isEmpty() && isOperator(opStack.peek())) {
                    String top = opStack.peek();
                    int precTop = PRECEDENCE.get(top);
                    int precTok = PRECEDENCE.get(token);

                    // decide whether to pop top
                    if ((isRightAssociative(token) && precTok < precTop) ||
                            (!isRightAssociative(token) && precTok <= precTop)) {
                        output.append(opStack.pop()).append(' ');
                    } else {
                        break;
                    }
                }
                opStack.push(token);
            }
            // left parenthesis
            else if ("(".equals(token)) {
                opStack.push(token);
            }
            // right parenthesis
            else if (")".equals(token)) {
                boolean foundLeft = false;
                while (!opStack.isEmpty()) {
                    String top = opStack.pop();
                    if ("(".equals(top)) {
                        foundLeft = true;
                        break;
                    } else {
                        output.append(top).append(' ');
                    }
                }
                if (!foundLeft) {
                    throw new IllegalArgumentException("Mismatched parentheses");
                }
            } else {
                throw new IllegalArgumentException("Unknown token: " + token);
            }
        }

        while (!opStack.isEmpty()) {
            String top = opStack.pop();
            if ("(".equals(top) || ")".equals(top)) {
                throw new IllegalArgumentException("Mismatched parentheses");
            }
            output.append(top).append(' ');
        }

        return output.toString().trim();
    }

    // Evaluate a space-separated postfix expression
    public static double evaluatePostfix(String postfix) {
        Deque<Double> stack = new ArrayDeque<>();
        String[] tokens = postfix.trim().split("\\s+");

        for (String token : tokens) {
            if (token.isEmpty()) continue;

            if (token.matches("-?\\d+(\\.\\d+)?")) {
                stack.push(Double.parseDouble(token));
            } else if (isOperator(token)) {
                if (stack.size() < 2) {
                    throw new IllegalArgumentException("Insufficient operands for operator '" + token + "'");
                }
                double b = stack.pop();
                double a = stack.pop();
                switch (token) {
                    case "+": stack.push(a + b); break;
                    case "-": stack.push(a - b); break;
                    case "*": stack.push(a * b); break;
                    case "/":
                        if (b == 0) throw new ArithmeticException("Division by zero");
                        stack.push(a / b);
                        break;
                    case "^": stack.push(Math.pow(a, b)); break;
                    default:
                        throw new IllegalArgumentException("Unsupported operator: " + token);
                }
            } else {
                throw new IllegalArgumentException("Invalid token in postfix: " + token);
            }
        }

        if (stack.size() != 1) {
            throw new IllegalArgumentException("Invalid postfix expression — leftover values");
        }

        return stack.pop();
    }

    // Convenience: convert infix and evaluate in one call
    public static double evaluateInfix(String infix) {
        String postfix = infixToPostfix(infix);
        return evaluatePostfix(postfix);
    }

    // --- Example usage and quick tests ---

}
