import java.util.LinkedList;

class LinkedListDemo {
    public static void main(String[] args) {
        LinkedList<String> link = new LinkedList<String>();

        link.addAll(java.util.Arrays.asList("A", "B", "C", "D"));

        System.out.println("Original LinkedList: " + link);

        link.addFirst("X");
        link.addLast("Z");

        link.removeFirst();
        link.removeLast();

        int index = link.indexOf("C");
        link.add(index + 1, "X");

        System.out.println("Modified LinkedList: " + link);

        System.out.println("LinkedList elements using enhanced for loop:");
        for (String element : link) {
            System.out.println(element);
        }
    }
}
