import java.util.Scanner;
public class MatrixMul 
{
    public static void main(String []args)
	{
		// int arr1[][]={{1,2,3},{4,5,3},{34,5,4}};
        int arr2[][]=new int[3][3];
        int arr1[][]=new int[3][3];
        int arr3[][]={{0,0,0},{0,0,0},{0,0,0}};

        Scanner ob = new Scanner(System.in);
        for(int i=0;i<=arr1.length;i++)
        {
            for(int j=0;j<=arr1.length;j++)
            {
                
            }
        }

        for(int i=0;i<3;i++)
        {
            for(int j=0;j<3;j++)
            {
                for(int k=0;k<3;k++)
                {
                    arr3[i][j]+=arr1[i][k]*arr2[k][j];
                }
            }
        }

        //to diaplay array
        for(int i=0;i<3;i++)
        {
            for(int j=0;j<3;j++)
            {
                System.out.print(arr3[i][j]+" ");
            }
            System.out.println();
        }
	}
}
