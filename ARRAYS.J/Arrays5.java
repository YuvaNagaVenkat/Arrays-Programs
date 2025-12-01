public class Arrays5 {
    static void changeArray(int[] a){
        for(int i=0;i<3;i++){
            a[i]=0;
        }
    }
    static void printArray(int[] a){
        for(int i=0;i<3;i++){
           System.out.println(a[i]+" ");
        }
    }
    static void changeValue(int a){
        a=1001;
    }
    public static void main(String[] args){
        int b=10;
        int[] a=new int[3];
        a[0]=1;
        a[1]=2;
        a[2]=3;
        printArray(a);
        changeArray(a);
        changeValue(b);
        System.out.println(b);
        printArray(a);


    }
}
