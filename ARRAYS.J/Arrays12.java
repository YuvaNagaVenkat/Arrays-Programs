import java.util.*;
class TwoPointer{//non decreasing means it can be equal numbers too.
    static int[] a;
    Scanner s=new Scanner(System.in);
    TwoPointer(int[] a){
        this.a=a;
    }
    static void swap(int i,int j){
      a[i]=a[i]+a[j];
      a[j]=a[i]-a[j];
      a[i]=a[i]-a[j];
    }
    static void Sort(){
        int count=0;
        for(int i=0;i<a.length;i++){
            if(a[i]==0){
                count++;
            }
        }
        for(int i=0;i<count;i++){
            a[i]=0;
        }
        for(int i=count;i<a.length;i++){
            a[i]=1;
        }
        for(int i=0;i<a.length;i++){
            System.out.print(a[i]+" ");
        }
    }
    static void Sort2(){
       int left=0,right=a.length-1;
       while(left<right){
        if(a[left]==1&&a[right]==0){
          swap(left,right);
          left++;
          right--;
        }
        else if(a[left]==0&&a[right]==1){
            left++;
            right--;
        }
        else if(a[left]==0){
            left++;
        }
        else{
            right--;
        }
       }
        for(int i=0;i<a.length;i++){
            System.out.print(a[i]+" ");
        
       }
    }
    static void EvenOdd(){
     int left=0,right=a.length-1;
     while(left<right){
        if(a[left]%2!=0&&a[right]%2==0){
            swap(left,right);
            left++;
            right--;
        }
        else if(a[left]%2==0&&a[right]!=0){
            left++;
            right--;
        }
        else if(a[left]%2==0){
            left++;
        }
        else{
            right--;
        }
     }
     for(int i=0;i<a.length;i++){
        System.out.print(a[i]+" ");
     }
     }
     static void nondecreasing(){
        //System.out.println("HI");
        int left=0,right=a.length-1;
        int[] ans=new int[a.length];
        int i=0;
        while(left<=right){
            if(Math.abs(a[left])>Math.abs(a[right])){
               ans[i]=a[left]*a[left];
               left++;
               i++;
            }
            else{
                ans[i]=a[right]*a[right];
                right--;
                i++;
            }
        }
        for(int j=0;j<(ans.length)/2;j++){
          ans[j]=ans[j]+ans[ans.length-1-j];
          ans[ans.length-1-j]=ans[j]-ans[ans.length-1-j];
          ans[j]=ans[j]-ans[ans.length-1-j];
        }
        for(int j=0;j<ans.length;j++){
            System.out.print(ans[j]+" ");
        }
     }
}
public class Arrays12 {
    public static void main(String[] args){
        Scanner s=new Scanner(System.in);
        System.out.print("enter no.of elements:");
        int n=s.nextInt();
        int[] a=new int[n];
        System.out.print("enter array elements:");
        for(int i=0;i<n;i++){
           a[i]=s.nextInt();
       }
       TwoPointer t=new TwoPointer(a);
       TwoPointer.nondecreasing();
}
}
