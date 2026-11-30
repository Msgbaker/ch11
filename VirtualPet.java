public class VirtualPet{
	private int hunger, happiness;
	private String name;
	public VirtualPet(String name){
		this.name=name;
		happiness=5;
		hunger=5;
	}
	
	public VirtualPet(String name, int hunger, int happiness){
		this.name=name;
		this.hunger=hunger;
		this.happiness=happiness;
	}
	
	public String toString(){
		return name + " (happiness " + happiness + " hunger " + hunger + ")";
	}

	public String getName(){
		return name;
	}
	
	public int getHunger(){
		return hunger;
	}
	
	public int getHappy(){
		return happiness;
	}
	
	public boolean isHappy(){
		if(happiness>=7 && hunger<=4) return true; else return false;
	}
	
	public void feed(){
		if(hunger>=3) hunger-=3;else if(hunger<3) hunger=0;
	}
	
	public void play(){
		if(hunger<10) hunger++;
		if(happiness<8) happiness+=2;else if(happiness>=8) happiness=10;
	}
	
}
