import heapq
import pandas as pd

class HeapProgram:
    def __init__(self):
        self.min_heap = []
        self.max_heap = []

    # =============================
    # Tambah Data
    # =============================
    def tambah_data(self, id_data, nama):
        # Min Heap
        heapq.heappush(self.min_heap, (id_data, nama))

        # Max Heap
        heapq.heappush(self.max_heap, (-id_data, nama))

        print(f"Data ({id_data}, {nama}) berhasil ditambahkan!\n")

    # =============================
    # Tampilkan Ascending
    # =============================
    def tampil_ascending(self):
        if not self.min_heap:
            print("Heap kosong!\n")
            return

        print("\nData Ascending (Min Heap):")
        
        # Salin heap agar data asli tidak hilang
        temp = self.min_heap.copy()

        while temp:
            data = heapq.heappop(temp)
            print(f"ID: {data[0]} | Nama: {data[1]}")

        print()

    # =============================
    # Tampilkan Descending
    # =============================
    def tampil_descending(self):
        if not self.max_heap:
            print("Heap kosong!\n")
            return

        print("\nData Descending (Max Heap):")

        temp = self.max_heap.copy()

        while temp:
            data = heapq.heappop(temp)
            print(f"ID: {-data[0]} | Nama: {data[1]}")

        print()

    # =============================
    # Hapus Data
    # =============================
    def hapus_data(self, id_hapus):
        ditemukan = False

        # Hapus dari min heap
        for data in self.min_heap:
            if data[0] == id_hapus:
                self.min_heap.remove(data)
                heapq.heapify(self.min_heap)
                ditemukan = True
                break

        # Hapus dari max heap
        for data in self.max_heap:
            if -data[0] == id_hapus:
                self.max_heap.remove(data)
                heapq.heapify(self.max_heap)
                break

        if ditemukan:
            print(f"Data dengan ID {id_hapus} berhasil dihapus!\n")
        else:
            print("Data tidak ditemukan!\n")

    # =============================
    # Load Data dari Excel
    # =============================
    def load_excel(self, nama_file):
        try:
            df = pd.read_excel(nama_file)

            # Pastikan nama kolom sesuai
            # Misal kolom: id dan nama
            for index, row in df.iterrows():
                self.tambah_data(int(row['id']), row['nama'])

            print("Data Excel berhasil dimasukkan ke heap!\n")

        except FileNotFoundError:
            print("File tidak ditemukan!\n")

        except Exception as e:
            print("Terjadi error:", e, "\n")


# =========================================
# MAIN PROGRAM
# =========================================

program = HeapProgram()

while True:
    print("========== MENU ==========")
    print("1. Tambah Data")
    print("2. Tampilkan Ascending (Min Heap)")
    print("3. Tampilkan Descending (Max Heap)")
    print("4. Hapus Data")
    print("5. Load Data dari Excel")
    print("6. Keluar")
    print("==========================")

    pilihan = input("Masukkan pilihan: ")

    # Validasi input menu
    if not pilihan.isdigit():
        print("Input harus angka!\n")
        continue

    pilihan = int(pilihan)

    # =============================
    # MENU 1
    # =============================
    if pilihan == 1:
        try:
            id_data = int(input("Masukkan ID: "))
            nama = input("Masukkan Nama: ")

            program.tambah_data(id_data, nama)

        except ValueError:
            print("ID harus angka!\n")

    # =============================
    # MENU 2
    # =============================
    elif pilihan == 2:
        program.tampil_ascending()

    # =============================
    # MENU 3
    # =============================
    elif pilihan == 3:
        program.tampil_descending()

    # =============================
    # MENU 4
    # =============================
    elif pilihan == 4:
        try:
            id_hapus = int(input("Masukkan ID yang ingin dihapus: "))
            program.hapus_data(id_hapus)

        except ValueError:
            print("ID harus angka!\n")

    # =============================
    # MENU 5
    # =============================
    elif pilihan == 5:
        nama_file = input("Masukkan nama file Excel: ")
        program.load_excel(nama_file)

    # =============================
    # MENU 6
    # =============================
    elif pilihan == 6:
        print("Program selesai.")
        break

    else:
        print("Pilihan tidak tersedia!\n")