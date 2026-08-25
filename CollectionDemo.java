public class CollectionDemo {

    public static void main(String[] args) {

        SimpleCollection collection = new SimpleCollection(3);

        System.out.println("Adding Apple");
        collection.add("Apple");

        System.out.println("Adding Banana");
        collection.add("Banana");

        System.out.println("Adding Orange");
        collection.add("Orange");

        collection.display();

        System.out.println();
        System.out.println("Trying to add Grape...");

        //collection.add("Grape");

        collection.display();
    }
}