import java.util.*;
class spiral{
    static void spiral1(int[][] a,int r,int c){
        int topRow=0,bottomRow=r-1,leftCol=0,rightCol=c-1;
        int total=0;
        while(total<=r*c){
            //top-row=leftCol -- right col
            for(int j=leftCol;j<=rightCol && total<=r*c;j++){
                System.out.print(a[topRow][j]+" ");
                total++;
            }
            topRow++;
            //rightCol=topRow -- bottomRow
            for(int i=topRow;i<=bottomRow && total<=r*c;i++){
                System.out.print(a[i][rightCol]+" ");
                total++;
            }
            rightCol--;
            //bottomRow=rightCol -- leftCol
            for(int j=rightCol;j>=leftCol && total<=r*c;j--){
                System.out.print(a[bottomRow][j]+" ");
                total++;
            }
            bottomRow--;
            //leftCol=bottomRow -- topRow
            for(int i=bottomRow;i>=topRow && total<=r*c;i--){
                System.out.print(a[i][leftCol]+" ");
                total++;
            }
            leftCol++;
        }
    }
}
public class Arrays22 extends spiral {
  public static void main(String[] args){
   Scanner s=new Scanner(System.in);
   System.out.print("Enter the no.of rows:");
   int r=s.nextInt();
   System.out.print("Enter the no.of col:");
   int c=s.nextInt();
   int[][] a=new int[r][c];
   for(int i=0;i<r;i++){
    for(int j=0;j<c;j++){
        a[i][j]=s.nextInt();
    }
   }
   spiral1(a,r,c);
 }
}
