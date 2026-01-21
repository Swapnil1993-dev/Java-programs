
public class Palindrome {

	public static void main(String[] args) 
	{
//		String s1 = "POP";
//		String rev = "";
//		for(int i=s1.length()-1;  i>=0; i--)
//		{
//			rev = rev + s1.charAt(i);
//		}
//        if(rev.equals(s1))
//        {
//        	System.out.println("String is Plaindrome");
//        } else
//        {
//        	System.out.println("String is not palindrome");
//        }
		
		String s1 = "Swapnil";
		String rev = "";
		
		for(int i=s1.length()-1; i>=0; i--)
		{
			rev = rev +s1.charAt(i);
		}
		if(s1.equals(rev))
		{
			System.out.println("String is Palindrome");
		}
		else
		{
			System.out.println("String is not Palindrome");
		}
	}
		
}
