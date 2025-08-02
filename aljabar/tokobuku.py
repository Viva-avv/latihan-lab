# Data toko buku
harga_buku = 50000
harga_pensil = 10000
total_pemasukan = 850000
total_barang = 25

# Menghitung jumlah barang yang terjual
numerator = total_pemasukan - harga_pensil * total_barang
denominator = harga_buku - harga_pensil

# Penyelesaian persamaan
if denominator != 0:
    x = numerator / denominator  # Jumlah buku
    if x.is_integer() and x >= 0:
        x = int(x)
        y = total_barang - x    # Jumlah pensil
        if y >= 0:
            print("\n=== Laporan Penjualan Toko Buku ===")
            print(f"Jumlah buku terjual: {x} buah")
            print(f"Jumlah pensil terjual: {y} buah")
            print(f"\n=== Verifikasi ===")
            print(f"Total barang: {x} + {y} = {x + y}")
            print(f"Total pemasukan: ({harga_buku} × {x}) + ({harga_pensil} × {y}) = Rp{(harga_buku*x + harga_pensil*y):,}")
            
            # Pengecekan konsistensi
            if (x + y) == total_barang and (harga_buku*x + harga_pensil*y) == total_pemasukan:
                print("Data penjualan valid!")
            else:
                print("Data tidak valid!")
        else:
            print("Error: Jumlah pensil negatif, data tidak valid.")
    else:
        print("Error: Tidak ada solusi bulat yang memenuhi.")
else:
    print("Error: Harga buku tidak boleh sama dengan harga pensil.")

# Analisis margin
print("\n=== Analisis ==")
print(f"Margin buku terhadap pensil: Rp{harga_buku - harga_pensil:,} per item")