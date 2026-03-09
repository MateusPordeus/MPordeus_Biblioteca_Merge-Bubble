package biblioteca.java.mpordeus;

public class Operacoes {
	
	public Operacoes() {
		super();
	}
	
	public int[] FBubbleSort(int vet[]) {
		int t = vet.length;
		int aux;
		for(int i = 0; i < (t-1); i++) {
			for(int j = (i+1); j < t; j++) {
				if(vet[i] > vet[j]){
					aux = vet[i];
					vet[i] = vet[j];
					vet[j] = aux;
				}
			}
		}
		return vet;
	}
	
}
