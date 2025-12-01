import java.util.*;
public class Arrays17 {
    static void PrintArray(int[][] a){
        for(int i=0;i<a.length;i++){
            for(int j=0;j<a[i].length;j++){
                System.out.print(a[i][j]+" ");
            }
            System.out.println();
        }
    }
    static void reverse(int[][] a){
        for(int i=0;i<a.length;i++){
            for(int j=0;j<(a[i].length)/2;j++){
                a[i][j]=a[i][j]+a[i][a[i].length-1-j];
                a[i][a[i].length-1-j]=a[i][j]-a[i][a[i].length-1-j];
                a[i][j]=a[i][j]-a[i][a[i].length-1-j];
            }
        }
        System.out.println("Reverse array:");
        PrintArray(a);
    }
    public static void main(String[] args){
        Scanner s=new Scanner(System.in);
        System.out.print("Enter no.of rows:");
        int r=s.nextInt();
        System.out.print("Enter no.of colums:");
        int c=s.nextInt();
        int[][] a=new int[r][c];
        for(int i=0;i<r;i++){
            for(int j=0;j<c;j++){
                a[i][j]=s.nextInt();
            }
       }
       System.out.println("Normal array:");
       PrintArray(a);
       reverse(a);
    }
}
