import java.util.Scanner;
public class multplication { 
    public static void main(String[] args) {
        Scanner mul=new Scanner(System.in);
        int num;
        System.out.println("enter the number:");
        num=mul.nextInt();
        System.out.println("multiplication is");
        for (int i=1;i<=num;i++){
            System.out.println(num+"x"+i+"="+(num*i));
        }
    }
    
}
