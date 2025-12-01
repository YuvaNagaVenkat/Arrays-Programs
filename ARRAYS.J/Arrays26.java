import java.util.*;
import java.util.Collections;
public class Arrays26 {
    static void reverse(ArrayList<Integer> l){
      int i=0,j=l.size()-1;
      while(i<j){
        Integer temp=Integer.valueOf(l.get(i));
        l.set(i,l.get(j));
        l.set(j,temp);
        i++;
        j--;
      }
    }
    public static void main(String[] args){
       Scanner s=new Scanner(System.in);
       ArrayList<Integer> l=new ArrayList<>();
       System.out.print("Enter no.of elements:");
       int n=s.nextInt();
       System.out.print("Enter the array elements:");
       for(int i=0;i<n;i++){
        int ele=s.nextInt();
        l.add(i,ele);
       }
       System.out.println(l);
       //reverse(l);
       Collections.reverse(l);
       System.out.println("Listed after reversed:"+l);
       Collections.sort(l);
       System.out.println(l);
       Collections.sort(l,Collections.reverseOrder());
       System.out.println(l);

       ArrayList<String> l1=new ArrayList<>();
       System.out.print("Enter the strings:");
       for(int i=0;i<n;i++){
        String e=s.nextLine();
         l1.add(i,e);
       }
       System.out.println(l1);
       Collections.sort(l1,Collections.reverseOrder());
       System.out.println(l1);

    }
    
}
