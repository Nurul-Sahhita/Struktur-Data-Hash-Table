package Tugas_Hashing;
//1. Membuat struktur Node untuk Linked List (Separate Chaining)
class HashNode<K, V> {
    K key;
    V value;
    HashNode<K, V> next;

    public HashNode (K key, V value){
        this.key = key;
        this.value = value;
        this.next = null;
    }
}

// 2. Kelas utama HashTable
class MyHashTable<K, V> {
    private HashNode<K, V>[] table;
    private int size;

    //Ukuran awal array ditentukan sebesar 10
    @SuppressWarnings("unchecked")
    public MyHashTable(){
        this.size = 10;
        this.table = new HashNode[size];
    }

    //Fungsi Hash metode pembagian (modulo)
    private int getHash(K key){
        //Menggunakan Math.abs untuk menghindari nilai indeks negatif dari hashCode()
        return Math.abs(key.hashCode()) % size;
    }

    //Operasi insert (key, value)
    public void insert (K key, V value) {
        int index = getHash(key);
        HashNode<K, V> head  = table [index];

        //Jika key sudah ada, maka update value-nya
        while (head != null) {
            if (head.key.equals(key)) {
                head.value = value;
                return;
            }
            head = head.next;
        }

        //Jika key belum ada, masukkan node baru di depan (head) Linked List
        HashNode<K, V> newNode = new HashNode<>(key, value);
        newNode.next = table[index];
        table[index] =newNode;
    }

    //Operasi search (key)
    public String search(K key) {
        int index = getHash (key);
        HashNode<K, V> head = table[index];

        //Mencari elemen di dalam Linked List pada indeks tersebut
        while (head != null) {
            if (head.key.equals(key)) {
                return head.value.toString();
            }
            head = head.next;
        }

        //Mengembalikan pesan "Tidak ditemukan" jika tidak ada.
        return "Tidak ditemukan";
    }

    //Operasi remove (key)
    public void remove (K key) {
        int index = getHash(key);
        HashNode<K, V> head = table [index];
        HashNode<K, V> prev = null;

        //Mencari node yang akan dihapus
        while (head != null) {
            if (head.key.equals(key)) {
                break;
            }
            prev = head;
            head = head.next;
        }

        //Jika key tidak ditemukan
        if (head == null) {
            return;
        }

        //Jika node yang dihapus adalah elemen pertama (head)
        if (prev != null) {
            prev.next = head.next;
        } else {
            table[index] = head.next;
        }
    }

    //Operasi display()
    public void display() {
        System.out.println("\n=== ISI HASH TABLE ===");
        for (int i = 0; i < size; i++) {
            System.out.print("Indeks " + i + ": ");
            HashNode<K, V> head = table[i];

            if (head == null) {
                System.out.print("(kosong)");
            } 

            while (head != null) {
                System.out.print("[" + head.key + ": " + head.value + "]" );
                if (head.next != null) {
                    System.out.print("->");
                }
                head = head.next;
            }
            System.out.println();
        }
        System.out.println("======================\n");
    }
}

//Kelas Main untuk menguji fungsionalitas program
public class Main {
    public static void main(String[] args) {
        MyHashTable<Integer, String> mhsTable = new MyHashTable<>();

        //Uji Coba Operasi Insert 
        System.out.println("--- Memasukkan Data ---");
        mhsTable.insert(10, "Budi");
        mhsTable.insert(20, "Andi");
        mhsTable.insert(15, "Siti");
        mhsTable.insert(25, "Dewi");
        mhsTable.insert(32, "Rian");

        //Menampilkan isi Hash Table awal
        mhsTable.display();

        //Uji coba Operasi Search
        System.out.println("---Pencarian Data---");
        System.out.println("Cari Key 20: " + mhsTable.search(20));
        System.out.println("Cari Key 32: " +mhsTable.search(32));
        System.out.println("Cari Key 99: " + mhsTable.search(99));
        System.out.println();

        //Uji coba Operasi Remove
        System.out.println("--- Menghapus Key 15 (Siti)---");
        mhsTable.remove(15);

        //Menampilkan isi Hash Table setelah dihapus
        mhsTable.display();

        //Mengecek lagi data yang sudah dihapus
        System.out.println("Cari Key 15 setelah dihapus: " + mhsTable.search(15));
    }
    
}
