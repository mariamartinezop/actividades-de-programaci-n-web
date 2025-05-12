   package metodo.joptionpane;

import javax.swing.JOptionPane;

public class MetodoJoptionpane {

    public static void main(String[] args) {
        int msg = Integer.parseInt(JOptionPane.showInputDialog(null, "Introduce tu mombre"));
        System.out.println(msg);
    }
}
