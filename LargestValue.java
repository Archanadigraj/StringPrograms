package _2D_Array;

public class LargestValue {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[][] mat= {{1,2,3,4},{5,6,7,8},{9,10,13,12}};
		int max=Integer.MIN_VALUE;
		for (int i = 0; i < mat.length; i++) {
			for (int j = 0; j < mat[i].length; j++)
			{
				if (Integer.MIN_VALUE<mat[i][j])
					max=mat[i][j];
			}
			

	}
		System.out.println("largest value from array "+max);

}}
