package Interfaces;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Stack;

public class ListInterface {
    static void ArrayListExamples() {
        ArrayList<Integer> l = new ArrayList<>();
        l.add(1);
        l.add(2);
        l.add(3);
        l.add(4);
        System.out.println(l); // 1 2 3 4
        System.out.println(l.get(1)); // 0 based indexing => 2
        l.set(1,10); // modify at index 1
        System.out.println(l);
        System.out.println(l.contains(10)); // true
    }
    static void LinkedListExample(){
        LinkedList<Integer> l = new LinkedList<>();
        l.add(1);
        l.add(2);
        l.add(3);
        l.add(4);
        System.out.println(l); // 1 2 3 4
        System.out.println(l.get(1)); // 0 based indexing => 2
        l.set(1,10); // modify at index 1
        System.out.println(l);
        System.out.println(l.contains(10)); // true
    }
    static void stackExamples(){
        Stack<String> st = new Stack<>();
        st.push("pw");
        st.push("skills");
        System.out.println(st.peek()); // skills
        System.out.println(st.pop()); // skills
        System.out.println(st.peek()); //pw
        System.out.println(st.size()); //1
        System.out.println(st.isEmpty()); //false
    }
    public static void main(String[] args) {
        System.out.println("ArrayList: ");
        ArrayListExamples();
        System.out.println();
        System.out.println("LinkedList: ");
        LinkedListExample();
        System.out.println();
        System.out.println("Stack:");
        stackExamples();
    }
}
