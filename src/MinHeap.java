public class MinHeap {

        private int tamanho;
        private Vertice[] heap;

        public MinHeap(int capacidade) {
            this.heap = new Vertice[capacidade];
            this.tamanho = 0;
        }

        // Insere no heap
        public void inserir(Vertice v) {
            int i = tamanho;
            heap[tamanho] = v;
            tamanho++;

            // Sobe enquanto a chave do pai for maior se nao for irar pular
            while (i != 0 && heap[ (i - 1) / 2 ].chave > heap[i].chave) {
                trocar(i, (i - 1) / 2);
                i = (i - 1) / 2;
            }
        }

        // Funçao extractmin
        public Vertice extractMin() {
            if (tamanho == 0)
                return null;

            Vertice min = heap[0];                    // menor elemento
            heap[0] = heap[tamanho - 1];              // troca com o último
            tamanho--;                                // reduz tamanho
            heapify(0);                                // restaura Min-Heap

            return min;
        }






