public class SimpleCollection {

    private String[] items;
    private int numItems;

    public SimpleCollection(int capacity) {

        items = new String[capacity];
        numItems = 0;
    }

    public void add(String item) {
        checkForSpace();

        items[numItems] = item;
        numItems++;
    }

    private void checkForSpace()  {
        System.out.println(numItems == items.length);
        
    }

    public int size() {
        return numItems;
    }


    public boolean isFull() {
        return numItems == items.length;
    }

    public void display() {
        System.out.println("Collection:");

        for (int i = 0; i < numItems; i++) {
            System.out.println(i + ": " + items[i]);
        }
    }
}