import java.util.*;
public class Arrays15 {
   static void add(int[][] a,int[][] b){
    if(a.length==b.length&&a[0].length==b[0].length){
    int[][] sum=new int[a.length][a[0].length];
    for(int i=0;i<a.length;i++){
        for(int j=0;j<a[i].length;j++){
            sum[i][j]=a[i][j]+b[i][j];
        }
    }
    PrintArray(sum);
   }
   else{
    System.out.println("Matrix addition is not possible");
    return;
   }    
 }
static void PrintArray(int[][] a){
  for(int i=0;i<a.length;i++){
    for(int j=0;j<a[i].length;j++){
        System.out.print(a[i][j]+"\t");
    }
    System.out.println();
  }

}
public static void main(String[] args){
    Scanner s=new Scanner(System.in);
    System.out.print("Enter number of rows of 1st matrix:");
    int r1=s.nextInt();
    System.out.print("Enter number of columns of 1st matrix:");
    int c1=s.nextInt();
    System.out.print("Enter number of rows of 2nd matrix:");
    int r2=s.nextInt();
    System.out.print("Enter number of columns of 2nd matrix:");
    int c2=s.nextInt();
    int[][] a=new int[r1][c1];
    int[][] b=new int[r2][c2];
    System.out.println("Enter the array elements in 1st matrix:");
    for(int i=0;i<r1;i++){
        for(int j=0;j<c1;j++){
            a[i][j]=s.nextInt();
        }
    }
    
    System.out.println("Enter the array elements in 2nd matrix:");
    for(int i=0;i<r2;i++){
        for(int j=0;j<c2;j++){
            b[i][j]=s.nextInt();
        }
    }
    add(a,b);
    
}
}
