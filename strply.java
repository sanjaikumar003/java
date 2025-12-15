import java.util.Scanner;
public class strply {
    public static boolean strply(String str){
        str=str.toLowerCase().replaceAll("\\s+","");
        int left=0,right=str.length()-1;
        while(left<right){
            if(str.charAt(left)!=str.charAt(right)){
                return false;
            }
             left++;
             right--;
        }
        return true;

    }
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);
        System.out.println("enter a string");
        String input=scanner.nextLine();
        scanner.close();
        if(strply(input)){
            System.out.println("string is palindrome");
        }
        else{
            System.out.println("string is not palindrome");
        }
    }
    
}
