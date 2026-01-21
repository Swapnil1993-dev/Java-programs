import java.util.HashMap;

public class CountStringWords {

	public static void main(String[] args) {
	
	//String s1 = "My Name is Swapnil is";
	
//	String abc[] = s1.split(" ");
//	
//	HashMap<String, Integer> hmap = new HashMap<>();
//	
//	for(int i=0; i<abc.length; i++)
//	{
//		
//		if(hmap.containsKey(abc[i]))
//		{
//			int count = hmap.get(abc[i]);
//			
//			hmap.put(abc[i], ++count);
//		} else
//		{
//			hmap.put(abc[i], 1);
//		}
//	}
//	
//	System.out.println(hmap);
		
//	String x ="How are you you";
//	
//	String xyz[] = x.split(" ");
//	
//	HashMap<String, Integer> hmap = new HashMap<>();
//	
//	for(int i=0; i<xyz.length; i++)
//	{
//		if(hmap.containsKey(xyz[i]))
//		{
//			int count = hmap.get(xyz[i]);
//			
//			hmap.put(xyz[i], ++count);
//		}
//		else
//		{
//			hmap.put(xyz[i], 1);
//		}
//	}
//	System.out.println(hmap);
//	}
		
		String s1 = "Akshayy";
		int count = 0;
		
			char[] abc = s1.toCharArray();
			
			for(int i=1; i<abc.length; i++)
			{
				for(int j=i+1; j<abc.length; j++)
				{
					if(abc[i]==abc[j])
					{
						System.out.println(abc[j]);
						count++;
						break;
						
					 }
					else
					{
						System.out.println(count);
					}
				}
			}
		
//		String[] abc= s1.split(" ");
//		
//		HashMap<String, Integer> hmap = new HashMap<>();
//		
//		for(int i=0; i<abc.length; i++)
//		{
//			if(hmap.containsKey(abc[i]))
//			{
//				int count = hmap.get(abc[i]);
//				hmap.put(abc[i], ++count);
//			}
//			else
//			{
//				hmap.put(abc[i], 1);
//			}
//			
//		}
//		
//		System.out.println(hmap);
}
}
