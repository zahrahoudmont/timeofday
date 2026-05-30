package timeofday;


/**
 * Elke instantie van deze klasse slaat een tijdstip (uren en minuten (gehele getallen)) op.
 * @invar| getUren()>=0 && getMinuten()>=0
 * @invar | getUren()<=23 && getMinuten()<=59
 * @invar| getMinutesSinceMidnight()>=0 && getMinutesSinceMidnight()<= 24*60
 */
public class TimeOfDay {
	/**
	 * @invar | 0<=hours && hours<=23
	 * @invar | 0<= minutes && minutes <=59
	 */
	private int hours;
	private int minutes;
	
	/**
	 * Initialiseert het object met gegeven uren en minuten.
	 * @throws IllegalArgumentException
	 * | hours<0 || hours>24 || minutes<0 || minutes>59   //of pre-conditie
	 * @post getUren()== hours
	 * @post getMinuten()==minutes
	 */
	public TimeOfDay(int hours, int minutes) {
		if (0>hours || hours>23)
			throw new IllegalArgumentException(
					" 'Hours' is kleiner dan"+ "'0' of groter dan '23'" 
					);
		if (minutes<0 || minutes>59)
			throw new IllegalArgumentException(
					" 'Minutes' is kleiner dan"+ "'0' of groter dan '59'");
		this.hours=hours;
		this.minutes= minutes;
	}
	
	public int getUren() {
		return hours;
		}
	public int getMinuten() {
		return minutes;
	}
	
	public int getMinutesSinceMidnight() {
		return hours*60+minutes;
	}
	
	
	/**
	 * @pre | 0<=uren && uren <=23
	 * @mutates| this
	 * @post |getMinuten() ==old(getMinuten())
	 * @post | getUren()== uren
	 * 
	 */
	public void setUren(int uren) {
		this.hours= uren; 
	}
	/**
	 * @pre | 0<=minuten && minuten <=59
	 * @mutates| this
	 * @post |getUren() == old(getUren())
	 * @post | getMinuten()== minuten
	 */
	public void setMinuten(int minuten) {
		this.minutes = minuten;
	}
	
}
