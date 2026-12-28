package parte1;
import javax.swing.JFrame;
public class TelaPrincipal extends JFrame {
	public TelaPrincipal() {
	setTitle("Pet shop Amigo Fieal");
	setSize(400,300);
	setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	setLocationRelativeTo(null);
	}
	public static void main(String[] args) {
	    TelaPrincipal tela = new TelaPrincipal();
	    tela.setVisible(true);
	}
}
