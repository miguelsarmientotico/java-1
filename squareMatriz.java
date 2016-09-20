import java.util.*;
public class squareMatriz{
  public static void main(String[] args){
    Scanner sc=new Scanner(System.in);
    
    int nFilas=sc.nextInt();
    int nColumnas=sc.nextInt();
    int [][]matriz=new int[nFilas][nColumnas]
    for(int i=0;i<nFilas;i++){
      for(int j=0;j<nColumnas;j++){
        matriz[i][j]=sc.nextInt();
      }
    }
    
  }  
  
}
