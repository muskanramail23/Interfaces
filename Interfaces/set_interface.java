package Interfaces;

import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.TreeSet;

public class set_interface {
    public static void main(String[] args) {
        //HashSet<Integer> st = new HashSet<>();
       // LinkedHashSet<Integer> st = new LinkedHashSet<>();
        TreeSet<Integer> st = new TreeSet<>();
        st.add(1);
        st.add(21);
        st.add(3);
        st.add(11);
        st.add(2);
        st.add(90);
        System.out.println(st);
        st.remove(2);
        System.out.println(st.contains(2));

    }
}
