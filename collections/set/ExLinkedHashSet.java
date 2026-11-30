import java.util.LinkedHashSet;

class ExLinkedHashSet {
    public static void main(String[] args) {
        LinkedHashSet<String> set = new LinkedHashSet<>();

        //adding elements to the LinkedHashSet
        set.add("PQR");
        set.add("XYZ");
        set.add("ABC");

        System.out.println("Elements in the LinkedHashSet: " + set);
        
        //contains
        if (set.contains("XYZ")) {
            System.out.println("The set contains 'XYZ'");
        }

        //size
        System.out.println("Size of the set: " + set.size());

        //remove
        set.remove("ABC");
        System.out.println("Elements after removing 'ABC': " + set);

        //clear
        set.clear();
        System.out.println("Elements after clearing the set: " + set);
    }
}

/*
output:
Elements in the LinkedHashSet: [PQR, XYZ, ABC]
The set contains 'XYZ'
Size of the set: 3
Elements after removing 'ABC': [PQR, XYZ]
Elements after clearing the set: []
 */