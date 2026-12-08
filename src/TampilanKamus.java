import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.plaf.basic.BasicComboBoxUI;
import java.awt.*;
import java.awt.event.ActionListener;
import java.awt.geom.RoundRectangle2D;

public class TampilanKamus extends JFrame {
    private final AplikasiKamus aplikasiKamus;
    private boolean isEngToInd = true; // true = Gokaiger (Eng->Ind), false = ToQger (Ind->Eng)

    private JPanel rootPanel;
    private HeaderPanel headerPanel;
    private BodyPanel bodyPanel;
    private FooterPanel footerPanel;

    private JLabel lblKata;
    private JLabel lblTerjemahan;
    private JTextField txtKata;
    private JTextField txtTerjemahan;
    private JComboBox<String> cmbArahBahasa;
    private DualThemeButton btnBersihkan;
    private DualThemeButton btnTerjemahkan;
    private JLabel lblFooterCount;
    private JLabel lblFooterCredit;

    // --- PALET WARNA 1: KAIZOKU SENTAI GOKAIGER (Inggris -> Indonesia) ---
    private static final Color GOKAI_BG        = new Color(18, 20, 26);
    private static final Color GOKAI_SURFACE   = new Color(25, 28, 36);
    private static final Color GOKAI_FIELD     = new Color(34, 38, 49);
    private static final Color GOKAI_RED       = new Color(196, 22, 32);
    private static final Color GOKAI_RED_DARK  = new Color(128, 14, 20);
    private static final Color GOKAI_GOLD      = new Color(245, 197, 24);
    private static final Color GOKAI_GOLD_DARK = new Color(168, 128, 16);
    private static final Color[] GOKAI_CREW_COLORS = {
            new Color(211, 27, 36),   // Gokai Red
            new Color(25, 118, 210),  // Gokai Blue
            new Color(251, 192, 45),  // Gokai Yellow
            new Color(56, 142, 60),   // Gokai Green
            new Color(233, 30, 99)    // Gokai Pink
    };

    // --- PALET WARNA 2: RESSHA SENTAI TOQGER (Indonesia -> Inggris) ---
    private static final Color TOQ_RED       = new Color(229, 28, 35);
    private static final Color TOQ_BLUE      = new Color(3, 155, 229);
    private static final Color TOQ_YELLOW    = new Color(253, 216, 53);
    private static final Color TOQ_GREEN     = new Color(67, 160, 71);
    private static final Color TOQ_PINK      = new Color(236, 64, 122);
    private static final Color TOQ_BG        = new Color(244, 246, 250);
    private static final Color TRACK_DARK    = new Color(33, 37, 43);
    private static final Color BORDER_MUTED  = new Color(203, 213, 225);
    private static final Color[] TOQ_RAINBOW_COLORS = {
            TOQ_RED, TOQ_BLUE, TOQ_YELLOW, TOQ_GREEN, TOQ_PINK
    };

    public TampilanKamus(AplikasiKamus aplikasiKamus) {
        this.aplikasiKamus = aplikasiKamus;

        setSize(540, 525);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        rootPanel = new JPanel(new BorderLayout());

        // 1. Header
        headerPanel = new HeaderPanel();
        rootPanel.add(headerPanel, BorderLayout.NORTH);

        // 2. Body
        bodyPanel = new BodyPanel();
        bodyPanel.setLayout(new GridBagLayout());
        bodyPanel.setBorder(new EmptyBorder(18, 28, 18, 28));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;
        gbc.gridx = 0;

        lblKata = new JLabel();
        lblKata.setFont(new Font("SansSerif", Font.BOLD, 12));
        gbc.gridy = 0;
        gbc.insets = new Insets(0, 0, 6, 0);
        bodyPanel.add(lblKata, gbc);

        txtKata = new JTextField() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                if (isEngToInd) {
                    g2.setColor(GOKAI_FIELD);
                    g2.fillRoundRect(0, 0, getWidth(), getHeight(), 10, 10);
                    g2.setColor(GOKAI_GOLD);
                    g2.fillRoundRect(0, 0, 6, getHeight(), 4, 4);
                } else {
                    g2.setColor(Color.WHITE);
                    g2.fillRoundRect(0, 0, getWidth(), getHeight(), 10, 10);
                    g2.setColor(TOQ_BLUE);
                    g2.fillRoundRect(0, 0, 6, getHeight(), 4, 4);
                }
                g2.dispose();
                super.paintComponent(g);
            }
        };
        txtKata.setOpaque(false);
        txtKata.setFont(new Font("SansSerif", Font.BOLD, 16));
        txtKata.setPreferredSize(new Dimension(440, 44));
        gbc.gridy = 1;
        gbc.insets = new Insets(0, 0, 16, 0);
        bodyPanel.add(txtKata, gbc);

        lblTerjemahan = new JLabel();
        lblTerjemahan.setFont(new Font("SansSerif", Font.BOLD, 12));
        gbc.gridy = 2;
        gbc.insets = new Insets(0, 0, 6, 0);
        bodyPanel.add(lblTerjemahan, gbc);

        txtTerjemahan = new JTextField() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                if (isEngToInd) {
                    g2.setColor(GOKAI_FIELD);
                    g2.fillRoundRect(0, 0, getWidth(), getHeight(), 10, 10);
                    g2.setColor(GOKAI_RED);
                    g2.fillRect(0, 0, 4, getHeight());
                    g2.setColor(GOKAI_GOLD);
                    g2.fillRect(4, 0, 3, getHeight());
                } else {
                    g2.setColor(Color.WHITE);
                    g2.fillRoundRect(0, 0, getWidth(), getHeight(), 10, 10);
                    int segHeight = getHeight() / TOQ_RAINBOW_COLORS.length;
                    for (int i = 0; i < TOQ_RAINBOW_COLORS.length; i++) {
                        g2.setColor(TOQ_RAINBOW_COLORS[i]);
                        int y = i * segHeight;
                        int h = (i == TOQ_RAINBOW_COLORS.length - 1) ? getHeight() - y : segHeight;
                        g2.fillRect(0, y, 6, h);
                    }
                }
                g2.dispose();
                super.paintComponent(g);
            }
        };
        txtTerjemahan.setOpaque(false);
        txtTerjemahan.setEditable(false);
        txtTerjemahan.setFont(new Font("SansSerif", Font.BOLD, 17));
        txtTerjemahan.setPreferredSize(new Dimension(440, 44));
        gbc.gridy = 3;
        gbc.insets = new Insets(0, 0, 22, 0);
        bodyPanel.add(txtTerjemahan, gbc);

        // Panel Kontrol Bawah
        JPanel controlPanel = new JPanel(new GridBagLayout());
        controlPanel.setOpaque(false);
        GridBagConstraints cGbc = new GridBagConstraints();
        cGbc.fill = GridBagConstraints.BOTH;
        cGbc.gridy = 0;

        cmbArahBahasa = new JComboBox<>(new String[]{
                "Inggris -> Indonesia",
                "Indonesia -> Inggris"
        });
        kustomisasiComboBox(cmbArahBahasa);
        cGbc.gridx = 0;
        cGbc.weightx = 0.44;
        cGbc.insets = new Insets(0, 0, 0, 8);
        controlPanel.add(cmbArahBahasa, cGbc);

        btnBersihkan = new DualThemeButton("Reset", false);
        cGbc.gridx = 1;
        cGbc.weightx = 0.22;
        cGbc.insets = new Insets(0, 0, 0, 8);
        controlPanel.add(btnBersihkan, cGbc);

        btnTerjemahkan = new DualThemeButton("Terjemahkan", true);
        cGbc.gridx = 2;
        cGbc.weightx = 0.34;
        cGbc.insets = new Insets(0, 0, 0, 0);
        controlPanel.add(btnTerjemahkan, cGbc);

        gbc.gridy = 4;
        gbc.insets = new Insets(0, 0, 4, 0);
        bodyPanel.add(controlPanel, gbc);

        rootPanel.add(bodyPanel, BorderLayout.CENTER);

        // 3. Footer
        footerPanel = new FooterPanel();
        rootPanel.add(footerPanel, BorderLayout.SOUTH);

        add(rootPanel);

        // Terapkan tema awal (Gokaiger untuk Inggris -> Indonesia)
        terapkanTema();

        // Event Listeners
        ActionListener aksiTerjemah = e -> prosesTerjemahan();
        btnTerjemahkan.addActionListener(aksiTerjemah);
        txtKata.addActionListener(aksiTerjemah);

        cmbArahBahasa.addActionListener(e -> ubahArahBahasa());

        btnBersihkan.addActionListener(e -> {
            txtKata.setText("");
            txtTerjemahan.setText("");
            txtKata.requestFocusInWindow();
        });
    }

    private void ubahArahBahasa() {
        isEngToInd = (cmbArahBahasa.getSelectedIndex() == 0);
        terapkanTema();

        String teksInput = txtKata.getText().trim();
        String teksOutput = txtTerjemahan.getText().trim();
        if (!teksOutput.isEmpty()) {
            txtKata.setText(teksOutput);
            txtTerjemahan.setText(teksInput);
        }
        txtKata.requestFocusInWindow();
    }

    private void terapkanTema() {
        if (isEngToInd) {
            // === TEMA KAIZOKU SENTAI GOKAIGER ===
            setTitle("Kamus Mini - Kaizoku Sentai Gokaiger");
            rootPanel.setBackground(GOKAI_SURFACE);
            footerPanel.setBackground(GOKAI_BG);

            lblKata.setText("KATA ASAL (INGGRIS)");
            lblKata.setForeground(GOKAI_GOLD);

            lblTerjemahan.setText("TERJEMAHAN (INDONESIA)");
            lblTerjemahan.setForeground(GOKAI_GOLD);

            txtKata.setForeground(Color.WHITE);
            txtKata.setCaretColor(GOKAI_GOLD);
            txtKata.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(GOKAI_GOLD_DARK, 1),
                    new EmptyBorder(6, 16, 6, 12)
            ));

            txtTerjemahan.setForeground(GOKAI_GOLD);
            txtTerjemahan.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(GOKAI_GOLD_DARK, 1),
                    new EmptyBorder(6, 16, 6, 12)
            ));

            cmbArahBahasa.setBackground(GOKAI_FIELD);
            cmbArahBahasa.setForeground(GOKAI_GOLD);
            cmbArahBahasa.setBorder(BorderFactory.createLineBorder(GOKAI_GOLD_DARK, 1));

            btnBersihkan.setForeground(GOKAI_GOLD);
            btnTerjemahkan.setForeground(Color.WHITE);

            lblFooterCount.setText(aplikasiKamus.getJumlahKosakata() + " Kosakata  •  Gokai Galleon");
            lblFooterCount.setForeground(GOKAI_GOLD);
            lblFooterCredit.setForeground(new Color(185, 192, 205));
        } else {
            // === TEMA RESSHA SENTAI TOQGER ===
            setTitle("Kamus Mini - Ressha Sentai ToQger");
            rootPanel.setBackground(TOQ_BG);
            footerPanel.setBackground(Color.WHITE);

            lblKata.setText("KATA ASAL (INDONESIA)");
            lblKata.setForeground(TRACK_DARK);

            lblTerjemahan.setText("TERJEMAHAN (INGGRIS)");
            lblTerjemahan.setForeground(TRACK_DARK);

            txtKata.setForeground(TRACK_DARK);
            txtKata.setCaretColor(TOQ_RED);
            txtKata.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(BORDER_MUTED, 1),
                    new EmptyBorder(6, 16, 6, 12)
            ));

            txtTerjemahan.setForeground(TOQ_RED);
            txtTerjemahan.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(BORDER_MUTED, 1),
                    new EmptyBorder(6, 16, 6, 12)
            ));

            cmbArahBahasa.setBackground(Color.WHITE);
            cmbArahBahasa.setForeground(TRACK_DARK);
            cmbArahBahasa.setBorder(BorderFactory.createLineBorder(BORDER_MUTED, 1));

            btnBersihkan.setForeground(Color.WHITE);
            btnTerjemahkan.setForeground(Color.WHITE);

            lblFooterCount.setText(aplikasiKamus.getJumlahKosakata() + " Kosakata");
            lblFooterCount.setForeground(TRACK_DARK);
            lblFooterCredit.setForeground(new Color(100, 116, 139));
        }

        rootPanel.revalidate();
        rootPanel.repaint();
    }

    private void prosesTerjemahan() {
        try {
            String kataDicari = txtKata.getText().trim();

            if (kataDicari.isEmpty()) {
                String bahasaAsal = isEngToInd ? "bahasa Inggris" : "bahasa Indonesia";
                throw new IllegalArgumentException("Masukkan kata " + bahasaAsal + " terlebih dahulu!");
            }

            String hasil = aplikasiKamus.terjemahkan(kataDicari, isEngToInd);
            txtTerjemahan.setText(hasil);

        } catch (KataTidakDitemukanException ex) {
            txtTerjemahan.setText("");
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Peringatan", JOptionPane.WARNING_MESSAGE);
        } catch (IllegalArgumentException ex) {
            txtTerjemahan.setText("");
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Input Kosong", JOptionPane.INFORMATION_MESSAGE);
        } catch (Exception ex) {
            txtTerjemahan.setText("");
            JOptionPane.showMessageDialog(this, "Terjadi kesalahan: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    // --- CUSTOM HEADER: GOKAIGER PIRATE BANNER VS TOQGER STATION SIGN ---
    private class HeaderPanel extends JPanel {
        public HeaderPanel() {
            setPreferredSize(new Dimension(540, 142));
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            if (isEngToInd) {
                paintGokaigerHeader(g2, getWidth(), getHeight());
            } else {
                paintToQgerHeader(g2, getWidth(), getHeight());
            }

            g2.dispose();
        }

        private void paintGokaigerHeader(Graphics2D g2, int w, int h) {
            g2.setColor(GOKAI_BG);
            g2.fillRect(0, 0, w, h);

            g2.setColor(GOKAI_RED_DARK);
            g2.fillPolygon(new int[]{0, w, w, w / 2, 0}, new int[]{0, 0, 75, 118, 75}, 5);

            g2.setColor(GOKAI_GOLD);
            g2.setStroke(new BasicStroke(3f));
            g2.drawLine(0, 75, w / 2, 118);
            g2.drawLine(w / 2, 118, w, 75);

            int boxX = 24, boxY = 14, boxW = w - 48, boxH = 96;
            g2.setColor(new Color(14, 16, 22, 235));
            g2.fillRoundRect(boxX, boxY, boxW, boxH, 12, 12);
            g2.setColor(GOKAI_GOLD);
            g2.setStroke(new BasicStroke(2.2f));
            g2.drawRoundRect(boxX, boxY, boxW, boxH, 12, 12);

            String judul = "KAMUS MINI";
            g2.setFont(new Font("SansSerif", Font.BOLD | Font.ITALIC, 25));
            FontMetrics fm = g2.getFontMetrics();
            int tx = (w - fm.stringWidth(judul)) / 2;
            g2.setColor(GOKAI_RED);
            g2.drawString(judul, tx + 2, boxY + 38);
            g2.setColor(Color.WHITE);
            g2.drawString(judul, tx, boxY + 36);

            int midX = w / 2;
            int lineY = boxY + 52;
            g2.setColor(GOKAI_GOLD);
            g2.setStroke(new BasicStroke(2f));
            g2.drawLine(boxX + 18, lineY, midX - 22, lineY);
            g2.drawLine(midX + 22, lineY, boxX + boxW - 18, lineY);

            g2.setStroke(new BasicStroke(2.4f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
            g2.drawLine(midX - 10, lineY - 7, midX + 10, lineY + 7);
            g2.drawLine(midX + 10, lineY - 7, midX - 10, lineY + 7);
            g2.setColor(GOKAI_RED);
            g2.fillOval(midX - 3, lineY - 3, 6, 6);

            g2.setFont(new Font("SansSerif", Font.BOLD, 13));
            g2.setColor(Color.WHITE);
            g2.drawString("INGGRIS", boxX + 22, boxY + 80);

            g2.setColor(GOKAI_GOLD);
            String modeText = "Dark Mode";
            FontMetrics fmMode = g2.getFontMetrics();
            g2.drawString(modeText, (w - fmMode.stringWidth(modeText)) / 2, boxY + 80);

            g2.setColor(Color.WHITE);
            String tujuanText = "INDONESIA";
            FontMetrics fmRight = g2.getFontMetrics();
            g2.drawString(tujuanText, boxX + boxW - 22 - fmRight.stringWidth(tujuanText), boxY + 80);

            g2.setColor(GOKAI_RED);
            g2.fillRect(0, h - 10, w, 6);
            g2.setColor(GOKAI_GOLD);
            g2.fillRect(0, h - 4, w, 4);
        }

        private void paintToQgerHeader(Graphics2D g2, int w, int h) {
            g2.setColor(Color.WHITE);
            g2.fillRect(0, 0, w, h);

            int segW = w / TOQ_RAINBOW_COLORS.length;
            for (int i = 0; i < TOQ_RAINBOW_COLORS.length; i++) {
                g2.setColor(TOQ_RAINBOW_COLORS[i]);
                int x = i * segW;
                int width = (i == TOQ_RAINBOW_COLORS.length - 1) ? w - x : segW;
                g2.fillRect(x, 0, width, 10);
            }

            int boxX = 24, boxY = 18, boxW = w - 48, boxH = 98;
            g2.setColor(Color.WHITE);
            g2.fillRoundRect(boxX, boxY, boxW, boxH, 12, 12);
            g2.setColor(TRACK_DARK);
            g2.setStroke(new BasicStroke(2.5f));
            g2.drawRoundRect(boxX, boxY, boxW, boxH, 12, 12);

            g2.setColor(TRACK_DARK);
            g2.setFont(new Font("SansSerif", Font.BOLD, 24));
            FontMetrics fmTitle = g2.getFontMetrics();
            String judul = "KAMUS MINI";
            g2.drawString(judul, (w - fmTitle.stringWidth(judul)) / 2, boxY + 36);

            int lineY = boxY + 50;
            int innerW = boxW - 24;
            int partW = innerW / TOQ_RAINBOW_COLORS.length;
            for (int i = 0; i < TOQ_RAINBOW_COLORS.length; i++) {
                g2.setColor(TOQ_RAINBOW_COLORS[i]);
                g2.fillRect(boxX + 12 + (i * partW), lineY, partW + 1, 7);
            }

            g2.setFont(new Font("SansSerif", Font.BOLD, 13));
            g2.setColor(TOQ_BLUE);
            g2.drawString("◀ INDONESIA", boxX + 16, boxY + 80);

            g2.setColor(TRACK_DARK);
            String tengah = "Light Mode";
            FontMetrics fmMid = g2.getFontMetrics();
            g2.drawString(tengah, (w - fmMid.stringWidth(tengah)) / 2, boxY + 80);

            g2.setColor(TOQ_GREEN);
            String teksTujuan = "INGGRIS ▶";
            FontMetrics fmRight = g2.getFontMetrics();
            g2.drawString(teksTujuan, boxX + boxW - 16 - fmRight.stringWidth(teksTujuan), boxY + 80);

            gambarRelKereta(g2, 0, h - 14, w);
        }
    }

    // --- CUSTOM BODY PANEL ---
    private class BodyPanel extends JPanel {
        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            int w = getWidth();
            int h = getHeight();

            if (isEngToInd) {
                g2.setColor(GOKAI_SURFACE);
                g2.fillRect(0, 0, w, h);

                g2.setColor(new Color(245, 197, 24, 18));
                g2.fillPolygon(new int[]{w - 190, w - 155, w - 255, w - 290}, new int[]{0, 0, h, h}, 4);
                g2.setColor(new Color(196, 22, 32, 24));
                g2.fillPolygon(new int[]{w - 140, w - 95, w - 195, w - 240}, new int[]{0, 0, h, h}, 4);

                g2.setFont(new Font("SansSerif", Font.BOLD | Font.ITALIC, 145));
                g2.setColor(new Color(245, 197, 24, 16));
                g2.drawString("35", 26, h - 32);
            } else {
                g2.setColor(TOQ_BG);
                g2.fillRect(0, 0, w, h);

                for (int i = 0; i < TOQ_RAINBOW_COLORS.length; i++) {
                    Color base = TOQ_RAINBOW_COLORS[i];
                    g2.setColor(new Color(base.getRed(), base.getGreen(), base.getBlue(), 26));
                    int offset = i * 24;
                    g2.fillPolygon(
                            new int[]{w - 170 + offset, w - 150 + offset, w - 230 + offset, w - 250 + offset},
                            new int[]{0, 0, h, h},
                            4
                    );
                }

                g2.setFont(new Font("SansSerif", Font.BOLD | Font.ITALIC, 120));
                g2.setColor(new Color(33, 37, 43, 12));
                g2.drawString("ToQ", 32, h - 42);
            }

            g2.dispose();
        }
    }

    // --- CUSTOM FOOTER PANEL ---
    private class FooterPanel extends JPanel {
        public FooterPanel() {
            setLayout(new BorderLayout());
            setPreferredSize(new Dimension(540, 56));
            setBorder(new EmptyBorder(16, 24, 6, 24));

            JPanel topInfo = new JPanel(new BorderLayout());
            topInfo.setOpaque(false);

            lblFooterCount = new JLabel();
            lblFooterCount.setFont(new Font("SansSerif", Font.BOLD, 11));
            topInfo.add(lblFooterCount, BorderLayout.WEST);

            JPanel emblemPanel = new JPanel() {
                @Override
                protected void paintComponent(Graphics g) {
                    super.paintComponent(g);
                    Graphics2D g2 = (Graphics2D) g.create();
                    g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                    Color[] palette = isEngToInd ? GOKAI_CREW_COLORS : TOQ_RAINBOW_COLORS;
                    for (int i = 0; i < palette.length; i++) {
                        int x = i * 15;
                        g2.setColor(palette[i]);
                        if (isEngToInd) {
                            g2.fillRoundRect(x, 1, 11, 11, 3, 3);
                            g2.setColor(GOKAI_GOLD);
                            g2.drawRoundRect(x, 1, 11, 11, 3, 3);
                        } else {
                            g2.fillOval(x, 2, 10, 10);
                        }
                    }
                    g2.dispose();
                }
            };
            emblemPanel.setOpaque(false);
            emblemPanel.setPreferredSize(new Dimension(78, 14));
            topInfo.add(emblemPanel, BorderLayout.EAST);

            lblFooterCredit = new JLabel(
                    "UMM  |  Copyright by UMM 2026 | Fathih Imola Satria & Muhammad Rajendra Alfaruq",
                    SwingConstants.CENTER
            );
            lblFooterCredit.setFont(new Font("SansSerif", Font.PLAIN, 11));

            add(topInfo, BorderLayout.NORTH);
            add(lblFooterCredit, BorderLayout.SOUTH);
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2 = (Graphics2D) g.create();
            if (isEngToInd) {
                g2.setColor(GOKAI_GOLD);
                g2.fillRect(0, 0, getWidth(), 3);
                g2.setColor(GOKAI_RED);
                g2.fillRect(0, 3, getWidth(), 5);
            } else {
                gambarRelKereta(g2, 0, 0, getWidth());
            }
            g2.dispose();
        }
    }

    private void gambarRelKereta(Graphics2D g2, int x, int y, int width) {
        g2.setColor(new Color(226, 232, 240));
        g2.fillRect(x, y, width, 14);
        g2.setColor(new Color(100, 116, 139));
        for (int i = x; i < width; i += 16) {
            g2.fillRect(i + 4, y + 2, 6, 10);
        }
        g2.setColor(TRACK_DARK);
        g2.fillRect(x, y + 3, width, 2);
        g2.fillRect(x, y + 9, width, 2);
    }

    // --- CUSTOM BUTTON YANG BERUBAH MENGIKUTI TEMA ---
    private class DualThemeButton extends JButton {
        private final boolean isPrimary;

        public DualThemeButton(String text, boolean isPrimary) {
            super(text);
            this.isPrimary = isPrimary;
            setFont(new Font("SansSerif", Font.BOLD, 14));
            setContentAreaFilled(false);
            setFocusPainted(false);
            setBorderPainted(false);
            setPreferredSize(new Dimension(120, 44));
            setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            Color baseColor;
            if (isEngToInd) {
                baseColor = isPrimary ? GOKAI_RED : GOKAI_FIELD;
            } else {
                baseColor = isPrimary ? TOQ_RED : TRACK_DARK;
            }

            if (getModel().isPressed()) {
                g2.setColor(baseColor.darker());
            } else if (getModel().isRollover()) {
                g2.setColor(baseColor.brighter());
            } else {
                g2.setColor(baseColor);
            }

            g2.fill(new RoundRectangle2D.Float(0, 0, getWidth(), getHeight(), 10, 10));

            if (isEngToInd) {
                if (isPrimary) {
                    g2.setColor(new Color(245, 197, 24, 65));
                    g2.fillPolygon(new int[]{14, 24, 16, 6}, new int[]{0, 0, getHeight(), getHeight()}, 4);
                }
                g2.setColor(GOKAI_GOLD);
                g2.setStroke(new BasicStroke(1.6f));
                g2.draw(new RoundRectangle2D.Float(1, 1, getWidth() - 2, getHeight() - 2, 10, 10));
            } else if (isPrimary) {
                g2.setColor(new Color(255, 255, 255, 55));
                g2.fillPolygon(new int[]{14, 24, 16, 6}, new int[]{0, 0, getHeight(), getHeight()}, 4);
            }

            g2.dispose();
            super.paintComponent(g);
        }
    }

    // --- KUSTOMISASI DROPDOWN JCOMBOBOX ---
    private void kustomisasiComboBox(JComboBox<String> combo) {
        combo.setFont(new Font("SansSerif", Font.BOLD, 13));
        combo.setPreferredSize(new Dimension(185, 44));
        combo.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        combo.setUI(new BasicComboBoxUI() {
            @Override
            protected JButton createArrowButton() {
                JButton arrowBtn = new JButton() {
                    @Override
                    protected void paintComponent(Graphics g) {
                        Graphics2D g2 = (Graphics2D) g.create();
                        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                        if (isEngToInd) {
                            g2.setColor(GOKAI_RED);
                            g2.fillRect(0, 0, getWidth(), getHeight());
                            g2.setColor(GOKAI_GOLD);
                        } else {
                            g2.setColor(TOQ_YELLOW);
                            g2.fillRect(0, 0, getWidth(), getHeight());
                            g2.setColor(TRACK_DARK);
                        }

                        g2.setStroke(new BasicStroke(2.2f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
                        int cx = getWidth() / 2;
                        int cy = getHeight() / 2;
                        g2.drawLine(cx - 4, cy - 2, cx, cy + 3);
                        g2.drawLine(cx, cy + 3, cx + 4, cy - 2);
                        g2.dispose();
                    }
                };
                arrowBtn.setBorder(BorderFactory.createEmptyBorder());
                arrowBtn.setContentAreaFilled(false);
                return arrowBtn;
            }
        });

        combo.setRenderer(new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(JList<?> list, Object value, int index,
                                                          boolean isSelected, boolean cellHasFocus) {
                JLabel lbl = (JLabel) super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
                lbl.setBorder(new EmptyBorder(6, 12, 6, 8));
                if (isEngToInd) {
                    lbl.setBackground(isSelected ? GOKAI_RED : GOKAI_FIELD);
                    lbl.setForeground(isSelected ? GOKAI_GOLD : Color.WHITE);
                } else {
                    lbl.setBackground(isSelected ? TOQ_BLUE : Color.WHITE);
                    lbl.setForeground(isSelected ? Color.WHITE : TRACK_DARK);
                }
                return lbl;
            }
        });
    }
}