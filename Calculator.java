import java.util.Scanner;

public class Calculator {

    static int add(int a, int b){
        return a + b;
    }

    static int sub(int a, int b){
        return a - b;
    }

    static int mul(int a, int b){
        return a * b;
    }

    static int div(int a, int b){
        return a / b;
    }

    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter first number:");
        int result = sc.nextInt();

        int choice;

        do{

            System.out.println("1 Add");
            System.out.println("2 Subtract");
            System.out.println("3 Multiply");
            System.out.println("4 Divide");
            System.out.println("5 Exit");

            System.out.println("Enter your choice:");
            choice = sc.nextInt();

            if(choice >=1 && choice <=4){

                System.out.println("Enter next number:");
                int num = sc.nextInt();

                switch(choice){

                    case 1:
                        result = add(result,num);
                        break;

                    case 2:
                        result = sub(result,num);
                        break;

                    case 3:
                        result = mul(result,num);
                        break;

                    case 4:
                        result = div(result,num);
                        break;
                }

                System.out.println("Current Result = " + result);
            }

        }while(choice != 5);

        System.out.println("Calculator closed");
    }
}