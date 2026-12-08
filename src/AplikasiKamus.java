import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;
import java.util.HashMap;

public class AplikasiKamus {
    private final HashMap<String, String> kamusEngToInd;
    private final HashMap<String, String> kamusIndToEng;

    public AplikasiKamus() {
        kamusEngToInd = new HashMap<>();
        kamusIndToEng = new HashMap<>();

        // Memuat kosakata dari DaftarKosakata
        DaftarKosakata.isiKosakata(kamusEngToInd, kamusIndToEng);

        // Validasi minimal 100 entri kosakata
        if (kamusEngToInd.size() < 100) {
            throw new IllegalStateException("Jumlah entri kamus minimal harus 100 kosakata!");
        }
    }

    public String terjemahkan(String kata, boolean isEngToInd) throws KataTidakDitemukanException {
        String kataDicari = kata.trim().toLowerCase();
        HashMap<String, String> kamusAktif = isEngToInd ? kamusEngToInd : kamusIndToEng;

        String hasil = kamusAktif.get(kataDicari);
        if (hasil == null) {
            throw new KataTidakDitemukanException("Kata tidak ada di kamus");
        }
        return hasil;
    }

    public int getJumlahKosakata() {
        return kamusEngToInd.size();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                AplikasiKamus kamus = new AplikasiKamus();
                new TampilanKamus(kamus).setVisible(true);
            } catch (IllegalStateException ex) {
                JOptionPane.showMessageDialog(null, ex.getMessage(), "Kesalahan Inisialisasi", JOptionPane.ERROR_MESSAGE);
                System.exit(1);
            }
        });
    }
}