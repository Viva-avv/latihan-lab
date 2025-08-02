import numpy as np

# Fungsi konversi huruf ke angka (A=0, B=1, ..., Z=25)
def text_to_numbers(text):
    return [ord(char) - ord('A') for char in text.upper() if char.isalpha()]

# Fungsi konversi angka ke huruf
def numbers_to_text(numbers):
    return ''.join([chr(num % 26 + ord('A')) for num in numbers])

# Fungsi untuk membagi teks menjadi blok 3 huruf dengan padding 'X' jika perlu
def prepare_blocks(numbers):
    while len(numbers) % 3 != 0:
        numbers.append(ord('X') - ord('A'))  # Padding dengan 'X'
    return [numbers[i:i+3] for i in range(0, len(numbers), 3)]

# Fungsi enkripsi Hill Cipher 3x3
def hill_encrypt_3x3(plaintext, key_matrix):
    numbers = text_to_numbers(plaintext)
    blocks = prepare_blocks(numbers)
    encrypted_numbers = []
    
    for block in blocks:
        vec = np.array(block).reshape(3, 1)
        encrypted_vec = np.dot(key_matrix, vec) % 26
        encrypted_numbers.extend(encrypted_vec.flatten())
    
    return numbers_to_text(encrypted_numbers)

# Contoh penggunaan
if __name__ == "__main__":
    # Matriks kunci 3x3 (harus invertible modulo 26)
    key_matrix = np.array([
        [6, 24, 1],
        [13, 16, 10],
        [20, 17, 15]
    ])
    
    # Input dari pengguna
    plaintext = input("Masukkan kata yang ingin dienkripsi (huruf saja): ")
    
    # Enkripsi
    ciphertext = hill_encrypt_3x3(plaintext, key_matrix)
    print(f"Plaintext: {plaintext}")
    print(f"Ciphertext: {ciphertext}")