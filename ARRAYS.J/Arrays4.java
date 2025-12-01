import java.util.*;//a.length is length attribute

class Max{
    void maxi(int[] a,int n){
      int max=a[0];
      for(int i=1;i<n;i++){
        if(a[i]>max){
            max=a[i];
        }
      }
      System.out.print("The maximum is:"+max);
    }
    static int[] SmallestAndLargest(int[] a){
        Arrays.sort(a);
        int[] ans={a[0],a[a.length-1]};
        return ans;
        }
    
}
public class Arrays4 {
    public static void main(String[] args){
     Scanner s=new Scanner(System.in);
     System.out.print("enter no.of elements:");
     int n=s.nextInt();
     int[] a=new int[n];
     System.out.print("enter array elements:");
     for(int i=0;i<n;i++){
        a[i]=s.nextInt();
    }
    //Max m=new Max();
    //m.maxi(a,n);
    //Search s1=new Search();
    //int p=s1.sec(a,n);
    //System.out.print(p);
    int[] b=Max.SmallestAndLargest(a);
    for(int i=0;i<b.length;i++){
        System.out.print(b[i]+" ");
    }
}
}
class Search{
    int sec(int a[],int n){
        Scanner s=new Scanner(System.in);
        System.out.print("enter the ele:");
        int ele=s.nextInt();
        for(int i=0;i<n;i++){
            if(a[i]==ele){
                return i;
            }
        }
        return -1;    
    }
}

