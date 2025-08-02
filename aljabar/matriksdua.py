import numpy as np

# Fungsi untuk mengubah huruf ke angka (A=0, B=1, ..., Z=25)
def text_to_numbers(text):
    text = text.upper().replace(" ", "")
    return [ord(char) - ord('A') for char in text]

# Fungsi untuk mengubah angka ke huruf
def numbers_to_text(numbers):
    return ''.join([chr(num % 26 + ord('A')) for num in numbers])

# Fungsi enkripsi Hill Cipher 2x2
def hill_encrypt_2x2(plaintext, key_matrix):
    # Ubah plaintext ke angka
    numbers = text_to_numbers(plaintext)
    
    # Tambahkan huruf padding jika panjang teks ganjil
    if len(numbers) % 2 != 0:
        numbers.append(ord('X') - ord('A'))  # Tambah 'X' sebagai padding
    
    # Bagi ke dalam pasangan-pasangan 2 huruf
    encrypted_numbers = []
    for i in range(0, len(numbers), 2):
        pair = np.array([[numbers[i]], [numbers[i+1]]])
        # Perkalian matrix dan mod 26
        encrypted_pair = np.dot(key_matrix, pair) % 26
        encrypted_numbers.extend(encrypted_pair.flatten())
    
    # Ubah kembali ke teks
    return numbers_to_text(encrypted_numbers)

# Contoh penggunaan
if __name__ == "__main__":
    # Matriks kunci dari foto 1000020424.jpg
    key_matrix = np.array([[3, 3], [2, 5]])  # Matriks kunci 2x2
    
    # Input dari pengguna
    plaintext = input("Masukkan kata, tanpa angka/simbol: ")
    
    # Enkripsi
    encrypted = hill_encrypt_2x2(plaintext, key_matrix)
    print("Hasil enkripsi:", encrypted)