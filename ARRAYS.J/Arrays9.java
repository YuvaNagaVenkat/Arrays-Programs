import java.util.*;
class Pair{
    static  int[] a;
    Pair(int[] a){
        this.a=a;
    }
    static int pairs(){
      Scanner s=new Scanner(System.in);
      System.out.print("Enter the element:");
      int ele=s.nextInt();
      int count=0;
      for(int i=0;i<a.length-1;i++){
        for(int j=i+1;j<a.length;j++){
            if(a[i]+a[j]==ele){
              count++;
            }
        }
      }
      return count;
    }
    static int triplet(){
        Scanner s=new Scanner(System.in);
        System.out.print("Enter the element:");
        int ele=s.nextInt();
        int count=0;
        for(int i=0;i<a.length-2;i++){
            for(int j=i+1;j<a.length;j++){
                for(int k=j+1;k<a.length;k++){
                    if(a[i]+a[j]+a[k]==ele){
                      count++;
                    }
                }
            }
        }
        return count;
    }
}
public class Arrays9 {
    public static void main(String[] args){
        Scanner s=new Scanner(System.in);
        System.out.print("enter no.of elements:");
        int n=s.nextInt();
        int[] a=new int[n];
        System.out.print("enter array elements:");
        for(int i=0;i<n;i++){
           a[i]=s.nextInt();
       }
        Pair p=new Pair(a);
        //int c=Pair.pairs();
        //System.out.print("No of pairs whose sum equal to ele are:"+c);
        int c1=Pair.triplet();
        System.out.print("No of pairs whose sum equal to ele are:"+c1);

    }
}
