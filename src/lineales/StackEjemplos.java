package lineales;

import java.util.Stack;

import models.Persona;

public class StackEjemplos {
    
    public StackEjemplos() {
        //runEjemplo1();
        //runEjemplo2();
        //runEjemplo3();
        runEjemplo4();
    }

    private void runEjemplo4() {
        System.out.println("\nE4 -> Validador ");
        // (a+b) - > TRUE
        // (a+b} - > FALSE
        // [a+b) - > FALSE
        // {(a)+(a+b)} - > TRUE
        // {(a)+(a+b)] - > FALSE
        // ([a]+{a+b}) - > TRUE
        // ([a+{a+b}) - > FALSE

        String expr = "(()[{}]";
        System.out.println(expr + " -> " + (validar(expr) ? "TRUE" : "FALSE"));
    }

    private boolean validar(String expr) {
        Stack<Character> s = new Stack<>();
        for (char c : expr.toCharArray()) {
            if (c == '(' || c == '[' || c == '{') {
                s.push(c);
            }
            if (c == ')' || c == ']' || c == '}') {
                char u = s.pop();
                if ((c == ')' && u != '(') || (c == ']' && u != '[') || (c == '}' && u != '{')) {
                    return false;
                }
            }
        }
        return true;
    }

    private void runEjemplo3() {
        System.out.println("\nE3 -> Stack de Objetos ");

        Stack<Persona> stack = new Stack<>();

        stack.push(new Persona(1, "Juan", 24));
        stack.push(new Persona(2, "Lalo", 22));
        stack.push(new Persona(3, "Ana", 24));
        stack.push(new Persona(4, "Diana", 25));
        stack.push(new Persona(5, "Pedro", 30));

        System.out.println("Pila\t" + stack);
        Persona p = stack.pop();
        stack.pop();
        System.out.println(stack.pop());
        Persona p2 = stack.peek();
        stack.push(p);
        System.out.println("Tamaño\t" + stack.size());
    }

    private void runEjemplo2() {
        System.out.println("\nE2 -> Stack ");

        Stack<Integer> stack = new Stack<>();
        stack.push(10);
        stack.push(20);
        stack.push(30);
        stack.push(40);
        stack.push(50);

        System.out.println("Tamaño\t" + stack.size());
        System.out.println("Tope\t" + stack.peek());
        System.out.println("Tamaño\t" + stack.size());
        System.out.println("Tope\t" + stack.pop());
        System.out.println("Tamaño\t" + stack.size());
        System.out.println("Pila\t" + stack);
    }

    private void runEjemplo1() {
        System.out.println("El - Stack con arreglo");

        int[] stack = new int[5];
        int size = 0;

        stack[size++] = 10;
        stack[size++] = 20;
        stack[size++] = 30;

        // Peek
        System.out.println("Top: " + stack[size - 1]);

        //Pop
        int value = stack[--size];

        System.out.println("Saque ->" + value);
        System.out.println("New Top ->" + stack[size - 1]);
        System.out.println("Tamaño ->" + size);
        System.out.println("Tamaño ->" + stack.length);

    }

}
