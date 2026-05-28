package Fileanalyzer;

import javax.swing.*;
import java.awt.*;
import java.io.File;
import java.util.HashMap;
import java.util.Map;

public class FileanalizerGui extends JFrame{

    private JTextField txtRuta,txtBusqueda;
    private JTextArea area;
    private JLabel lblTxt,lblJava,lblPdf,lblOtros;

    public FileanalizerGui(){
        setTitle("File Analyzer");
        setSize(850,600);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        initUI();
    }

    private void initUI(){
        JPanel panelPrincipal=new JPanel(new BorderLayout(10,10));
        panelPrincipal.setBorder(BorderFactory.createEmptyBorder(10,10,10,10));
        JPanel izquierda=new JPanel();
        izquierda.setLayout(new BoxLayout(izquierda,BoxLayout.Y_AXIS));
        txtRuta=new JTextField();
        txtBusqueda=new JTextField();
        JButton btnExaminar=new JButton("...");
        JButton btnAnalizar=new JButton("Analizar");
        JButton btnBuscar=new JButton("Buscar");
        JButton btnLimpiar=new JButton("Limpiar");
        btnExaminar.addActionListener(e->seleccionarDirectorio());
        btnAnalizar.addActionListener(e->analizar());
        btnBuscar.addActionListener(e->buscar());
        btnLimpiar.addActionListener(e->limpiar());
        JPanel rutaPanel=new JPanel(new BorderLayout());
        rutaPanel.add(txtRuta,BorderLayout.CENTER);
        rutaPanel.add(btnExaminar,BorderLayout.EAST);
        izquierda.add(new JLabel("Ruta"));
        izquierda.add(rutaPanel);
        izquierda.add(Box.createVerticalStrut(10));
        izquierda.add(new JLabel("Búsqueda"));
        izquierda.add(txtBusqueda);
        izquierda.add(Box.createVerticalStrut(10));
        izquierda.add(btnAnalizar);
        izquierda.add(btnBuscar);
        izquierda.add(btnLimpiar);
        izquierda.add(Box.createVerticalStrut(20));
        JPanel metricas=new JPanel(new GridLayout(2,2,5,5));
        lblTxt=new JLabel("TXT: 0");
        lblJava=new JLabel("JAVA: 0");
        lblPdf=new JLabel("PDF: 0");
        lblOtros=new JLabel("OTROS: 0");
        metricas.add(lblTxt);
        metricas.add(lblJava);
        metricas.add(lblPdf);
        metricas.add(lblOtros);
        izquierda.add(metricas);
        area=new JTextArea();
        area.setEditable(false);
        JScrollPane scroll=new JScrollPane(area);
        panelPrincipal.add(izquierda,BorderLayout.WEST);
        panelPrincipal.add(scroll,BorderLayout.CENTER);
        add(panelPrincipal);
    }

    private void seleccionarDirectorio(){
        JFileChooser chooser=new JFileChooser();
        chooser.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);
        if(chooser.showOpenDialog(this)==JFileChooser.APPROVE_OPTION){
            txtRuta.setText(chooser.getSelectedFile().getAbsolutePath());
        }
    }

    private File validar(){
        String ruta=txtRuta.getText().trim();
        if(ruta.isEmpty()){
            JOptionPane.showMessageDialog(this,"Ingrese una ruta de directorio.");
            return null;
        }
        File dir=new File(ruta);
        if(!dir.exists()){
            JOptionPane.showMessageDialog(this,"La ruta especificada no existe.");
            return null;
        }
        if(!dir.isDirectory()){
            JOptionPane.showMessageDialog(this,"La ruta no corresponde a un directorio válido.");
            return null;
        }
        return dir;
    }

    private void analizar(){
        File dir=validar();
        if(dir==null)return;
        Map<String,Integer> conteo=new HashMap<>();
        conteo.put("txt",0);
        conteo.put("java",0);
        conteo.put("pdf",0);
        conteo.put("otros",0);
        Fileanalyzer.contarPorExtension(dir,conteo);
        lblTxt.setText("TXT: "+conteo.get("txt"));
        lblJava.setText("JAVA: "+conteo.get("java"));
        lblPdf.setText("PDF: "+conteo.get("pdf"));
        lblOtros.setText("OTROS: "+conteo.get("otros"));
        area.setText("Análisis completado.");
    }

    private void buscar(){
        File dir=validar();
        if(dir==null)return;
        String criterio=txtBusqueda.getText().trim();
        if(criterio.isEmpty()){
            JOptionPane.showMessageDialog(this,"Ingrese un criterio de búsqueda.");
            return;
        }
        java.util.List<String> resultados=new java.util.ArrayList<>();
        Fileanalyzer.buscarPorNombre(dir,criterio,resultados);
        area.setText("");
        if(resultados.isEmpty()){
            area.setText("No se encontraron archivos que coincidan con los criterios.");
        }else{
            for(String r:resultados){
                area.append(r+"\n");
            }
        }
    }

    private void limpiar(){
        area.setText("");
        lblTxt.setText("TXT: 0");
        lblJava.setText("JAVA: 0");
        lblPdf.setText("PDF: 0");
        lblOtros.setText("OTROS: 0");
    }

    public static void main(String[] args){
        SwingUtilities.invokeLater(()->{
            new FileanalizerGui().setVisible(true);
        });
    }
}