public class matrices{
	nodo matrices;
	matrices(){
		matrices=null;
	}
	public void add(int a[][]){
		nodo aux=matrices;
		aux.add(a);
		aux=aux.sgte;
	}
	public int[][] remove(){
		nodo aux=matrices;
		int[][] a ;
		if(aux!=null&&aux.sgte==null){
			a=aux.get;
			matrices=null;	
		}

		for(aux=matrices;(aux.sgte).sgte!=null;aux=aux.sgte){	
			a=(aux.sgte).get;
			aux.sgte=null;
		}
	}
}
