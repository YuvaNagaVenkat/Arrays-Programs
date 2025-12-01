import java.util.*;
public class Sum {
  public static void main(String[] args) {
    int i,j;
    Scanner s=new Scanner(System.in);
    System.out.print("Enter the num of test cases:");
    int n=s.nextInt();
    for(i=1;i<=n;i++){
      System.out.println("Enter the size of array"+i);
      int size=s.nextInt();
      int[] a=new int[2*size];
      System.out.println("Enter the array ele:");
      for(j=0;j<2*size;j++){
        a[j]=s.nextInt();
      }
      Arrays.sort(a);
      int count=0;
      for(j=0;j<2*size;j++){
        if(j<=2*size-3 && a[j]==a[j+1]){
          if(a[j+1]==a[j+2]){
           count=1;
           System.out.println("No");
           break;
          }
        }
      }
      if(count==0){
        System.out.println("Yes");
      }
    }
  }
}
