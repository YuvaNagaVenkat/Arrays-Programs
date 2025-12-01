import java.util.*;
class Count{
    int[] a;
    Count(int[] a){
        this.a=a;
    }
    void co(){
        int sum=0;
        Scanner s=new Scanner(System.in);
        System.out.print("enter the element:");
        int ele=s.nextInt();
        for(int i=0;i<a.length;i++){
          if(a[i]==ele){
           sum=sum+1;
          }
        }
        System.out.print("The element occurred:"+sum+"times");
    }

}
public class Arrays6 {
    public static void main(String[] args){
        Scanner s=new Scanner(System.in);
        System.out.print("enter no.of elements:");
        int n=s.nextInt();
        int[] a=new int[n];
        System.out.print("enter array elements:");
        for(int i=0;i<n;i++){
           a[i]=s.nextInt();
       }
       Count c=new Count(a);
       c.co();
    }
}
