package enums;

public class EnumsDemo {
	
//	enum EnumName {
//	    CONSTANT1, CONSTANT2, CONSTANT3
//	}
	
	enum Days{
		MONDAY,TUESDAY,WEDNESDAY,
		THURSDAY, FRIDAY, SATURDAY, SUNDAY
	}
	
	enum Signal{
		RED,YELLOW,GREEN
	}
	
	enum Direction{
		EAST,WEST,NORTH,SOUTH
	}
	
	public static void main(String[] args) {
//		final int MAX = 100;
//		final int MIN = 20;
//		
//		System.out.println(MIN+MAX);
		
		System.out.println(Days.MONDAY);
		
		Days d1 = Days.TUESDAY;
		
		
		
	}
}
