import java.util.Scanner;

class B1_Pure {
    // Pure Java implementations instead of native methods
    private int add(int a, int b) {
        int result = a + b;
        System.out.println("Addition = " + result);
        return result;
    }
    
    private int sub(int a, int b) {
        int result = a - b;
        System.out.println("Subtraction = " + result);
        return result;
    }
    
    private int mult(int a, int b) {
        int result = a * b;
        System.out.println("Multiplication = " + result);
        return result;
    }
    
    private int div(int a, int b) {
        if (b == 0) {
            System.out.println("Division by zero error!");
            return 0;
        }
        int result = a / b;
        System.out.println("Division = " + result);
        return result;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a, b, ch;
        B1_Pure obj = new B1_Pure();

        System.out.print("\nEnter value of a : ");
        a = sc.nextInt();

        System.out.print("Enter value of b : ");
        b = sc.nextInt();

        do {
            System.out.println("\n--- MENU ---");
            System.out.println("1. Add");
            System.out.println("2. Subtract");
            System.out.println("3. Multiply");
            System.out.println("4. Divide");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            ch = sc.nextInt();

            switch(ch) {
                case 1: obj.add(a, b); break;
                case 2: obj.sub(a, b); break;
                case 3: obj.mult(a, b); break;
                case 4: obj.div(a, b); break;
                case 5: System.out.println("Exiting..."); break;
                default: System.out.println("Invalid choice.");
            }
        } while(ch != 5);
        
        sc.close();
    }
}