import cv2
import matplotlib.pyplot as plt

#membaca citra RGB
gambar = cv2.imread('Aviva.jpg')
gambar_rgb = cv2.cvtColor(gambar, cv2.COLOR_BGR2RGB)

# mengkonversi ke grayscale
gambar_gray = cv2.cvtColor(gambar_rgb, cv2.COLOR_RGB2GRAY)

# Konversi ke biner
_, gambar_binary = cv2.threshold(gambar_gray, 127, 255, cv2.THRESH_BINARY)

# Menampilkan semua citra yang sudah dikonversi
plt.figure(figsize=(15, 5))

#Menampilkan citra RGB
plt.subplot(1, 3, 1)
plt.imshow(gambar_rgb)
plt.title('Citra RGB')
plt.axis('off')

#Menampilkan Citra Grayscale
plt.subplot(1, 3, 2)
plt.imshow(gambar_gray, cmap='gray')
plt.title('Citra Grayscale')
plt.axis('off')

#Menampilkan Citra Biner
plt.subplot(1, 3, 3)
plt.imshow(gambar_binary, cmap='gray')
plt.title('Citra Biner')
plt.axis('off')

plt.tight_layout()
plt.show()