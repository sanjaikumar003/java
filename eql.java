
import java.util.Scanner;
public class eql {
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        System.out.println("enter num1:");
        int num1=scan.nextInt();
        System.out.println("enter num2:");
        int num2=scan.nextInt();
        if(num1>num2){
            System.out.println("num1 is greater");

        }
        else if (num1==num2){
            System.out.println("equal");
        }
        else{
            System.out.println("num2 is greater" );
        }

    }
    
}
