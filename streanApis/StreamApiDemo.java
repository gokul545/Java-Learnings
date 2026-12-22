package streanApis;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class StreamApiDemo {


	    public static void main(String[] args) {
//	    	List<Integer> numbers = new ArrayList<Integer>();
//	    	
//	    	numbers.add(10);
//	    	numbers.add(20);
	        
	        List<Integer> numbers = Arrays.asList(10, 20, 30, 40, 50);
	    	int a[] = {1,2,3,4,5,6,7};
	    	
//	        for (int n : numbers) {
//	            if (n > 20) {
//	                System.out.println(n);
//	            }
//	        }
	        
//	        numbers.stream()  //(10, 20, 30, 40, 50)
//            .filter(n -> n > 20)
//            .forEach(n -> System.out.println(n));
	        
	        
	    	List<Integer> marks = Arrays.asList(97, 89, 95, 87, 94);
	    	marks.stream()
	        .map(n -> n + 2)
	        .forEach(n -> System.out.println(n));
	    	
	    	System.out.println();
	    	
	    	
	    	marks.stream()
	        .sorted()
	        .forEach(n -> System.out.println(n));
	    	
	    	
	    	System.out.println();
	    	
	    	
	    	marks.stream()
	        .sorted((x, y) -> y - x)
	        .forEach(n -> System.out.println(n));
	    	
	    		        
//	        int count = 0;
//	        for (int j = 0; j < 10; j++) {
//	            
//		        
//		        count = count+j;
//			}
	    	
	        int sum = marks.stream()
                    .reduce(0, (x, y) -> x + y);
	        
	        System.out.println(sum);
	        
	    }
}
