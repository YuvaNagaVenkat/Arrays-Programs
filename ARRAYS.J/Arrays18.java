import java.util.Scanner;
public class Arrays18 {
    static void PrintArray(int[][] a){
        for(int i=0;i<a.length;i++){
            for(int j=0;j<a[i].length;j++){
                System.out.print(a[i][j]+" ");
            }
            System.out.println();
        }
    }
   static void transpose(int[][] a){
    int ans[][] = new int[a[0].length][a.length];
    for(int i=0;i<a[0].length;i++){
        for(int j=0;j<a.length;j++){
          ans[i][j]=a[j][i]; 
        }
    }
    PrintArray(ans);
   }
   static void transpose1(int[][] a,int r,int c){
    for(int i=0;i<c;i++){
        for(int j=i;j<r;j++){
            int temp=a[i][j];//inplace transpose is applicable for only square matrix
            a[i][j]=a[j][i];
            a[j][i]=temp;
        }
    }
    PrintArray(a);
  }
    public static void main(String[] args){
        Scanner s=new Scanner(System.in);
        System.out.print("Enter no.of rows:");
        int r=s.nextInt();
        System.out.print("Enter no.of columns:");
        int c=s.nextInt();
        int[][] a=new int[r][c];
        for(int i=0;i<r;i++){
            for(int j=0;j<c;j++){
                a[i][j]=s.nextInt();
            }
       }
       System.out.println("The transpose is:");
       transpose1(a,r,c);
    
}
}
