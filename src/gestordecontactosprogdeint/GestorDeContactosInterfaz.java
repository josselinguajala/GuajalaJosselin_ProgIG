/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package gestordecontactosprogdeint;


import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;
import java.awt.*;
import java.awt.event.*;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class GestorDeContactosInterfaz extends JFrame {

    private JTabbedPane tabbedPane;
    private JPanel panelContactos;
    private JPanel panelEstadistica;
    private JTable jTable1;
    private DefaultTableModel modeloTabla;
    private TableRowSorter<DefaultTableModel> sorter;
    private DefaultTableModel modeloEstadisticas;
    private JTextField txtBuscar;
    private JButton btnExportar;
    private JProgressBar jProgressBar1;

    public GestorDeContactosInterfaz() {
        initComponents();
        initComponentsCustom();
        // 1. Crear el panel de estadísticas
        JPanel panelEstadisticas = new JPanel(new BorderLayout(10, 10));
        panelEstadisticas.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JLabel lblTituloEst = new JLabel("Resumen de Actividad por Contacto (Últimos 6 Meses)", SwingConstants.CENTER);
        lblTituloEst.setFont(new Font("Segoe UI", Font.BOLD, 13));
        panelEstadisticas.add(lblTituloEst, BorderLayout.NORTH);

        // 2. Definir columnas y datos de llamadas y mensajes semestrales
        String[] colEst = {"Contacto", "Llamadas Recibidas (6m)", "Mensajes (6m)", "Total Interacciones"};
        Object[][] datosEst = {
            {"Juan Loaiza", 42, 185, 227},
            {"Marimar Lopez", 28, 140, 168},
            {"Gabriel Blanco", 19, 95, 114},
            {"Camilo Benavides", 35, 210, 245},
            {"Hassan Ruiz", 14, 62, 76},
            {"Ana Leal", 51, 310, 361},
            {"Sussy Bayona", 23, 128, 151},
            {"Maria Jose Ortiz", 39, 174, 213}
        };

        DefaultTableModel modeloEstadisticas = new DefaultTableModel(datosEst, colEst) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // Celdas no editables
            }
        };
        jTabbedPane1.setTitleAt(1, "Estadística");
        jTabbedPane1.setComponentAt(1, panelEstadisticas);
   
     
        JTable tablaEstadisticas = new JTable(modeloEstadisticas);
        tablaEstadisticas.setRowSorter(new TableRowSorter<>(modeloEstadisticas));
        panelEstadisticas.add(new JScrollPane(tablaEstadisticas), BorderLayout.CENTER);

        javax.swing.JPanel panelResumenEst = new javax.swing.JPanel(new java.awt.FlowLayout(java.awt.FlowLayout.CENTER, 25, 8));
        panelResumenEst.add(new javax.swing.JLabel("Total Llamadas (6 meses): 251"));
        panelResumenEst.add(new javax.swing.JLabel("Total Mensajes (6 meses): 1,304"));
        panelResumenEst.add(new javax.swing.JLabel("Contacto más activo: Ana Leal (361)"));
        panelEstadistica.add(panelResumenEst, java.awt.BorderLayout.SOUTH);
        // 3. Reemplazar el espacio vacío de la pestaña 2 por este panel de estadísticas
      
    }

    private void initComponentsCustom() {
        setTitle("Gestor de Contactos - UPS");
        setSize(800, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // 1. Configuración del JTabbedPane (Pestañas)
        tabbedPane = new JTabbedPane();
        
        panelContactos = new JPanel(new BorderLayout(10, 10));
        panelContactos.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        panelEstadistica = new JPanel(new BorderLayout());
        panelEstadistica.add(new JLabel("Panel de Estadísticas de Contactos", SwingConstants.CENTER), BorderLayout.CENTER);

        // 2. Configuración de la JTable y el Modelo
        String[] columnas = {"Nombre y Apellido", "Nro. Celular", "Email", "Código"};
        Object[][] datos = {
            {"Juan Loaiza", "0998774512", "juanloaiza12@gmail.com", "J0001"},
            {"Marimar Lopez", "0945226901", "marilo32pez@hotmail.com", "M0001"},
            {"Gabriel Blanco", "0965911643", "gabbyblanco0@outlook.com", "G0001"},
            {"Camilo Benavides", "0966754412", "milobenavi1122@gmail.com", "C0001"},
            {"Hassan Ruiz", "0999954533", "ruizhassian97@hotmail.com", "H0001"},
            {"Ana Leal", "0934346680", "lealana95@hotmail.com", "A0001"},
            {"Sussy Bayona", "0997883654", "sussybabyonaa@gmail.com", "S0001"},
            {"Maria Jose Ortiz", "0966454512", "Majoortiz777@outlook.com", "M0002"}
        };

        modeloTabla = new DefaultTableModel(datos, columnas) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // Celdas no editables directamente
            }
        };

        jTable1 = new JTable(modeloTabla);
        sorter = new TableRowSorter<>(modeloTabla);
        jTable1.setRowSorter(sorter);

        JScrollPane scrollPane = new JScrollPane(jTable1);
        panelContactos.add(scrollPane, BorderLayout.CENTER);

        // 3. Panel Inferior (Filtros, Barra de Progreso y Botón Exportar)
        JPanel panelInferior = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 10));

        txtBuscar = new JTextField(15);
        txtBuscar.setText("Buscar");
        txtBuscar.setForeground(new Color(153, 153, 153));

        // Efecto Placeholder (FocusListener)
        txtBuscar.addFocusListener(new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent evt) {
                if (txtBuscar.getText().equals("Buscar")) {
                    txtBuscar.setText("");
                    txtBuscar.setForeground(Color.BLACK);
                }
            }

            @Override
            public void focusLost(FocusEvent evt) {
                if (txtBuscar.getText().isEmpty()) {
                    txtBuscar.setText("Buscar");
                    txtBuscar.setForeground(new Color(153, 153, 153));
                }
            }
        });

        // Filtrado en tiempo real con animación de la JProgressBar (KeyReleased)
        txtBuscar.addKeyListener(new KeyAdapter() {
            @Override
            public void keyReleased(KeyEvent evt) {
                String texto = txtBuscar.getText();
                if (texto.isEmpty() || texto.equals("Buscar")) {
                    sorter.setRowFilter(null);
                    jProgressBar1.setVisible(false);
                    return;
                }

                jProgressBar1.setVisible(true);
                jProgressBar1.setValue(0);
                sorter.setRowFilter(RowFilter.regexFilter("(?i)" + texto));

                Timer timer = new Timer(15, new ActionListener() {
                    int progreso = 0;
                    @Override
                    public void actionPerformed(ActionEvent e) {
                        progreso += 20;
                        jProgressBar1.setValue(progreso);
                        if (progreso >= 100) {
                            ((Timer) e.getSource()).stop();
                            jProgressBar1.setVisible(false);
                        }
                    }
                });
                timer.start();
            }
        });

        jProgressBar1 = new JProgressBar(0, 100);
        jProgressBar1.setStringPainted(true);
        jProgressBar1.setVisible(false); // Oculta por defecto hasta que se filtre

        btnExportar = new JButton("Exportar a CSV");
        btnExportar.addActionListener(e -> exportarACSV());

        panelInferior.add(new JLabel("Filtrar:"));
        panelInferior.add(txtBuscar);
        panelInferior.add(jProgressBar1);
        panelInferior.add(btnExportar);

        panelContactos.add(panelInferior, BorderLayout.SOUTH);

        // Añadir pestañas al TabbedPane
        tabbedPane.addTab("Contactos", panelContactos);
        tabbedPane.addTab("Estadística", panelEstadistica);

        add(tabbedPane);
    }

    // Funcionalidad avanzada: Exportar contactos visibles o totales de la tabla a CSV
    private void exportarACSV() {
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setDialogTitle("Guardar archivo CSV");
        int userSelection = fileChooser.showSaveDialog(this);

        if (userSelection == JFileChooser.APPROVE_OPTION) {
            File archivoToSave = fileChooser.getSelectedFile();
            if (!archivoToSave.getName().toLowerCase().endsWith(".csv")) {
                archivoToSave = new File(archivoToSave.getAbsolutePath() + ".csv");
            }

            try (FileWriter writer = new FileWriter(archivoToSave)) {
                // Escribir cabeceras
                for (int i = 0; i < modeloTabla.getColumnCount(); i++) {
                    writer.write(modeloTabla.getColumnName(i) + (i == modeloTabla.getColumnCount() - 1 ? "" : ","));
                }
                writer.write("\n");

                // Escribir filas de la tabla (respetando el orden o filtro actual)
                for (int i = 0; i < jTable1.getRowCount(); i++) {
                    for (int j = 0; j < jTable1.getColumnCount(); j++) {
                        writer.write(jTable1.getValueAt(i, j).toString() + (j == jTable1.getColumnCount() - 1 ? "" : ","));
                    }
                    writer.write("\n");
                }
                JOptionPane.showMessageDialog(this, "Contactos exportados correctamente.", "Éxito", JOptionPane.INFORMATION_MESSAGE);
            } catch (IOException ex) {
                JOptionPane.showMessageDialog(this, "Error al exportar: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    public static void main(String[] args) {
        // Ejecución estándar segura en Swing para Ant/NetBeans
        SwingUtilities.invokeLater(() -> {
            new GestorDeContactosInterfaz().setVisible(true);
        });
    }

/**
 *
 * @author Josselin
 */


    /**
     * Creates new form GestorDeContactosInterfaz
     */
 
    

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jTabbedPane1 = new javax.swing.JTabbedPane();
        jPanel1 = new javax.swing.JPanel();
        textField2 = new java.awt.TextField();
        label2 = new java.awt.Label();
        button2 = new java.awt.Button();
        jProgressBar3 = new javax.swing.JProgressBar();
        jScrollPane2 = new javax.swing.JScrollPane();
        jTable2 = new javax.swing.JTable();
        jPanel2 = new javax.swing.JPanel();

        textField2.setText("textField1");

        label2.setText("Filtrar");

        button2.setLabel("button1");
        button2.addActionListener(this::button2ActionPerformed);

        jTable2.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {"Juan Loaiza", "0998774512", "juanloaiza12@gmail.com", "J0001"},
                {"Marimar Lopez", "0945226901", "marilo32pez@hotmail.com", "M0001"},
                {"Gabriel Blanco", "0965911643", "gabbyblanc0@outlook.com", "G0001"},
                {"Camilo Benavides", "0966754412", "milobenavi1122@hotmail.com ", "C0001"},
                {"Hassan Ruiz", "0999954533", "ruizhassian97@gmail.com", "H0001"},
                {"Ana Leal", "0934346680", "lealana95@hotmail.com", "A0001"},
                {"Sussy Bayona", "0997883654", "sussybay0naa@gmail.com", "S0001"},
                {"María Jose Ortiz", "0966454512", "Majoortiz777@outlook.com", "M0002"},
                {null, null, null, null}
            },
            new String [] {
                "Nombre y apellido", "Nro. celular", "Email", "Código"
            }
        ));
        jScrollPane2.setViewportView(jTable2);

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(39, 39, 39)
                .addComponent(label2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(textField2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(19, 19, 19)
                .addComponent(jProgressBar3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(button2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(42, 42, 42))
            .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                    .addContainerGap(30, Short.MAX_VALUE)
                    .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 264, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addContainerGap(118, Short.MAX_VALUE)))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap(189, Short.MAX_VALUE)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(textField2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(label2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(button2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jProgressBar3, javax.swing.GroupLayout.PREFERRED_SIZE, 12, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(14, 14, 14))
            .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                    .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 149, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addContainerGap(68, Short.MAX_VALUE)))
        );

        jTabbedPane1.addTab("Lista de Contactos", jPanel1);

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 227, Short.MAX_VALUE)
        );

        jTabbedPane1.addTab("Estadísticas", jPanel2);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(30, 30, 30)
                .addComponent(jTabbedPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 389, Short.MAX_VALUE)
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(89, 89, 89)
                .addComponent(jTabbedPane1)
                .addGap(61, 61, 61))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void button2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_button2ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_button2ActionPerformed

    
    

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private java.awt.Button button2;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JProgressBar jProgressBar3;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTabbedPane jTabbedPane1;
    private javax.swing.JTable jTable2;
    private java.awt.Label label2;
    private java.awt.TextField textField2;
    // End of variables declaration//GEN-END:variables

}