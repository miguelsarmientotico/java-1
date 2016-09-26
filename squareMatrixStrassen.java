import java.util.*;
public class squareMatrixStrassen{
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

		//multiplyRecursive(a,b,matrixRpta);
		//leerMatrices(matrixRpta);
		leerMatrices(multiplyRecursive(a,b));
	}

	public static void multiplyRecursive(int[][]a,int[][]b,int[][]c){
		c=new int[a.length][a.length];
		c=multiplyRecursive(a,b);

	}	  
	public static int[][] multiplyRecursive(int[][] a,int[][] b){
		int n=a.length;
		int[][] c =new int[a.length][a.length];
		if(n==1){
			c[0][0]=a[0][0]*b[0][0];
			return c;
			//System.out.println(c[0][0]);
		}
		else{
			return c; 
		}				
	}
	public static void copybiarray(int[][]des,int[][]org,int x,int y){
		for(int i=0;i<des.length;i++){
			System.arraycopy(org[i+x],y,des[i],0,des[0].length);
		}
	}
	public static void juntar(int[][]dest,int[][]orig,int x,int y){
		for (int i=0;i<orig.length;i++){
			System.arraycopy(orig[i],0,dest[i+x],y,orig[i].length);
		}
	}
	public static void leerMatrices(int[][] a){
		for(int i=0;i<a.length;i++){
			for(int j=0;j<a[0].length;j++)
				System.out.print(a[i][j]+" \t");
			System.out.println();
		}
		System.out.println("+++++++++++++++++++++++++++++");
	}
	public static int[][] sumaMatrices(int[][]a,int[][]b){
		int [][] c=new int[a.length][a.length];
		for(int i=0;i<a.length;i++)
			for(int j=0;j<a[0].length;j++)
				c[i][j]=a[i][j]+b[i][j];
		return c;
	}
}

