public class Arrays27 {
  public static void main(String[] args) {
    int[] arr={1,2,3};
    int[] brr={1,2,3};
    System.out.println(arr);
    System.out.println(brr);
    for(int i=0;i<3;i++){
      System.out.print(arr[i]+" ");
    }
    arr[0]=2;
    for(int i=0;i<3;i++){
      System.out.print(arr[i]+" ");
    }
  }
}
