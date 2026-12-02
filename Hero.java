public class Hero{

	private int maxHp,power,Hp;
	private String name;
	private static int heroCount;
	
	public Hero(String name, int maxHp, int power){
		this.Hp=maxHp;
		this.name=name;
		this.maxHp=maxHp;
		this.power=power;
		heroCount++;
	}
	

	
	public String getName(){
		return name;
	}
	
	public int getHp(){
		return Hp;
	}
	
	public int getPower(){
		return power;
	}
	
	public static int getHeroCount(){
		return heroCount;
	}
	
	public boolean isDefeated(){
		return Hp==0;
	}
	
	public String toString(){
		if(!isDefeated()) return name + " [HP " + Hp + "/" + maxHp + "]"; else{
			return name + " [DEFEATED]";
		}
	}
	
	public void takeDamage(int amount){
		Hp-=amount;
		if(Hp<0)Hp=0;
	}
	
	public void heal(int amount){
		if(!isDefeated()){
			Hp+=amount;
			if(Hp>20)Hp=20;
		}
	}
	
	public boolean attack(Hero target){
		if(target.isDefeated() || isDefeated() || target.getName().equals(name)){
			return false;
		}else {
			target.takeDamage(power); 
			return true;
		}
	}
	
}
