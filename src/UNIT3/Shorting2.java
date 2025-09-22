import java.util.*;
public class Sorting1 {
    public static void main(String[] args){
        ArrayList<Integer> al = new ArrayList<>();
        al.add(1);
        al.add(564);
        al.add(23);
        al.add(345);
        Collections.sort(al);
        System.out.println(al);
        Collections.sort(al, Comparator.reverseOrder());
        System.out.println(al);
    }
}