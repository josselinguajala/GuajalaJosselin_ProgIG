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
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.locks.ReentrantLock;

    public class GestorDeContactosInterfaz extends JFrame {
    public static void main(String[] args) {
        // Método principal que arranca la interfaz de forma segura en el EDT
        SwingUtilities.invokeLater(() -> {
            new GestorDeContactosInterfaz().setVisible(true);
        });
    }
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel2 = new javax.swing.JPanel();
        jTabbedPane1 = new javax.swing.JTabbedPane();
        jPanel1 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        textField1 = new java.awt.TextField();
        label1 = new java.awt.Label();
        jButton1 = new javax.swing.JButton();
        btnAgregar = new javax.swing.JButton();
        btnEditar = new javax.swing.JButton();
        lblNotificacion = new javax.swing.JLabel();

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 100, Short.MAX_VALUE)
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 100, Short.MAX_VALUE)
        );

        jTabbedPane1.setName("Contactos"); // NOI18N

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 443, Short.MAX_VALUE)
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 210, Short.MAX_VALUE)
        );

        jTabbedPane1.addTab("Estadística", jPanel1);

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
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
        jScrollPane1.setViewportView(jTable1);

        jTabbedPane1.addTab("Contactos", jScrollPane1);

        textField1.setName("TextFilter1"); // NOI18N
        textField1.setText("Buscar");
        textField1.addActionListener(this::textField1ActionPerformed);

        label1.setText("Filtrar");

        jButton1.setText("OK");
        jButton1.addActionListener(this::jButton1ActionPerformed);

        btnAgregar.setText("Agregar Contacto");
        btnAgregar.addActionListener(this::btnAgregarActionPerformed);

        btnEditar.setText("Editar Contacto");

        lblNotificacion.setText("Estado:Listo");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(58, 58, 58)
                .addComponent(btnAgregar)
                .addGap(18, 18, 18)
                .addComponent(lblNotificacion)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(btnEditar)
                .addGap(77, 77, 77))
            .addGroup(layout.createSequentialGroup()
                .addGap(459, 459, 459)
                .addComponent(label1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(22, 22, 22)
                .addComponent(textField1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 70, Short.MAX_VALUE)
                .addComponent(jButton1)
                .addGap(148, 148, 148))
            .addGroup(layout.createSequentialGroup()
                .addGap(137, 137, 137)
                .addComponent(jTabbedPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 443, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(29, 29, 29)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnAgregar)
                    .addComponent(btnEditar)
                    .addComponent(lblNotificacion))
                .addGap(18, 18, 18)
                .addComponent(jTabbedPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 245, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 17, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addComponent(jButton1)
                        .addGap(90, 90, 90))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(textField1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(label1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addContainerGap())))
        );

        jTabbedPane1.getAccessibleContext().setAccessibleName("Contactos");
    }// </editor-fold>//GEN-END:initComponents

    // Variables de concurrencia BIEN UBICADAS dentro de la clase
    private final ExecutorService executorService = Executors.newFixedThreadPool(3);
    private final ReentrantLock bloqueoEdicion = new ReentrantLock();
    private final Object lockArchivoCSV = new Object();
    private SwingWorker<RowFilter<DefaultTableModel, Object>, Integer> workerBusqueda;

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
    }

    private void initComponentsCustom() {
        setTitle("Gestor de Contactos - UPS");
        setSize(800, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Configuración de la tabla principal (jTable2 del form visual)
        modeloTabla = (DefaultTableModel) jTable1.getModel();
        sorter = new TableRowSorter<>(modeloTabla);
        jTable1.setRowSorter(sorter);

        // Evento de búsqueda asíncrona en el textField2
        textField1.addKeyListener(new KeyAdapter() {
            @Override
            public void keyReleased(KeyEvent evt) {
                String texto = textField1.getText();
                buscarContactosConcurrente(texto);
            }
        });
    }
    
      

    // --- MÉTODOS DE CONCURRENCIA ---

    private void mostrarNotificacion(String mensaje, Color colorTexto) {
        SwingUtilities.invokeLater(() -> {
            label1.setForeground(colorTexto);
            label1.setText("Estado: " + mensaje);
        });
        executorService.submit(() -> {
            try {
                Thread.sleep(3500);
                SwingUtilities.invokeLater(() -> label1.setText("Estado: Listo"));
            } catch (InterruptedException ex) {
                Thread.currentThread().interrupt();
            }
        });
    }

    public void validarYGuardarContacto(String nombre, String celular, String email, String codigo) {
        mostrarNotificacion("Validando contacto en segundo plano...", new Color(0, 102, 204));
        executorService.submit(() -> {
            boolean duplicado = false;
            synchronized (modeloTabla) {
                for (int i = 0; i < modeloTabla.getRowCount(); i++) {
                    Object celObj = modeloTabla.getValueAt(i, 1);
                    Object emailObj = modeloTabla.getValueAt(i, 2);
                    if (celObj != null && emailObj != null) {
                        if (emailObj.toString().equalsIgnoreCase(email) || celObj.toString().equals(celular)) {
                            duplicado = true;
                            break;
                        }
                    }
                }
            }
            final boolean existe = duplicado;
            SwingUtilities.invokeLater(() -> {
                if (existe) {
                    mostrarNotificacion("Error: El contacto ya existe.", Color.RED);
                } else {
                    synchronized (modeloTabla) {
                        modeloTabla.addRow(new Object[]{nombre, celular, email, codigo});
                    }
                    mostrarNotificacion("Contacto guardado con éxito.", new Color(0, 128, 0));
                }
            });
        });
    }

    public void editarContactoSeguro(int fila, String nuevoNombre, String nuevoCelular, String nuevoEmail) {
        if (!bloqueoEdicion.tryLock()) {
            mostrarNotificacion("Recurso bloqueado: otro hilo está editando.", Color.ORANGE);
            return;
        }
        executorService.submit(() -> {
            try {
                synchronized (modeloTabla) {
                    modeloTabla.setValueAt(nuevoNombre, fila, 0);
                    modeloTabla.setValueAt(nuevoCelular, fila, 1);
                    modeloTabla.setValueAt(nuevoEmail, fila, 2);
                }
                mostrarNotificacion("Contacto actualizado correctamente.", new Color(0, 128, 0));
            } finally {
                bloqueoEdicion.unlock();
            }
        });
    }

    private void buscarContactosConcurrente(String texto) {
        if (workerBusqueda != null && !workerBusqueda.isDone()) {
            workerBusqueda.cancel(true);
        }
        if (texto.isEmpty() || texto.equals("Buscar")) {
            sorter.setRowFilter(null);
            jProgressBar1.setVisible(false);
            return;
        }
        jProgressBar1.setVisible(true);
        jProgressBar1.setValue(0);

        workerBusqueda = new SwingWorker<>() {
            @Override
            protected RowFilter<DefaultTableModel, Object> doInBackground() throws Exception {
                for (int i = 20; i <= 100; i += 20) {
                    if (isCancelled()) return null;
                    Thread.sleep(15);
                    publish(i);
                }
                return RowFilter.regexFilter("(?i)" + texto);
            }
            @Override
            protected void process(java.util.List<Integer> chunks) {
                jProgressBar1.setValue(chunks.get(chunks.size() - 1));
            }
            @Override
            protected void done() {
                try {
                    if (!isCancelled()) {
                        sorter.setRowFilter(get());
                    }
                } catch (Exception ignored) {
                } finally {
                    jProgressBar1.setVisible(false);
                }
            }
        };
        workerBusqueda.execute();
    }
        // --- EVENTOS DE BOTONES ---
    
   


    private void btnEditarActionPerformed(java.awt.event.ActionEvent evt) {                                        
        int filaSeleccionada = jTable1.getSelectedRow();
        if (filaSeleccionada != -1) {
            int filaModelo = jTable1.convertRowIndexToModel(filaSeleccionada);
            editarContactoSeguro(filaModelo, "Nombre Modificado", "0998887766", "modificado@gmail.com");
        } else {
            mostrarNotificacion("Por favor selecciona un contacto de la tabla.", Color.RED);
        }
    }                                       

                                   
        // TODO add your handling code here                                      

    

    // Código autogenerado por NetBeans (initComponents) se mantiene intacto abajo...
    // <editor-fold defaultstate="collapsed" desc="Generated Code">                          
    // </editor-fold>                        

    // Variables declaration - do not modify                     
    
    // End of variables declaration                   

    private void textField1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_textField1ActionPerformed
       // Declaras el sorter a nivel de clase o dentro del método de inicio

   
    
    
    }//GEN-LAST:event_textField1ActionPerformed

    
    
    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        // TODO add your handling code here
    }//GEN-LAST:event_jButton1ActionPerformed
        // TODO add your handling code here:
        // TODO add your handling code here:

    private void btnAgregarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAgregarActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_btnAgregarActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAgregar;
    private javax.swing.JButton btnEditar;
    private javax.swing.JButton jButton1;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTabbedPane jTabbedPane1;
    private javax.swing.JTable jTable1;
    private java.awt.Label label1;
    private javax.swing.JLabel lblNotificacion;
    private java.awt.TextField textField1;
    // End of variables declaration//GEN-END:variables
    }

