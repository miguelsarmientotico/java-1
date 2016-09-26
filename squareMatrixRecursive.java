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
			c[1][1]=a[1][1]*b[1][1];
					
	}
	public static void leerMatrices(int[][] a){
		for(int i=0;i<a.length;i++){
			for(int j=0;j<a[0].length;j++)
				System.out.print(a[i][j]+" \t");
			System.out.println();
		}
	}
}

