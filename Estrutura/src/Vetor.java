public class Vetor {

    private Integer[] vetor;
    private int tamanho;
    private int numElementos;

    public Vetor(int tamanho) {
        this.vetor = new Integer[tamanho];
        this.tamanho = tamanho;
        this.numElementos = 0;
    }

    // Insere no final; se cheio, dobra o tamanho do vetor
    public void inserir(int valor) {
        if (numElementos==tamanho ){
            dobrarTamanho();
        }
        vetor[numElementos]=valor;
        numElementos++;
    }
    public void dobrarTamanho(){
        this.tamanho = this.tamanho * 2;
        Integer[] vetorAtualizado= new Integer[this.tamanho];
        for ( int i = 0; i < numElementos; i++ ){
            vetorAtualizado[i] = vetor[i];
        }
        this.vetor = vetorAtualizado;
    }

    // Percorre item por item e retorna a posição; -1 se não encontrado
    public int buscar(int valor) {
        for ( int i = 0; i < numElementos; i++ ){
        if (vetor[i] != null && vetor[i]==valor) return i;
        } return -1 ;
    }


    // Encontra o elemento e realoca os próximos uma posição para trás
    public boolean remover(int valor) {
        int i=buscar(valor);
        if(i== - 1)return false;
        for (int y = i; y < numElementos - 1; y++) vetor[y] = vetor[y + 1];
        vetor[numElementos - 1] = null;
        numElementos--;
        return true;
    }

    // Printa elemento por elemento do vetor
    public void exibir() {
        System.out.print("[ ");
        for ( int i = 0; i < numElementos; i++ ){
            System.out.print(vetor[i]+" ");
        }
        System.out.print(" ]");
    }

    // Insere na posição indicada, realocando os próximos; se cheio, dobra o tamanho
    public void inserirNaPosicao(int posicao, int valor) {
        if (posicao < 0 || posicao >numElementos ){
            System.out.print("posição invalida");
            return;
        };
        if (numElementos==tamanho ){
            dobrarTamanho();
        }
        for (int i = numElementos; i > posicao;i--)vetor[i] = vetor[i-1];
        vetor[posicao]=valor;
        numElementos++;
    }

    public int getNumElementos() { return numElementos; }

    public int getTamanho() { return tamanho; }
}
