package arrayexample;

import java.util.ArrayList;

public class ArrayListDemo 
{
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		        ArrayList<String> fruits = new ArrayList<>();
		        fruits.add("Apple");
		        fruits.add("Banana");
		        fruits.add("Orange");
		        fruits.add("Mango");

		        // Print the entire ArrayList directly
		        System.out.println("ArrayList: " + fruits);
		        
		        //to check the particular element exists or not
		        System.out.println("Contains Mango? " + fruits.contains("Mango"));
		        
                //to add (index, element)
		        fruits.add(1, "Grapes");
		        System.out.println("After inserting at index 1: " + fruits);
		        
		        //to get(index)
		        System.out.println("Element at index 2: " + fruits.get(2));
		        
		        //to set(index,element)
		        fruits.set(0, "Pineapple");
		        System.out.println("After updating index 0: " + fruits);
		        
		        //to remove(index)
		        fruits.remove(3);
		        System.out.println("After removing index 3: " + fruits);
		        
		        //to remove(object)
		        fruits.remove("Banana");
		        System.out.println("After removing Banana: " + fruits);

		    }
		
		// Output: ArrayList: [Apple, Banana, Orange, Mango]


	

}
