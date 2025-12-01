//A collection of homogeneous elements
//Representation:-int[] a;,String[] a;,float weights[];
//syntax for decleration:-int[] a=new int[size];
//int[] a={1,2,3,4,5,6}
class Main{
    void demoarrys(){
     int[] a=new int[5];
     float[] b=new float[5];
     String[] c={"YUVA","NAGA","VENKAT"};
     a[0]=1;
     a[1]=2;
     a[2]=3;
    
     b[0]=1.1f;
     b[1]=1.5f;
     b[2]=1.6f;
     System.out.println(a[0]);
     System.out.println(a[1]);
     System.out.println(a[2]);
     System.out.println(c[0]);
     System.out.println(c[1]);
     System.out.println(c[2]);
    } 
    void multiarray(){
        int[][] a=new int[3][2];
        int[][] a1={{1,2,3},{4,5,6},{7,8,9}};
        int[][][] a2=new int[2][3][4];//3-D array
        System.out.println(a1[0][2]);
        System.out.println("lenghth is:"+a1.length);
        System.out.println("lenghth is:"+a2.length);

    }
 }
public class Arrays1{
     public static void main(String[] args){
         Main Arr=new Main();
         //Arr.demoarrys();
         Arr.multiarray();
 
     }
 }
 //a.length is used to find the length
 