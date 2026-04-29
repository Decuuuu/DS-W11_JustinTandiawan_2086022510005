## 4.3g: Analisis Jenis Traversal
Berdasarkan potongan kode pada soal:
* **`first_traversal`**: Menggunakan list sebagai *Stack* (dengan `push_front` dan `pop_front`). Karena node dicetak dulu sebelum anak-anaknya dimasukkan ke stack, ini mensimulasikan perilaku **Pre-order Depth-First Traversal**.
* **`second_traversal`**: Mencetak nilai node saat ini terlebih dahulu, baru kemudian memanggil rekursi untuk anak-anaknya. Ini adalah implementasi standar dari **Pre-order Depth-First Traversal**.
* **`fifth_traversal`**: Memanggil rekursi ke anak-anaknya terlebih dahulu, lalu mencetak nilai node-nya di akhir. Ini adalah **Post-order Depth-First Traversal**.

## 4.3h: Kondisi Pre-order dan BFS Sama
Pre-order (DFS) dan Breadth-first Traversal (BFS) akan menghasilkan urutan yang persis sama jika pohon tersebut adalah **Degenerate Tree (Pohon Linear)**. 
Kondisi ini terjadi ketika setiap node di dalam pohon maksimal hanya memiliki **satu anak**. Strukturnya akan menyerupai *Linked List* biasa (satu garis lurus ke bawah), sehingga tidak ada "lebar" (breadth) yang perlu dijelajahi.

## 4.3i: Kompleksitas Waktu Struktur Direktori
Diketahui struktur direktori memiliki $N$ file yang disimpan dalam $n$ direktori.
* **a. Run time mencetak nama direktori:** $O(n)$. Algoritma harus mengunjungi setiap direktori tepat satu kali.
* **b. Run time mencetak nama file:** $O(N + n)$. Algoritma harus mengunjungi seluruh isi pohon, yang terdiri dari $N$ file dan $n$ direktori.
* **c. Perubahan jika $N = \Omega(n)$:** Jika jumlah file sebanding atau lebih banyak dari jumlah direktori, maka jumlah file ($N$) akan mendominasi waktu eksekusi. Secara asimtotik, *run time* dapat disederhanakan menjadi **$O(N)$**.