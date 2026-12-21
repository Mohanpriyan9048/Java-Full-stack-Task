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

public class One {
public static void main(String args[]) {
	
	ArrayList<String>patients=new ArrayList<String>();
	patients.add("sakthivel");
	patients.add("rajan");
	patients.add("guna");
	patients.add("senthil");
	System.out.println(patients);
	
	Deque<String> queue=new LinkedList<String>();
	queue.add("sakthi");
	queue.addFirst("rajan");
	queue.addLast("raju");
	System.out.println(queue);
	
	HashMap<Integer, String> map=new HashMap<Integer, String>();
	map.put(101,"sakthi");
	map.put(102,"guna");
	map.put(103,"vikram");
	System.out.println(map.entrySet());
	
	PriorityQueue<String> prique=new PriorityQueue<String>();
	prique.add("murugan");
	prique.add("mic");
	
	System.out.println(prique);
	
	HashSet<Long> ph=new HashSet<Long>();
	ph.add(8940315759l);
	ph.add(8940315759l);
	ph.add(8940315359l);
	ph.add(8940315659l);
	System.out.println(ph);
	
	
	Stack<String> act=new Stack<String>();
	act.push("sakhti");
	act.push("ravi");
	act.push("guna");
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
	tmap.put(105, "sakthivel");
	tmap.put(102, "sakthivel");
	tmap.put(101, "sakthivel");
	tmap.put(103, "sakthivel");
	tmap.put(104, "sakthivel");
	System.out.println(tmap.entrySet());
	
	
	
}
}
