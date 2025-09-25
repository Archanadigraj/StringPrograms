package _2D_Array;

public class Sum_Of_Array {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int sum=0;
		int[][] mat= {{1,2,3,4},{5,6,7,8},{9,10,11,12}};
		for (int i = 0; i < mat.length; i++) {
			for (int j = 0; j < mat[i].length; j++)
			{
				sum=sum+mat[i][j];
			}

	}
		System.out.println(sum);

}
}