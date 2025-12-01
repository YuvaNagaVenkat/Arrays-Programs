import java.util.*;
public class Arrays23 {
   static void PrintArray(int[][] a){
    for(int i=0;i<a.length;i++){
        for(int j=0;j<a[i].length;j++){
            System.out.print(a[i][j]+"\t");
        }
        System.out.println();
    }
   }
   static int[][] Spiral12(int n){
    int[][] ans=new int[n][n];
    int topRow=0,bottomRow=n-1,leftCol=0,rightCol=n-1;
    int total=1;
    while(total<=n*n){
        //topRow
        for(int j=leftCol;j<=rightCol&&total<=n*n;j++){
          ans[topRow][j]=total++;
        }
        topRow++;
        for(int i=topRow;i<=bottomRow && total<=n*n;i++){
        ans[i][rightCol]=total++;
        }
        rightCol--;
        for(int j=rightCol;j>=leftCol && total<=n*n;j--){
            ans[bottomRow][j]=total++;
        }
        bottomRow--;
        for(int i=bottomRow;i>=topRow && total<=n*n;i--){
            ans[i][leftCol]=total++;
        }
        leftCol++;
    }
    return ans;
   }
   public static void main(String[] args){
    Scanner s=new Scanner(System.in);
    System.out.print("Enter n value:");
    int n=s.nextInt();
    int[][] ans=Spiral12(n);
    PrintArray(ans);
   }
}
