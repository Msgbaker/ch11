public class Elevator{
	private int topFloor, Floor, travelled;
	
	public Elevator(int topFloor){
		this.topFloor=topFloor;
		this.Floor=1;
		this.travelled=0;
	}
	
	public String toString(){
		return "floor " + Floor + " of " + topFloor;
	}
	
	public boolean goTo(int n){
		if(n<topFloor && Floor!=n && Floor>=1){
			travelled+=Math.abs(n-Floor);
			Floor=n;
			return true;
		}
		return false;
	}
	
	public int getCurrentFloor(){
		return Floor;
	}
	
	public int getFloorsTravelled(){
		return travelled;
	}
}
