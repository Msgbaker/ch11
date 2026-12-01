public class Duration{
	
	private int hours, minutes, seconds;
	
	public Duration(int hours, int minutes, int seconds){
		this.hours=hours;
		this.minutes=minutes;
		this.seconds=seconds;
		round();
	}
	
	public Duration(int totalSecond){
		this.hours=0;
		this.minutes=0;
		this.seconds=totalSecond;
		round();
	}
	
	public int getHours(){
		return hours;
	}
	
	public int getMinutes(){
		return minutes;
	}
	
	public int getSeconds(){
		return seconds;
	}
	
	public int getTotalSeconds(){
		return seconds+minutes*60+hours*3600;
	}
	
	public void round(){
		hours=hours+minutes/60+seconds/3600;
		minutes=minutes%60+(seconds%3600)/60;
		seconds=seconds%60;
	}
	
	public Duration add(Duration other){
		int hours=other.hours+this.hours;
		int minutes=other.minutes+this.minutes;
		int seconds=other.seconds+this.seconds;
		return new Duration(hours,minutes,seconds);
	}
}
