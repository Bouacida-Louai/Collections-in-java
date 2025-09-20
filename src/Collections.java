import java.util.*;

public class Collections {

    public static void main(String[] args) {

                    // List / arraylist

        // class ArrayList in Java is a part of the Java Collections Framework. It is a resizable array,
        // which can be found in the java.util package.
        // extends AbstractList and implements the List interface.
        // the Interface List extends Collection Interface.
        //the collection interface is the root interface of the Java Collections Framework.
        //collection extends Iterable interface.
        //the methods of Collection interface are implemented by the classes like ArrayList, LinkedList, HashSet, TreeSet, etc.
        ArrayList <String> list = new ArrayList<>();
        list.add("Hello");
        System.out.println(list);       // <string> is a generic type


                         // LinkedList
        //if you want to add in the begining of the list use linkedlist
        //if you want to add in the end of the list use arraylist
        //because linkedlist is faster than arraylist to add in the begining of the list
        //linkedliste is like this <item,next> <item,next> <item,next>


         List<Integer> alist = new ArrayList<>();
         List<Integer> linkedList = new LinkedList<>();
         long avantarraylist , aprarraylist , avantlinkedlist , apreslinkedlist;

         avantarraylist =System.currentTimeMillis();
         for (int i=0; i<100000; i++)
             alist.add(0,i);
         aprarraylist = System.currentTimeMillis();
        System.out.println("time taken by the arrayList is :" + (aprarraylist-avantarraylist));


        avantlinkedlist =System.currentTimeMillis();
        for (int i=0; i<100000; i++)
            linkedList.add(0,i);
        apreslinkedlist = System.currentTimeMillis();
        System.out.println("time taken by the linkedList is :" + (apreslinkedlist-avantlinkedlist));


            // Hashmap map
            // Hashmap is a collection of key-value pairs <key,value>
            //hasmap is not ordered the second cancels the first if they have the same key


        Map<String,Integer> map = new HashMap<>();
        Map<String,Integer> map2 = new HashMap<>();

        map2.put("hello",1);
        map2.put("hi",2);
        map2.put("bye",3);

        map.put("louai",22);
        map.put("ahmed",20);
        map.put("aissa",23);



//        System.out.println(map2); // {hello=1, hi=2, bye=3}  // not ordered
//        System.out.println(map); // {aissa=23, louai=22, ahmed=20}  // not ordered
//
//        System.out.println(map.get("louai")); // 22
//        System.out.println(map.isEmpty()); // false
//        System.out.println(map.containsKey("ahmed"));  // true
//        System.out.println(map.keySet()); // [aissa, louai, ahmed]  // returns a set of keys

        map.putAll(map2); // add all the elements of map2 to map
        System.out.println(map); // {aissa=23, louai=22, ahmed=20, hello=1, hi=2, bye=3} // not ordered


        System.out.println("-------------------");
        for (Map.Entry<String,Integer> e: map.entrySet()){
            String name = e.getKey();
            Integer age = e.getValue();
            System.out.println(name + " is " + age + " years old");
        }

        //  ______________________linkedhashmap_______________________

        Map<String,Integer> map3 = new HashMap<>();
        Map<String,Integer> linkedhashmap = new LinkedHashMap<>();
        Map<String,Integer> map4 = new TreeMap<>();

        test(map4); // in the treemap the order is sorted 1 2 3 4  a b c d ...
        test(linkedhashmap); // in the linked hashmap the order is guaranteed
        test(map3);  // in the hashmap the order is not guaranteed

        // linked hashmap keeps the order of insertion



        // ----------------------------set/HashSet ---------------------------------
        // a set is a collection that contains no duplicate elements

        Set<String> set = new LinkedHashSet<>();
        set.add("book1");
        set.add("book2");
        set.add("book3");
        set.add("book1"); // duplicate element // will be ignored

        System.out.println(set);// [book1, book2, book3]  // not ordered and no duplicate elements
                                // order is not guaranteed

        for (String s: set){
            System.out.println(s);
        }

        //-----------------------------vector---------------------------------

        Vector<Integer> vector = new Vector<>();

        ArrayList<Integer> arrayList =new ArrayList<>();

        vector.add(10);
        vector.add(20);
        vector.add(30);
        vector.add(40);
        vector.add(10);
        vector.add(20);
        vector.add(30);
        vector.add(40);
        vector.add(10);
        vector.add(20);
        vector.add(30);
        vector.add(40);
        vector.add(10);
        vector.add(20);
        vector.add(30);
        vector.add(40);
        vector.add(10);
        vector.add(20);
        vector.add(30);
        vector.add(40);
        vector.add(10);
        vector.add(20);
        vector.add(30);
        vector.add(40);

        for (int value: vector){
            System.out.println(value);

        }
        System.out.println("capacity of vector is : " + vector.capacity()); // capacity of vector is : 4
        // the default capacity of vector is 10, and it doubles when it is full





























    }

    public static void  test(Map<String,Integer> map){
        map.put("hello",1);
        map.put("hi",2);
        map.put("bye",3);
        for (String nome: map.keySet()){
            int note = map.get(nome);
            System.out.println(nome + " : " + note);
        }

}





































}
