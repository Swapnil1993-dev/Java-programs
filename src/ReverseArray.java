import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class ReverseArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		ArrayList<Integer> arr = new ArrayList<>();
		
		arr.add(20);
		arr.add(30);
		arr.add(40);
		
		System.out.println(arr);
		
		Collections.reverse(Arrays.asList(arr));
		
		System.out.println(arr);
		
		Integer[] numbers = {1, 2, 3, 4, 5}; // Must be an array of objects
        System.out.println("Original array: " + Arrays.toString(numbers));
        Collections.reverse(Arrays.asList(numbers));
        System.out.println("Reversed array: " + Arrays.toString(numbers));
        
        String s1 = "SwapNil";
        int count = 0;
        
        for(int i=0; i<s1.length()-1; i++)
        {
        	if(s1.charAt(i)>='A' && s1.charAt(i)<='Z')
        	{
        		count++;
        	}
        }
        
        System.out.println(count);
	

	}

}
