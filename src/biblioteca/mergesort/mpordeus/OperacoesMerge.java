package biblioteca.mergesort.mpordeus;

public class OperacoesMerge {

	public OperacoesMerge() {
		super();
	}
	
	public int[] FMergeSort(int vet[], int in, int fim) {
		if(in < fim){
			int meio = (in + fim) / 2; 
			FMergeSort(vet, in, meio); //Esquerda
			FMergeSort(vet, meio + 1, fim); //Direita
			FIntercala(vet, in, meio, fim);
		}
		return vet;
	}
	
	private void FIntercala(int vet[], int in, int meio, int fim) {
		int t = vet.length;
		int vetAux[] = new int [t];
		
		for(int i = in; i <= fim; i++) {
			vetAux[i] = vet[i];
		}
   
		int esq = in;
		int dir = (meio + 1);
		
		for(int cont = in; cont <= fim; cont++) {
			if(esq > meio) {
				vet[cont] = vetAux[dir];
				dir = (dir+1);
			}
			else if(dir > fim) {
				vet[cont] = vetAux[esq];
				esq = (esq+1);
			}
			else if(vetAux[esq] < vetAux[dir]) {
				vet[cont] = vetAux[esq];
				esq = (esq+1);
			}
			else {
				vet[cont] = vetAux[dir];
				dir = (dir+1);
			}
		}
	}

}
