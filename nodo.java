public class nodo{
	nodo sgte;
	int[][] elem;
	nodo(){
		elem=null;
		sgte=null;
	}
	public int[][] get(){
		return elem;
	}
	public void add(int[][] a){
		elem=a;
	}

}
