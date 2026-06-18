/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package instancia.evaluativa.pkg2;

/**
 *
 * @author djere
 */
public class NewJFrame extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(NewJFrame.class.getName());

    /**
     * Creates new form NewJFrame
     */
    public NewJFrame() {
        initComponents();
    }

   private Controlador controlador = new Controlador();
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        JTabbedPane = new javax.swing.JTabbedPane();
        FrmMenuPrincipal = new javax.swing.JPanel();
        BtnSalir = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        BtnRegistrarAsistenciaFRM = new javax.swing.JButton();
        BtnVerPerfilFRM = new javax.swing.JButton();
        BtnRegistrarCalificacionFRM = new javax.swing.JButton();
        BtnVerReporteFRM = new javax.swing.JButton();
        BtnGestionMateriasFRM = new javax.swing.JButton();
        FrmVerPerfil = new javax.swing.JPanel();
        BtnSalir1 = new javax.swing.JButton();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        LblNombre = new javax.swing.JLabel();
        LblDni = new javax.swing.JLabel();
        LblCarrera = new javax.swing.JLabel();
        LblAnioDeIngreso = new javax.swing.JLabel();
        LblMaterias = new javax.swing.JLabel();
        GrupoGestionMaterias = new javax.swing.JPanel();
        jTabbedPane1 = new javax.swing.JTabbedPane();
        FrmGestionMaterias = new javax.swing.JPanel();
        BtnSalir2 = new javax.swing.JButton();
        jLabel8 = new javax.swing.JLabel();
        BtnVerPerfil3 = new javax.swing.JButton();
        BtnVerPerfil5 = new javax.swing.JButton();
        BtnVerPerfil6 = new javax.swing.JButton();
        BtnVerPerfil7 = new javax.swing.JButton();
        FrmInscribirseMateria = new javax.swing.JPanel();
        BtnSalir3 = new javax.swing.JButton();
        jLabel9 = new javax.swing.JLabel();
        jLabel13 = new javax.swing.JLabel();
        CmbMaterias = new javax.swing.JComboBox<>();
        jLabel14 = new javax.swing.JLabel();
        LblCodigo = new javax.swing.JLabel();
        jLabel15 = new javax.swing.JLabel();
        CmbAnio = new javax.swing.JComboBox<>();
        jLabel16 = new javax.swing.JLabel();
        jLabel17 = new javax.swing.JLabel();
        OptPrimerCuatrimestre = new javax.swing.JRadioButton();
        OptSegundoCuatrimestre = new javax.swing.JRadioButton();
        OptAnual = new javax.swing.JRadioButton();
        BtnRegistrarMateria = new javax.swing.JButton();
        FrmLisadoDeMateriasInscriptas = new javax.swing.JPanel();
        BtnSalir4 = new javax.swing.JButton();
        jLabel10 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        LstCodigoMateria = new javax.swing.JList<>();
        jLabel18 = new javax.swing.JLabel();
        jLabel19 = new javax.swing.JLabel();
        jLabel20 = new javax.swing.JLabel();
        jScrollPane2 = new javax.swing.JScrollPane();
        LstMateriasEsteCuatrimestre = new javax.swing.JList<>();
        jLabel21 = new javax.swing.JLabel();
        jScrollPane3 = new javax.swing.JScrollPane();
        LstCodigoEsteCuatrimestre = new javax.swing.JList<>();
        jScrollPane4 = new javax.swing.JScrollPane();
        LstMaterias = new javax.swing.JList<>();
        jLabel22 = new javax.swing.JLabel();
        jLabel23 = new javax.swing.JLabel();
        BtnRecargarMateriasInscriptas = new javax.swing.JButton();
        FrmDarDeBajaAUnaMateria = new javax.swing.JPanel();
        BtnSalir5 = new javax.swing.JButton();
        jLabel11 = new javax.swing.JLabel();
        jLabel24 = new javax.swing.JLabel();
        jLabel25 = new javax.swing.JLabel();
        CmbNombreMateriaDarDeBaja = new javax.swing.JComboBox<>();
        LblCodigoMateriaDarDeBaja = new javax.swing.JLabel();
        BtnDarDeBajaMateria = new javax.swing.JButton();
        FrmBuscarMateriaNombreOCodigo = new javax.swing.JPanel();
        BtnSalir6 = new javax.swing.JButton();
        jLabel12 = new javax.swing.JLabel();
        jLabel26 = new javax.swing.JLabel();
        CmbBuscadorMaterias = new javax.swing.JComboBox<>();
        BtnBuscarMateria = new javax.swing.JButton();
        jScrollPane5 = new javax.swing.JScrollPane();
        LstCodigoBuscarMateria = new javax.swing.JList<>();
        jScrollPane6 = new javax.swing.JScrollPane();
        LstNombreBuscarMateria = new javax.swing.JList<>();
        jLabel27 = new javax.swing.JLabel();
        jLabel28 = new javax.swing.JLabel();
        FrmRegistrarAsistencia = new javax.swing.JPanel();
        BtnSalir7 = new javax.swing.JButton();
        jLabel29 = new javax.swing.JLabel();
        jLabel30 = new javax.swing.JLabel();
        CmbRegistrarAsistenciaMaterias = new javax.swing.JComboBox<>();
        jButton1 = new javax.swing.JButton();
        jLabel31 = new javax.swing.JLabel();
        jLabel32 = new javax.swing.JLabel();
        OptPresente = new javax.swing.JRadioButton();
        OptAusente = new javax.swing.JRadioButton();
        LblNombreMateriaAsistencia = new javax.swing.JLabel();
        LblCodigoMateriaAsistencia = new javax.swing.JLabel();
        BtnRegistrarAsistencia = new javax.swing.JButton();
        FrmRegistrarCalificacion = new javax.swing.JPanel();
        jLabel33 = new javax.swing.JLabel();
        BtnSalir8 = new javax.swing.JButton();
        BtnBuscarMateriasCalificacion = new javax.swing.JButton();
        CmbRegistrarCalificacion = new javax.swing.JComboBox<>();
        jLabel34 = new javax.swing.JLabel();
        jLabel35 = new javax.swing.JLabel();
        LblCodigoDeMateriaCalificacion = new javax.swing.JLabel();
        jLabel36 = new javax.swing.JLabel();
        LblNombreDeMateriaCalifiacion = new javax.swing.JLabel();
        BtnRegistrarCalificacion = new javax.swing.JButton();
        jLabel37 = new javax.swing.JLabel();
        SelectorNumeroNota = new java.awt.Choice();
        FrmVerReportes = new javax.swing.JPanel();
        jTabbedPane2 = new javax.swing.JTabbedPane();
        FrmReportes = new javax.swing.JPanel();
        BtnSalir9 = new javax.swing.JButton();
        jLabel38 = new javax.swing.JLabel();
        BtnSituacionGeneral = new javax.swing.JButton();
        BtnMateriasEnRiesgo = new javax.swing.JButton();
        BtnMateriasAprobadas = new javax.swing.JButton();
        FrmSituacionGeneral = new javax.swing.JPanel();
        jLabel39 = new javax.swing.JLabel();
        jLabel40 = new javax.swing.JLabel();
        BtnSalir13 = new javax.swing.JButton();
        jLabel42 = new javax.swing.JLabel();
        jLabel43 = new javax.swing.JLabel();
        jLabel44 = new javax.swing.JLabel();
        jLabel55 = new javax.swing.JLabel();
        jScrollPane7 = new javax.swing.JScrollPane();
        LstMateriasSituacionGeneral = new javax.swing.JList<>();
        jScrollPane12 = new javax.swing.JScrollPane();
        LstCondicionGeneral = new javax.swing.JList<>();
        jScrollPane13 = new javax.swing.JScrollPane();
        LstPromedioGeneral = new javax.swing.JList<>();
        jScrollPane14 = new javax.swing.JScrollPane();
        LstEstadoGeneral = new javax.swing.JList<>();
        jScrollPane15 = new javax.swing.JScrollPane();
        LstAsistenciaGeneral = new javax.swing.JList<>();
        BtnRecargarSituacionGeneral = new javax.swing.JButton();
        FrmMateriasEnRiesgo = new javax.swing.JPanel();
        BtnSalir11 = new javax.swing.JButton();
        jLabel45 = new javax.swing.JLabel();
        jScrollPane8 = new javax.swing.JScrollPane();
        LstNombreMateriasEnRiesgo = new javax.swing.JList<>();
        jScrollPane9 = new javax.swing.JScrollPane();
        LstCodigoMateriasEnRiesgo = new javax.swing.JList<>();
        BtnRecargarMateriasEnRiesgo = new javax.swing.JButton();
        jLabel56 = new javax.swing.JLabel();
        jLabel57 = new javax.swing.JLabel();
        FrmMateriasAprobadas = new javax.swing.JPanel();
        BtnSalir12 = new javax.swing.JButton();
        jScrollPane10 = new javax.swing.JScrollPane();
        LstNombreMateriasAprobadas = new javax.swing.JList<>();
        BtnRecargarMateriasEnRiesgo1 = new javax.swing.JButton();
        jLabel58 = new javax.swing.JLabel();
        jLabel59 = new javax.swing.JLabel();
        jScrollPane11 = new javax.swing.JScrollPane();
        LstCodigoMateriasAprobadas = new javax.swing.JList<>();
        jLabel46 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        FrmMenuPrincipal.setToolTipText("Menu Principal");
        FrmMenuPrincipal.setName(""); // NOI18N

        BtnSalir.setText("Salir");

        jLabel1.setFont(new java.awt.Font("Segoe UI", 0, 36)); // NOI18N
        jLabel1.setText("Menu Principal");

        BtnRegistrarAsistenciaFRM.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        BtnRegistrarAsistenciaFRM.setText("Registrar Asistencia");
        BtnRegistrarAsistenciaFRM.addActionListener(this::BtnRegistrarAsistenciaFRMActionPerformed);

        BtnVerPerfilFRM.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        BtnVerPerfilFRM.setText("Ver Perfil");
        BtnVerPerfilFRM.addActionListener(this::BtnVerPerfilFRMActionPerformed);

        BtnRegistrarCalificacionFRM.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        BtnRegistrarCalificacionFRM.setText("Registrar Calificacion");
        BtnRegistrarCalificacionFRM.addActionListener(this::BtnRegistrarCalificacionFRMActionPerformed);

        BtnVerReporteFRM.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        BtnVerReporteFRM.setText("Ver Reportes");
        BtnVerReporteFRM.addActionListener(this::BtnVerReporteFRMActionPerformed);

        BtnGestionMateriasFRM.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        BtnGestionMateriasFRM.setText("Gestion Materias");
        BtnGestionMateriasFRM.addActionListener(this::BtnGestionMateriasFRMActionPerformed);

        javax.swing.GroupLayout FrmMenuPrincipalLayout = new javax.swing.GroupLayout(FrmMenuPrincipal);
        FrmMenuPrincipal.setLayout(FrmMenuPrincipalLayout);
        FrmMenuPrincipalLayout.setHorizontalGroup(
            FrmMenuPrincipalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, FrmMenuPrincipalLayout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel1)
                .addGap(232, 232, 232)
                .addComponent(BtnSalir, javax.swing.GroupLayout.PREFERRED_SIZE, 129, javax.swing.GroupLayout.PREFERRED_SIZE))
            .addGroup(FrmMenuPrincipalLayout.createSequentialGroup()
                .addGap(193, 193, 193)
                .addGroup(FrmMenuPrincipalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(BtnVerPerfilFRM, javax.swing.GroupLayout.PREFERRED_SIZE, 247, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(BtnRegistrarAsistenciaFRM, javax.swing.GroupLayout.PREFERRED_SIZE, 247, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(BtnGestionMateriasFRM, javax.swing.GroupLayout.PREFERRED_SIZE, 247, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(59, 59, 59)
                .addGroup(FrmMenuPrincipalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(BtnRegistrarCalificacionFRM, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(BtnVerReporteFRM, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap(167, Short.MAX_VALUE))
        );
        FrmMenuPrincipalLayout.setVerticalGroup(
            FrmMenuPrincipalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(FrmMenuPrincipalLayout.createSequentialGroup()
                .addGroup(FrmMenuPrincipalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(FrmMenuPrincipalLayout.createSequentialGroup()
                        .addComponent(jLabel1)
                        .addGap(61, 61, 61)
                        .addComponent(BtnVerPerfilFRM, javax.swing.GroupLayout.PREFERRED_SIZE, 81, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(63, 63, 63)
                        .addComponent(BtnGestionMateriasFRM, javax.swing.GroupLayout.PREFERRED_SIZE, 81, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(FrmMenuPrincipalLayout.createSequentialGroup()
                        .addComponent(BtnSalir, javax.swing.GroupLayout.PREFERRED_SIZE, 64, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(112, 112, 112)
                        .addComponent(BtnRegistrarCalificacionFRM, javax.swing.GroupLayout.PREFERRED_SIZE, 81, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGroup(FrmMenuPrincipalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(FrmMenuPrincipalLayout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(BtnVerReporteFRM, javax.swing.GroupLayout.PREFERRED_SIZE, 81, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(160, 160, 160))
                    .addGroup(FrmMenuPrincipalLayout.createSequentialGroup()
                        .addGap(78, 78, 78)
                        .addComponent(BtnRegistrarAsistenciaFRM, javax.swing.GroupLayout.PREFERRED_SIZE, 81, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
        );

        JTabbedPane.addTab("Menu Principal", FrmMenuPrincipal);

        BtnSalir1.setText("Salir");
        BtnSalir1.addActionListener(this::BtnSalir1ActionPerformed);

        jLabel2.setFont(new java.awt.Font("Segoe UI", 0, 36)); // NOI18N
        jLabel2.setText("Ver Perfil");

        jLabel3.setFont(new java.awt.Font("Segoe UI", 0, 36)); // NOI18N
        jLabel3.setText("DNI:");

        jLabel4.setFont(new java.awt.Font("Segoe UI", 0, 36)); // NOI18N
        jLabel4.setText("Carrera:");

        jLabel5.setFont(new java.awt.Font("Segoe UI", 0, 36)); // NOI18N
        jLabel5.setText("Materias Inscriptas:");

        jLabel6.setFont(new java.awt.Font("Segoe UI", 0, 36)); // NOI18N
        jLabel6.setText("Nombre:");

        jLabel7.setFont(new java.awt.Font("Segoe UI", 0, 36)); // NOI18N
        jLabel7.setText("Año de Ingreso:");

        LblNombre.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        LblNombre.setText("...");

        LblDni.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        LblDni.setText("...");

        LblCarrera.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        LblCarrera.setText("...");

        LblAnioDeIngreso.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        LblAnioDeIngreso.setText("...");

        LblMaterias.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        LblMaterias.setText("...");

        javax.swing.GroupLayout FrmVerPerfilLayout = new javax.swing.GroupLayout(FrmVerPerfil);
        FrmVerPerfil.setLayout(FrmVerPerfilLayout);
        FrmVerPerfilLayout.setHorizontalGroup(
            FrmVerPerfilLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(FrmVerPerfilLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(FrmVerPerfilLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, FrmVerPerfilLayout.createSequentialGroup()
                        .addGap(0, 383, Short.MAX_VALUE)
                        .addComponent(jLabel2)
                        .addGap(254, 254, 254)
                        .addComponent(BtnSalir1, javax.swing.GroupLayout.PREFERRED_SIZE, 129, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(FrmVerPerfilLayout.createSequentialGroup()
                        .addGroup(FrmVerPerfilLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addGroup(FrmVerPerfilLayout.createSequentialGroup()
                                .addComponent(jLabel4)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(LblCarrera, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(FrmVerPerfilLayout.createSequentialGroup()
                                .addComponent(jLabel5)
                                .addGap(18, 18, 18)
                                .addComponent(LblMaterias, javax.swing.GroupLayout.PREFERRED_SIZE, 149, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(FrmVerPerfilLayout.createSequentialGroup()
                                .addComponent(jLabel7)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(LblAnioDeIngreso, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                            .addGroup(FrmVerPerfilLayout.createSequentialGroup()
                                .addComponent(jLabel6)
                                .addGap(18, 18, 18)
                                .addComponent(LblNombre, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                            .addGroup(FrmVerPerfilLayout.createSequentialGroup()
                                .addComponent(jLabel3)
                                .addGap(18, 18, 18)
                                .addComponent(LblDni, javax.swing.GroupLayout.PREFERRED_SIZE, 185, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGap(0, 0, Short.MAX_VALUE))))
        );
        FrmVerPerfilLayout.setVerticalGroup(
            FrmVerPerfilLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(FrmVerPerfilLayout.createSequentialGroup()
                .addComponent(BtnSalir1, javax.swing.GroupLayout.PREFERRED_SIZE, 64, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
            .addGroup(FrmVerPerfilLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel2)
                .addGap(62, 62, 62)
                .addGroup(FrmVerPerfilLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel6)
                    .addComponent(LblNombre))
                .addGap(18, 18, 18)
                .addGroup(FrmVerPerfilLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(LblDni))
                .addGap(18, 18, 18)
                .addGroup(FrmVerPerfilLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 48, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(LblCarrera))
                .addGap(18, 18, 18)
                .addGroup(FrmVerPerfilLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel7)
                    .addComponent(LblAnioDeIngreso))
                .addGap(18, 18, 18)
                .addGroup(FrmVerPerfilLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel5)
                    .addComponent(LblMaterias))
                .addContainerGap(153, Short.MAX_VALUE))
        );

        JTabbedPane.addTab("Ver Perfil", FrmVerPerfil);

        BtnSalir2.setText("Salir");

        jLabel8.setFont(new java.awt.Font("Segoe UI", 0, 36)); // NOI18N
        jLabel8.setText("Gestion Materias");

        BtnVerPerfil3.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        BtnVerPerfil3.setText("Inscribirse A una Materia");
        BtnVerPerfil3.addActionListener(this::BtnVerPerfil3ActionPerformed);

        BtnVerPerfil5.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        BtnVerPerfil5.setText("Listado de Materias Inscriptas");
        BtnVerPerfil5.addActionListener(this::BtnVerPerfil5ActionPerformed);

        BtnVerPerfil6.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        BtnVerPerfil6.setText("Buscar Materia Por Nombre o Numero");
        BtnVerPerfil6.addActionListener(this::BtnVerPerfil6ActionPerformed);

        BtnVerPerfil7.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        BtnVerPerfil7.setText("Dar de baja una Materia");
        BtnVerPerfil7.addActionListener(this::BtnVerPerfil7ActionPerformed);

        javax.swing.GroupLayout FrmGestionMateriasLayout = new javax.swing.GroupLayout(FrmGestionMaterias);
        FrmGestionMaterias.setLayout(FrmGestionMateriasLayout);
        FrmGestionMateriasLayout.setHorizontalGroup(
            FrmGestionMateriasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(FrmGestionMateriasLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(FrmGestionMateriasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, FrmGestionMateriasLayout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addComponent(jLabel8)
                        .addGap(247, 247, 247)
                        .addComponent(BtnSalir2, javax.swing.GroupLayout.PREFERRED_SIZE, 129, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(FrmGestionMateriasLayout.createSequentialGroup()
                        .addGroup(FrmGestionMateriasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addGroup(FrmGestionMateriasLayout.createSequentialGroup()
                                .addComponent(BtnVerPerfil7, javax.swing.GroupLayout.PREFERRED_SIZE, 338, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(BtnVerPerfil6, javax.swing.GroupLayout.PREFERRED_SIZE, 338, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(FrmGestionMateriasLayout.createSequentialGroup()
                                .addComponent(BtnVerPerfil3, javax.swing.GroupLayout.PREFERRED_SIZE, 338, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(99, 99, 99)
                                .addComponent(BtnVerPerfil5, javax.swing.GroupLayout.PREFERRED_SIZE, 338, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGap(0, 130, Short.MAX_VALUE)))
                .addContainerGap())
        );
        FrmGestionMateriasLayout.setVerticalGroup(
            FrmGestionMateriasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(FrmGestionMateriasLayout.createSequentialGroup()
                .addGroup(FrmGestionMateriasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(BtnSalir2, javax.swing.GroupLayout.PREFERRED_SIZE, 64, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(FrmGestionMateriasLayout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jLabel8)
                        .addGap(50, 50, 50)
                        .addGroup(FrmGestionMateriasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(BtnVerPerfil3, javax.swing.GroupLayout.PREFERRED_SIZE, 101, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(BtnVerPerfil5, javax.swing.GroupLayout.PREFERRED_SIZE, 101, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addGap(90, 90, 90)
                .addGroup(FrmGestionMateriasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(BtnVerPerfil6, javax.swing.GroupLayout.PREFERRED_SIZE, 101, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(BtnVerPerfil7, javax.swing.GroupLayout.PREFERRED_SIZE, 101, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jTabbedPane1.addTab("Gestion Materias", FrmGestionMaterias);

        BtnSalir3.setText("Salir");

        jLabel9.setFont(new java.awt.Font("Segoe UI", 0, 36)); // NOI18N
        jLabel9.setText("Inscribirse a una Materia");

        jLabel13.setFont(new java.awt.Font("Segoe UI", 0, 36)); // NOI18N
        jLabel13.setText("Codigo de Materia:");

        CmbMaterias.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        jLabel14.setFont(new java.awt.Font("Segoe UI", 0, 36)); // NOI18N
        jLabel14.setText("Nombre de la Materia:");

        LblCodigo.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        LblCodigo.setText(".................");

        jLabel15.setFont(new java.awt.Font("Segoe UI", 0, 36)); // NOI18N
        jLabel15.setText("Año:");

        CmbAnio.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        jLabel16.setFont(new java.awt.Font("Segoe UI", 0, 36)); // NOI18N
        jLabel16.setText("Cuatrimestre");

        jLabel17.setFont(new java.awt.Font("Segoe UI", 0, 36)); // NOI18N
        jLabel17.setText("Tipo De Inscripcion");

        OptPrimerCuatrimestre.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        OptPrimerCuatrimestre.setText("Primer Cuatrimestre");
        OptPrimerCuatrimestre.addActionListener(this::OptPrimerCuatrimestreActionPerformed);

        OptSegundoCuatrimestre.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        OptSegundoCuatrimestre.setText("Anual");

        OptAnual.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        OptAnual.setText("Segundo Cuatrimestre");

        BtnRegistrarMateria.setText("Registrar");
        BtnRegistrarMateria.addActionListener(this::BtnRegistrarMateriaActionPerformed);

        javax.swing.GroupLayout FrmInscribirseMateriaLayout = new javax.swing.GroupLayout(FrmInscribirseMateria);
        FrmInscribirseMateria.setLayout(FrmInscribirseMateriaLayout);
        FrmInscribirseMateriaLayout.setHorizontalGroup(
            FrmInscribirseMateriaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(FrmInscribirseMateriaLayout.createSequentialGroup()
                .addGroup(FrmInscribirseMateriaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(FrmInscribirseMateriaLayout.createSequentialGroup()
                        .addGap(0, 39, Short.MAX_VALUE)
                        .addComponent(OptPrimerCuatrimestre)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(OptAnual)
                        .addGap(18, 18, 18)
                        .addComponent(OptSegundoCuatrimestre))
                    .addGroup(FrmInscribirseMateriaLayout.createSequentialGroup()
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jLabel9))
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, FrmInscribirseMateriaLayout.createSequentialGroup()
                        .addGap(30, 30, 30)
                        .addGroup(FrmInscribirseMateriaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(FrmInscribirseMateriaLayout.createSequentialGroup()
                                .addComponent(jLabel13)
                                .addGap(18, 18, 18)
                                .addComponent(LblCodigo))
                            .addGroup(FrmInscribirseMateriaLayout.createSequentialGroup()
                                .addComponent(jLabel15, javax.swing.GroupLayout.PREFERRED_SIZE, 84, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(CmbAnio, javax.swing.GroupLayout.PREFERRED_SIZE, 127, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(jLabel16, javax.swing.GroupLayout.PREFERRED_SIZE, 325, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel17, javax.swing.GroupLayout.PREFERRED_SIZE, 325, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addGap(132, 132, 132)
                .addGroup(FrmInscribirseMateriaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(BtnSalir3, javax.swing.GroupLayout.DEFAULT_SIZE, 129, Short.MAX_VALUE)
                    .addComponent(BtnRegistrarMateria, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, FrmInscribirseMateriaLayout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addComponent(CmbMaterias, javax.swing.GroupLayout.PREFERRED_SIZE, 163, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(344, 344, 344))
            .addGroup(FrmInscribirseMateriaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(FrmInscribirseMateriaLayout.createSequentialGroup()
                    .addGap(31, 31, 31)
                    .addComponent(jLabel14)
                    .addContainerGap(528, Short.MAX_VALUE)))
        );
        FrmInscribirseMateriaLayout.setVerticalGroup(
            FrmInscribirseMateriaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(FrmInscribirseMateriaLayout.createSequentialGroup()
                .addGroup(FrmInscribirseMateriaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(BtnSalir3, javax.swing.GroupLayout.PREFERRED_SIZE, 64, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(FrmInscribirseMateriaLayout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jLabel9)))
                .addGroup(FrmInscribirseMateriaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(FrmInscribirseMateriaLayout.createSequentialGroup()
                        .addGap(28, 28, 28)
                        .addComponent(CmbMaterias, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 59, Short.MAX_VALUE)
                        .addGroup(FrmInscribirseMateriaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel13)
                            .addComponent(LblCodigo))
                        .addGap(43, 43, 43)
                        .addGroup(FrmInscribirseMateriaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel15)
                            .addComponent(CmbAnio, javax.swing.GroupLayout.PREFERRED_SIZE, 48, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 37, Short.MAX_VALUE)
                        .addComponent(jLabel17)
                        .addGap(18, 18, 18)
                        .addComponent(jLabel16)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(FrmInscribirseMateriaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(OptPrimerCuatrimestre)
                            .addComponent(OptSegundoCuatrimestre)
                            .addComponent(OptAnual))
                        .addContainerGap())
                    .addGroup(FrmInscribirseMateriaLayout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(BtnRegistrarMateria, javax.swing.GroupLayout.PREFERRED_SIZE, 61, javax.swing.GroupLayout.PREFERRED_SIZE))))
            .addGroup(FrmInscribirseMateriaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(FrmInscribirseMateriaLayout.createSequentialGroup()
                    .addGap(82, 82, 82)
                    .addComponent(jLabel14)
                    .addContainerGap(410, Short.MAX_VALUE)))
        );

        jTabbedPane1.addTab("Inscribirse a una Materia", FrmInscribirseMateria);

        BtnSalir4.setText("Salir");

        jLabel10.setFont(new java.awt.Font("Segoe UI", 0, 36)); // NOI18N
        jLabel10.setText("Materias Inscriptas");

        LstCodigoMateria.setModel(new javax.swing.AbstractListModel<String>() {
            String[] strings = { "Item 1", "Item 2", "Item 3", "Item 4", "Item 5" };
            public int getSize() { return strings.length; }
            public String getElementAt(int i) { return strings[i]; }
        });
        jScrollPane1.setViewportView(LstCodigoMateria);

        jLabel18.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        jLabel18.setText("Listado de Materias Inscriptas");

        jLabel19.setText("Codigo");

        jLabel20.setText("Materia");

        LstMateriasEsteCuatrimestre.setModel(new javax.swing.AbstractListModel<String>() {
            String[] strings = { "Item 1", "Item 2", "Item 3", "Item 4", "Item 5" };
            public int getSize() { return strings.length; }
            public String getElementAt(int i) { return strings[i]; }
        });
        jScrollPane2.setViewportView(LstMateriasEsteCuatrimestre);

        jLabel21.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        jLabel21.setText("Materias De Este Cuatrimestre");

        LstCodigoEsteCuatrimestre.setModel(new javax.swing.AbstractListModel<String>() {
            String[] strings = { "Item 1", "Item 2", "Item 3", "Item 4", "Item 5" };
            public int getSize() { return strings.length; }
            public String getElementAt(int i) { return strings[i]; }
        });
        jScrollPane3.setViewportView(LstCodigoEsteCuatrimestre);

        LstMaterias.setModel(new javax.swing.AbstractListModel<String>() {
            String[] strings = { "Item 1", "Item 2", "Item 3", "Item 4", "Item 5" };
            public int getSize() { return strings.length; }
            public String getElementAt(int i) { return strings[i]; }
        });
        jScrollPane4.setViewportView(LstMaterias);

        jLabel22.setText("Materia");

        jLabel23.setText("Codigo");

        BtnRecargarMateriasInscriptas.setText("Recargar");

        javax.swing.GroupLayout FrmLisadoDeMateriasInscriptasLayout = new javax.swing.GroupLayout(FrmLisadoDeMateriasInscriptas);
        FrmLisadoDeMateriasInscriptas.setLayout(FrmLisadoDeMateriasInscriptasLayout);
        FrmLisadoDeMateriasInscriptasLayout.setHorizontalGroup(
            FrmLisadoDeMateriasInscriptasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(FrmLisadoDeMateriasInscriptasLayout.createSequentialGroup()
                .addGroup(FrmLisadoDeMateriasInscriptasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, FrmLisadoDeMateriasInscriptasLayout.createSequentialGroup()
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jLabel10)
                        .addGap(144, 144, 144)
                        .addComponent(BtnSalir4, javax.swing.GroupLayout.PREFERRED_SIZE, 129, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(FrmLisadoDeMateriasInscriptasLayout.createSequentialGroup()
                        .addGap(77, 77, 77)
                        .addGroup(FrmLisadoDeMateriasInscriptasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(FrmLisadoDeMateriasInscriptasLayout.createSequentialGroup()
                                .addComponent(jLabel23)
                                .addGap(239, 239, 239)
                                .addComponent(jLabel22, javax.swing.GroupLayout.PREFERRED_SIZE, 57, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(jLabel21))
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addContainerGap())
            .addGroup(FrmLisadoDeMateriasInscriptasLayout.createSequentialGroup()
                .addGroup(FrmLisadoDeMateriasInscriptasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, FrmLisadoDeMateriasInscriptasLayout.createSequentialGroup()
                        .addGap(65, 65, 65)
                        .addGroup(FrmLisadoDeMateriasInscriptasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 91, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(FrmLisadoDeMateriasInscriptasLayout.createSequentialGroup()
                                .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 91, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 299, javax.swing.GroupLayout.PREFERRED_SIZE))))
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, FrmLisadoDeMateriasInscriptasLayout.createSequentialGroup()
                        .addGap(90, 90, 90)
                        .addGroup(FrmLisadoDeMateriasInscriptasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel18, javax.swing.GroupLayout.PREFERRED_SIZE, 427, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(FrmLisadoDeMateriasInscriptasLayout.createSequentialGroup()
                                .addComponent(jLabel19)
                                .addGap(239, 239, 239)
                                .addComponent(jLabel20, javax.swing.GroupLayout.PREFERRED_SIZE, 57, javax.swing.GroupLayout.PREFERRED_SIZE)))))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 127, Short.MAX_VALUE)
                .addComponent(BtnRecargarMateriasInscriptas, javax.swing.GroupLayout.PREFERRED_SIZE, 102, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(171, 171, 171))
            .addGroup(FrmLisadoDeMateriasInscriptasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(FrmLisadoDeMateriasInscriptasLayout.createSequentialGroup()
                    .addGap(226, 226, 226)
                    .addComponent(jScrollPane4, javax.swing.GroupLayout.PREFERRED_SIZE, 299, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addContainerGap(392, Short.MAX_VALUE)))
        );
        FrmLisadoDeMateriasInscriptasLayout.setVerticalGroup(
            FrmLisadoDeMateriasInscriptasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(FrmLisadoDeMateriasInscriptasLayout.createSequentialGroup()
                .addComponent(BtnSalir4, javax.swing.GroupLayout.PREFERRED_SIZE, 64, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
            .addGroup(FrmLisadoDeMateriasInscriptasLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel10)
                .addGroup(FrmLisadoDeMateriasInscriptasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(FrmLisadoDeMateriasInscriptasLayout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jLabel18)
                        .addGap(14, 14, 14)
                        .addGroup(FrmLisadoDeMateriasInscriptasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel19)
                            .addComponent(jLabel20)))
                    .addGroup(FrmLisadoDeMateriasInscriptasLayout.createSequentialGroup()
                        .addGap(25, 25, 25)
                        .addComponent(BtnRecargarMateriasInscriptas, javax.swing.GroupLayout.PREFERRED_SIZE, 44, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jLabel21)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(FrmLisadoDeMateriasInscriptasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel23)
                    .addComponent(jLabel22))
                .addGap(3, 3, 3)
                .addGroup(FrmLisadoDeMateriasInscriptasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(33, Short.MAX_VALUE))
            .addGroup(FrmLisadoDeMateriasInscriptasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(FrmLisadoDeMateriasInscriptasLayout.createSequentialGroup()
                    .addGap(150, 150, 150)
                    .addComponent(jScrollPane4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addContainerGap(244, Short.MAX_VALUE)))
        );

        jTabbedPane1.addTab("Listado De Materias Inscriptas", FrmLisadoDeMateriasInscriptas);

        BtnSalir5.setText("Salir");

        jLabel11.setFont(new java.awt.Font("Segoe UI", 0, 36)); // NOI18N
        jLabel11.setText("Dar de Baja A  la Materia");

        jLabel24.setFont(new java.awt.Font("Segoe UI", 0, 36)); // NOI18N
        jLabel24.setText("Codigo De La Materia:");

        jLabel25.setFont(new java.awt.Font("Segoe UI", 0, 36)); // NOI18N
        jLabel25.setText("Nombre De La Materia:");

        CmbNombreMateriaDarDeBaja.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        LblCodigoMateriaDarDeBaja.setText("...........");

        BtnDarDeBajaMateria.setFont(new java.awt.Font("Segoe UI", 0, 36)); // NOI18N
        BtnDarDeBajaMateria.setText("Dar De Baja");
        BtnDarDeBajaMateria.addActionListener(this::BtnDarDeBajaMateriaActionPerformed);

        javax.swing.GroupLayout FrmDarDeBajaAUnaMateriaLayout = new javax.swing.GroupLayout(FrmDarDeBajaAUnaMateria);
        FrmDarDeBajaAUnaMateria.setLayout(FrmDarDeBajaAUnaMateriaLayout);
        FrmDarDeBajaAUnaMateriaLayout.setHorizontalGroup(
            FrmDarDeBajaAUnaMateriaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(FrmDarDeBajaAUnaMateriaLayout.createSequentialGroup()
                .addGap(81, 81, 81)
                .addComponent(jLabel24)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, FrmDarDeBajaAUnaMateriaLayout.createSequentialGroup()
                .addContainerGap(334, Short.MAX_VALUE)
                .addGroup(FrmDarDeBajaAUnaMateriaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, FrmDarDeBajaAUnaMateriaLayout.createSequentialGroup()
                        .addComponent(jLabel11)
                        .addGap(55, 55, 55)
                        .addComponent(BtnSalir5, javax.swing.GroupLayout.PREFERRED_SIZE, 129, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addContainerGap())
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, FrmDarDeBajaAUnaMateriaLayout.createSequentialGroup()
                        .addGroup(FrmDarDeBajaAUnaMateriaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(LblCodigoMateriaDarDeBaja)
                            .addComponent(CmbNombreMateriaDarDeBaja, javax.swing.GroupLayout.PREFERRED_SIZE, 140, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(309, 309, 309))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, FrmDarDeBajaAUnaMateriaLayout.createSequentialGroup()
                        .addComponent(BtnDarDeBajaMateria)
                        .addContainerGap())))
            .addGroup(FrmDarDeBajaAUnaMateriaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(FrmDarDeBajaAUnaMateriaLayout.createSequentialGroup()
                    .addGap(85, 85, 85)
                    .addComponent(jLabel25)
                    .addContainerGap(462, Short.MAX_VALUE)))
        );
        FrmDarDeBajaAUnaMateriaLayout.setVerticalGroup(
            FrmDarDeBajaAUnaMateriaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(FrmDarDeBajaAUnaMateriaLayout.createSequentialGroup()
                .addGroup(FrmDarDeBajaAUnaMateriaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(BtnSalir5, javax.swing.GroupLayout.PREFERRED_SIZE, 64, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(FrmDarDeBajaAUnaMateriaLayout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jLabel11)
                        .addGap(87, 87, 87)
                        .addComponent(CmbNombreMateriaDarDeBaja, javax.swing.GroupLayout.PREFERRED_SIZE, 49, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(10, 10, 10)
                        .addGroup(FrmDarDeBajaAUnaMateriaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel24)
                            .addComponent(LblCodigoMateriaDarDeBaja))))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 84, Short.MAX_VALUE)
                .addComponent(BtnDarDeBajaMateria, javax.swing.GroupLayout.PREFERRED_SIZE, 69, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(139, 139, 139))
            .addGroup(FrmDarDeBajaAUnaMateriaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(FrmDarDeBajaAUnaMateriaLayout.createSequentialGroup()
                    .addGap(135, 135, 135)
                    .addComponent(jLabel25)
                    .addContainerGap(357, Short.MAX_VALUE)))
        );

        jTabbedPane1.addTab("Dar de Baja A una Materia", FrmDarDeBajaAUnaMateria);

        BtnSalir6.setText("Salir");

        jLabel12.setFont(new java.awt.Font("Segoe UI", 0, 36)); // NOI18N
        jLabel12.setText("Buscar Materia ");

        jLabel26.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        jLabel26.setText("Listado de Materias:");

        CmbBuscadorMaterias.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        CmbBuscadorMaterias.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        BtnBuscarMateria.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        BtnBuscarMateria.setText("Buscar Materia");

        LstCodigoBuscarMateria.setModel(new javax.swing.AbstractListModel<String>() {
            String[] strings = { "Item 1", "Item 2", "Item 3", "Item 4", "Item 5" };
            public int getSize() { return strings.length; }
            public String getElementAt(int i) { return strings[i]; }
        });
        jScrollPane5.setViewportView(LstCodigoBuscarMateria);

        LstNombreBuscarMateria.setModel(new javax.swing.AbstractListModel<String>() {
            String[] strings = { "Item 1", "Item 2", "Item 3", "Item 4", "Item 5" };
            public int getSize() { return strings.length; }
            public String getElementAt(int i) { return strings[i]; }
        });
        jScrollPane6.setViewportView(LstNombreBuscarMateria);

        jLabel27.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel27.setText("Codigo");

        jLabel28.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel28.setText("Materia");

        javax.swing.GroupLayout FrmBuscarMateriaNombreOCodigoLayout = new javax.swing.GroupLayout(FrmBuscarMateriaNombreOCodigo);
        FrmBuscarMateriaNombreOCodigo.setLayout(FrmBuscarMateriaNombreOCodigoLayout);
        FrmBuscarMateriaNombreOCodigoLayout.setHorizontalGroup(
            FrmBuscarMateriaNombreOCodigoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(FrmBuscarMateriaNombreOCodigoLayout.createSequentialGroup()
                .addContainerGap(148, Short.MAX_VALUE)
                .addGroup(FrmBuscarMateriaNombreOCodigoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, FrmBuscarMateriaNombreOCodigoLayout.createSequentialGroup()
                        .addComponent(jLabel12)
                        .addGap(170, 170, 170)
                        .addComponent(BtnSalir6, javax.swing.GroupLayout.PREFERRED_SIZE, 129, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addContainerGap())
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, FrmBuscarMateriaNombreOCodigoLayout.createSequentialGroup()
                        .addGroup(FrmBuscarMateriaNombreOCodigoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(FrmBuscarMateriaNombreOCodigoLayout.createSequentialGroup()
                                .addGap(38, 38, 38)
                                .addComponent(jLabel27)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(jLabel28)
                                .addGap(0, 0, Short.MAX_VALUE))
                            .addGroup(FrmBuscarMateriaNombreOCodigoLayout.createSequentialGroup()
                                .addComponent(jLabel26)
                                .addGap(54, 54, 54)
                                .addComponent(CmbBuscadorMaterias, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(FrmBuscarMateriaNombreOCodigoLayout.createSequentialGroup()
                                .addGap(50, 50, 50)
                                .addComponent(jScrollPane5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 40, Short.MAX_VALUE)
                                .addComponent(jScrollPane6, javax.swing.GroupLayout.PREFERRED_SIZE, 256, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGap(50, 50, 50)
                        .addComponent(BtnBuscarMateria)
                        .addGap(139, 139, 139))))
        );
        FrmBuscarMateriaNombreOCodigoLayout.setVerticalGroup(
            FrmBuscarMateriaNombreOCodigoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(FrmBuscarMateriaNombreOCodigoLayout.createSequentialGroup()
                .addComponent(BtnSalir6, javax.swing.GroupLayout.PREFERRED_SIZE, 64, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 476, Short.MAX_VALUE))
            .addGroup(FrmBuscarMateriaNombreOCodigoLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel12)
                .addGap(17, 17, 17)
                .addGroup(FrmBuscarMateriaNombreOCodigoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel26)
                    .addComponent(CmbBuscadorMaterias, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(BtnBuscarMateria, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(30, 30, 30)
                .addGroup(FrmBuscarMateriaNombreOCodigoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel27)
                    .addComponent(jLabel28))
                .addGap(18, 18, 18)
                .addGroup(FrmBuscarMateriaNombreOCodigoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jScrollPane6, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jTabbedPane1.addTab("Buscar Materia Por Nombre o codigo", FrmBuscarMateriaNombreOCodigo);

        javax.swing.GroupLayout GrupoGestionMateriasLayout = new javax.swing.GroupLayout(GrupoGestionMaterias);
        GrupoGestionMaterias.setLayout(GrupoGestionMateriasLayout);
        GrupoGestionMateriasLayout.setHorizontalGroup(
            GrupoGestionMateriasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jTabbedPane1)
        );
        GrupoGestionMateriasLayout.setVerticalGroup(
            GrupoGestionMateriasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(GrupoGestionMateriasLayout.createSequentialGroup()
                .addComponent(jTabbedPane1)
                .addContainerGap())
        );

        JTabbedPane.addTab("Gestion Materias", GrupoGestionMaterias);

        BtnSalir7.setText("Salir");

        jLabel29.setFont(new java.awt.Font("Segoe UI", 0, 36)); // NOI18N
        jLabel29.setText("Registrar Asistencia");

        jLabel30.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        jLabel30.setText("Listado de Materias:");

        CmbRegistrarAsistenciaMaterias.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        CmbRegistrarAsistenciaMaterias.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        jButton1.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        jButton1.setText("Buscar Materia");

        jLabel31.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        jLabel31.setText("Codigo");

        jLabel32.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        jLabel32.setText("Nombre De Materia");

        OptPresente.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        OptPresente.setText("Presente");
        OptPresente.addActionListener(this::OptPresenteActionPerformed);

        OptAusente.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        OptAusente.setText("Ausente");
        OptAusente.addActionListener(this::OptAusenteActionPerformed);

        LblNombreMateriaAsistencia.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        LblNombreMateriaAsistencia.setText(".............");

        LblCodigoMateriaAsistencia.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        LblCodigoMateriaAsistencia.setText("..............");

        BtnRegistrarAsistencia.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        BtnRegistrarAsistencia.setText("Registrar Asitencia");
        BtnRegistrarAsistencia.addActionListener(this::BtnRegistrarAsistenciaActionPerformed);

        javax.swing.GroupLayout FrmRegistrarAsistenciaLayout = new javax.swing.GroupLayout(FrmRegistrarAsistencia);
        FrmRegistrarAsistencia.setLayout(FrmRegistrarAsistenciaLayout);
        FrmRegistrarAsistenciaLayout.setHorizontalGroup(
            FrmRegistrarAsistenciaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(FrmRegistrarAsistenciaLayout.createSequentialGroup()
                .addGap(102, 102, 102)
                .addGroup(FrmRegistrarAsistenciaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(FrmRegistrarAsistenciaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                        .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, FrmRegistrarAsistenciaLayout.createSequentialGroup()
                            .addComponent(LblCodigoMateriaAsistencia)
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(LblNombreMateriaAsistencia)
                            .addGap(82, 82, 82)
                            .addComponent(OptPresente, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, FrmRegistrarAsistenciaLayout.createSequentialGroup()
                            .addComponent(jLabel31)
                            .addGap(150, 150, 150)
                            .addComponent(jLabel32)
                            .addGap(176, 176, 176)))
                    .addGroup(FrmRegistrarAsistenciaLayout.createSequentialGroup()
                        .addComponent(jLabel30)
                        .addGap(50, 50, 50)
                        .addComponent(CmbRegistrarAsistenciaMaterias, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(108, 108, 108)
                        .addComponent(jButton1)))
                .addGap(18, 18, 18)
                .addComponent(OptAusente, javax.swing.GroupLayout.DEFAULT_SIZE, 116, Short.MAX_VALUE)
                .addContainerGap())
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, FrmRegistrarAsistenciaLayout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(FrmRegistrarAsistenciaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, FrmRegistrarAsistenciaLayout.createSequentialGroup()
                        .addComponent(jLabel29)
                        .addGap(180, 180, 180)
                        .addComponent(BtnSalir7, javax.swing.GroupLayout.PREFERRED_SIZE, 129, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addContainerGap())
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, FrmRegistrarAsistenciaLayout.createSequentialGroup()
                        .addComponent(BtnRegistrarAsistencia)
                        .addGap(137, 137, 137))))
        );
        FrmRegistrarAsistenciaLayout.setVerticalGroup(
            FrmRegistrarAsistenciaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(FrmRegistrarAsistenciaLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(FrmRegistrarAsistenciaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jLabel29)
                    .addComponent(BtnSalir7, javax.swing.GroupLayout.PREFERRED_SIZE, 64, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(23, 23, 23)
                .addGroup(FrmRegistrarAsistenciaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel30, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(CmbRegistrarAsistenciaMaterias, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jButton1))
                .addGap(18, 18, 18)
                .addGroup(FrmRegistrarAsistenciaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel31)
                    .addComponent(jLabel32))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(FrmRegistrarAsistenciaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(OptPresente)
                    .addComponent(OptAusente)
                    .addComponent(LblNombreMateriaAsistencia)
                    .addComponent(LblCodigoMateriaAsistencia))
                .addGap(65, 65, 65)
                .addComponent(BtnRegistrarAsistencia)
                .addContainerGap(252, Short.MAX_VALUE))
        );

        JTabbedPane.addTab("Registrar Asistencia", FrmRegistrarAsistencia);

        jLabel33.setFont(new java.awt.Font("Segoe UI", 0, 36)); // NOI18N
        jLabel33.setText("Registrar Calificacion");

        BtnSalir8.setText("Salir");

        BtnBuscarMateriasCalificacion.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        BtnBuscarMateriasCalificacion.setText("Buscar Materia");

        CmbRegistrarCalificacion.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        CmbRegistrarCalificacion.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        jLabel34.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        jLabel34.setText("Listado de Materias:");

        jLabel35.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        jLabel35.setText("Codigo");

        LblCodigoDeMateriaCalificacion.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        LblCodigoDeMateriaCalificacion.setText("..............");

        jLabel36.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        jLabel36.setText("Nota");

        LblNombreDeMateriaCalifiacion.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        LblNombreDeMateriaCalifiacion.setText(".............");

        BtnRegistrarCalificacion.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        BtnRegistrarCalificacion.setText("Registrar Calificacion");
        BtnRegistrarCalificacion.addActionListener(this::BtnRegistrarCalificacionActionPerformed);

        jLabel37.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        jLabel37.setText("Nombre De Materia");

        javax.swing.GroupLayout FrmRegistrarCalificacionLayout = new javax.swing.GroupLayout(FrmRegistrarCalificacion);
        FrmRegistrarCalificacion.setLayout(FrmRegistrarCalificacionLayout);
        FrmRegistrarCalificacionLayout.setHorizontalGroup(
            FrmRegistrarCalificacionLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, FrmRegistrarCalificacionLayout.createSequentialGroup()
                .addContainerGap(36, Short.MAX_VALUE)
                .addGroup(FrmRegistrarCalificacionLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(FrmRegistrarCalificacionLayout.createSequentialGroup()
                        .addGroup(FrmRegistrarCalificacionLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, FrmRegistrarCalificacionLayout.createSequentialGroup()
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 191, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(jLabel33)
                                .addGap(180, 180, 180)
                                .addComponent(BtnSalir8, javax.swing.GroupLayout.PREFERRED_SIZE, 129, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(FrmRegistrarCalificacionLayout.createSequentialGroup()
                                .addComponent(jLabel34)
                                .addGap(50, 50, 50)
                                .addComponent(CmbRegistrarCalificacion, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(108, 108, 108)
                                .addGroup(FrmRegistrarCalificacionLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(BtnRegistrarCalificacion)
                                    .addComponent(BtnBuscarMateriasCalificacion))))
                        .addGap(49, 49, 49))
                    .addGroup(FrmRegistrarCalificacionLayout.createSequentialGroup()
                        .addGroup(FrmRegistrarCalificacionLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(FrmRegistrarCalificacionLayout.createSequentialGroup()
                                .addComponent(LblCodigoDeMateriaCalificacion)
                                .addGap(231, 231, 231)
                                .addComponent(LblNombreDeMateriaCalifiacion)
                                .addGap(169, 169, 169))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, FrmRegistrarCalificacionLayout.createSequentialGroup()
                                .addComponent(jLabel35)
                                .addGap(458, 458, 458)))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(FrmRegistrarCalificacionLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jLabel36, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(SelectorNumeroNota, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addGap(294, 294, 294))))
            .addGroup(FrmRegistrarCalificacionLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(FrmRegistrarCalificacionLayout.createSequentialGroup()
                    .addGap(273, 273, 273)
                    .addComponent(jLabel37)
                    .addContainerGap(431, Short.MAX_VALUE)))
        );
        FrmRegistrarCalificacionLayout.setVerticalGroup(
            FrmRegistrarCalificacionLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(FrmRegistrarCalificacionLayout.createSequentialGroup()
                .addGroup(FrmRegistrarCalificacionLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jLabel33)
                    .addComponent(BtnSalir8, javax.swing.GroupLayout.PREFERRED_SIZE, 64, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGroup(FrmRegistrarCalificacionLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(FrmRegistrarCalificacionLayout.createSequentialGroup()
                        .addGap(23, 23, 23)
                        .addGroup(FrmRegistrarCalificacionLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel34, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(CmbRegistrarCalificacion, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(BtnBuscarMateriasCalificacion))
                        .addGap(29, 29, 29)
                        .addComponent(jLabel35)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(FrmRegistrarCalificacionLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(LblNombreDeMateriaCalifiacion)
                            .addComponent(LblCodigoDeMateriaCalificacion))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 139, Short.MAX_VALUE)
                        .addComponent(BtnRegistrarCalificacion)
                        .addGap(178, 178, 178))
                    .addGroup(FrmRegistrarCalificacionLayout.createSequentialGroup()
                        .addGap(102, 102, 102)
                        .addComponent(jLabel36)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(SelectorNumeroNota, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
            .addGroup(FrmRegistrarCalificacionLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(FrmRegistrarCalificacionLayout.createSequentialGroup()
                    .addGap(165, 165, 165)
                    .addComponent(jLabel37)
                    .addContainerGap(384, Short.MAX_VALUE)))
        );

        JTabbedPane.addTab("Registrar Calificacion", FrmRegistrarCalificacion);

        BtnSalir9.setText("Salir");

        jLabel38.setFont(new java.awt.Font("Segoe UI", 0, 36)); // NOI18N
        jLabel38.setText("Ver Reportes");

        BtnSituacionGeneral.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        BtnSituacionGeneral.setText("Situacion General");
        BtnSituacionGeneral.addActionListener(this::BtnSituacionGeneralActionPerformed);

        BtnMateriasEnRiesgo.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        BtnMateriasEnRiesgo.setText("Materias en Riesgo");
        BtnMateriasEnRiesgo.addActionListener(this::BtnMateriasEnRiesgoActionPerformed);

        BtnMateriasAprobadas.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        BtnMateriasAprobadas.setText("Materias Aprobadas");
        BtnMateriasAprobadas.addActionListener(this::BtnMateriasAprobadasActionPerformed);

        javax.swing.GroupLayout FrmReportesLayout = new javax.swing.GroupLayout(FrmReportes);
        FrmReportes.setLayout(FrmReportesLayout);
        FrmReportesLayout.setHorizontalGroup(
            FrmReportesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(FrmReportesLayout.createSequentialGroup()
                .addContainerGap(317, Short.MAX_VALUE)
                .addComponent(jLabel38)
                .addGap(247, 247, 247)
                .addComponent(BtnSalir9, javax.swing.GroupLayout.PREFERRED_SIZE, 129, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
            .addGroup(FrmReportesLayout.createSequentialGroup()
                .addGap(228, 228, 228)
                .addGroup(FrmReportesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(BtnMateriasAprobadas, javax.swing.GroupLayout.PREFERRED_SIZE, 338, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(BtnMateriasEnRiesgo, javax.swing.GroupLayout.PREFERRED_SIZE, 338, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(BtnSituacionGeneral, javax.swing.GroupLayout.PREFERRED_SIZE, 338, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        FrmReportesLayout.setVerticalGroup(
            FrmReportesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(FrmReportesLayout.createSequentialGroup()
                .addGroup(FrmReportesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(BtnSalir9, javax.swing.GroupLayout.PREFERRED_SIZE, 64, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(FrmReportesLayout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jLabel38)))
                .addGap(18, 18, 18)
                .addComponent(BtnSituacionGeneral, javax.swing.GroupLayout.PREFERRED_SIZE, 101, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(BtnMateriasEnRiesgo, javax.swing.GroupLayout.PREFERRED_SIZE, 101, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(BtnMateriasAprobadas, javax.swing.GroupLayout.PREFERRED_SIZE, 101, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jTabbedPane2.addTab("Ver Reportes", FrmReportes);

        jLabel39.setFont(new java.awt.Font("Segoe UI", 0, 36)); // NOI18N
        jLabel39.setText("Situacion General");

        jLabel40.setFont(new java.awt.Font("Segoe UI", 0, 36)); // NOI18N
        jLabel40.setText("Materia");

        BtnSalir13.setText("Salir");

        jLabel42.setFont(new java.awt.Font("Segoe UI", 0, 36)); // NOI18N
        jLabel42.setText("Condicion");

        jLabel43.setFont(new java.awt.Font("Segoe UI", 0, 36)); // NOI18N
        jLabel43.setText("Asistencia");

        jLabel44.setFont(new java.awt.Font("Segoe UI", 0, 36)); // NOI18N
        jLabel44.setText("Promedio");

        jLabel55.setFont(new java.awt.Font("Segoe UI", 0, 36)); // NOI18N
        jLabel55.setText("Estado");

        LstMateriasSituacionGeneral.setModel(new javax.swing.AbstractListModel<String>() {
            String[] strings = { "Item 1", "Item 2", "Item 3", "Item 4", "Item 5" };
            public int getSize() { return strings.length; }
            public String getElementAt(int i) { return strings[i]; }
        });
        jScrollPane7.setViewportView(LstMateriasSituacionGeneral);

        LstCondicionGeneral.setModel(new javax.swing.AbstractListModel<String>() {
            String[] strings = { "Item 1", "Item 2", "Item 3", "Item 4", "Item 5" };
            public int getSize() { return strings.length; }
            public String getElementAt(int i) { return strings[i]; }
        });
        jScrollPane12.setViewportView(LstCondicionGeneral);

        LstPromedioGeneral.setModel(new javax.swing.AbstractListModel<String>() {
            String[] strings = { "Item 1", "Item 2", "Item 3", "Item 4", "Item 5" };
            public int getSize() { return strings.length; }
            public String getElementAt(int i) { return strings[i]; }
        });
        jScrollPane13.setViewportView(LstPromedioGeneral);

        LstEstadoGeneral.setModel(new javax.swing.AbstractListModel<String>() {
            String[] strings = { "Item 1", "Item 2", "Item 3", "Item 4", "Item 5" };
            public int getSize() { return strings.length; }
            public String getElementAt(int i) { return strings[i]; }
        });
        jScrollPane14.setViewportView(LstEstadoGeneral);

        LstAsistenciaGeneral.setModel(new javax.swing.AbstractListModel<String>() {
            String[] strings = { "Item 1", "Item 2", "Item 3", "Item 4", "Item 5" };
            public int getSize() { return strings.length; }
            public String getElementAt(int i) { return strings[i]; }
        });
        jScrollPane15.setViewportView(LstAsistenciaGeneral);

        BtnRecargarSituacionGeneral.setText("Recargar");

        javax.swing.GroupLayout FrmSituacionGeneralLayout = new javax.swing.GroupLayout(FrmSituacionGeneral);
        FrmSituacionGeneral.setLayout(FrmSituacionGeneralLayout);
        FrmSituacionGeneralLayout.setHorizontalGroup(
            FrmSituacionGeneralLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, FrmSituacionGeneralLayout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addGroup(FrmSituacionGeneralLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(FrmSituacionGeneralLayout.createSequentialGroup()
                        .addGap(6, 6, 6)
                        .addComponent(jScrollPane7))
                    .addComponent(jLabel40))
                .addGap(45, 45, 45)
                .addGroup(FrmSituacionGeneralLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel42, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jScrollPane12, javax.swing.GroupLayout.PREFERRED_SIZE, 160, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(FrmSituacionGeneralLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jLabel43)
                    .addComponent(jScrollPane15, javax.swing.GroupLayout.PREFERRED_SIZE, 160, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 23, Short.MAX_VALUE)
                .addGroup(FrmSituacionGeneralLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(FrmSituacionGeneralLayout.createSequentialGroup()
                        .addComponent(jLabel44)
                        .addGap(29, 29, 29)
                        .addComponent(jLabel55))
                    .addGroup(FrmSituacionGeneralLayout.createSequentialGroup()
                        .addComponent(jScrollPane13, javax.swing.GroupLayout.PREFERRED_SIZE, 160, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(jScrollPane14, javax.swing.GroupLayout.PREFERRED_SIZE, 142, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(24, 24, 24))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, FrmSituacionGeneralLayout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(FrmSituacionGeneralLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, FrmSituacionGeneralLayout.createSequentialGroup()
                        .addComponent(jLabel39)
                        .addGap(267, 267, 267))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, FrmSituacionGeneralLayout.createSequentialGroup()
                        .addComponent(BtnRecargarSituacionGeneral, javax.swing.GroupLayout.PREFERRED_SIZE, 108, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(24, 24, 24))))
            .addGroup(FrmSituacionGeneralLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, FrmSituacionGeneralLayout.createSequentialGroup()
                    .addContainerGap(760, Short.MAX_VALUE)
                    .addComponent(BtnSalir13, javax.swing.GroupLayout.PREFERRED_SIZE, 129, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(16, 16, 16)))
        );
        FrmSituacionGeneralLayout.setVerticalGroup(
            FrmSituacionGeneralLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(FrmSituacionGeneralLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel39)
                .addGap(106, 106, 106)
                .addGroup(FrmSituacionGeneralLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel40)
                    .addComponent(jLabel42)
                    .addComponent(jLabel43)
                    .addComponent(jLabel44)
                    .addComponent(jLabel55))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(FrmSituacionGeneralLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane7, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jScrollPane12, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jScrollPane13, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jScrollPane14, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jScrollPane15, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 122, Short.MAX_VALUE)
                .addComponent(BtnRecargarSituacionGeneral, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(20, 20, 20))
            .addGroup(FrmSituacionGeneralLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(FrmSituacionGeneralLayout.createSequentialGroup()
                    .addGap(10, 10, 10)
                    .addComponent(BtnSalir13, javax.swing.GroupLayout.PREFERRED_SIZE, 64, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addContainerGap(472, Short.MAX_VALUE)))
        );

        jTabbedPane2.addTab("Situacion General", FrmSituacionGeneral);

        BtnSalir11.setText("Salir");

        jLabel45.setFont(new java.awt.Font("Segoe UI", 0, 36)); // NOI18N
        jLabel45.setText("Materias En Riesgo");

        LstNombreMateriasEnRiesgo.setModel(new javax.swing.AbstractListModel<String>() {
            String[] strings = { "Item 1", "Item 2", "Item 3", "Item 4", "Item 5" };
            public int getSize() { return strings.length; }
            public String getElementAt(int i) { return strings[i]; }
        });
        jScrollPane8.setViewportView(LstNombreMateriasEnRiesgo);

        LstCodigoMateriasEnRiesgo.setModel(new javax.swing.AbstractListModel<String>() {
            String[] strings = { "Item 1", "Item 2", "Item 3", "Item 4", "Item 5" };
            public int getSize() { return strings.length; }
            public String getElementAt(int i) { return strings[i]; }
        });
        jScrollPane9.setViewportView(LstCodigoMateriasEnRiesgo);

        BtnRecargarMateriasEnRiesgo.setText("Recargar");

        jLabel56.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        jLabel56.setText("Codigo");

        jLabel57.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        jLabel57.setText("Materia");

        javax.swing.GroupLayout FrmMateriasEnRiesgoLayout = new javax.swing.GroupLayout(FrmMateriasEnRiesgo);
        FrmMateriasEnRiesgo.setLayout(FrmMateriasEnRiesgoLayout);
        FrmMateriasEnRiesgoLayout.setHorizontalGroup(
            FrmMateriasEnRiesgoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(FrmMateriasEnRiesgoLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(FrmMateriasEnRiesgoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, FrmMateriasEnRiesgoLayout.createSequentialGroup()
                        .addGap(0, 280, Short.MAX_VALUE)
                        .addGroup(FrmMateriasEnRiesgoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, FrmMateriasEnRiesgoLayout.createSequentialGroup()
                                .addComponent(jLabel45)
                                .addGap(183, 183, 183)
                                .addComponent(BtnSalir11, javax.swing.GroupLayout.PREFERRED_SIZE, 129, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addContainerGap())
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, FrmMateriasEnRiesgoLayout.createSequentialGroup()
                                .addComponent(BtnRecargarMateriasEnRiesgo, javax.swing.GroupLayout.PREFERRED_SIZE, 129, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(134, 134, 134))))
                    .addGroup(FrmMateriasEnRiesgoLayout.createSequentialGroup()
                        .addGroup(FrmMateriasEnRiesgoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jScrollPane9, javax.swing.GroupLayout.PREFERRED_SIZE, 91, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel56))
                        .addGap(103, 103, 103)
                        .addGroup(FrmMateriasEnRiesgoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel57)
                            .addComponent(jScrollPane8, javax.swing.GroupLayout.PREFERRED_SIZE, 299, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(0, 0, Short.MAX_VALUE))))
        );
        FrmMateriasEnRiesgoLayout.setVerticalGroup(
            FrmMateriasEnRiesgoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(FrmMateriasEnRiesgoLayout.createSequentialGroup()
                .addGroup(FrmMateriasEnRiesgoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(BtnSalir11, javax.swing.GroupLayout.PREFERRED_SIZE, 64, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(FrmMateriasEnRiesgoLayout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jLabel45)))
                .addGap(61, 61, 61)
                .addGroup(FrmMateriasEnRiesgoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel56)
                    .addComponent(jLabel57))
                .addGroup(FrmMateriasEnRiesgoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(FrmMateriasEnRiesgoLayout.createSequentialGroup()
                        .addGap(2, 2, 2)
                        .addComponent(jScrollPane9, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(FrmMateriasEnRiesgoLayout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jScrollPane8, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 141, Short.MAX_VALUE)
                .addComponent(BtnRecargarMateriasEnRiesgo, javax.swing.GroupLayout.PREFERRED_SIZE, 54, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(42, 42, 42))
        );

        jTabbedPane2.addTab("Materias en riesgo", FrmMateriasEnRiesgo);

        BtnSalir12.setText("Salir");

        LstNombreMateriasAprobadas.setModel(new javax.swing.AbstractListModel<String>() {
            String[] strings = { "Item 1", "Item 2", "Item 3", "Item 4", "Item 5" };
            public int getSize() { return strings.length; }
            public String getElementAt(int i) { return strings[i]; }
        });
        jScrollPane10.setViewportView(LstNombreMateriasAprobadas);

        BtnRecargarMateriasEnRiesgo1.setText("Recargar");

        jLabel58.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        jLabel58.setText("Materia");

        jLabel59.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        jLabel59.setText("Codigo");

        LstCodigoMateriasAprobadas.setModel(new javax.swing.AbstractListModel<String>() {
            String[] strings = { "Item 1", "Item 2", "Item 3", "Item 4", "Item 5" };
            public int getSize() { return strings.length; }
            public String getElementAt(int i) { return strings[i]; }
        });
        jScrollPane11.setViewportView(LstCodigoMateriasAprobadas);

        jLabel46.setFont(new java.awt.Font("Segoe UI", 0, 36)); // NOI18N
        jLabel46.setText("Materias Aprobadas");

        javax.swing.GroupLayout FrmMateriasAprobadasLayout = new javax.swing.GroupLayout(FrmMateriasAprobadas);
        FrmMateriasAprobadas.setLayout(FrmMateriasAprobadasLayout);
        FrmMateriasAprobadasLayout.setHorizontalGroup(
            FrmMateriasAprobadasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(FrmMateriasAprobadasLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(FrmMateriasAprobadasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane11, javax.swing.GroupLayout.PREFERRED_SIZE, 91, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel59))
                .addGap(103, 103, 103)
                .addGroup(FrmMateriasAprobadasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane10, javax.swing.GroupLayout.PREFERRED_SIZE, 299, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel58))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, FrmMateriasAprobadasLayout.createSequentialGroup()
                .addGap(274, 276, Short.MAX_VALUE)
                .addGroup(FrmMateriasAprobadasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, FrmMateriasAprobadasLayout.createSequentialGroup()
                        .addComponent(jLabel46)
                        .addGap(177, 177, 177)
                        .addComponent(BtnSalir12, javax.swing.GroupLayout.PREFERRED_SIZE, 129, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addContainerGap())
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, FrmMateriasAprobadasLayout.createSequentialGroup()
                        .addComponent(BtnRecargarMateriasEnRiesgo1, javax.swing.GroupLayout.PREFERRED_SIZE, 129, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(118, 118, 118))))
        );
        FrmMateriasAprobadasLayout.setVerticalGroup(
            FrmMateriasAprobadasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(FrmMateriasAprobadasLayout.createSequentialGroup()
                .addGroup(FrmMateriasAprobadasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(BtnSalir12, javax.swing.GroupLayout.PREFERRED_SIZE, 64, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(FrmMateriasAprobadasLayout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jLabel46)))
                .addGap(49, 49, 49)
                .addGroup(FrmMateriasAprobadasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel59)
                    .addComponent(jLabel58))
                .addGroup(FrmMateriasAprobadasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(FrmMateriasAprobadasLayout.createSequentialGroup()
                        .addGap(2, 2, 2)
                        .addComponent(jScrollPane11, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(FrmMateriasAprobadasLayout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jScrollPane10, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 161, Short.MAX_VALUE)
                .addComponent(BtnRecargarMateriasEnRiesgo1, javax.swing.GroupLayout.PREFERRED_SIZE, 54, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(34, 34, 34))
        );

        jTabbedPane2.addTab("Materias Aprobadas", FrmMateriasAprobadas);

        javax.swing.GroupLayout FrmVerReportesLayout = new javax.swing.GroupLayout(FrmVerReportes);
        FrmVerReportes.setLayout(FrmVerReportesLayout);
        FrmVerReportesLayout.setHorizontalGroup(
            FrmVerReportesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, FrmVerReportesLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jTabbedPane2)
                .addContainerGap())
        );
        FrmVerReportesLayout.setVerticalGroup(
            FrmVerReportesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jTabbedPane2, javax.swing.GroupLayout.Alignment.TRAILING)
        );

        JTabbedPane.addTab("Ver Reportes", FrmVerReportes);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(JTabbedPane, javax.swing.GroupLayout.PREFERRED_SIZE, 917, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(887, 887, 887))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(36, 36, 36)
                .addComponent(JTabbedPane, javax.swing.GroupLayout.PREFERRED_SIZE, 595, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(48, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void BtnVerPerfil3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnVerPerfil3ActionPerformed
   
        jTabbedPane1.setSelectedIndex(1);
    }//GEN-LAST:event_BtnVerPerfil3ActionPerformed

    private void BtnVerPerfil5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnVerPerfil5ActionPerformed
        jTabbedPane1.setSelectedIndex(2);
    }//GEN-LAST:event_BtnVerPerfil5ActionPerformed

    private void BtnVerPerfil6ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnVerPerfil6ActionPerformed
       jTabbedPane1.setSelectedIndex(4);
    }//GEN-LAST:event_BtnVerPerfil6ActionPerformed

    private void BtnVerPerfil7ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnVerPerfil7ActionPerformed
       jTabbedPane1.setSelectedIndex(3);
    }//GEN-LAST:event_BtnVerPerfil7ActionPerformed

    private void OptPrimerCuatrimestreActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_OptPrimerCuatrimestreActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_OptPrimerCuatrimestreActionPerformed

    private void BtnDarDeBajaMateriaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnDarDeBajaMateriaActionPerformed
        String codigo = LblCodigoMateriaDarDeBaja.getText();

        controlador.darDeBajaMateria(codigo);
    }//GEN-LAST:event_BtnDarDeBajaMateriaActionPerformed

    private void OptPresenteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_OptPresenteActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_OptPresenteActionPerformed

    private void OptAusenteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_OptAusenteActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_OptAusenteActionPerformed

    private void BtnMateriasAprobadasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnMateriasAprobadasActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_BtnMateriasAprobadasActionPerformed

    private void BtnMateriasEnRiesgoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnMateriasEnRiesgoActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_BtnMateriasEnRiesgoActionPerformed

    private void BtnSituacionGeneralActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnSituacionGeneralActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_BtnSituacionGeneralActionPerformed

    private void BtnSalir1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnSalir1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_BtnSalir1ActionPerformed

    private void BtnVerPerfilFRMActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnVerPerfilFRMActionPerformed
         jTabbedPane1.setSelectedIndex(1);
    }//GEN-LAST:event_BtnVerPerfilFRMActionPerformed

    private void BtnGestionMateriasFRMActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnGestionMateriasFRMActionPerformed
        jTabbedPane1.setSelectedIndex(2);
    }//GEN-LAST:event_BtnGestionMateriasFRMActionPerformed

    private void BtnRegistrarAsistenciaFRMActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnRegistrarAsistenciaFRMActionPerformed
        jTabbedPane1.setSelectedIndex(3);
    }//GEN-LAST:event_BtnRegistrarAsistenciaFRMActionPerformed

    private void BtnRegistrarCalificacionFRMActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnRegistrarCalificacionFRMActionPerformed
        jTabbedPane1.setSelectedIndex(4);
    }//GEN-LAST:event_BtnRegistrarCalificacionFRMActionPerformed

    private void BtnVerReporteFRMActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnVerReporteFRMActionPerformed
       jTabbedPane1.setSelectedIndex(5);
    }//GEN-LAST:event_BtnVerReporteFRMActionPerformed

    private void BtnRegistrarCalificacionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnRegistrarCalificacionActionPerformed
         String codigo = LblCodigoDeMateriaCalificacion.getText();

    double nota = Double.parseDouble(
            SelectorNumeroNota.getSelectedItem()
    );

     controlador.registrarNota(codigo, nota);

    }//GEN-LAST:event_BtnRegistrarCalificacionActionPerformed

    private void BtnRegistrarAsistenciaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnRegistrarAsistenciaActionPerformed
      String codigo = LblCodigoMateriaAsistencia.getText();

     boolean presente = OptPresente.isSelected();

        controlador.registrarAsistencia(codigo, presente);
    }//GEN-LAST:event_BtnRegistrarAsistenciaActionPerformed

    private void BtnRegistrarMateriaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnRegistrarMateriaActionPerformed
       String nombre = CmbMaterias.getSelectedItem().toString();
    String codigo = LblCodigo.getText();

    int anio = Integer.parseInt(CmbAnio.getSelectedItem().toString());

    int cuatrimestre = 1;

    if (OptAnual.isSelected()) {
        cuatrimestre = 2;
    }

    if (OptSegundoCuatrimestre.isSelected()) {
        cuatrimestre = 2;
    }

    controlador.inscribirMateria(nombre, codigo, cuatrimestre, anio);
    }//GEN-LAST:event_BtnRegistrarMateriaActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
       

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new NewJFrame().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton BtnBuscarMateria;
    private javax.swing.JButton BtnBuscarMateriasCalificacion;
    private javax.swing.JButton BtnDarDeBajaMateria;
    private javax.swing.JButton BtnGestionMateriasFRM;
    private javax.swing.JButton BtnMateriasAprobadas;
    private javax.swing.JButton BtnMateriasEnRiesgo;
    private javax.swing.JButton BtnRecargarMateriasEnRiesgo;
    private javax.swing.JButton BtnRecargarMateriasEnRiesgo1;
    private javax.swing.JButton BtnRecargarMateriasInscriptas;
    private javax.swing.JButton BtnRecargarSituacionGeneral;
    private javax.swing.JButton BtnRegistrarAsistencia;
    private javax.swing.JButton BtnRegistrarAsistenciaFRM;
    private javax.swing.JButton BtnRegistrarCalificacion;
    private javax.swing.JButton BtnRegistrarCalificacionFRM;
    private javax.swing.JButton BtnRegistrarMateria;
    private javax.swing.JButton BtnSalir;
    private javax.swing.JButton BtnSalir1;
    private javax.swing.JButton BtnSalir11;
    private javax.swing.JButton BtnSalir12;
    private javax.swing.JButton BtnSalir13;
    private javax.swing.JButton BtnSalir2;
    private javax.swing.JButton BtnSalir3;
    private javax.swing.JButton BtnSalir4;
    private javax.swing.JButton BtnSalir5;
    private javax.swing.JButton BtnSalir6;
    private javax.swing.JButton BtnSalir7;
    private javax.swing.JButton BtnSalir8;
    private javax.swing.JButton BtnSalir9;
    private javax.swing.JButton BtnSituacionGeneral;
    private javax.swing.JButton BtnVerPerfil3;
    private javax.swing.JButton BtnVerPerfil5;
    private javax.swing.JButton BtnVerPerfil6;
    private javax.swing.JButton BtnVerPerfil7;
    private javax.swing.JButton BtnVerPerfilFRM;
    private javax.swing.JButton BtnVerReporteFRM;
    private javax.swing.JComboBox<String> CmbAnio;
    private javax.swing.JComboBox<String> CmbBuscadorMaterias;
    private javax.swing.JComboBox<String> CmbMaterias;
    private javax.swing.JComboBox<String> CmbNombreMateriaDarDeBaja;
    private javax.swing.JComboBox<String> CmbRegistrarAsistenciaMaterias;
    private javax.swing.JComboBox<String> CmbRegistrarCalificacion;
    private javax.swing.JPanel FrmBuscarMateriaNombreOCodigo;
    private javax.swing.JPanel FrmDarDeBajaAUnaMateria;
    private javax.swing.JPanel FrmGestionMaterias;
    private javax.swing.JPanel FrmInscribirseMateria;
    private javax.swing.JPanel FrmLisadoDeMateriasInscriptas;
    private javax.swing.JPanel FrmMateriasAprobadas;
    private javax.swing.JPanel FrmMateriasEnRiesgo;
    private javax.swing.JPanel FrmMenuPrincipal;
    private javax.swing.JPanel FrmRegistrarAsistencia;
    private javax.swing.JPanel FrmRegistrarCalificacion;
    private javax.swing.JPanel FrmReportes;
    private javax.swing.JPanel FrmSituacionGeneral;
    private javax.swing.JPanel FrmVerPerfil;
    private javax.swing.JPanel FrmVerReportes;
    private javax.swing.JPanel GrupoGestionMaterias;
    private javax.swing.JTabbedPane JTabbedPane;
    private javax.swing.JLabel LblAnioDeIngreso;
    private javax.swing.JLabel LblCarrera;
    private javax.swing.JLabel LblCodigo;
    private javax.swing.JLabel LblCodigoDeMateriaCalificacion;
    private javax.swing.JLabel LblCodigoMateriaAsistencia;
    private javax.swing.JLabel LblCodigoMateriaDarDeBaja;
    private javax.swing.JLabel LblDni;
    private javax.swing.JLabel LblMaterias;
    private javax.swing.JLabel LblNombre;
    private javax.swing.JLabel LblNombreDeMateriaCalifiacion;
    private javax.swing.JLabel LblNombreMateriaAsistencia;
    private javax.swing.JList<String> LstAsistenciaGeneral;
    private javax.swing.JList<String> LstCodigoBuscarMateria;
    private javax.swing.JList<String> LstCodigoEsteCuatrimestre;
    private javax.swing.JList<String> LstCodigoMateria;
    private javax.swing.JList<String> LstCodigoMateriasAprobadas;
    private javax.swing.JList<String> LstCodigoMateriasEnRiesgo;
    private javax.swing.JList<String> LstCondicionGeneral;
    private javax.swing.JList<String> LstEstadoGeneral;
    private javax.swing.JList<String> LstMaterias;
    private javax.swing.JList<String> LstMateriasEsteCuatrimestre;
    private javax.swing.JList<String> LstMateriasSituacionGeneral;
    private javax.swing.JList<String> LstNombreBuscarMateria;
    private javax.swing.JList<String> LstNombreMateriasAprobadas;
    private javax.swing.JList<String> LstNombreMateriasEnRiesgo;
    private javax.swing.JList<String> LstPromedioGeneral;
    private javax.swing.JRadioButton OptAnual;
    private javax.swing.JRadioButton OptAusente;
    private javax.swing.JRadioButton OptPresente;
    private javax.swing.JRadioButton OptPrimerCuatrimestre;
    private javax.swing.JRadioButton OptSegundoCuatrimestre;
    private java.awt.Choice SelectorNumeroNota;
    private javax.swing.JButton jButton1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel17;
    private javax.swing.JLabel jLabel18;
    private javax.swing.JLabel jLabel19;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel20;
    private javax.swing.JLabel jLabel21;
    private javax.swing.JLabel jLabel22;
    private javax.swing.JLabel jLabel23;
    private javax.swing.JLabel jLabel24;
    private javax.swing.JLabel jLabel25;
    private javax.swing.JLabel jLabel26;
    private javax.swing.JLabel jLabel27;
    private javax.swing.JLabel jLabel28;
    private javax.swing.JLabel jLabel29;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel30;
    private javax.swing.JLabel jLabel31;
    private javax.swing.JLabel jLabel32;
    private javax.swing.JLabel jLabel33;
    private javax.swing.JLabel jLabel34;
    private javax.swing.JLabel jLabel35;
    private javax.swing.JLabel jLabel36;
    private javax.swing.JLabel jLabel37;
    private javax.swing.JLabel jLabel38;
    private javax.swing.JLabel jLabel39;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel40;
    private javax.swing.JLabel jLabel42;
    private javax.swing.JLabel jLabel43;
    private javax.swing.JLabel jLabel44;
    private javax.swing.JLabel jLabel45;
    private javax.swing.JLabel jLabel46;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel55;
    private javax.swing.JLabel jLabel56;
    private javax.swing.JLabel jLabel57;
    private javax.swing.JLabel jLabel58;
    private javax.swing.JLabel jLabel59;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane10;
    private javax.swing.JScrollPane jScrollPane11;
    private javax.swing.JScrollPane jScrollPane12;
    private javax.swing.JScrollPane jScrollPane13;
    private javax.swing.JScrollPane jScrollPane14;
    private javax.swing.JScrollPane jScrollPane15;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JScrollPane jScrollPane4;
    private javax.swing.JScrollPane jScrollPane5;
    private javax.swing.JScrollPane jScrollPane6;
    private javax.swing.JScrollPane jScrollPane7;
    private javax.swing.JScrollPane jScrollPane8;
    private javax.swing.JScrollPane jScrollPane9;
    private javax.swing.JTabbedPane jTabbedPane1;
    private javax.swing.JTabbedPane jTabbedPane2;
    // End of variables declaration//GEN-END:variables
}
