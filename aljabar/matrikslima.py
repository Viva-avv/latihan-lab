import numpy as np

# Fungsi konversi teks ke angka (A=0, B=1, ..., Z=25)
def text_to_numbers(text):
    text = text.upper().replace(" ", "")
    return [ord(char) - ord('A') for char in text if char.isalpha()]

# Fungsi konversi angka ke teks
def numbers_to_text(numbers):
    return ''.join([chr(num % 26 + ord('A')) for num in numbers])

# Fungsi untuk membagi teks menjadi blok 5 huruf dengan padding 'X' jika perlu
def prepare_blocks_5x5(numbers):
    while len(numbers) % 5 != 0:
        numbers.append(23)  # 23 = 'X'
    return [numbers[i:i+5] for i in range(0, len(numbers), 5)]

# Fungsi enkripsi Hill Cipher 5x5
def hill_encrypt_5x5(plaintext, key_matrix):
    numbers = text_to_numbers(plaintext)
    blocks = prepare_blocks_5x5(numbers)
    encrypted_numbers = []
    
    for block in blocks:
        vec = np.array(block).reshape(5, 1)
        encrypted_vec = np.dot(key_matrix, vec) % 26
        encrypted_numbers.extend(encrypted_vec.flatten())
    
    return numbers_to_text(encrypted_numbers)

# Contoh penggunaan
if __name__ == "__main__":
    # Matriks kunci 5x5 (harus invertible modulo 26)
    key_matrix_5x5 = np.array([
        [8, 6, 9, 5, 7],
        [3, 2, 1, 4, 6],
        [7, 5, 3, 2, 1],
        [4, 6, 8, 9, 2],
        [1, 3, 5, 7, 9]
    ])
    
    # Input dari pengguna
    plaintext = input("Masukkan kata yang ingin dienkripsi (huruf saja): ")
    
    # Enkripsi
    ciphertext = hill_encrypt_5x5(plaintext, key_matrix_5x5)
    print(f"Plaintext: {plaintext}")
    print(f"Ciphertext: {ciphertext}")