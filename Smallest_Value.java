package _2D_Array;

public class Smallest_Value {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[][] mat= {{1,2,3,5},{5,6,7,8},{9,10,0,12}};
		int min=mat[0][0];
		for (int i = 0; i < mat.length; i++) {
			for (int j = 0; j < mat[i].length; j++)
			{
				if (mat[0][0]>mat[i][j])
					min=mat[i][j];
			}
			

	}
		System.out.println("smallest value from array "+min);



	}

}
