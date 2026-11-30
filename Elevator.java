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
		if(Floor<topFloor && Floor!=n && Floor>=1){
			Floor=n;
			travelled+=Math.abs(topFloor-Floor);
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
