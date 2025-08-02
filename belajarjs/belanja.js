let belanjaSaya = ['yamada', 'zora', 'loid']
belanjaSaya.push('muamar', 'viva', 'suo', 'brook')
console.log(belanjaSaya)
belanjaSaya.pop()
belanjaSaya.pop()
console.log(belanjaSaya)

let kotaIndonesia = ["Jakarta", "vivo", "Bandung", "Medan", "Semarang", "Palembang", "Makassar"];
let kotaDenganA = kotaIndonesia.filter(kota => kota.toLowerCase().includes("a"));
console.log("Kota yang mengandung huruf 'a':"+ kotaDenganA);

let nilaiUjian = [75, 82, 90, 65, 88, 70];
let total = nilaiUjian.reduce((acc, curr) => acc + curr, 0);
let rataRata = total / nilaiUjian.length;
let diAtasRataRata = nilaiUjian.filter(nilai => nilai > rataRata).length;

console.log("Nilai Ujian:", nilaiUjian);
console.log("Rata-rata:", rataRata);
console.log("Jumlah nilai di atas rata-rata:", diAtasRataRata);