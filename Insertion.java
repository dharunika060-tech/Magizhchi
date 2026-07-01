class Insertion {
	public static void main(String [] args){
		insertion in=new insertion();
		int amount[]={10,50,100,200,500};
		int index =1;
		int value=20;
		int newAmount[]=new int [amount.length+1];
		in.insertData(amount,index,value,newAmount);
		
	}
	void insertData(int[]amount,int index,int value,int[]newAmount)
	{
		//copy all data before the index
		for(int i=amount.length-1;i>=index;i--);
		
		{
			if(i<index){
				newAmout[i]=amount[i];
			}
		}
		//swap
		for(int i=amount.length-1;i>=index;i--){
			newAmount[i+1]=amount[i];
		}
		//insert the data
		newAmounT[index]=value;
		//print
		for(int i=0;i<newAmount.length;i++){
			System.out.print(newAmount[i] +"");
		}
	}
	
}