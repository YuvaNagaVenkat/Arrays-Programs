import java.util.Scanner;

public class Arrays13 {
    static int[] PrefixSum(int[] a){
     int[] prefix=new int[a.length];
     prefix[0]=a[0];
     for(int i=1;i<a.length;i++){
        prefix[i]=prefix[i-1]+a[i];
     }
     return prefix;
    }
     static void PrintArray(int[] a){
        for(int i=0;i<a.length;i++){
            System.out.print(a[i]+" ");
        }
     }
     static void PrefixSum1(int[] a){
      for(int i=1;i<a.length;i++){
       a[i]=a[i-1]+a[i];
      }
     }
     static void queries(int a[]){
        Scanner s=new Scanner(System.in);
        System.out.print("Enter the number of queires:");
        int q=s.nextInt();
        for(int i=1;i<a.length;i++){
            a[i]=a[i-1]+a[i];
        }
        for(int i=1;i<=q;i++){
            System.out.println("Enter the l:");
            int l=s.nextInt();
            System.out.println("Enter the r:");
            int r=s.nextInt();
            int sum=a[r]-a[l-1];
            System.out.println("The sum from l to r is:"+sum);            
        }
     }
     static int[] SuffixSum(int[] a){
        int[] suf=new int[a.length];
        int[] pref=PrefixSum(a);
        suf[0]=pref[a.length-1];
        for(int i=1;i<a.length;i++){
         suf[i]=pref[a.length-1]-pref[i-1];
        }
        return suf;
     }
     static boolean partition(int[] a){
      int[] pref=PrefixSum(a);
      int[] suf=SuffixSum(a);
      for(int i=0;i<a.length;i++){
        if(pref[i]==suf[i+1]){
            return true;
        }
      }
      return false;

     }
   public static void main(String[] args){
    Scanner s=new Scanner(System.in);
        System.out.print("enter no.of elements:");
        int n=s.nextInt();
        int[] a=new int[n+1];
        System.out.print("enter array elements:");
        for(int i=1;i<=n;i++){
           a[i]=s.nextInt();
       }
       //int[] pref=PrefixSum(a);
       //PrintArray(pref);
       //PrefixSum1(a);
       //PrintArray(a);
       //queries(a);
     boolean b=partition(a);
     System.out.println(b);


   } 
}
