
public class DuplicateCharInString {

	public static void main(String[] args) {
	
	String s1 = "Rajendrarj";
	 int count=0;
	char[] abc = s1.toCharArray();
	
	for(int i=0; i<s1.length(); i++)
	{
	for(int j=i+1; j<s1.length(); j++)
	{
		if(abc[i]==abc[j])
		{
			System.out.println("Character which is repeatative is " + abc[j]);
			count++;
			break;
		}
	}
	}
	System.out.println("Number of duplicate characters in string are " + count);
		
//		String s1="Pakistan";
//		int count=0;
//		char[] abc= s1.toCharArray();
//		
//		for(int i=0; i<s1.length(); i++)
//		{
//		for(int j=i+1; j<s1.length(); j++)
//		{
//			if(abc[i]==abc[j])
//			{
//				System.out.println(abc[j]);
//				count++;
//				break;
//			}
//		}
//		}
//		System.out.println(count);
	

//
	}
	

	
		

	}


