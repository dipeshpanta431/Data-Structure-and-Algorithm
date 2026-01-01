import java.util.Arrays;
import java.util.LinkedList;

public class LinkedListClass {
    @SuppressWarnings("unlikely-arg-type")
    public static void main(String[] args) {
        LinkedList<Integer> li = new LinkedList<>();
        int[] num = { 1, 2, 3, 4, 5 };

        for (int i : num) {
            li.add(i);
        }
        System.out.println(li);
        System.out.println(li.contains(5));
        System.out.println(li.indexOf(4));
        System.out.println(li.isEmpty());

        LinkedList<Integer> DLL = new LinkedList<>();
        DLL.add(6);
        DLL.add(7);
        DLL.add(8);
        DLL.addAll(0, li);
        // DLL.remove();
        // DLL.remove(3);
        DLL.removeAll(li);
        System.out.println(DLL.subList(1, 03));
        System.out.println(DLL);
        System.out.println(DLL.size());
        Object[] obj = DLL.toArray();
        System.out.println(Arrays.toString(obj));
        for (int a : DLL) {
            System.out.println(a + " ");
        }
    }
}
