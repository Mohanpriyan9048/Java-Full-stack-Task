package Collections;

import java.util.ArrayList;
import java.util.Deque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.PriorityQueue;
import java.util.Stack;
import java.util.TreeMap;
import java.util.TreeSet;

public class Three {
	
public static void main(String args[]) {
	

	ArrayList<String>patients=new ArrayList<String>();
	patients.add("pen");
	patients.add("books");
	patients.add("laptop");
	patients.add("mobile");
	System.out.println(patients);
	
	Deque<String> queue=new LinkedList<String>();
	queue.add("mobile");
	queue.addFirst("tablet");
	queue.addLast("laptop");
	System.out.println(queue);
	
	HashMap<Integer, String> map=new HashMap<Integer, String>();
	map.put(101,"laptop");
	map.put(102,"mobile");
	map.put(103,"bottle");
	System.out.println(map.entrySet());
	
	PriorityQueue<String> prique=new PriorityQueue<String>();
	prique.add("laptop");
	prique.add("mobile");
	
	System.out.println(prique);
	
	HashSet<Integer> ph=new HashSet<>();
	ph.add(101);
	ph.add(104);
	ph.add(103);
	ph.add(102);
	
	System.out.println(ph);
	
	
	Stack<String> act=new Stack<String>();
	act.push("mobile");
	act.push("laptap");
	act.push("tablet");
	System.out.println(act);
	System.out.println(act.pop());
	System.out.println(act.pop());
	
	TreeSet<Integer> set=new TreeSet<Integer>();
	set.add(105);
	set.add(102);
	set.add(103);
	set.add(102);
	set.add(104);
	set.add(101);
	System.out.println(set);
	
	TreeMap< Integer, String> tmap=new TreeMap<Integer, String>();
	tmap.put(105, "mobile");
	tmap.put(102, "laptop");
	tmap.put(101, "book");
	tmap.put(103, "mouse");
	tmap.put(104, "keyboard");
	System.out.println(tmap.entrySet());
	
	
	
}
}
