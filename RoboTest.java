public class RoboTest{
	public static void main(String[] arg){
		int x=-4;
		int y=7;
		Robot r = new Robot("Clanka Goggins",1,1);
		//trace();
		//fiveByfive();
		//moveTo(r,x,y);
		spiral(0,0);
	}
	
	public static void spiral(int x, int y){
		int i=1;
		Robot r= new Robot("Delulu Clanka", x, y);
		System.out.println(r);
		Robot home= new Robot("Home Clank",0,0);
		while(r.distanceTo(home)<20){
			r.forward(i);
			r.turnRight();
			i++;
		}
		System.out.println(r);
	}
	
	public static void moveTo(Robot r, int x, int y){
		mover(r,x,y);
		System.out.println(r);
		mover(r,0,0);
		System.out.println(r);
	}
	
	public static void mover(Robot r, int x, int y){
		if(r.getX()<x){
			while(!r.getHeading().equals("E")) r.turnRight();
			r.forward(Math.abs(x-r.getX()));
		}
		if(r.getX()>x){
			while(!r.getHeading().equals("W")) r.turnRight();
			r.forward(Math.abs(x-r.getX()));
		}
		if(r.getY()<y){
			while(!r.getHeading().equals("N")) r.turnRight();
			r.forward(Math.abs(y-r.getY()));
		}
		if(r.getY()>y){
			while(!r.getHeading().equals("S")) r.turnRight();
			r.forward(Math.abs(y-r.getY()));
		}		
	}
	
	public static void fiveByfive(){
		Robot r = new Robot("clanke",0,0);
		System.out.println(r);
		for(int i=0;i<4;i++){
			r.turnRight();
			r.forward(5);
		}
		System.out.println(r +" "+r.getDistanceTravelled());
	}
	
	public static void trace(){
		Robot r = new Robot("Bolt", 2, 3);// makes robot Bolt at (2,3)
		r.forward(4);//moves robot to (2,7);
		r.turnRight();//turns robot right and heading to 1
		r.forward(3);//moves robot to (5,7)
		r.turnRight();//turns robot right and heading to 2
		r.turnRight();//turns robot right and heading to 3
		r.turnRight();//turns robot right and heading to 0
		System.out.println(r);//Bolt at (5,7) facing N
		r.turnLeft();//turns robot left and heading to 3
		r.forward(10);//moves robot to (-5,7)
		Robot s = new Robot("Volt", 0, 0);// makes Volt at (0,0)
		System.out.println(r);//Bolt at (-5,7) facing W
		System.out.println(r.distanceTo(s));//12
		System.out.println(r.getDistanceTravelled());//17
	}
}
