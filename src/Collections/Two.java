package Collections;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Deque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.PriorityQueue;
import java.util.Stack;
import java.util.TreeMap;
import java.util.TreeSet;

public class Two {

	public static void main(String[] args) {
	

		ArrayList<String>students=new ArrayList<String>();
		students.add("sakthivel");
		students.add("rajan");
		students.add("guna");
		students.add("senthil");
		System.out.println(students);
		
		Deque<String> queue=new LinkedList<String>();
		queue.add("sakthi");
		queue.addFirst("rajan");
		queue.addLast("raju");
		System.out.println(queue);
		
		HashMap<Integer, Integer> map=new HashMap<Integer,Integer>();
		map.put(101,90);
		map.put(102,78);
		map.put(103,88);
		System.out.println(map.entrySet());
		
		PriorityQueue<Integer> prique=new PriorityQueue<>();
		prique.add(88);
		prique.add(90);
		prique.add(70);
		prique.add(67);
		
		System.out.println(prique);
		
		HashSet<String> ph=new HashSet<>();
		ph.add("sakthi1010@gmail.com");
		ph.add("sakthi1010@gmail.com");
		ph.add("sakthi4950@gmail.com");
		ph.add("thi1010@gmail.com");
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
