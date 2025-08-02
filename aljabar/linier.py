
# Data input
harga_sepatu = 100000
harga_tas = 75000
total_pemasukan = 1800000
total_barang = 19

# Menghitung numerator dan denominator
numerator = total_pemasukan - harga_tas * total_barang
denominator = harga_sepatu - harga_tas

# Penyelesaian persamaan
if denominator != 0:
    x = numerator / denominator
    if x.is_integer() and x >= 0:
        x = int(x)
        y = total_barang - x
        if y >= 0:
            print("\n=== Hasil Perhitungan ===")
            print(f"Jumlah sepatu terjual: {x} buah")
            print(f"Jumlah tas terjual: {y} buah")
            print(f"\n=== Verifikasi ===")
            print(f"Total barang: {x} + {y} = {x + y} (harus {total_barang})")
            print(f"Total pemasukan: ({harga_sepatu} × {x}) + ({harga_tas} × {y}) = Rp{(harga_sepatu*x + harga_tas*y):,}")
            
            # Pengecekan konsistensi
            if (x + y) == total_barang and (harga_sepatu*x + harga_tas*y) == total_pemasukan:
                print("Data konsisten!")
            else:
                print("Data tidak konsisten!")
        else:
            print("Error: Nilai y negatif, data tidak konsisten.")
    else:
        print("Error: Tidak ada solusi bilangan bulat positif yang memenuhi.")
else:
    print("Error: Denominator nol, data tidak valid (harga sepatu tidak boleh sama dengan harga tas).")

# Tambahan analisis
print("\n=== Analisis ===")
if denominator == 0:
    print("Kasus khusus: Harga sepatu sama dengan harga tas")
else:
    print(f"Setiap sepatu memberikan margin Rp{denominator:,} terhadap tas")