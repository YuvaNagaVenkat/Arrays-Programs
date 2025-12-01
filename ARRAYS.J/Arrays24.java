import java.util.*;
public class Arrays24 {
    static void bruteforce(int[][] a,int l1,int r1,int l2,int r2){
        int sum=0;
        for(int i=l1;i<=l2;i++){
            for(int j=r1;j<=r2;j++){
                sum+=a[i][j];
            }
        }
      System.out.println("Sum="+sum);
    }
    static void RowPrefix(int[][] a){
      for(int i=0;i<a.length;i++){
        for(int j=1;j<a[i].length;j++){
         a[i][j]=a[i][j]+a[i][j-1];
        }
     }
    }
    static void ColPrefix(int[][] a){
        for(int j=0;j<a[0].length;j++){
        for(int i=1;i<a.length;i++){
            a[i][j]=a[i][j]+a[i-1][j];
          }
        }
        
    }
    static void PrefixSum(int[][] a,int l1,int r1,int l2,int r2){
        int sum=0;
     //for(int i=0;i<a.length;i++){
      //  for(int j=1;j<a[i].length;j++){
      //   a[i][j]=a[i][j]+a[i][j-1];//mostly used for multiple quirey problems.
       // }
     //}
     RowPrefix(a);
     for(int i=0;i<a.length;i++){
        for(int j=0;j<a[i].length;j++){
            System.out.print(a[i][j]+"\t");
        }
        System.out.println();
      }
     for(int i=l1;i<=l2;i++){
        if(r1>=1)
        sum=sum+a[i][r2]-a[i][r1-1];
        else
          sum+=a[i][r2];
     }
     System.out.println("sum="+sum);
    }
    static void PrefixSum2(int[][] a,int l1,int r1,int l2,int r2){
      int ans=0,sum=0,up=0,left=0,leftup=0;
      RowPrefix(a);
      for(int i=0;i<a.length;i++){
        for(int j=0;j<a[i].length;j++){
            System.out.print(a[i][j]+"\t");
        }
        System.out.println();
      }
      ColPrefix(a);
      System.out.println();
      for(int i=0;i<a.length;i++){
        for(int j=0;j<a[i].length;j++){
            System.out.print(a[i][j]+"\t");
        }
        System.out.println();
      }
      sum=a[l2][r2];
      if(l1>=1)
        up=a[l1-1][r2];
      if(r1>=1)
        left=a[l2][r1-1];
      if(l1>=1 && r1>=1)
        leftup=a[l1-1][r1-1];
      ans=sum-up-left+leftup;
      System.out.println("sum="+ans);
    }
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
   System.out.print("Enter l1:");
   int l1=s.nextInt();
   System.out.print("Enter r1:");
   int r1=s.nextInt();
   System.out.print("Enter l2:");
   int l2=s.nextInt();
   System.out.print("Enter r2:");
   int r2=s.nextInt();
   //bruteforce(a,l1,r1,l2,r2);
   //PrefixSum(a, l1, r1, l2, r2);
   PrefixSum2(a,l1,r1,l2,r2);
}
}