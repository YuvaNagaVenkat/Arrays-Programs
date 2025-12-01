//Mostly 2-D Arrays are important
//the 2-D arrays in which every row has different number of columns are called jagged arrays
//while intilizing number of rows are complusory number of coloums are optional
import java.util.*;
public class Arrays14{
    static void PrintArray(int[][] a){
        for(int i=0;i<a.length;i++){
            for(int j=0;j<a[i].length;j++){
                System.out.print(a[i][j]+" ");
            }
            System.out.println();
        }
    }
    public static void main(String[] args){
      Scanner s=new Scanner(System.in);
      System.out.print("Enter the number of rows:");
      int r=s.nextInt();
      System.out.print("Enter no of colums:");
      int c=s.nextInt();
      int[][] a=new int[r][c];
      //int[][] a1={{1,2},{1,3}};
      System.out.println("enter the "+r*c+ " elements:");
      for(int i=0;i<r;i++){
        for(int j=0;j<c;j++){
        a[i][j]=s.nextInt();
        }
      }
      PrintArray(a);
    }
} 