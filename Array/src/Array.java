import java.util.Scanner;
public class Array {
   static void print (int arr[]){
        for(int i=0;i<arr.length;i++){
            System.out.println(arr[i]+" ");
        }
        System.out.println("\n");
    }
   static int sum(int arr[]){
        int sum=0;
        for(int i=0;i<arr.length;i++){
            sum+=arr[i];    
        }
        System.out.println("sum : " + sum);
        return sum;
    }
    static int max (int arr[]){
        int maxx=arr[0];
        for(int i=1; i<arr.length;i++){
            if(arr[i]>maxx)
                maxx=arr[i];
    
        }
        System.out.println("Max element : " + maxx);
        return maxx;
    }
    static int min(int arr[]){
        int minn=arr[0];
        for(int i=1;i<arr.length;i++){
            if(arr[i]<minn)
                minn=arr[i];
        }
        System.out.println("Min element : " + minn);
        return minn;
    }


    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
  
        System.out.println( "Enter size of array : ");
       int size=input.nextInt();
       int []arr=new int[size];
       for(int i=0; i<size;i++){
           System.out.print("Enter Element " + (i+1) + " : ");
           arr[i]=input.nextInt();
       }
       input.close();
       
      print(arr);
      sum(arr);
      max(arr);
      min(arr);  
    }

}