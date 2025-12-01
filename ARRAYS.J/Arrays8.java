import java.util.*;
class Greater{
    int[] a;
    Scanner s=new Scanner(System.in);
    Greater(int[] a){
        this.a=a;
    }
    /*int num(){
      System.out.print("Enter the element:");
      int n=s.nextInt();
      int count=0;
      for(int i=0;i<a.length;i++){
        if(a[i]>n){
            count++;
        }
      }
      return count;
    }*/
    boolean sorted(){
        boolean check=true;
        for(int i=1;i<a.length;i++){
        if(a[i]<a[i-1]){
            check=false;
            break;
        }
        }
        return check;
    }
}
public class Arrays8 {
   public static void main(String[] args){
    Scanner s=new Scanner(System.in);
     System.out.print("Enter the number of ele:");
     int n=s.nextInt();
     int[] a=new int[n];
     System.out.print("Enter the elements:");
     for(int i=0;i<n;i++){
        a[i]=s.nextInt();
     }
     Greater g=new Greater(a);
     //int g1=g.num();
     //System.out.println("The number of elements greater than given element is:"+g1);
     boolean c=g.sorted();
     System.out.println("Is array is sorted:"+c);
   } 
}
