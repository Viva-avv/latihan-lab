//Tugas 1
// 1. Function perkensian()
function tentangGue() {
  const nama = "viva"; // Ganti dengan nama Anda
  const hobi = "tidur";  // Ganti dengan hobi Anda
    console.log(`Nama saya ${nama} dan hobi saya ${hobi}`);
}

// 2. Function tampilkanTanggal()
function tampilkanTanggal() {
    const today = new Date();
    console.log(`Tanggal hari ini: ${today.toLocaleDateString()}`);
}

// 3. Memanggil kedua function
tentangGue();
tampilkanTanggal();


//Tugas 3
// 1. Function hitungDiskon(harga, persenDiskon)
function hitungDiskon(harga, persenDiskon) {
  const diskon = harga * (persenDiskon / 100);
  const hargaSetelahDiskon = harga - diskon;
  return hargaSetelahDiskon;
}

// 2. Function gabungkanNama(namaDepan, namaBelakang)
function gabungkanNama(namaDepan, namaBelakang) {
  return `${namaDepan} ${namaBelakang}`;
}

// 3. Menggunakan hasil return untuk operasi lanjutan
const hargaAwal = 500000;
const diskon = 20;
const hargaFinal = hitungDiskon(hargaAwal, diskon);

console.log(`Harga awal: Rp${hargaAwal}`);
console.log(`Diskon ${diskon}%: Rp${hargaAwal * (diskon/100)}`);
console.log(`Harga setelah diskon: Rp${hargaFinal}`);

const namaDepan = "Budi";
const namaBelakang = "Santoso";
const namaLengkap = gabungkanNama(namaDepan, namaBelakang);

console.log(`Nama lengkap: ${namaLengkap}`);
console.log(`Panjang nama: ${namaLengkap.length} karakter`);

//Tugas4
// 1. Function hitungRataRata(nilai1, nilai2, nilai3)
function hitungRataRata(nilai1, nilai2, nilai3) {
  return (nilai1 + nilai2 + nilai3) / 3;
}

// 2. Function tentukanGrade(rataRata)
function tentukanGrade(rataRata) {
  if (rataRata >= 90) return 'A';
  if (rataRata >= 80) return 'B';
  if (rataRata >= 70) return 'C';
  if (rataRata >= 60) return 'D';
  return 'E';
}

// 3. Function tampilkanRapor(nama, nilai1, nilai2, nilai3)
function tampilkanRapor(nama, nilai1, nilai2, nilai3) {
  const rataRata = hitungRataRata(nilai1, nilai2, nilai3);
  const grade = tentukanGrade(rataRata);
  
  console.log(`\n=== LAPORAN NILAI SISWA ===`);
  console.log(`Nama Siswa: ${nama}`);
  console.log(`Nilai 1: ${nilai1}`);
  console.log(`Nilai 2: ${nilai2}`);
  console.log(`Nilai 3: ${nilai3}`);
  console.log(`Rata-rata: ${rataRata.toFixed(2)}`);
  console.log(`Grade: ${grade}`);
  console.log(`==========================`);
  
  return { rataRata, grade };
}

// 4. Sistem Rapor Sederhana
function sistemRapor() {
  // Data siswa
  const daftarSiswa = [
    { nama: "Ani", nilai: [85, 90, 78] },
    { nama: "Budi", nilai: [70, 65, 80] },
    { nama: "Citra", nilai: [95, 92, 88] },
    { nama: "Dodi", nilai: [60, 55, 70] }
  ];

  // Menampilkan rapor semua siswa
  console.log("===== SISTEM LAPORAN NILAI SEKOLAH =====");
  daftarSiswa.forEach(siswa => {
    tampilkanRapor(siswa.nama, ...siswa.nilai);
  });

  // Analisis kelas
  const semuaNilai = daftarSiswa.flatMap(siswa => siswa.nilai);
  const rataKelas = hitungRataRata(...semuaNilai.slice(0, 3)); // Ambil 3 nilai pertama untuk contoh
  console.log(`\nRata-rata Kelas: ${rataKelas.toFixed(2)}`);
  console.log(`Grade Kelas: ${tentukanGrade(rataKelas)}`);
}

// Menjalankan sistem rapor1
sistemRapor();