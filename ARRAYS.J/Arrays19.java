import java.util.Scanner;

class Transpose{
    int[][] a;
    Transpose(int[][] a){
        this.a=a;
    }
    int[][] trans(int[][] a1){
        for(int i=0;i<a1[0].length;i++){
            for(int j=i;j<a1.length;j++){
            int temp=a1[i][j];//inplace transpose is applicable for only square matrix
            a1[i][j]=a1[j][i];
            a1[j][i]=temp;
            }
        }
        return a;
    }
    void PrintArray(int[][] a){
        for(int i=0;i<a.length;i++){
            for(int j=0;j<a[i].length;j++){
                System.out.print(a[i][j]+" ");
            }
            System.out.println();
        }
    }
}
class Rotate extends Transpose{
    Rotate(int[][] a) {
        super(a);
    }
    void reverse(){
        int[][] a1=trans(a);   
        PrintArray(a1);
        for(int i=0;i<a1.length;i++){
          for(int j=0;j<(a1[i].length)/2;j++){
           a1[i][j]=a1[i][j]+a1[i][a1[i].length-1-j];
           a1[i][a1[i].length-1-j]=a1[i][j]-a1[i][a1[i].length-1-j];
           a1[i][j]=a1[i][j]-a1[i][a1[i].length-1-j];
        }
    }
    PrintArray(a1);
    }
}
public class Arrays19 extends Rotate {
    Arrays19(int[][] a) {
        super(a);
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
       Rotate r1=new Rotate(a);
       r1.reverse();
       
}
}
