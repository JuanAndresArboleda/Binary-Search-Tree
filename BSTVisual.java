import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;
import java.util.List;
import java.util.*;
import java.util.Timer;
public class BSTVisual extends JFrame {
 
    private final BinarySearchTree<Integer> arbol = new BinarySearchTree<>();
    private PanelArbol panelArbol;
    private JTextField campoValor;
    private JLabel etiquetaLog;
    private Timer timerAnim;
 
    private static final Color C_BG     = new Color(0xFAF9F6);
    private static final Color C_BORDER = new Color(0xD3D1C7);
    private static final Color C_TEXT   = new Color(0x2C2C2A);
    private static final Color C_MUTED  = new Color(0x5F5E5A);
 
    private static final int[] ARBOL_INICIAL = {40, 20, 60, 10, 30, 50, 70};
 
    public BSTVisual() {
        setTitle("Árbol de Búsqueda Binaria — BinarySearchTree<T>");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(860, 640);
        setMinimumSize(new Dimension(680, 500));
        setLocationRelativeTo(null);
        getContentPane().setBackground(C_BG);
        for (int v : ARBOL_INICIAL) arbol.insert(v);
        construirUI();
    }
 
    private void construirUI() {
        setLayout(new BorderLayout(12, 12));
        panelArbol = new PanelArbol(arbol);
        add(panelArbol, BorderLayout.CENTER);
 
        JPanel lateral = new JPanel();
        lateral.setLayout(new BoxLayout(lateral, BoxLayout.Y_AXIS));
        lateral.setBackground(C_BG);
        lateral.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 12));
        lateral.setPreferredSize(new Dimension(210, 0));
 
        agregarLabel(lateral, "BST Visual",                  18, Font.BOLD,  C_TEXT);
        agregarLabel(lateral, "BinarySearchTree<Integer>",   11, Font.PLAIN, C_MUTED);
        lateral.add(Box.createVerticalStrut(18));
        agregarLabel(lateral, "Valor", 12, Font.PLAIN, C_MUTED);
        lateral.add(Box.createVerticalStrut(4));
 
        campoValor = new JTextField();
        campoValor.setFont(new Font("Monospaced", Font.PLAIN, 14));
        campoValor.setMaximumSize(new Dimension(Integer.MAX_VALUE, 36));
        campoValor.setAlignmentX(Component.LEFT_ALIGNMENT);
        campoValor.addActionListener(e -> accionInsertar());
        lateral.add(campoValor);
        lateral.add(Box.createVerticalStrut(12));
 
        lateral.add(crearBoton("Insertar", new Color(0x1D9E75), new Color(0x085041), e -> accionInsertar()));
        lateral.add(Box.createVerticalStrut(6));
        lateral.add(crearBoton("Buscar",   new Color(0x378ADD), new Color(0x0C447C), e -> accionBuscar()));
        lateral.add(Box.createVerticalStrut(6));
        lateral.add(crearBoton("Eliminar", new Color(0xD85A30), new Color(0x4A1B0C), e -> accionEliminar()));
        lateral.add(Box.createVerticalStrut(14));
 
        JSeparator sep = new JSeparator();
        sep.setMaximumSize(new Dimension(Integer.MAX_VALUE, 1));
        sep.setForeground(C_BORDER);
        lateral.add(sep);
        lateral.add(Box.createVerticalStrut(10));
        lateral.add(crearBotonTexto("↺  Reiniciar árbol", e -> accionReset()));
        lateral.add(Box.createVerticalGlue());
        lateral.add(crearLeyenda());
        add(lateral, BorderLayout.EAST);
 
        JPanel barraLog = new JPanel(new FlowLayout(FlowLayout.LEFT, 12, 8));
        barraLog.setBackground(new Color(0xF1EFE8));
        barraLog.setBorder(BorderFactory.createMatteBorder(1, 0, 0, 0, C_BORDER));
        etiquetaLog = new JLabel("Ingresa un valor y elige una operación");
        etiquetaLog.setFont(new Font("Monospaced", Font.PLAIN, 12));
        etiquetaLog.setForeground(C_MUTED);
        barraLog.add(etiquetaLog);
        add(barraLog, BorderLayout.SOUTH);
    }
 
    private void agregarLabel(JPanel p, String txt, int size, int style, Color color) {
        JLabel lbl = new JLabel(txt);
        lbl.setFont(new Font("SansSerif", style, size));
        lbl.setForeground(color);
        lbl.setAlignmentX(Component.LEFT_ALIGNMENT);
        p.add(lbl);
    }
 
    private JButton crearBoton(String texto, Color bg, Color bgPress, ActionListener al) {
        JButton btn = new JButton(texto) {
            @Override protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(getModel().isArmed() ? bgPress : bg);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 10, 10);
                super.paintComponent(g);
            }
        };
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("SansSerif", Font.BOLD, 13));
        btn.setContentAreaFilled(false);
        btn.setBorderPainted(false);
        btn.setFocusPainted(false);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.setMaximumSize(new Dimension(Integer.MAX_VALUE, 38));
        btn.setAlignmentX(Component.LEFT_ALIGNMENT);
        btn.addActionListener(al);
        return btn;
    }
 
    private JButton crearBotonTexto(String texto, ActionListener al) {
        JButton btn = new JButton(texto);
        btn.setFont(new Font("SansSerif", Font.PLAIN, 12));
        btn.setForeground(C_MUTED);
        btn.setContentAreaFilled(false);
        btn.setBorderPainted(false);
        btn.setFocusPainted(false);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.setMaximumSize(new Dimension(Integer.MAX_VALUE, 28));
        btn.setAlignmentX(Component.LEFT_ALIGNMENT);
        btn.addActionListener(al);
        return btn;
    }
 
    private JPanel crearLeyenda() {
        JPanel p = new JPanel();
        p.setLayout(new BoxLayout(p, BoxLayout.Y_AXIS));
        p.setBackground(C_BG);
        p.setAlignmentX(Component.LEFT_ALIGNMENT);
        JLabel lbl = new JLabel("Leyenda");
        lbl.setFont(new Font("SansSerif", Font.BOLD, 11));
        lbl.setForeground(C_MUTED);
        p.add(lbl);
        p.add(Box.createVerticalStrut(4));
        Object[][] items = {
            {new Color(0x1D9E75), "Nodo normal"},
            {new Color(0x378ADD), "Visitando"},
            {new Color(0xEF9F27), "Encontrado / Insertado"},
            {new Color(0xD85A30), "Eliminado"},
        };
        for (Object[] it : items) {
            JPanel row = new JPanel(new FlowLayout(FlowLayout.LEFT, 5, 1));
            row.setBackground(C_BG);
            JLabel dot = new JLabel("●");
            dot.setForeground((Color) it[0]);
            dot.setFont(new Font("SansSerif", Font.PLAIN, 14));
            JLabel txt = new JLabel((String) it[1]);
            txt.setFont(new Font("SansSerif", Font.PLAIN, 11));
            txt.setForeground(C_MUTED);
            row.add(dot); row.add(txt);
            p.add(row);
        }
        return p;
    }
 
    // ── ACCIONES ─────────────────────────────
    private Integer leerValor() {
        try { return Integer.parseInt(campoValor.getText().trim()); }
        catch (NumberFormatException e) { return null; }
    }
 
    private void accionInsertar() {
        Integer v = leerValor();
        if (v == null) { log("Ingresa un número válido", 0xD85A30); return; }
        List<BSTNode<Integer>> camino = arbol.insert(v);
        if (camino == null) { log("El valor " + v + " ya existe en el árbol", 0xD85A30); return; }
        log("Insertando " + v + "…", 0x378ADD);
        animarCamino(camino, "VISITANDO", "ENCONTRADO", "NORMAL",
                () -> log("✓  " + v + " insertado correctamente", 0x1D9E75));
    }
 
    private void accionBuscar() {
        Integer v = leerValor();
        if (v == null) { log("Ingresa un número válido", 0xD85A30); return; }
        List<BSTNode<Integer>> camino = arbol.search(v);
        if (camino.isEmpty()) { log("El árbol está vacío", 0xD85A30); return; }
        boolean encontrado = camino.get(camino.size() - 1).getValue().equals(v);
        log("Buscando " + v + "…", 0x378ADD);
        animarCamino(camino,
                "VISITANDO",
                encontrado ? "ENCONTRADO" : "VISITANDO",
                encontrado ? "ENCONTRADO" : "NORMAL",
                () -> {
                    if (encontrado)
                        log("✓  " + v + " encontrado en " + camino.size() + " paso(s)", 0x1D9E75);
                    else {
                        log("✗  " + v + " no existe en el árbol", 0xD85A30);
                        arbol.resetEstados();
                        panelArbol.repaint();
                    }
                });
    }
 
    private void accionEliminar() {
        Integer v = leerValor();
        if (v == null) { log("Ingresa un número válido", 0xD85A30); return; }
 
        // Verificamos existencia ANTES de eliminar (para tener el camino de animación)
        List<BSTNode<Integer>> camino = arbol.search(v);
        boolean existe = !camino.isEmpty() && camino.get(camino.size() - 1).getValue().equals(v);
        if (!existe) { log("✗  " + v + " no existe en el árbol", 0xD85A30); return; }
 
        log("Eliminando " + v + "…", 0x378ADD);
 
        // 1. Animamos el recorrido hasta el nodo objetivo…
        animarCamino(camino, "VISITANDO", "ELIMINADO", "NORMAL", () -> {
            // 2. …luego ejecutamos delete() y refrescamos
            arbol.delete(v);
            arbol.resetEstados();
            panelArbol.repaint();
            log("✓  " + v + " eliminado correctamente", 0x1D9E75);
        });
    }
 
    private void accionReset() {
        if (timerAnim != null) timerAnim.cancel();
        // Eliminar todos los nodos actuales
        List<Integer> vals = new ArrayList<>();
        arbol.getTodosNodos().forEach(n -> vals.add(n.getValue()));
        for (int v : vals) arbol.delete(v);
        // Reconstruir árbol inicial
        for (int v : ARBOL_INICIAL) arbol.insert(v);
        arbol.resetEstados();
        panelArbol.repaint();
        log("Árbol reiniciado a su estado inicial", 0x5F5E5A);
    }
 
    // ── MOTOR DE ANIMACIÓN ────────────────────
    private void animarCamino(List<BSTNode<Integer>> camino,
                               String estadoVisita,
                               String estadoFinal,
                               String estadoPosterior,
                               Runnable onDone) {
        if (timerAnim != null) timerAnim.cancel();
        arbol.resetEstados();
 
        timerAnim = new Timer("bst-anim", true);
        final int[]         idx  = {0};
        final BSTNode<?>[]  prev = {null};
 
        timerAnim.scheduleAtFixedRate(new TimerTask() {
            @Override public void run() {
                SwingUtilities.invokeLater(() -> {
 
                    if (prev[0] != null && !prev[0].estado.equals(estadoFinal))
                        prev[0].estado = estadoPosterior;
 
                    if (idx[0] >= camino.size()) {
                        timerAnim.cancel();
                        panelArbol.repaint();
                        if (onDone != null) onDone.run();
                        return;
                    }
 
                    BSTNode<Integer> actual = camino.get(idx[0]);
                    actual.estado = (idx[0] == camino.size() - 1) ? estadoFinal : estadoVisita;
                    prev[0] = actual;
                    idx[0]++;
                    panelArbol.repaint();
                });
            }
        }, 0, 500);
    }
 
    private void log(String msg, int hex) {
        etiquetaLog.setText(msg);
        etiquetaLog.setForeground(new Color(hex));
    }
 
}
