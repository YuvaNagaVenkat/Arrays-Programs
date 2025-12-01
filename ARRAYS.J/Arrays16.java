import java.util.*;
public class Arrays16 {
   static void mul(int[][] a,int[][] b,int r1,int c1,int r2,int c2){
    if(c1==r2){
        int[][] c=new int[r1][c2];
        for(int i=0;i<r1;i++){
            for(int j=0;j<c2;j++){
              for(int k=0;k<c1;k++){
               c[i][j]+=a[i][k]*b[k][j]; 
              }
            }
        }
        printArray(c);
    }
    else{
        System.out.println("Multiplication is not possible");
        return;
    }
   }
   static void printArray(int[][] c){
    for(int i=0;i<c.length;i++){
        for(int j=0;j<c[i].length;j++){
            System.out.print(c[i][j]+" ");
        }
        System.out.println();
    }
   }
   public static void main(String[] args){
    Scanner s=new Scanner(System.in);
    System.out.print("Enter the no.of rows in 1st matrix:");
    int r1=s.nextInt();
    System.out.print("Enter the no.of columns in 1st matrix:");
    int c1=s.nextInt();
    int[][] a=new int[r1][c1];
    for(int i=0;i<r1;i++){
        for(int j=0;j<c1;j++){
            a[i][j]=s.nextInt();
        }
    }
    System.out.print("Enter the no.of rows in 2nd matrix:");
    int r2=s.nextInt();
    System.out.print("Enter the no.of columns in 2nd matrix:");
    int c2=s.nextInt();
    int[][] b=new int[r2][c2];
    for(int i=0;i<r2;i++){
        for(int j=0;j<c2;j++){
            b[i][j]=s.nextInt();
        }
   } 
   mul(a,b,r1,c1,r2,c2);
}
}
