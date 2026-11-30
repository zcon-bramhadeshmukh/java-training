import java.util.LinkedHashMap;

public class ExLinkedHashMap {
    public static void main(String[] args) {
        LinkedHashMap<String, String> set = new LinkedHashMap<>();

        //adding elements to the LinkedHashMap
        set.put("PQR", "PQR");
        set.put("XYZ", "XYZ");
        set.put("ABC", "ABC");

        System.out.println("Elements in the LinkedHashMap: " + set);
        
        //contains Key
        if (set.containsKey("XYZ")) {
            System.out.println("The Map contains 'XYZ'");
        }

        //contains value
        if (set.containsValue("XYZ")) {
            System.out.println("The map contains value 'XYZ'");
        }

        //size
        System.out.println("Size of the map: " + set.size());

        //remove
        set.remove("ABC");
        System.out.println("Elements after removing 'ABC': " + set);

        //clear
        set.clear();
        System.out.println("Elements after clearing the map: " + set);
    }
}
/*
In hashmap, the hascode of the key is calculated, then hashing is done to get the exact bucket number(index) of the array 
then store the data accordingly if there is collision then using equals method key are exactly checked 
if new key then added directly, if existing key then value is updated else nothing then previous node is linked 
to the new node, linking is done on variable next; other variable of the node are hash, key, value(not in order)
then hashset uses internally hashmap the value getting stored in set is the key for hashmap and its value is 
a static object of class "Object" named PRESENT; insertion order of data is not maintained for both of these

Similarly there is a subsequent linkedhasmap which has all the attribute of hashmap like hash, key, value, next(not in order)
along with 2 more value like after and before used to maintain the insertion order of data; 
other thing is linkedhashset it internally uses linkedhasmap similar to hashset 

for treemap internally red-black tree is calculated according to the key of the map and stored with help of 
compare and compareTo method of comparator and comparable; treeset internally uses treemap


output:
Elements in the LinkedHashMap: {PQR=PQR, XYZ=XYZ, ABC=ABC}
The Map contains 'XYZ'
The map contains value 'XYZ'
Size of the map: 3
Elements after removing 'ABC': {PQR=PQR, XYZ=XYZ}
Elements after clearing the map: {}

 */
