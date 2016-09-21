import java.util.*;
public class squareMatriz{
  public static void main(String[] args){
    Scanner sc=new Scanner(System.in);
    while(sc.hasNext()){
      int nFilas=sc.nextInt();
      int nColumnas=sc.nextInt();
      int [][]matriz=new int[nFilas][nColumnas];
      for(int i=0;i<nFilas;i++)
        for(int j=0;j<nColumnas;j++)
          matriz[i][j]=sc.nextInt();
    }
    int[][] matrixRpta;
    matrixRpta=multMatrix(matriz1,matriz2);
  }
  public static int[][] multMatrix(int[][]a,int[][]b){
    int n=a.length;
    int [][]matrix=new int[n][n];
    for(int i=0;i<n;i++){
      for(int j=0;j<n;j++){
        int c=0;
        for(int k=0;k<n;k++){
          c=c+a[i][k]*b[k][j];
        }
        matrix[i][j]=c;
      }
    }  
  } 
  
}
