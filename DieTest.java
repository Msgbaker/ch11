public class DieTest{
	public static void main(String[] arg){
		double numOfSev=0;
		for(int i=0;i<1001;i++){
			Die d1=new Die();
			Die d2=new Die();
			if(d1.getValue()+d2.getValue()==7)numOfSev++;
		}
		System.out.printf("%.2f",numOfSev/1001*100);
	}

}
