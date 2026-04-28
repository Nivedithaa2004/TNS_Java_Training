package org.tnsif.cap.c2tc.generics;

import java.util.ArrayList;
import java.util.List;

public class AfterGenerics {

    public static void main(String[] args) {
        List<String> list1 = new ArrayList<>();
        list1.add("apple");
        list1.add("23.2");  // converted to String
        
        System.out.println(list1);
    }
}