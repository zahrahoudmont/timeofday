package timeofday;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class TimeOfDayTest {
	TimeOfDay myTimeOfDay= new TimeOfDay(16,30);
	@Test
	void test() {
		
		assertEquals(16, myTimeOfDay.getUren());
		assertEquals(30, myTimeOfDay.getMinuten());
	}
		
	@Test	
	void testSetUren() {
		myTimeOfDay.setUren(18); 
		assertEquals(18, myTimeOfDay.getUren());
		assertEquals(30, myTimeOfDay.getMinuten());
	}
	@Test
	void testSetMinuten() {
		myTimeOfDay.setMinuten(30);
		assertEquals(16, myTimeOfDay.getUren());
		assertEquals(30, myTimeOfDay.getMinuten());
		
	}
		
	@Test
	void testconstructor() {
		assertThrows(IllegalArgumentException.class, ()-> new TimeOfDay(-3,20));
		assertThrows(IllegalArgumentException.class, ()-> new TimeOfDay(3,70));
		assertThrows(IllegalArgumentException.class, ()-> new TimeOfDay(70,20));
		assertThrows(IllegalArgumentException.class, ()-> new TimeOfDay(3,-3));
	}
		
		


}