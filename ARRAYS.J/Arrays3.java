import java.util.*;
class Traverse2{
       void byfor(int[][] a,int r,int c){
        for(int i=0;i<r;i++){
          for(int j=0;j<c;j++){
            System.out.print(a[i][j]+"\t");
          }
          System.out.println();
        }
       }
       void byforeach(int[][] a){
        for(int[] i:a){
          System.out.print(i+"\t");
        }
       }
       void bywhile(int[][] a,int r,int c){
           int i=0,j;
           while(i<r){
             j=0;
             while(j<c){
               System.out.print(a[i][j]+"\t");
               j++;
             }
            i++;
            System.out.println();
           }
       }
}
public class Arrays3 {
  public static void main(String[] args){
    Scanner s=new Scanner(System.in);
    System.out.print("enter the no.of rows:");
    int r=s.nextInt();
    System.out.print("enter the no.of columns:");
    int c=s.nextInt();
    int[][] a=new int[r][c];
    System.out.print("enter the array elements:");
    for(int i=0;i<r;i++){
        for(int j=0;j<c;j++){
            a[i][j]=s.nextInt();
        }
      }
      Traverse2 t=new Traverse2();
      //t.byfor(a,r,c);
      //t.byforeach(a);
      t.bywhile(a,r,c);

      

    
    
  }    
}
