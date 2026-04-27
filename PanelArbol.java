import javax.swing.*;
import java.awt.*;
public class PanelArbol extends JPanel {
 
    private static final int RADIO         = 22;
    private static final Color COL_NORMAL     = new Color(0x1D9E75);
    private static final Color COL_VISITA     = new Color(0x378ADD);
    private static final Color COL_ENCONTRADO = new Color(0xEF9F27);
    private static final Color COL_ELIMINADO  = new Color(0xD85A30);
    private static final Color COL_EDGE       = new Color(0x888780);
    private static final Color COL_BG         = new Color(0xF7F6F2);
 
    final BinarySearchTree<Integer> arbol;
 
    public PanelArbol(BinarySearchTree<Integer> arbol) {
        this.arbol = arbol;
        setBackground(COL_BG);
        setBorder(BorderFactory.createLineBorder(new Color(0xD3D1C7), 1, true));
    }
 
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,      RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
 
        if (arbol.getRoot() == null) {
            g2.setColor(new Color(0x888780));
            g2.setFont(new Font("Monospaced", Font.PLAIN, 14));
            String msg = "Árbol vacío — inserta un valor para comenzar";
            FontMetrics fm = g2.getFontMetrics();
            g2.drawString(msg, (getWidth() - fm.stringWidth(msg)) / 2, getHeight() / 2);
            return;
        }
 
        int cx = getWidth() / 2;
        arbol.calcularPosiciones(arbol.getRoot(), cx, 50, cx / 3 + 50);
        dibujarAristas(g2, arbol.getRoot());
        dibujarNodos(g2,   arbol.getRoot());
    }
 
    private void dibujarAristas(Graphics2D g2, BSTNode<Integer> n) {
        if (n == null) return;
        g2.setStroke(new BasicStroke(1.5f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
        g2.setColor(COL_EDGE);
        if (n.getLeft() != null) {
            g2.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 0.45f));
            g2.drawLine(n.x, n.y, n.getLeft().x, n.getLeft().y);
            g2.setComposite(AlphaComposite.SrcOver);
            dibujarAristas(g2, n.getLeft());
        }
        if (n.getRight() != null) {
            g2.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 0.45f));
            g2.drawLine(n.x, n.y, n.getRight().x, n.getRight().y);
            g2.setComposite(AlphaComposite.SrcOver);
            dibujarAristas(g2, n.getRight());
        }
    }
 
    private void dibujarNodos(Graphics2D g2, BSTNode<Integer> n) {
        if (n == null) return;
        dibujarNodos(g2, n.getLeft());
        dibujarNodos(g2, n.getRight());
 
        Color fill;
        switch (n.estado) {
            case "VISITANDO":  fill = COL_VISITA;      break;
            case "ENCONTRADO": fill = COL_ENCONTRADO;  break;
            case "ELIMINADO":  fill = COL_ELIMINADO;   break;
            default:           fill = COL_NORMAL;      break;
        }
 
        g2.setColor(new Color(0, 0, 0, 28));
        g2.fillOval(n.x - RADIO + 2, n.y - RADIO + 3, RADIO * 2, RADIO * 2);
 
        g2.setColor(fill);
        g2.fillOval(n.x - RADIO, n.y - RADIO, RADIO * 2, RADIO * 2);
 
        g2.setStroke(new BasicStroke(1.8f));
        g2.setColor(fill.darker().darker());
        g2.drawOval(n.x - RADIO, n.y - RADIO, RADIO * 2, RADIO * 2);
 
        g2.setColor(Color.WHITE);
        g2.setFont(new Font("Monospaced", Font.BOLD, 13));
        FontMetrics fm = g2.getFontMetrics();
        String txt = String.valueOf(n.getValue());
        g2.drawString(txt, n.x - fm.stringWidth(txt) / 2, n.y + fm.getAscent() / 2 - 1);
    }
}
