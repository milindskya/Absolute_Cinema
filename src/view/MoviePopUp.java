/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JDialog.java to edit this template
 */
package view;

/**
 *
 * @author LENOVO
 */
public class MoviePopUp extends javax.swing.JDialog {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(MoviePopUp.class.getName());

    /**
     * Creates new form MoviePopUp
     */
    private controller.MovieController controller;
    private model.Movie movieToEdit;

    public void setController(controller.MovieController controller) {
        this.controller = controller;
    }

    public void setMovieData(model.Movie movie) {
        this.movieToEdit = movie;
        jTextField1.setText(movie.getTitle());
        jComboBox1.setSelectedItem(movie.getGenre());
        jTextField2.setText(String.valueOf(movie.getYear()));
        jTextField3.setText(String.valueOf(movie.getDurationMinutes()));
        jButton1.setText("Update");
    }

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {
        // VALIDATION
        String title = jTextField1.getText().trim();
        String yearStr = jTextField2.getText().trim();
        String durationStr = jTextField3.getText().trim();
        String genre = (String) jComboBox1.getSelectedItem(); 


        if (util.ValidationUtil.isEmptyField(title) || util.ValidationUtil.isEmptyField(yearStr) || util.ValidationUtil.isEmptyField(durationStr)) {
            javax.swing.JOptionPane.showMessageDialog(this, "All fields are required!", "Validation Error", javax.swing.JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (!util.ValidationUtil.isValidNumber(yearStr)) {
            javax.swing.JOptionPane.showMessageDialog(this, "Year must be a number!", "Validation Error", javax.swing.JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        if (!util.ValidationUtil.isValidNumber(durationStr)) {
            javax.swing.JOptionPane.showMessageDialog(this, "Duration must be a number!", "Validation Error", javax.swing.JOptionPane.ERROR_MESSAGE);
            return;
        }

        int year;
        int duration;

        try {
            year = Integer.parseInt(yearStr);
            duration = Integer.parseInt(durationStr);
        } catch (NumberFormatException ex) {
            javax.swing.JOptionPane.showMessageDialog(
                this,
                "Release Year and Duration must be in number.",
                "Validation Error",
                javax.swing.JOptionPane.ERROR_MESSAGE
            );
            return;
        }


        if (!util.ValidationUtil.isValidYear(year)) {
            javax.swing.JOptionPane.showMessageDialog(this, "Year must be between 1900 and 2030!", "Validation Error", javax.swing.JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        if (!util.ValidationUtil.isPositiveInteger(duration)) {
             javax.swing.JOptionPane.showMessageDialog(this, "Duration must be positive!", "Validation Error", javax.swing.JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        // CHECK DUPLICATE TITLE
        String currentId = (movieToEdit != null) ? movieToEdit.getId() : null;
        if (controller.existsDuplicateTitle(title, currentId)) {
            javax.swing.JOptionPane.showMessageDialog(this, "Movie with this title already exists!", "Validation Error", javax.swing.JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (movieToEdit == null) {
            // ADD NEW MOVIE
            // Generate ID
            // Perform Add New Movie
            
            // Generate incremental ID
            String id = controller.generateNextId();
            
            model.Movie newMovie = new model.Movie(id, title, genre, year, duration);
            controller.addMovie(newMovie);
            javax.swing.JOptionPane.showMessageDialog(this, "Movie Added Successfully!");
        } else {
            // UPDATE EXISTING MOVIE
            model.Movie updatedMovie = new model.Movie(movieToEdit.getId(), title, genre, year, duration);
            controller.updateMovie(movieToEdit.getId(), updatedMovie);
            javax.swing.JOptionPane.showMessageDialog(this, "Movie Updated Successfully!");
        }
        
        this.dispose();
    }

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {
        this.dispose();
    }
    // </editor-fold>

    public MoviePopUp(java.awt.Frame parent, boolean modal) {
        super(parent, modal);
        initComponents();
        
        // Add listeners manually since they were missing in the form file
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });
        
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });
    }
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jTextField1 = new javax.swing.JTextField();
        jLabel2 = new javax.swing.JLabel();
        jComboBox1 = new javax.swing.JComboBox<>();
        jLabel3 = new javax.swing.JLabel();
        jTextField2 = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        jTextField3 = new javax.swing.JTextField();
        jButton1 = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        jLabel1.setText("Title:");

        jLabel2.setText("Genre:");

        jComboBox1.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Action", "Animated", "Comedy", "Drama", "Romance", "Sci-fi" }));

        jLabel3.setText("Year Released:");

        jLabel4.setText("Duration:");

        jButton1.setText("Add");

        jButton2.setText("Cancel");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(74, 74, 74)
                        .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jTextField1, javax.swing.GroupLayout.PREFERRED_SIZE, 187, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(30, 30, 30)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel3)
                            .addComponent(jLabel4))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jComboBox1, javax.swing.GroupLayout.PREFERRED_SIZE, 132, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jTextField2, javax.swing.GroupLayout.PREFERRED_SIZE, 77, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jTextField3, javax.swing.GroupLayout.PREFERRED_SIZE, 77, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addContainerGap(125, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 87, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(34, 34, 34)
                .addComponent(jButton2, javax.swing.GroupLayout.PREFERRED_SIZE, 87, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(112, 112, 112))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(65, 65, 65)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jTextField1, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel1))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(jComboBox1, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(jTextField2, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4)
                    .addComponent(jTextField3, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(47, 47, 47)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jButton2, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(49, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>                        

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the dialog */
        java.awt.EventQueue.invokeLater(new Runnable() {
            @Override
            public void run() {
                MoviePopUp dialog = new MoviePopUp(new javax.swing.JFrame(), true);
                dialog.addWindowListener(new java.awt.event.WindowAdapter() {
                    @Override
                    public void windowClosing(java.awt.event.WindowEvent e) {
                        System.exit(0);
                    }
                });
                dialog.setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JComboBox<String> jComboBox1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JTextField jTextField1;
    private javax.swing.JTextField jTextField2;
    private javax.swing.JTextField jTextField3;
    // End of variables declaration//GEN-END:variables
}
