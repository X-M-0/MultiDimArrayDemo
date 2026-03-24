import java.util.Iterator;
import java.util.ArrayList;

public class IteratorExample {
    public static void main(String[] args){
        ArrayList<String> arrayList = new ArrayList<>();
        arrayList.add("Apple");
        arrayList.add("Banana");
        arrayList.add("Orange");
        arrayList.add("Mango");
        //create iterator
        Iterator<String> iterator = arrayList.iterator();
        System.out.println("ArrayList:");
        while (iterator.hasNext()) {
            Object element = iterator.next();
            if (element.equals("Orange")) {
                iterator.remove();
            }
            //System.out.println(element);
        }
        System.out.println("ArrayList after removing Orange: " + arrayList);
    }
}
