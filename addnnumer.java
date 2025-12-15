import java.util.Scanner;
public class addnnumer {
    public static void main(String[] args) {
        double n,sum=0.0;
        Scanner scanner=new Scanner (System.in);
        System.out.println("enter number" +"you enter a negative number");
        while(true){
            n=scanner.nextDouble();
            if(n<0.0){
                break;
            }
            sum+=n;
        }
        
        System.out.println(sum);
        
    }
    
}
