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
	
	public String toString(){
		return String.format("%d:%02d:%02d",hours,minutes,seconds);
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
		
	public boolean equals(Duration other){
		return (other.getTotalSeconds()==getTotalSeconds());
	}
	
	public void round(){
		hours=hours+minutes/60+seconds/3600;
		minutes=minutes%60+(seconds%3600)/60;
		seconds=seconds%60;
	}
	
	public void increment(int secs){
		this.seconds+=secs;
		round();
	}
	
	public Duration add(Duration other){
		int hour=other.hours+hours;
		int minute=other.minutes+minutes;
		int second=other.seconds+seconds;
		return new Duration(hour,minute,second);
	}
}
