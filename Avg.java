package _2D_Array;

public class Avg {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int sum=0,count=0;
		int[][] mat= {{1,2,3,4},{5,6,7,8},{9,10,11,12}};
		for (int i = 0; i < mat.length; i++) {
			for (int j = 0; j < mat[i].length; j++)
			{    count++;
				sum=sum+mat[i][j];
				 
				 
			}

	}
		System.out.println(sum);
		System.out.println(count);
		 System.out.println("avg "+ (double)sum/count);

}
}