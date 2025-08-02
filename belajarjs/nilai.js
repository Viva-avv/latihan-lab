//Tugas 2
// 1. Function hitungLuasLingkaran(jariJari)
function hitungLuasLingkaran(jariJari) {
  const luas = Math.PI * jariJari * jariJari;
    console.log(`Luas lingkaran dengan jari-jari ${jariJari} adalah ${luas.toFixed(2)}`);
    return luas;
}

// 2. Function cekKelulusan(nama, nilai)
function cekKelulusan(nama, nilai) {
    if (nilai >= 70) {
    console.log({nama}, "lulus dengan nilai", {nilai});
    } else {
    console.log(`${nama} tidak lulus dengan nilai ${nilai}`);
    }
}

// 3. Testing function dengan berbagai input
hitungLuasLingkaran(7); // Luas lingkaran dengan jari-jari 7
hitungLuasLingkaran(10.5); // Luas lingkaran dengan jari-jari 10.5

cekKelulusan("Alice", 85); // Alice lulus dengan nilai 85
cekKelulusan("Bob", 65); // Bob tidak lulus dengan nilai 65
cekKelulusan("Charlie", 70); // Charlie lulus dengan nilai 70