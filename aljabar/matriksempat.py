import numpy as np

def text_to_numbers(text):
    return [ord(char) - ord('A') for char in text.upper() if char.isalpha()]

def numbers_to_text(numbers):
    return ''.join([chr(num % 26 + ord('A')) for num in numbers])

def prepare_blocks_4x4(numbers):
    while len(numbers) % 4 != 0:
        numbers.append(ord('X') - ord('A'))
    return [numbers[i:i+4] for i in range(0, len(numbers), 4)]

def hill_encrypt_4x4(plaintext, key_matrix):
    numbers = text_to_numbers(plaintext)
    blocks = prepare_blocks_4x4(numbers)
    encrypted = []
    
    for block in blocks:
        vec = np.array(block).reshape(4, 1)
        encrypted_vec = np.dot(key_matrix, vec) % 26
        encrypted.extend(encrypted_vec.flatten())
    
    return numbers_to_text(encrypted)

# Contoh penggunaan 4x4
key_4x4 = np.array([
    [6, 24, 1, 2],
    [13, 16, 10, 2],
    [20, 17, 15, 2],
    [22, 18, 16, 2]
])

plaintext = "CRYPTOGRAPHY"
ciphertext_4x4 = hill_encrypt_4x4(plaintext, key_4x4)
print(f"4x4 Encryption: {plaintext} -> {ciphertext_4x4}")