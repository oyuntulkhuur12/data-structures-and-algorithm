import java.util.Scanner;

public class MyChain {
    private Node head;
    private int size;

    private class Node {
        Object data;
        Node next;
        Node(Object data) { this.data = data; this.next = null; }
    }

    public MyChain() {
        head = null;
        size = 0;
    }

    public void add(Object data) {
        Node newNode = new Node(data);
        if (head == null) head = newNode;
        else {
            Node temp = head;
            while (temp.next != null) temp = temp.next;
            temp.next = newNode;
        }
        size++;
    }

    public Object[] toArray() {
        Object[] arr = new Object[size];
        Node current = head;
        int i = 0;
        while (current != null) {
            arr[i++] = current.data;
            current = current.next;
        }
        return arr;
    }

    public void addRange(Object[] elements) {
        for (Object e : elements) add(e);
    }

    public MyChain union(MyChain chain) {
        MyChain result = new MyChain();
        Node t1 = this.head;
        while (t1 != null) {
            result.add(t1.data);
            t1 = t1.next;
        }
        Node t2 = chain.head;
        while (t2 != null) {
            if (!result.contains(t2.data)) result.add(t2.data);
            t2 = t2.next;
        }
        return result;
    }

    public MyChain intersection(MyChain chain) {
        MyChain result = new MyChain();
        Node t1 = this.head;
        while (t1 != null) {
            if (chain.contains(t1.data)) result.add(t1.data);
            t1 = t1.next;
        }
        return result;
    }

    private boolean contains(Object data) {
        Node temp = head;
        while (temp != null) {
            if (temp.data.equals(data)) return true;
            temp = temp.next;
        }
        return false;
    }

    public void display() {
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
        System.out.println();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        MyChain list1 = new MyChain();
        MyChain list2 = new MyChain();

        while (true) {
            System.out.println("\n--- Миний Жагсаалт ---");
            System.out.println("1. List 1-д элемент нэмэх");
            System.out.println("2. List 2-д элемент нэмэх");
            System.out.println("3. Хоёр жагсаалтыг харуулах");
            System.out.println("4. List 1-ийг массив болгох");
            System.out.println("5. List 1-д олон элемент нэмэх");
            System.out.println("6. List1 ба List2 → Нийлбэр (Union)");
            System.out.println("7. List1 ба List2 → Огтлолцол (Intersection)");
            System.out.println("8. Гарах");
            System.out.print("Сонголтоо оруул: ");

            int choice = sc.nextInt();
            sc.nextLine(); // nextLine-ийн leftover-г цэвэрлэх

            switch (choice) {
                case 1 -> {
                    System.out.print("Элемент оруул: ");
                    list1.add(sc.nextLine());
                }
                case 2 -> {
                    System.out.print("Элемент оруул: ");
                    list2.add(sc.nextLine());
                }
                case 3 -> {
                    System.out.print("List1: "); list1.display();
                    System.out.print("List2: "); list2.display();
                }
                case 4 -> {
                    Object[] arr = list1.toArray();
                    System.out.print("List1 массив: ");
                    for (Object a : arr) System.out.print(a + " ");
                    System.out.println();
                }
                case 5 -> {
                    System.out.print("Хэдэн элемент нэмэх вэ? ");
                    int n = sc.nextInt();
                    sc.nextLine();
                    Object[] elems = new Object[n];
                    for (int i = 0; i < n; i++) {
                        System.out.print((i + 1) + "-р элемент: ");
                        elems[i] = sc.nextLine();
                    }
                    list1.addRange(elems);
                }
                case 6 -> {
                    MyChain uni = list1.union(list2);
                    System.out.print("Нийлбэр (Union): ");
                    uni.display();
                }
                case 7 -> {
                    MyChain inter = list1.intersection(list2);
                    System.out.print("Огтлолцол (Intersection): ");
                    inter.display();
                }
                case 8 -> {
                    System.out.println("Баяртай!");
                    return;
                }
                default -> System.out.println("Буруу сонголт!");
            }
        }
    }
}


