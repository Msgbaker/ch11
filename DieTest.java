public class DieTest{
	public static void main(String[] arg){
		sevenChance();
		Yhatzee();
		bleh();
	}
	
	public static void Yhatzee(){
		int rolls=0;
		Die d1=new Die();
		Die d2=new Die();
		Die d3=new Die();
		Die d4=new Die();
		Die d5=new Die();
		while(!d1.matches(d2)||!d1.matches(d3)||!d1.matches(d4)||!d1.matches(d5)){
			d1.roll();
			d2.roll();
			d3.roll();
			d4.roll();
			d5.roll();
			rolls++;
		}
		System.out.println("value: " + d1.getValue() + " amount of rolls: " + rolls);
	}
	
	public static void sevenChance(){
		double numOfSev=0;
		for(int i=0;i<1001;i++){
			Die d1=new Die();
			Die d2=new Die();
			if(d1.getValue()+d2.getValue()==7)numOfSev++;
		}
		System.out.printf("%.2f %n",numOfSev/1001*100);		
	}
	
	public static void bleh(){
		int aboveFifteen=0,aboveNine=0;
		for(int i=0;i<10001;i++){
			Die d20=new Die(20);
			Die d6One=new Die();
			Die d6Two=new Die();
			if(d20.getValue()>=15) aboveFifteen++;
			if((d6One.getValue()+d6Two.getValue())>=9) aboveNine++;
		}
		System.out.println("d20 rolled 15 or above " + aboveFifteen + " times and 2d6 rolled 9 or above " + aboveNine + " times");
		if(aboveFifteen>aboveNine) System.out.println("a d20 rolling 15 or above is more likely");
		else System.out.println("2d6 rolling 9 or above is more likely");
	}
}
