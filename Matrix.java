package _2D_Array;

import java.util.Scanner;

public class Matrix {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the order of the matrix(row*col)");
		int row=sc.nextInt();
		int col=sc.nextInt();
        int[][] mat=new int[row][col];
        System.out.println("enter"+row*col+" element row wise");
        
        for(int i=0;i<mat.length;i++)
        {
        	for (int j = 0; j < mat[i].length; j++)
        	{
				mat[i][j]=sc.nextInt();
				
			}
        }
        
        for(int i=0;i<mat.length;i++)
        {
        	for (int j = 0; j < mat[i].length; j++)
        	{
				System.out.print(mat[i][j]+" ");
			}
        	System.out.println();
        }
        
	}

}
