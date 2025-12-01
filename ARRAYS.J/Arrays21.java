import java.util.*;
public class Arrays21 {
   static int[][] pascal(int r){
     int[][] p=new int[r][];
     for(int i=0;i<r;i++){
        p[i]=new int[i+1];
        p[i][0]=p[i][i]=1;
        for(int j=1;j<i;j++){
            p[i][j]=p[i-1][j]+p[i-1][j-1];
        }
     }
     return p;
   }
   public static void main(String[] args){
    Scanner s=new Scanner(System.in);
    System.out.print("Enter no of rows:");
    int r=s.nextInt();
    int[][] ans=pascal(r);
    for(int i=0;i<ans.length;i++){
      for(int j=0;j<ans[i].length;j++){
         System.out.print(ans[i][j]+" ");
      }
      System.out.println();
    }
   }
}
