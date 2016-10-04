import java.util.*;
public class BinarySearch{
	public static void main(Strings []args){
		Scanner sc=new Scanner(System.in);
		int []arr={1,2,3,4,5,6,7};
		int numBuscado=sc.nextInt();
		int posicion=searchBin(arr,numBuscado);
		System.out.println(posicion);
	}
	public static int searchBin(int[] arr,int buscado){
		int izq=0;
		int der=arr.length-1;
		return searchBin(arr,buscado,izq,der);
	}
	public static int searchBin(int[]arr,int buscado,int izq,int der){
		int p=(izq+der)/2;
		if(buscado==arr[p])
			return p;
		if((der-izq)==0)
			return -1;
		if(buscado>arr[p]){
			return searchBin(arr,buscado,p,der);
		}
		else
			return searchBin(arr,buscado,izq,p-1);
	}
}
