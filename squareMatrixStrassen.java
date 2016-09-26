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
		leerMatrices(multiplyStrassen(a,b));
	}

	public static void multiplyStrassen(int[][]a,int[][]b,int[][]c){
		c=new int[a.length][a.length];
		c=multiplyStrassen(a,b);

	}	  
	public static int[][] multiplyStrassen(int[][] a,int[][] b){
		int n=a.length;
		int[][] c =new int[a.length][a.length];
		if(n==1){
			c[0][0]=a[0][0]*b[0][0];
			return c;
			//System.out.println(c[0][0]);
		}
		else{
			int m=a.length/2;
			int[][] a11=new int[m][m];
			copybiarray(a11,a,0,0);
			leerMatrices(a11);			
			int[][] a12=new int[m][m];
			copybiarray(a12,a,0,m);
			leerMatrices(a12);
			int[][] a21=new int[m][m];
			copybiarray(a21,a,m,0);
			leerMatrices(a21);
			int[][] a22=new int[m][m];
			copybiarray(a22,a,m,m);	
			leerMatrices(a22);	
			int[][] b11=new int[m][m];
			copybiarray(b11,b,0,0);	
			leerMatrices(b11);
			int[][] b12=new int[m][m];
			copybiarray(b12,b,0,m);
			leerMatrices(b12);
			int[][] b21=new int[m][m];
			copybiarray(b21,b,m,0);
			leerMatrices(b21);
			int[][] b22=new int[m][m];
			copybiarray(b22,b,m,m);
			leerMatrices(b22);
			int[][]s1=sumresMatrices(b12,b22,-1);
			int[][]s2=sumresMatrices(a11,a12,1);
			int[][]s3=sumresMatrices(a21,a22,1);
			int[][]s4=sumresMatrices(b21,b11,-1);
			int[][]s5=sumresMatrices(a11,a22,1);
			int[][]s6=sumresMatrices(b11,b22,1);
			int[][]s7=sumresMatrices(a12,a22,-1);
			int[][]s8=sumresMatrices(b21,b22,1);
			int[][]s9=sumresMatrices(a11,a21,-1);
			int[][]s10=sumresMatrices(b11,b12,1);
			int[][]p1=new int[m][m];
			int[][]p2=new int[m][m];
			int[][]p3=new int[m][m];
			int[][]p4=new int[m][m];
			int[][]p5=new int[m][m];
			int[][]p6=new int[m][m];
			int[][]p7=new int[m][m];
			p1=multiplyStrassen(a11,s1);
			p2=multiplyStrassen(a11,s1);
			p3=multiplyStrassen(a11,s1);
			p4=multiplyStrassen(a11,s1);
			p5=multiplyStrassen(a11,s1);
			p6=multiplyStrassen(a11,s1);
			p7=multiplyStrassen(a11,s1);
			int[][]c11=sumresMatrices(sumresMatrices(sumresMatrices(p5,p4,1),p2,-1),p6,1);
			int[][]c12=sumresMatrices(p1,p2,1);
			int[][]c21=sumresMatrices(p3,p4,1);
			int[][]c22=sumresMatrices(sumresMatrices(sumresMatrices(p5,p1,1),p3,-1),p7,-1);
			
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
	public static int[][] sumresMatrices(int[][]a,int[][]b,int t){
		int [][] c=new int[a.length][a.length];
		for(int i=0;i<a.length;i++)
			for(int j=0;j<a[0].length;j++)
				c[i][j]=a[i][j]+t*b[i][j];
		return c;
	}
}

