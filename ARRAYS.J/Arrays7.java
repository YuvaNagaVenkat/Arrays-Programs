import java.util.*;
class lastocc{
    int[] a;
    lastocc(int[] a){
        this.a=a;
    }
    int lo(){
        Scanner s=new Scanner(System.in);
        System.out.print("enter the element:");
        int ele=s.nextInt();
        int lastIndex=-1;
        for(int i=0;i<a.length;i++){
            if(a[i]==ele){
                lastIndex=i;
            }
        }
       return lastIndex;
    }
}
public class Arrays7 {
    public static void main(String[] args){
        Scanner s=new Scanner(System.in);
        System.out.print("enter no.of elements:");
        int n=s.nextInt();
        int[] a=new int[n];
        System.out.print("enter array elements:");
        for(int i=0;i<n;i++){
           a[i]=s.nextInt();
       }
       lastocc l=new lastocc(a);
       int l1=l.lo();
       System.out.println("the last index is:"+l1);
}
}
