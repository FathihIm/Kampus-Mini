import java.util.HashMap;

public class DaftarKosakata {

    public static void isiKosakata(HashMap<String, String> kamusEngToInd, HashMap<String, String> kamusIndToEng) {
        // 1 - 25: Kata Benda Umum & Alam
        tambahEntri(kamusEngToInd, kamusIndToEng, "apple", "apel");
        tambahEntri(kamusEngToInd, kamusIndToEng, "book", "buku");
        tambahEntri(kamusEngToInd, kamusIndToEng, "cat", "kucing");
        tambahEntri(kamusEngToInd, kamusIndToEng, "dog", "anjing");
        tambahEntri(kamusEngToInd, kamusIndToEng, "elephant", "gajah");
        tambahEntri(kamusEngToInd, kamusIndToEng, "fish", "ikan");
        tambahEntri(kamusEngToInd, kamusIndToEng, "goat", "kambing");
        tambahEntri(kamusEngToInd, kamusIndToEng, "horse", "kuda");
        tambahEntri(kamusEngToInd, kamusIndToEng, "ice", "es");
        tambahEntri(kamusEngToInd, kamusIndToEng, "juice", "jus");
        tambahEntri(kamusEngToInd, kamusIndToEng, "key", "kunci");
        tambahEntri(kamusEngToInd, kamusIndToEng, "lion", "singa");
        tambahEntri(kamusEngToInd, kamusIndToEng, "moon", "bulan");
        tambahEntri(kamusEngToInd, kamusIndToEng, "night", "malam");
        tambahEntri(kamusEngToInd, kamusIndToEng, "ocean", "samudra");
        tambahEntri(kamusEngToInd, kamusIndToEng, "pen", "pulpen");
        tambahEntri(kamusEngToInd, kamusIndToEng, "queen", "ratu");
        tambahEntri(kamusEngToInd, kamusIndToEng, "rain", "hujan");
        tambahEntri(kamusEngToInd, kamusIndToEng, "sun", "matahari");
        tambahEntri(kamusEngToInd, kamusIndToEng, "tree", "pohon");
        tambahEntri(kamusEngToInd, kamusIndToEng, "umbrella", "payung");
        tambahEntri(kamusEngToInd, kamusIndToEng, "village", "desa");
        tambahEntri(kamusEngToInd, kamusIndToEng, "water", "air");
        tambahEntri(kamusEngToInd, kamusIndToEng, "year", "tahun");
        tambahEntri(kamusEngToInd, kamusIndToEng, "zebra", "zebra");

        // 26 - 50: Lingkungan, Tempat & Warna
        tambahEntri(kamusEngToInd, kamusIndToEng, "air", "udara");
        tambahEntri(kamusEngToInd, kamusIndToEng, "bird", "burung");
        tambahEntri(kamusEngToInd, kamusIndToEng, "car", "mobil");
        tambahEntri(kamusEngToInd, kamusIndToEng, "door", "pintu");
        tambahEntri(kamusEngToInd, kamusIndToEng, "earth", "bumi");
        tambahEntri(kamusEngToInd, kamusIndToEng, "fire", "api");
        tambahEntri(kamusEngToInd, kamusIndToEng, "garden", "kebun");
        tambahEntri(kamusEngToInd, kamusIndToEng, "house", "rumah");
        tambahEntri(kamusEngToInd, kamusIndToEng, "island", "pulau");
        tambahEntri(kamusEngToInd, kamusIndToEng, "jacket", "jaket");
        tambahEntri(kamusEngToInd, kamusIndToEng, "kitchen", "dapur");
        tambahEntri(kamusEngToInd, kamusIndToEng, "lake", "danau");
        tambahEntri(kamusEngToInd, kamusIndToEng, "mountain", "gunung");
        tambahEntri(kamusEngToInd, kamusIndToEng, "nose", "hidung");
        tambahEntri(kamusEngToInd, kamusIndToEng, "orange", "jeruk");
        tambahEntri(kamusEngToInd, kamusIndToEng, "paper", "kertas");
        tambahEntri(kamusEngToInd, kamusIndToEng, "river", "sungai");
        tambahEntri(kamusEngToInd, kamusIndToEng, "star", "bintang");
        tambahEntri(kamusEngToInd, kamusIndToEng, "table", "meja");
        tambahEntri(kamusEngToInd, kamusIndToEng, "university", "universitas");
        tambahEntri(kamusEngToInd, kamusIndToEng, "window", "jendela");
        tambahEntri(kamusEngToInd, kamusIndToEng, "yellow", "kuning");
        tambahEntri(kamusEngToInd, kamusIndToEng, "black", "hitam");
        tambahEntri(kamusEngToInd, kamusIndToEng, "white", "putih");
        tambahEntri(kamusEngToInd, kamusIndToEng, "red", "merah");

        // 51 - 75: Warna & Kata Sifat
        tambahEntri(kamusEngToInd, kamusIndToEng, "blue", "biru");
        tambahEntri(kamusEngToInd, kamusIndToEng, "green", "hijau");
        tambahEntri(kamusEngToInd, kamusIndToEng, "big", "besar");
        tambahEntri(kamusEngToInd, kamusIndToEng, "small", "kecil");
        tambahEntri(kamusEngToInd, kamusIndToEng, "fast", "cepat");
        tambahEntri(kamusEngToInd, kamusIndToEng, "slow", "lambat");
        tambahEntri(kamusEngToInd, kamusIndToEng, "hot", "panas");
        tambahEntri(kamusEngToInd, kamusIndToEng, "cold", "dingin");
        tambahEntri(kamusEngToInd, kamusIndToEng, "good", "baik");
        tambahEntri(kamusEngToInd, kamusIndToEng, "bad", "buruk");
        tambahEntri(kamusEngToInd, kamusIndToEng, "happy", "senang");
        tambahEntri(kamusEngToInd, kamusIndToEng, "sad", "sedih");
        tambahEntri(kamusEngToInd, kamusIndToEng, "new", "baru");
        tambahEntri(kamusEngToInd, kamusIndToEng, "old", "lama");
        tambahEntri(kamusEngToInd, kamusIndToEng, "easy", "mudah");
        tambahEntri(kamusEngToInd, kamusIndToEng, "difficult", "sulit");
        tambahEntri(kamusEngToInd, kamusIndToEng, "clean", "bersih");
        tambahEntri(kamusEngToInd, kamusIndToEng, "dirty", "kotor");
        tambahEntri(kamusEngToInd, kamusIndToEng, "strong", "kuat");
        tambahEntri(kamusEngToInd, kamusIndToEng, "weak", "lemah");
        tambahEntri(kamusEngToInd, kamusIndToEng, "eat", "makan");
        tambahEntri(kamusEngToInd, kamusIndToEng, "drink", "minum");
        tambahEntri(kamusEngToInd, kamusIndToEng, "sleep", "tidur");
        tambahEntri(kamusEngToInd, kamusIndToEng, "walk", "berjalan");
        tambahEntri(kamusEngToInd, kamusIndToEng, "run", "berlari");

        // 76 - 105: Kata Kerja, Akademik & Teknologi
        tambahEntri(kamusEngToInd, kamusIndToEng, "read", "membaca");
        tambahEntri(kamusEngToInd, kamusIndToEng, "write", "menulis");
        tambahEntri(kamusEngToInd, kamusIndToEng, "speak", "berbicara");
        tambahEntri(kamusEngToInd, kamusIndToEng, "listen", "mendengarkan");
        tambahEntri(kamusEngToInd, kamusIndToEng, "see", "melihat");
        tambahEntri(kamusEngToInd, kamusIndToEng, "learn", "belajar");
        tambahEntri(kamusEngToInd, kamusIndToEng, "teach", "mengajar");
        tambahEntri(kamusEngToInd, kamusIndToEng, "work", "bekerja");
        tambahEntri(kamusEngToInd, kamusIndToEng, "play", "bermain");
        tambahEntri(kamusEngToInd, kamusIndToEng, "buy", "membeli");
        tambahEntri(kamusEngToInd, kamusIndToEng, "sell", "menjual");
        tambahEntri(kamusEngToInd, kamusIndToEng, "open", "membuka");
        tambahEntri(kamusEngToInd, kamusIndToEng, "close", "menutup");
        tambahEntri(kamusEngToInd, kamusIndToEng, "help", "membantu");
        tambahEntri(kamusEngToInd, kamusIndToEng, "think", "berpikir");
        tambahEntri(kamusEngToInd, kamusIndToEng, "computer", "komputer");
        tambahEntri(kamusEngToInd, kamusIndToEng, "keyboard", "papan ketik");
        tambahEntri(kamusEngToInd, kamusIndToEng, "mouse", "tetikus");
        tambahEntri(kamusEngToInd, kamusIndToEng, "screen", "layar");
        tambahEntri(kamusEngToInd, kamusIndToEng, "network", "jaringan");
        tambahEntri(kamusEngToInd, kamusIndToEng, "data", "data");
        tambahEntri(kamusEngToInd, kamusIndToEng, "code", "kode");
        tambahEntri(kamusEngToInd, kamusIndToEng, "algorithm", "algoritma");
        tambahEntri(kamusEngToInd, kamusIndToEng, "program", "program");
        tambahEntri(kamusEngToInd, kamusIndToEng, "database", "basis data");
        tambahEntri(kamusEngToInd, kamusIndToEng, "student", "mahasiswa");
        tambahEntri(kamusEngToInd, kamusIndToEng, "teacher", "guru");
        tambahEntri(kamusEngToInd, kamusIndToEng, "library", "perpustakaan");
        tambahEntri(kamusEngToInd, kamusIndToEng, "science", "ilmu pengetahuan");
        tambahEntri(kamusEngToInd, kamusIndToEng, "technology", "teknologi");
    }

    private static void tambahEntri(HashMap<String, String> engToInd,
                                    HashMap<String, String> indToEng,
                                    String inggris,
                                    String indonesia) {
        engToInd.put(inggris.toLowerCase(), indonesia.toLowerCase());
        indToEng.put(indonesia.toLowerCase(), inggris.toLowerCase());
    }
}