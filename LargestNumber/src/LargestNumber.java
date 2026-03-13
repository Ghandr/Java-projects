import java.util.Scanner;

public class LargestNumber {

    public static void main(String[] args)
    {
        Scanner input=new Scanner(System.in);
        int num1 ,num2,num3;
        System.out.println("Enter the first number: ");
        num1=input.nextInt();
        System.out.println("Enter the second number: ");
        num2=input.nextInt();
        System.out.println("Enter the third number: ");
        num3=input.nextInt();
        largenum(num1,num2,num3);
        
    }

    public static int largenum(int num1, int num2, int num3)
    {
       if(num1>num2 && num1>num3){
           System.out.printf("The Largest number is:%d",num1);
              return num1;
       } 
       else if(num2>num1 && num2>num3){ 
           System.out.printf("The largest number is:%d",num2);
           return num2;
       }
       else{
          System.out.printf("The largest number is:%d",num3);
            return num3;
       }   
    }
}
