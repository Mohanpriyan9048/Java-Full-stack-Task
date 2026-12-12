package innerclass;

import java.util.ArrayList;

public class Arraydynamic {

    public static void main(String[] args) {
        ArrayList<Integer> array = new ArrayList<>();
        array.add(10);
        array.add(20);
        array.add(40);
        array.add(30);
        array.add(20);
        
        array.set(2, 25);
        array.remove(0);
        
        System.out.println(array.get(2));
        System.out.println(array.size());
        System.out.println(array.isEmpty());
        array.clear(); 
        System.out.println(array);
        ArrayList<String> strArray = new ArrayList<>();
        strArray.add("Hello");
        strArray.add("Mohan");
        System.out.println(strArray);
    }
}
