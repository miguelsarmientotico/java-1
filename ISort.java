import java.util.*;

public class ISort{
	public static void main(String[]args){
		Scanner sc= new Scanner(System.in);
		while(sc.hasNext()){
			int sizeArray=sc.nextInt();
			System.out.println("size "+sizeArray);
			int numArrays=sc.nextInt();
			System.out.println("num "+numArrays);
			for(int i=0;i<numArrays;i++){
				int[] source=new int[sizeArray];
				for(int j=0;j<sizeArray;j++){
					int n=sc.nextInt();
					System.out.println("n "+n);
					source[j]=n;
				}
				imprimir(source);
				long startTime=System.nanoTime();
				System.out.println("tiempo inicial "+startTime);
				int []target=sort(source);
				imprimir(target);
				long estimatedTime=System.nanoTime()-startTime;
				System.out.println(sizeArray+" "+estimatedTime);
			}	
		}
	}
	public static int[] sort(int[] arr){
		for(int i=1;i<arr.length;i++){
			int key=arr[i];
			int j=i-1;
			while(j>=0&&arr[j]>key){
				arr[j+1]=arr[j];
				j--;
			}
			arr[j+1]=key;
		}
		return arr;
	}
	public static void imprimir(int[] a){
		for(int i=0;i<a.length;i++)
			System.out.print(a[i]+" ");
		System.out.println();
	}
}
