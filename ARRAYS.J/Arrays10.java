import java.util.*;

class Unique{
    static int[] a;
    Unique(int[] a){
        this.a=a;
    }
    static void uniq(){
        for(int i=0;i<a.length;i++){
            for(int j=i+1;j<a.length;j++){
             if(a[i]==a[j]){
                a[i]=-1;
                a[j]=-1;
             }
        }
    }
        
        for(int i=0;i<a.length;i++){
            if(a[i]!=-1){
                System.out.print(a[i]+" ");
            }
        }
  }
   static int SecondLargest(){
    int max=a[0];
    for(int i=1;i<a.length;i++){
        if(a[i]>max){
            max=a[i];
        }
    }
    for(int i=0;i<a.length;i++){
        if(a[i]==max){
            a[i]=Integer.MIN_VALUE;
        }
    }
    int secmax=a[0];
    for(int i=1;i<a.length;i++){
       if(a[i]>secmax){
        secmax=a[i];
       }
    }
    return secmax;
   }
   static int SecondLargest2(){
    Arrays.sort(a);
    return a[a.length-2];
   }
   static int repeat(){
     for(int i=0;i<a.length-1;i++){
        for(int j=i+1;j<a.length;j++){//by break we come out of loop
            if(a[i]==a[j])//by return we come out of method
               return a[i];
        }
     }
     return -1;
   }

}
public class Arrays10 {
    public static void main(String[] args){
        Scanner s=new Scanner(System.in);
        System.out.print("enter no.of elements:");
        int n=s.nextInt();
        int[] a=new int[n];
        System.out.print("enter array elements:");
        for(int i=0;i<n;i++){
           a[i]=s.nextInt();
       }
       Unique u=new Unique(a);
       //Unique.uniq();
       int Smax=Unique.SecondLargest2();
       System.out.println("The second largest element is:"+Smax);
      // int u1=Unique.repeat();
       //System.out.println("The first repeated pair element is:"+u1);


}
}
