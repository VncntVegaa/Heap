import java.util.*;
import java.io.*;

class Data {
    int id;
    String nama;

    public Data(int id, String nama) {
        this.id = id;
        this.nama = nama;
    }

    @Override
    public String toString() {
        return "ID: " + id + " | Nama: " + nama;
    }
}

public class HeapProgram {

    // Min Heap
    PriorityQueue<Data> minHeap = new PriorityQueue<>(
            Comparator.comparingInt(d -> d.id));

    // Max Heap
    PriorityQueue<Data> maxHeap = new PriorityQueue<>(
            (a, b) -> b.id - a.id);

    Scanner input = new Scanner(System.in);

    // =============================
    // Tambah Data
    // =============================
    public void tambahData(int id, String nama) {

        Data data = new Data(id, nama);

        minHeap.add(data);
        maxHeap.add(data);

        System.out.println("Data berhasil ditambahkan!\n");
    }

    // =============================
    // Tampilkan Ascending
    // =============================
    public void tampilAscending() {

        if (minHeap.isEmpty()) {
            System.out.println("Heap kosong!\n");
            return;
        }

        System.out.println("\nData Ascending (Min Heap):");

        PriorityQueue<Data> temp = new PriorityQueue<>(minHeap);

        while (!temp.isEmpty()) {
            System.out.println(temp.poll());
        }

        System.out.println();
    }

    // =============================
    // Tampilkan Descending
    // =============================
    public void tampilDescending() {

        if (maxHeap.isEmpty()) {
            System.out.println("Heap kosong!\n");
            return;
        }

        System.out.println("\nData Descending (Max Heap):");

        PriorityQueue<Data> temp = new PriorityQueue<>(maxHeap);

        while (!temp.isEmpty()) {
            System.out.println(temp.poll());
        }

        System.out.println();
    }

    // =============================
    // Hapus Data
    // =============================
    public void hapusData(int idHapus) {

        boolean ditemukan = false;

        Iterator<Data> iterMin = minHeap.iterator();

        while (iterMin.hasNext()) {

            Data d = iterMin.next();

            if (d.id == idHapus) {
                iterMin.remove();
                ditemukan = true;
                break;
            }
        }

        Iterator<Data> iterMax = maxHeap.iterator();

        while (iterMax.hasNext()) {

            Data d = iterMax.next();

            if (d.id == idHapus) {
                iterMax.remove();
                break;
            }
        }

        if (ditemukan) {
            System.out.println("Data berhasil dihapus!\n");
        } else {
            System.out.println("Data tidak ditemukan!\n");
        }
    }

    // =============================
    // Load Data dari CSV
    // =============================
    public void loadCSV(String namaFile) {

        try {

            BufferedReader br = new BufferedReader(new FileReader(namaFile));

            String line;

            // Skip header
            br.readLine();

            while ((line = br.readLine()) != null) {

                String[] data = line.split(",");

                int id = Integer.parseInt(data[0]);
                String nama = data[1];

                tambahData(id, nama);
            }

            br.close();

            System.out.println("Data CSV berhasil dimasukkan!\n");

        } catch (FileNotFoundException e) {

            System.out.println("File tidak ditemukan!\n");

        } catch (Exception e) {

            System.out.println("Terjadi error: " + e.getMessage() + "\n");
        }
    }

    // =============================
    // MAIN PROGRAM
    // =============================
    public static void main(String[] args) {

        HeapProgram program = new HeapProgram();

        Scanner input = new Scanner(System.in);

        while (true) {

            System.out.println("========== MENU ==========");
            System.out.println("1. Tambah Data");
            System.out.println("2. Tampilkan Ascending (Min Heap)");
            System.out.println("3. Tampilkan Descending (Max Heap)");
            System.out.println("4. Hapus Data");
            System.out.println("5. Load Data dari CSV");
            System.out.println("6. Keluar");
            System.out.println("==========================");

            System.out.print("Masukkan pilihan: ");

            String pilihanStr = input.nextLine();

            // Validasi input angka
            if (!pilihanStr.matches("\\d+")) {

                System.out.println("Input harus angka!\n");
                continue;
            }

            int pilihan = Integer.parseInt(pilihanStr);

            switch (pilihan) {

                case 1:

                    try {

                        System.out.print("Masukkan ID: ");
                        int id = Integer.parseInt(input.nextLine());

                        System.out.print("Masukkan Nama: ");
                        String nama = input.nextLine();

                        program.tambahData(id, nama);

                    } catch (Exception e) {

                        System.out.println("ID harus angka!\n");
                    }

                    break;

                case 2:

                    program.tampilAscending();

                    break;

                case 3:

                    program.tampilDescending();

                    break;

                case 4:

                    try {

                        System.out.print("Masukkan ID yang ingin dihapus: ");
                        int idHapus = Integer.parseInt(input.nextLine());

                        program.hapusData(idHapus);

                    } catch (Exception e) {

                        System.out.println("ID harus angka!\n");
                    }

                    break;

                case 5:

                    System.out.print("Masukkan nama file CSV: ");
                    String namaFile = input.nextLine();

                    program.loadCSV(namaFile);

                    break;

                case 6:

                    System.out.println("Program selesai.");
                    System.exit(0);
                    break;

                default:

                    System.out.println("Pilihan tidak tersedia!\n");
            }
        }
    }
}