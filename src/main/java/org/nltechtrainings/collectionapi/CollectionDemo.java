package org.nltechtrainings.collectionapi;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Queue;
import java.util.Set;
import java.util.TreeSet;

public class CollectionDemo {
    static void main() {
        //Map<String, Integer> students=new HashMap<>();
        Map<String, Integer> students=new LinkedHashMap<>();

        students.put("Lakshay",56);
        students.put("Harsh",23);
        students.put("Sushil",67);
        students.put("Kiran",92);
        students.put("Harsh",45);

        System.out.println(students.keySet());

        for(String key : students.keySet())
        {
            System.out.println(key + ":" + students.get(key));
        }

    }
}
