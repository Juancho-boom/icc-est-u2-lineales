package lineales;

import java.util.Stack;

import models.Person;

public class StackEjemplos {

    public StackEjemplos(){
        runEjemplo1();
        runEjemplo2();
        runEjemplo3();
        runEjemplo4();
        
    }

    private void runEjemplo4() {
        System.out.println("\n---- E4 -> Validador -----");
        // (a+b) - > True
        // (a+b} - > False
        // [a+b) _ > False

        String c = "()[]{}";
        Stack s = new Stack<>();
        for(char i = 0; i < c.length(); i++){
            if (c == "(" || c == "[" || c == "{") {
                s.push(c);
            }
            if (c == ")" || c == "]" || c == "}") {
                char u = (char) s.pop();
                if (u ) {
                    
                }
            }
        }

    }

    private void runEjemplo3() {
        System.out.println("\n----- E3 -> Stacl de Objetos ------ ");

        Stack<Person> stack = new Stack<>();

        stack.push(new Person(1,"Juan",20));
        stack.push(new Person(2,"Mria",22));
        stack.push(new Person(3,"Ana",24));
        stack.push(new Person(4,"Pedro",25));
        stack.push(new Person(5,"Juan",30));

        System.out.println("Pila\t "+ stack);
        Person p = stack.pop();
        stack.pop();
        System.out.println(stack.pop());
        Person p2 = stack.peek();
        stack.push(p);
        System.out.println("Tamanio\t "+ stack.size());
        System.out.println(stack);
  
    }

    private void runEjemplo2() {
        System.out.println(" \n ---- E2 -> Stack ---- ");

        Stack<Integer>  stack = new Stack<>();

        stack.push(10);
        stack.push(20);
        stack.push(30);
        stack.push(40);
        stack.push(50);

        System.out.println("Tamanio\t" + stack.size());
        System.out.println("Tope\t"+ stack.peek());
        System.out.println("Tamanio\t" + stack.size());
        System.out.println("Tope\t"+ stack.pop());
        System.out.println("Tamanio\t" + stack.size());
        System.out.println("Pila\t"+ stack);
        
        
        System.out.println("\n-----------------------------");


    }

    private void runEjemplo1() {
        System.out.println("---- E1 - Stack con arreglo -----");

        int[] stack  = new  int[5];
        int size = 0;

        stack[size++] = 10;
        stack[size++] = 20;
        stack[size++] = 30;

        //Peek 
        System.out.println("Top: "+ stack[size-1]);

        //Pop
        int vaule = stack[--size];

        System.out.println("Saque -> " +vaule);
        System.out.println("New Top -> " +stack[size-1]);
        System.out.println("Tamanio -> " +size);
        System.out.println("Tamanio -> " +stack.length);

        System.out.println("\n-----------------------------");
    }
}
