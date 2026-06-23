package gui;

import model.Karta;
import model.Rarita;
import model.Typ;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

public class KartaDialog extends javax.swing.JDialog {
    private JTextField tfNazev = new JTextField(20);
    private JTextField tfMnozstvi = new JTextField(3);
    private JComboBox<Rarita> cbRarita = new JComboBox<>(Rarita.values());
    private JTextField tfMana = new JTextField(10);
    private JComboBox<Typ> cbTyp = new JComboBox<>(Typ.values());
    private JTextField tfEdice = new JTextField(5);
    private JTextField tfCena = new JTextField(10);
    private JTextField tfDatum = new JTextField(9);
    private JButton btOk;
    private JButton btStorno;
    private static final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd.MM.yyyy");

    private boolean ok = false;

    public KartaDialog(Frame owner) {
        super(owner, "Editace karty", true);

        initGui();
    }

    private void initGui() {
        JPanel pnlHorni = new JPanel(new FlowLayout(FlowLayout.CENTER));
        JLabel lblNazev = new JLabel("Nazev:");
        lblNazev.setLabelFor(tfNazev);
        lblNazev.setDisplayedMnemonic('N');
        pnlHorni.add(lblNazev);
        pnlHorni.add(tfNazev);

        JLabel lblRarita = new JLabel("Rarita:");
        lblRarita.setLabelFor(cbRarita);
        lblRarita.setDisplayedMnemonic('R');
        pnlHorni.add(lblRarita);
        pnlHorni.add(cbRarita);

        JLabel lblMnozstvi = new JLabel("Mnozstvi:");
        lblMnozstvi.setLabelFor(tfMnozstvi);
        lblMnozstvi.setDisplayedMnemonic('O');
        pnlHorni.add(lblMnozstvi);
        pnlHorni.add(tfMnozstvi);

        JLabel lblMana = new JLabel("Mana:");
        lblMana.setLabelFor(tfMana);
        lblMana.setDisplayedMnemonic('M');
        pnlHorni.add(lblMana);
        pnlHorni.add(tfMana);

        JLabel lblEdice = new JLabel("Edice:");
        lblEdice.setLabelFor(tfEdice);
        lblEdice.setDisplayedMnemonic('E');
        pnlHorni.add(lblEdice);
        pnlHorni.add(tfEdice);

        JLabel lblCena = new JLabel("Cena:");
        lblCena.setLabelFor(tfCena);
        lblCena.setDisplayedMnemonic('C');
        pnlHorni.add(lblCena);
        pnlHorni.add(tfCena);

        JLabel lblTyp = new JLabel("Typ:");
        lblTyp.setLabelFor(cbTyp);
        lblTyp.setDisplayedMnemonic('T');
        pnlHorni.add(lblTyp);
        pnlHorni.add(cbTyp);

        JLabel lblDatum = new JLabel("Datum pridani:");
        lblDatum.setLabelFor(tfDatum);
        lblDatum.setDisplayedMnemonic('D');
        pnlHorni.add(lblDatum);
        pnlHorni.add(tfDatum);

        add(pnlHorni,BorderLayout.CENTER);

        JPanel pnlButtons = new JPanel(new FlowLayout(FlowLayout.CENTER));

        btOk = new JButton("Ok");
        btStorno = new JButton("Storno");

        pnlButtons.add(btOk);
        pnlButtons.add(btStorno);

        ActionListener al = new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {
                ok = e.getSource() == btOk;
                setVisible(false);
            }
        };

        btOk.addActionListener(al);
        btStorno.addActionListener(al);

        getRootPane().setDefaultButton(btOk);

        add(pnlButtons,BorderLayout.SOUTH);

        pack();
    }

    private void showError(String msg) {
        JOptionPane.showMessageDialog(this, msg, "Chyba", JOptionPane.ERROR_MESSAGE);
    }

    private boolean validujVstupy() {

        if (tfNazev.getText().isBlank()) {
            showError("Název nesmí být prázdný");
            return false;
        }

        try {
            int mnozstvi = Integer.parseInt(tfMnozstvi.getText());
            if (mnozstvi <= 0) {
                showError("Množství musí být > 0");
                return false;
            }
        } catch (NumberFormatException e) {
            showError("Množství musí být číslo");
            return false;
        }

        try {
            double cena = Double.parseDouble(tfCena.getText());
            if (cena < 0) {
                showError("Cena nesmí být záporná");
                return false;
            }
        } catch (NumberFormatException e) {
            showError("Cena musí být číslo");
            return false;
        }

        try {
            LocalDate.parse(tfDatum.getText(), formatter);
        } catch (DateTimeParseException e) {
            showError("Špatný formát data (dd.MM.yyyy)");
            return false;
        }

        return true;
    }

    public Karta vytvorNovouKartu() {
        tfNazev.setText("");
        cbRarita.setSelectedIndex(0);
        tfMnozstvi.setText("1");
        tfMana.setText("1{G}");
        cbTyp.setSelectedIndex(0);
        tfEdice.setText("");
        tfCena.setText("");
        tfDatum.setText(LocalDate.now().format(formatter));
        setVisible(true);
        /**(String nazev, Rarita rarita, double mnozstvi, String mana, Typ typ, String edice, double cena, LocalDate datumPridani)*/
        if (!ok) {
            return null;
        }
        if (!validujVstupy()) {
            return null;
        }
        return new Karta(
                tfNazev.getText(),
                (Rarita) cbRarita.getSelectedItem(),
                Integer.parseInt(tfMnozstvi.getText()),
                tfMana.getText(),
                (Typ) cbTyp.getSelectedItem(),
                tfEdice.getText(),
                Double.parseDouble(tfCena.getText()),
                LocalDate.parse(tfDatum.getText(), formatter)
        );
        }

    public void editujKartu(Karta k) {

        tfNazev.setText(k.getNazev());
        cbRarita.setSelectedIndex(k.getRarita().ordinal());
        tfMnozstvi.setText(String.valueOf(k.getMnozstvi()));
        tfMana.setText(k.getMana());
        cbTyp.setSelectedIndex(k.getTyp().ordinal());
        tfEdice.setText(k.getEdice());
        tfCena.setText(String.valueOf(k.getCena()));
        tfDatum.setText(k.getDatum().format(formatter));

        setVisible(true);

        if (!ok){
            return;
        }
        if (!validujVstupy()) {
            return;
        }

            k.setNazev(tfNazev.getText());
            k.setRarita((Rarita) cbRarita.getSelectedItem());
            k.setMnozstvi(Integer.parseInt(tfMnozstvi.getText()));
            k.setMana(tfMana.getText());
            k.setTyp((Typ) cbTyp.getSelectedItem());
            k.setEdice(tfEdice.getText());
            k.setCena(Double.parseDouble(tfCena.getText()));
            k.setDatum(LocalDate.parse(tfDatum.getText(), formatter));
        }
    }

//    public static void main(String[] args) {
//        KartaDialog dlg = new KartaDialog(null);
//        Karta k = dlg.vytvorNovouKartu();
//        if (k != null) {
//            System.out.printf("Nazev: %s\nRarita:%s\nCena:%s", k.getNazev(),  k.getRarita(),  k.getCena());
//            Karta k2 = dlg.vytvorNovouKartu();
//            if (k2 != null) {
//
//                System.out.printf("Nazev: %s\nRarita:%s\nCena:%s", k2.getNazev(),  k2.getRarita(),  k2.getCena());
//            }
//        }
//    }

