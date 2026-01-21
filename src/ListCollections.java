import java.lang.reflect.Array;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;

public class ListCollections {

	public static void main(String[] args) {
	
	List<String> a1 = new ArrayList<>();
	a1.add("Zara");
	System.out.println(a1);
	System.out.println(a1.contains("Zara"));

	HashMap<Integer, String> m1 =  new HashMap<>();
	m1.put(1, "Swapnil");
	m1.put(2, "Vishal");
	
	ArrayList <String> arr = new ArrayList<String>();
	
	arr.add("Har");
	arr.add("har");
	arr.add("Mahadev");
	//Before Reverse
	System.out.println(arr);
	//after reverse
	Collections.reverse(arr);
	System.out.println(arr);
	
	ArrayList<String> array = new ArrayList<String>();
	
	array.add("Swapnil");
	array.add("Nikhil");
	array.add("Bhagyashri");
	
	System.out.println(array);
	
	Collections.reverse(array);
	
	System.out.println(array);
	
	List<String> list1 = new LinkedList<String>(arr);
	
	System.out.println(list1);
	
	ArrayList<String> list2 = new ArrayList<String>(list1);
	
	System.out.println(list2);
	
	LinkedList<Integer> daku = new LinkedList<Integer>();
	
	daku.add(11);
	daku.add(22);
	daku.add(10);
	
	System.out.println(daku);
	
	Collections.sort(daku);
	
	
	System.out.println(Collections.max(daku));
	
	System.out.println(Collections.min(daku));
	
	
	LinkedList<Integer> abc= new LinkedList<Integer>();
	
	abc.add(1231);
	abc.add(142);
	abc.add(1234);
	
	System.out.println(abc);
	
	Collections.sort(abc);
	
	System.out.println(abc);
	System.out.println(Collections.max(abc));
	
	}

}
