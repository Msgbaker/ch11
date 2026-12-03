public static class DieTest{
	public static void main(String[] arg){
		double numOfSev=0;
		for(int i=0;i<1001;i++){
			Die 1=new Die();
			Die 2=new Die();
			if(1.getValue+2.getValue==7)numOfSev++;
		}
		System.out.println(numOfSev/1001/0);
	}

}
