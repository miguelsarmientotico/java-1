import java.util.*;
public class squareMatrixRecursive{
	public static void main(String[] args){
		Scanner sc=new Scanner(System.in);
		matrices nuevo=new matrices();
		while(sc.hasNext()){
			int nFilas=sc.nextInt();
			int nColumnas=sc.nextInt();
			int [][]matriz=new int[nFilas][nColumnas];
			for(int i=0;i<nFilas;i++)
				for(int j=0;j<nColumnas;j++)
					matriz[i][j]=sc.nextInt();
			nuevo.add(matriz);
		}
		int[][] matrixRpta=null;
		int[][] a=nuevo.remove();
		int[][] b=nuevo.remove();
		leerMatrices(a);
		System.out.println("··························");
		leerMatrices(b);
		System.out.println("··························");
		System.out.println("··························");
		multMatrixRecursive(a,b,matrixRpta);
		leerMatrices(matrixRpta);
	}

	public static void multiplyRecursive(int[][]a,int[][]b,int[][]c){
		c=new int[a.length][a[0].length];
		c=multiplyRecursive(a,b);

	}	  
	public static int[][] multiplyRecursive(int[][] a,int[][] b){
		int n=a.length;
		int[][] c =new int[a.length][a.length];
		if(n==1)
			c[0][0]=a[0][0]*b[0][0];
		else{
			int m=a.length/2;
			int[][] a11=new int[m][m];
			int[][] a12=new int[m][m];
			int[][] a21=new int[m][m];
			int[][] a22=new int[m][m];
			int[][] b11=new int[m][m];
			int[][] b12=new int[m][m];
			int[][] b21=new int[m][m];
			int[][] b22=new int[m][m];
			int[][] c11=new int[m][m];
			int[][] c12=new int[m][m];
			int[][] c21=new int[m][m];
			int[][] c22=new int[m][m];
			arraycopy(a,0,a11,)
		}				
	}
	public void copybiarray(int[][]a,int[][]b){
		for(int i=0;i<a.length;i++){
			System.arraycopy(a[i],0,b[i],0,a[0].length);
		}
	}
	public static void leerMatrices(int[][] a){
		for(int i=0;i<a.length;i++){
			for(int j=0;j<a[0].length;j++)
				System.out.print(a[i][j]+" \t");
			System.out.println();
		}
	}
}
i
