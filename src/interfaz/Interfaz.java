package interfaz;

import javax.swing.JOptionPane;
import javax.swing.JPanel;
import modelo.DulcesNDados;
import java.text.SimpleDateFormat;
import javax.swing.JComboBox;
import javax.swing.JSpinner;
import javax.swing.SpinnerDateModel;

public abstract class Interfaz extends JPanel {

    protected DulcesNDados sistema;

    public Interfaz(DulcesNDados sistema) {

        this.sistema = sistema;
    }

    public int leerEntero(String mensaje) {

        int valor = -1;
        boolean valido = false;

        while(!valido) {

            try {

                String texto = JOptionPane.showInputDialog(
                    this,
                    mensaje
                );

                valor = Integer.parseInt(texto);

                valido = true;
            }
            catch(NumberFormatException e) {

                JOptionPane.showMessageDialog(
                    this,
                    "Debe ingresar un numero entero"
                );
            }
        }

        return valor;
    }

    public String leerTexto(String mensaje) {

        return JOptionPane.showInputDialog(
            this,
            mensaje
        );
    }

    public void mostrarMensaje(String mensaje) {

        JOptionPane.showMessageDialog(
            this,
            mensaje
        );
    }
    public Object seleccionarObjeto(String mensaje,Object[] opciones){
	if(opciones==null || opciones.length==0){
		mostrarMensaje("No hay opciones disponibles");
		return null;
    }
	JComboBox<Object> combo=new JComboBox<Object>(opciones);
	int opcion=JOptionPane.showConfirmDialog(this,combo,mensaje,JOptionPane.OK_CANCEL_OPTION);
	if(opcion==JOptionPane.OK_OPTION){
		return combo.getSelectedItem();
    }
	return null;
    }

public String leerFecha(String mensaje){
	SpinnerDateModel modelo=new SpinnerDateModel();
	JSpinner spinner=new JSpinner(modelo);
	JSpinner.DateEditor editor=new JSpinner.DateEditor(spinner,"yyyy-MM-dd");
	spinner.setEditor(editor);
	int opcion=JOptionPane.showConfirmDialog(this,spinner,mensaje,JOptionPane.OK_CANCEL_OPTION);
	if(opcion==JOptionPane.OK_OPTION){
		SimpleDateFormat formato=new SimpleDateFormat("yyyy-MM-dd");
		return formato.format(spinner.getValue());
    }
	return null;
    }
}
