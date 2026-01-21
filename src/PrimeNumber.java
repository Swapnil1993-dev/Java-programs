import java.util.Scanner;

public class PrimeNumber {

//	public static void main(String[] args) {
//	
//	Scanner s = new Scanner(System.in);
//	
//	int n = s.nextInt();
//	int count = 0;
//	 
//	for(int i=2 ; i< n ; i++)
//	{
//	 if(n % i == 0)
//	 {
//		 count ++;
//		 break;
//	 }
//	}
//	
//	if(count == 0)
//	{
//		System.out.println("It is  prime");
//	} else
//		
//	{
//		System.out.println("It is not prime");
//	}
//	
//	}
	
	public static boolean isprime(int num)
	{
		if(num<=1)
		{
		return false;
		}
		
		for(int i=2; i<num; i++)
		{
			if(num % i==0)
			{
				return false;
			}
		}
		return true;
	}
	
	public static void main(String args[])
	{
		System.out.println(isprime(7));
	}

}
