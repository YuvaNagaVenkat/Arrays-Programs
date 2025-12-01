import java.util.ArrayList;

public class Arrays28 {
    public static  ArrayList<Integer> findMean(int arr[],int queries[],int n,int q){
        ArrayList<Integer> a=new ArrayList<>();
        for(int i=0;i<q;i++){
            int l=queries[2*i];
            int r=queries[(2*i)+1];
            int sum=0;
            int count=0;
            for(int j=l;j<=r;j++){
                sum+=arr[j];
                count++;
            }
            int avg=sum/count;
            a.add(avg);
        }
        return a;
    }    
    
  public static void main(String[] args) {
    int[] arr={1,2,3,4,5};
    int[] queries={0,2,1,3,0,4};
    int n=5;
    int q=3;
    System.out.println(findMean(arr,queries,n,q));
  }
}
