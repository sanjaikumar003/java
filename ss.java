import java.util.Scanner;
public class ss {
    public static void main(String[] args) {
        Scanner in=new Scanner(System.in);
        String fruit=in.next();
        switch(fruit){
            case "mango":
            System.out.println("yellow colour");
            break;
            case "orange":
            System.out.println("orange colour");
            break;
            default:
            System.out.println("enter a valid fruit");

        }
       

    }
    
}
