import java.util.*;
class Traverse{
   void byfor(int[] a,int n){
    for(int i=0;i<n;i++){
        System.out.print(a[i]+"\t");
    }
   }
    void byforeach(int[] a,int n){
    for(int i:a){
        System.out.print(i+"\t");
    }
   }
    void bywhile(int[] a,int n){
     int i=0;
     while(i<n){
        System.out.print(a[i]+"\t");
        i++;
     }
    }
   }  
public class Arrays2 {
    public static void main(String[] args){
     Scanner s=new Scanner(System.in);
     System.out.print("enter no.of elements:");
     int n=s.nextInt();
     int[] a=new int[n];
     System.out.print("enter array elements:");
     for(int i=0;i<n;i++){
        a[i]=s.nextInt();
    }
    //1.assignment
    //int[] b=a;
    //int[] b=a.colne();//Deep copy
    //int[] b=Arrays.copyOf(a,length)
    //int[] b=Arrays.copyOfRange(a,0,a.length)a.length is exclusive but starting index is inclusive
     Traverse t=new Traverse();
     t.bywhile(a,n);
     int [] b=Arrays.copyOfRange(a,0,4);//Deep copy
     System.out.println();
     t.byfor(b,n);
     b[0]=0;
     b[1]=0;
     System.out.println();
     t.byfor(a,n);
     System.out.println();//shallow copy
     t.byfor(b,n);


}
}