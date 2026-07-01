class Selvapriya
{
	public static void main(String args[]){
		int ar[][]={{1,2},{2,3}};
		int arr[][]={{3,4},{4,5}};
		int arrr[][]= new int [2][2];
		for(int i=0;i<ar.length;i++){
			for (int j=0;j<ar[i].length;j++){
			arrr[i][j]=ar[i][j]+arr[i][j];
				System.out.print(arrr[i][j]+" "); 
				
			}
			System.out.println();
		}
	}
}