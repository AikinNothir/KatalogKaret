package gui;

import model.*;

import javax.swing.*;
import javax.swing.filechooser.FileNameExtensionFilter;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.time.format.DateTimeFormatter;
import java.util.EnumSet;
import java.util.List;

public class Knihovna extends JFrame {
    private JTable table;
    private DefaultTableModel tableModel;

    private static final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd.MM.yyyy");

    private KolekceImpl kolekce = new KolekceImpl();
    private PersistenceManager pm = new CsvPersistenceManager("data.csv");
    private File aktualniSoubor;

    /**Checkboxy rarit*/
    private final JCheckBox cbCommon = new JCheckBox("COMMON");
    private final JCheckBox cbUncommon = new JCheckBox("UNCOMMON");
    private final JCheckBox cbRare = new JCheckBox("RARE");
    private final JCheckBox cbMythic = new JCheckBox("MYTHIC");
    /**Checkboxy typu*/
    private final JCheckBox cbArtifact = new JCheckBox("ARTIFACT");
    private final JCheckBox cbBattle = new JCheckBox("BATTLE");
    private final JCheckBox cbCreature = new JCheckBox("CREATURE");
    private final JCheckBox cbEnchantment = new JCheckBox("ENCHANTMENT");
    private final JCheckBox cbInstant = new JCheckBox("INSTANT");
    private final JCheckBox cbLand = new JCheckBox("LAND");
    private final JCheckBox cbPlaneswalker = new JCheckBox("PLANESWALKER");
    private final JCheckBox cbSorcery = new JCheckBox("SORCERY");

    public Knihovna() {
        super("Knihovna Kolekci");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        initGui();
    }

    private void initGui() {
        createToolbar();
        filtrPanel();

        tableModel = new DefaultTableModel(
                new Object[]{"Název", "Rarita", "Počet", "Mana", "Typ", "Edice", "Cena", "Datum"}, 0
        );

                table = new JTable(tableModel);
        add(new JScrollPane(table), BorderLayout.CENTER);
        table.setAutoCreateRowSorter(true);

        pack();
    }

    private void createToolbar() {
        JToolBar tb = new JToolBar(JToolBar.HORIZONTAL);
        add(tb, BorderLayout.NORTH);

        JButton btPridej = new JButton("Nova karta");
        JButton btEdituj = new JButton("Edituj kartu");
        JButton btVyhledej = new JButton("Vyhledej kartu");
        JButton btSmaz = new JButton("Smaž kartu");
        JButton btVypis = new JButton("Vypis karty");
        JButton btPocet = new JButton("Pocet karet");
        JButton btCena = new JButton("Celkova cena");
        JButton btUlozit = new JButton("Ulozit");
        JButton btUlozitJako = new JButton("Ulozit jako...");
        JButton btNacist = new JButton("Nacti karty");


        btPridej.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e)  {
                novaKarta();
                vypisKarty();
            }
        });
        btVypis.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e)  {
                vypisKarty();
            }
        });
        btVyhledej.addActionListener(e -> vyhledej());
        btUlozit.addActionListener(e -> ulozit());
        btUlozitJako.addActionListener(e -> ulozitJako());
        btNacist.addActionListener(e -> nacist());
        btSmaz.addActionListener(e -> smaz());
        btPocet.addActionListener(e -> pocet());
        btCena.addActionListener(e -> cena());
        btEdituj.addActionListener(e -> editujKartu());


        /**tlacitka toolboxu*/
        tb.add(btPridej);
        tb.add(btEdituj);
        tb.add(btVyhledej);
        tb.add(btSmaz);
        tb.addSeparator();
        tb.add(btPocet);
        tb.add(btCena);
        tb.addSeparator();
        tb.add(btUlozit);
        tb.add(btUlozitJako);
        tb.add(btNacist);
    }

    private void smaz() {


        int viewRow = table.getSelectedRow();

        if (viewRow == -1) {
            JOptionPane.showMessageDialog(this, "Vyber řádek!");
            return;
        }

        int modelRow = table.convertRowIndexToModel(viewRow);

        kolekce.getKarty().remove(modelRow);

        vypisKarty();
    }

    private void vyhledej() {


        String hledany = JOptionPane.showInputDialog(
                this,
                "Zadej název karty:"
        );

        if (hledany == null || hledany.isBlank()) {
            return;
        }

        tableModel.setRowCount(0);

        for (Karta k : kolekce.getKarty()) {

            if (k.getNazev().toLowerCase().contains(hledany.toLowerCase())) {

                tableModel.addRow(new Object[]{
                        k.getNazev(),
                        k.getRarita(),
                        k.getMnozstvi(),
                        k.getMana(),
                        k.getTyp(),
                        k.getEdice(),
                        k.getCena(),
                        k.getDatum().format(formatter)
                });
            }
        }
    }

    private void filtrPanel() {
        JPanel p = new JPanel();
        p.setLayout(new BoxLayout(p, BoxLayout.Y_AXIS));


        JButton btFiltrujRaritu = new JButton("Filtruj podle rarity");
        JButton btFiltrujTyp = new JButton("Filtruj podle typu");

        btFiltrujRaritu.addActionListener(e -> filtrujRaritu());
        btFiltrujTyp.addActionListener(e -> filtrujTyp());
        p.add(cbCommon);
        p.add(cbUncommon);
        p.add(cbRare);
        p.add(cbMythic);
        p.add(btFiltrujRaritu);
        p.add(cbArtifact);
        p.add(cbBattle);
        p.add(cbCreature);
        p.add(cbEnchantment);
        p.add(cbInstant);
        p.add(cbLand);
        p.add(cbPlaneswalker);
        p.add(cbSorcery);
        p.add(btFiltrujTyp);
        add(p, BorderLayout.WEST);
    }

    private void filtrujTyp() {

        EnumSet<Typ> typy = EnumSet.noneOf(Typ.class);

        if (cbArtifact.isSelected()) typy.add(Typ.ARTIFACT);
        if (cbBattle.isSelected()) typy.add(Typ.BATTLE);
        if (cbCreature.isSelected()) typy.add(Typ.CREATURE);
        if (cbEnchantment.isSelected()) typy.add(Typ.ENCHANTMENT);
        if (cbInstant.isSelected()) typy.add(Typ.INSTANT);
        if (cbLand.isSelected()) typy.add(Typ.LAND);
        if (cbPlaneswalker.isSelected()) typy.add(Typ.PLANESWALKER);
        if (cbSorcery.isSelected()) typy.add(Typ.SORCERY);

        List<Karta> vysledek;

        if (typy.isEmpty()) {
            vysledek = kolekce.getKarty();
        } else {
            vysledek = kolekce.filtrujPodleTypu(typy);
        }

        tableModel.setRowCount(0);

        for (Karta k : vysledek) {
            tableModel.addRow(new Object[]{
                    k.getNazev(),
                    k.getRarita(),
                    k.getMnozstvi(),
                    k.getMana(),
                    k.getTyp(),
                    k.getEdice(),
                    k.getCena(),
                    k.getDatum().format(formatter)
            });
        }
    }

    private void filtrujRaritu() {

        EnumSet<Rarita> rarity = EnumSet.noneOf(Rarita.class);

        if (cbCommon.isSelected()) rarity.add(Rarita.COMMON);
        if (cbUncommon.isSelected()) rarity.add(Rarita.UNCOMMON);
        if (cbRare.isSelected()) rarity.add(Rarita.RARE);
        if (cbMythic.isSelected()) rarity.add(Rarita.MYTHIC);

        List<Karta> vysledek;

        if (rarity.isEmpty()) {
            vysledek = kolekce.getKarty();
        } else {
            vysledek = kolekce.filtrujPodleRarity(rarity);
        }

        tableModel.setRowCount(0);

        for (Karta k : vysledek) {
            tableModel.addRow(new Object[]{
                    k.getNazev(),
                    k.getRarita(),
                    k.getMnozstvi(),
                    k.getMana(),
                    k.getTyp(),
                    k.getEdice(),
                    k.getCena(),
                    k.getDatum().format(formatter)
            });
        }
    }

    private void cena() {
        JOptionPane.showMessageDialog(this,"Celkova cena balicku je:" + kolekce.getCelkovaCena() + "\n");
    }

    private void pocet() {
        JOptionPane.showMessageDialog(this, "Pocet karet:" + kolekce.getPocetKaret() + "\n");
    }

    private void nacist() {

        JFileChooser fc = new JFileChooser();

        FileNameExtensionFilter filter =
                new FileNameExtensionFilter(
                        "CSV soubory (*.csv)",
                        "csv"
                );

        fc.setFileFilter(filter);
        if (fc.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {

            String fileName = fc.getSelectedFile().getAbsolutePath();

            try {
                PersistenceManager pm =
                        new CsvPersistenceManager(fileName);

                kolekce = (KolekceImpl) pm.nactiVse();

                vypisKarty();

            } catch (PersistenceException e) {
                JOptionPane.showMessageDialog(
                        this,
                        e.getMessage(),
                        "Chyba",
                        JOptionPane.ERROR_MESSAGE
                );
            }
        }
    }

    private void ulozit() {

        if (aktualniSoubor == null) {
            ulozitJako();
            return;
        }

        try {
            PersistenceManager pm = new CsvPersistenceManager(aktualniSoubor.getAbsolutePath());
            pm.ulozVse(kolekce);
            JOptionPane.showMessageDialog(this,"Data ulozena");

        } catch (PersistenceException e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }

    }

    private void ulozitJako() {

        JFileChooser fc = new JFileChooser();

        FileNameExtensionFilter filter =
                new FileNameExtensionFilter(
                        "CSV soubory (*.csv)",
                        "csv"
                );

        fc.setFileFilter(filter);

        if (fc.showSaveDialog(this) == JFileChooser.APPROVE_OPTION) {

            aktualniSoubor = fc.getSelectedFile();

            try {
                PersistenceManager pm =
                        new CsvPersistenceManager(aktualniSoubor.getAbsolutePath());

                pm.ulozVse(kolekce);
                JOptionPane.showMessageDialog(this,"Data ulozena");

            } catch (PersistenceException e) {
                JOptionPane.showMessageDialog(
                        this,
                        e.getMessage(),
                        "Chyba",
                        JOptionPane.ERROR_MESSAGE
                );
            }
        }
    }

    private void editujKartu() {

        int row = table.getSelectedRow();

        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Vyber řádek!");
            return;
        }
        int modelRow = table.convertRowIndexToModel(row);

        Karta k = kolekce.getKarty().get(modelRow);

        KartaDialog dlg = new KartaDialog(this);
        dlg.editujKartu(k);

        vypisKarty();
    }

    private void novaKarta() {
        KartaDialog dlg = new KartaDialog(Knihovna.this);
        Karta k = dlg.vytvorNovouKartu();
        if (k != null) {
            kolekce.pridatKartu(k);
        }
    }

    private void vypisKarty() {

        tableModel.setRowCount(0);

        for (Karta k : kolekce.getKarty()) {

            tableModel.addRow(new Object[]{
                    k.getNazev(),
                    k.getRarita(),
                    k.getMnozstvi(),
                    k.getMana(),
                    k.getTyp(),
                    k.getEdice(),
                    k.getCena(),
                    k.getDatum().format(formatter)
            });
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                new Knihovna().setVisible(true);
            }
        });
    }
}
