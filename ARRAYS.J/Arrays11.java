import java.util.Scanner;
class Misllinious{
    static int[] a;
    Misllinious(int[] a){
      this.a=a;
    }
    static void swap1(){
       int a1=10;
       int b=20;
       int t;
       t=a1;
       a1=b;
       b=t;
       System.out.println("a="+a1+"b="+b);
    }
    static void swap2(int i,int j){
        //System.out.println("Before swapping");
        //System.out.print("a="+a);
        //System.out.print("b="+b);
        a[i]=a[i]+a[j];
        a[j]=a[i]-a[j];
        a[i]=a[i]-a[j];
        //System.out.println("After swapping");
        //System.out.print("a="+a);
        //System.out.print("b="+b);
    }
    static void reverse1(){
        int[] b=new int[a.length];
        int j=0;
        for(int i=a.length-1;i>=0;i--){
            b[j]=a[i];
            j++;
        }
        for(int i=0;i<b.length;i++){
            System.out.print(b[i]+" ");
        }
    }
    static void reverse2(){
       for(int i=0;i<(a.length/2);i++){
        swap2(i,a.length-1-i);
       }
       for(int i=0;i<a.length;i++){
        System.out.print(a[i]+" ");
       }
    }
    static void rotate(){
        Scanner s=new Scanner(System.in);
        int k=s.nextInt();
        k=k%a.length;
        int[] ans=new int[a.length];
        int j=0;
        for(int i=a.length-k;i<a.length;i++){
            ans[j++]=a[i];
        }
        for(int i=0;i<a.length-k;i++){
            ans[j++]=a[i];
        }

        for(int i=0;i<ans.length;i++){
            System.out.print(ans[i]+" ");
        }
    }
    static void rotate2(){
      Scanner s=new Scanner(System.in);
      int k=s.nextInt();
      k=k%a.length;
      for(int i=0;i<((a.length-k)/2);i++){
        swap2(i,a.length-k-1-i);
      }
      for(int i=a.length-k;i<(a.length/2);i++){
        swap2(i,a.length-1-i);
      }
      for(int i=0;i<(a.length/2);i++){
        swap2(i,a.length-1-i);
      }
      for(int i=0;i<a.length;i++){
        System.out.print(a[i]+" ");
      }
         
    }
    static int[] freq(){
        int[] f=new int[100001];
        for(int i=0;i<a.length;i++){
            f[a[i]]++;
        }
        return f;
    }
    static  void query(){
        Scanner s=new Scanner(System.in);
        System.out.print("Enter the number of queries:");
        int q=s.nextInt();
        int[] f=freq();
        while(q>0){
            System.out.println("Enter the query:");
            int qu=s.nextInt();
            if(f[qu]>0){
                System.out.println("The query is present in the array");
            }
            else{
                System.out.println("The query is not present");
            }
            q--;
        }
    }
    static void rem_dup(){
       int  n=a.length;
        for(int i=0;i<n-1;i++){
            for(int j=i+1;j<n;j++){
                if(a[i]==a[j]){
                    a[i]=a[i+1];
                    j--;
                    n--;    
                }
            }
        }
        for(int i=0;i<n;i++){
            System.out.print(a[i]+" ");
        }
    }
}
public class Arrays11 {
   public static void main(String[] args){
   //Misllinious.swap1();
   //Misllinious.swap2(3,4);
        Scanner s=new Scanner(System.in);
        System.out.print("enter no.of elements:");
        int n=s.nextInt();
        int[] a=new int[n];
        System.out.print("enter array elements:");
        for(int i=0;i<n;i++){
           a[i]=s.nextInt();
       }
       Misllinious m=new Misllinious(a);
      // Misllinious.query();
       Misllinious.rem_dup();

  }
}
