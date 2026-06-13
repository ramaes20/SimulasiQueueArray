public class SimulasiQueueArray {
    
    public static void main(String[] args) {
        // Membuat objek Queue dengan kapasitas 5
        QueueArray queue = new QueueArray(5);
        
        System.out.println("=== SIMULASI QUEUE DENGAN ARRAY (Kapasitas: 5) ===\n");
        
        // Melakukan operasi sesuai soal
        queue.enqueue(3);
        queue.display();
        
        queue.enqueue(7);
        queue.display();
        
        queue.dequeue();
        queue.display();
        
        queue.enqueue(2);
        queue.display();
        
        queue.enqueue(4);
        queue.display();
        
        queue.enqueue(1);
        queue.display();
        
        queue.dequeue();
        queue.display();
        
        queue.enqueue(6);
        queue.display();
        
        queue.dequeue();
        queue.display();
        
        queue.enqueue(5);
        queue.display();
        
        System.out.println("\n=== ISI QUEUE AKHIR ===");
        queue.display();
    }
}

// ==================== IMPLEMENTASI QUEUE MENGGUNAKAN ARRAY ====================
class QueueArray {
    
    // Atribut / data member
    private int[] queue;      // Array untuk menyimpan elemen queue
    private int front;        // Indeks elemen terdepan
    private int rear;         // Indeks elemen terbelakang
    private int capacity;     // Ukuran maksimum queue
    private int size;         // Jumlah elemen saat ini
    
    // Constructor - Membuat queue baru
    public QueueArray(int capacity) {
        this.capacity = capacity;
        this.queue = new int[capacity];  // Inisialisasi array
        this.front = 0;
        this.rear = -1;         // Awalnya rear = -1 karena queue kosong
        this.size = 0;
    }
    
    /**
     * Method untuk memasukkan elemen ke belakang queue (Enqueue)
     * Menggunakan operasi modulo untuk Circular Queue
     */
    public void enqueue(int value) {
        if (size == capacity) {
            System.out.println("Queue penuh! Tidak bisa menambahkan " + value);
            return;
        }
        // Geser rear secara circular
        rear = (rear + 1) % capacity;
        queue[rear] = value;
        size++;
        System.out.println("Enqueue(" + value + ")  →  ");
    }
    
    /**
     * Method untuk mengeluarkan elemen dari depan queue (Dequeue)
     * Menggunakan operasi modulo untuk Circular Queue
     */
    public int dequeue() {
        if (size == 0) {
            System.out.println("Queue kosong! Tidak bisa dequeue.");
            return -1;
        }
        int value = queue[front];
        // Geser front secara circular
        front = (front + 1) % capacity;
        size--;
        if (size == 0) {
            // Reset front dan rear agar kondisi kosong selalu konsisten
            front = 0;
            rear = -1;
        }
        System.out.println("Dequeue()     ->  " + value);
        return value;
    }
    
    /**
     * Method untuk menampilkan isi queue saat ini
     * Menampilkan dari front sampai rear secara benar
     */
    public void display() {
        if (size == 0) {
            System.out.println("Queue: [ KOSONG ]");
            return;
        }
        
        System.out.print("Queue: [ ");
        for (int i = 0; i < size; i++) {
            int idx = (front + i) % capacity;  // Hitung indeks sebenarnya
            System.out.print(queue[idx]);
            if (i < size - 1) {
                System.out.print(", ");
            }
        }
        System.out.println(" ]");
    }
}