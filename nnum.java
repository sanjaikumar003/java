import java.util.Scanner;
public class nnum {
    public static void main(String[] args) {
        int n;
        Scanner scan=new Scanner(System.in);
        System.out.println("enter the num");
        n=scan.nextInt();
        while(n>=0){
            if(n%10==0){
                System.out.println(n);
                break;
                
            }
            n--;
        }
    }
  
    
    
}
