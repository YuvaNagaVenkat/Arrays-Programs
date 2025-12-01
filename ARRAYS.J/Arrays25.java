import java.util.ArrayList;
public class Arrays25 {
    public static void main(String[] args){
        //Integer i=new Integer(3);  we make objects like this but here it is different
        //since java is a object oriented programming lang when we are creating the primitive data types we are voilating the oop principle
        //java.util methods works on objects not primitive data types
        //data structures like arraylist,stack,queues they store objects
        Integer i1=Integer.valueOf(4);
        System.out.println(i1);
        Float f=Float.valueOf(3);
        System.out.println(f);
        //ArrayList are just like arrays but they have variable size.They also have extra bulit in methods.
        ArrayList<Integer> l1=new ArrayList<>();
        ArrayList<Boolean> l2=new ArrayList<>();
        //add a new element
        l1.add(5);
        l1.add(6);
        l1.add(7);
        l1.add(8);
        //get the element in the index i
        System.out.println(l1.get(3));
        //print by using for loop
        for(int i=0;i<l1.size();i++){
            System.out.print(l1.get(i)+" ");
        }
        System.out.println();
        //printing the array list directly
        System.out.println(l1);
        //adding element at some index
        l1.add(1,100);
        System.out.println(l1);
        //modifying element at index i
        l1.set(1,10);
        System.out.println(l1);
        //removing an element at index i
        l1.remove(1);
        System.out.println(l1);
        //remove an element e
        l1.remove(Integer.valueOf(18));//It return a boolean value if it is there then returns true else false
        System.out.println(l1);
        //checking if an element exist
        boolean ans=l1.contains(Integer.valueOf(18));
        System.out.println(ans);

        ArrayList l=new ArrayList();//If we dont pass <Integer> etc it can take all elements.
        l.add("YUVA");
        l.add(1);
        l.add(true);

        System.out.println(l);
    }
}
