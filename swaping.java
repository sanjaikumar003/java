import java.util.Scanner;
public class swaping {
    public static void main(String[] args) {
        Scanner in=new Scanner (System.in);
       
        System.out.print("Enter the value for a:");
        int a=in.nextInt();
       
        System.out.print("Enter the value for b:");
        int b=in.nextInt();
        int temp=a;
        a=b;
        b=temp;
        System.out.println(a+" "+b);
    }
    
}
