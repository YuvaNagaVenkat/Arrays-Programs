import java.util.Scanner;

public class Arrays20 {
   static void transp(int[][] a){
    for(int i=0;i<a[0].length;i++){
        for(int j=i;j<a.length;j++){
            int temp=a[i][j];//inplace transpose is applicable for only square matrix
            a[i][j]=a[j][i];
            a[j][i]=temp;
        }
    }
   }
   static void PrintArray(int[][] a){
    for(int i=0;i<a.length;i++){
        for(int j=0;j<a[i].length;j++){
            System.out.print(a[i][j]+" ");
        }
        System.out.println();
    }
}
   static void Reverse1(int [][] a){
     transp(a);
     for(int i=0;i<a.length;i++){
        for(int j=0;j<(a[i].length)/2;j++){
            a[i][j]=a[i][j]+a[i][a[i].length-1-j];
            a[i][a[i].length-1-j]=a[i][j]-a[i][a[i].length-1-j];
            a[i][j]=a[i][j]-a[i][a[i].length-1-j];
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
       Reverse1(a);
}
}