import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public class BinarySearchTree<T extends Comparable<T>> {
    private BSTNode<T> root;

   public BinarySearchTree() {
        this.root = null;
    }
 
    public BSTNode<T> getRoot() { return root; }
 
    // Devuelve el camino recorrido para la animación; null si el valor ya existe.
    public List<BSTNode<T>> insert(T value) {
        List<BSTNode<T>> path = new ArrayList<>();
        root = insertRec(root, value, path);
        return path.isEmpty() ? null : path; // null = duplicado
    }
 
    private BSTNode<T> insertRec(BSTNode<T> node, T value, List<BSTNode<T>> path) {
        if (node == null) {
            BSTNode<T> nuevo = new BSTNode<>(value);
            path.add(nuevo);
            return nuevo;
        }
        path.add(node);
        int cmp = value.compareTo(node.getValue());
        if (cmp < 0) {
            node.setLeft(insertRec(node.getLeft(), value, path));
        } else if (cmp > 0) {
            node.setRight(insertRec(node.getRight(), value, path));
        } else {
            path.clear(); // duplicado: señal para la UI
        }
        return node;
    }
 
    // ── SEARCH ───────────────────────────────
    // Devuelve el camino; el último nodo es el encontrado (si existe).
    public List<BSTNode<T>> search(T value) {
        List<BSTNode<T>> path = new ArrayList<>();
        searchRec(root, value, path);
        return path;
    }
 
    private boolean searchRec(BSTNode<T> node, T value, List<BSTNode<T>> path) {
        if (node == null) return false;
        path.add(node);
        if (value.equals(node.getValue())) return true;
        return value.compareTo(node.getValue()) < 0
                ? searchRec(node.getLeft(),  value, path)
                : searchRec(node.getRight(), value, path);
    }
 
    // ── DELETE ───────────────────────────────
    // Devuelve el camino de búsqueda para la animación.
    // El nodo objetivo queda marcado ELIMINADO antes de ser removido del árbol.
    public List<BSTNode<T>> delete(T value) {
        // Primero buscamos para obtener el camino visual
        List<BSTNode<T>> path = search(value);
        if (path.isEmpty()) return Collections.emptyList();
 
        BSTNode<T> target = path.get(path.size() - 1);
        if (!target.getValue().equals(value)) return Collections.emptyList();
 
        // Marcamos visualmente antes de modificar el árbol
        target.estado = "ELIMINADO";
 
        // Ejecutamos la eliminación real
        root = deleteRec(root, value);
        return path;
    }
 
    private BSTNode<T> deleteRec(BSTNode<T> node, T value) {
        if (node == null) return null;
 
        int cmp = value.compareTo(node.getValue());
 
        if (cmp < 0) {
            // El valor está en el subárbol izquierdo
            node.setLeft(deleteRec(node.getLeft(), value));
 
        } else if (cmp > 0) {
            // El valor está en el subárbol derecho
            node.setRight(deleteRec(node.getRight(), value));
 
        } else {
            // Nodo encontrado — tres casos:
 
            // Caso 1: hoja (sin hijos)
            if (node.getLeft() == null && node.getRight() == null) {
                return null;
            }
            // Caso 2a: solo hijo derecho
            if (node.getLeft() == null) {
                return node.getRight();
            }
            // Caso 2b: solo hijo izquierdo
            if (node.getRight() == null) {
                return node.getLeft();
            }
            // Caso 3: dos hijos → sucesor inorden (mínimo del subárbol derecho)
            BSTNode<T> sucesor = minimoNodo(node.getRight());
            node.setValue(sucesor.getValue()); // reemplazar valor en sitio
            node.estado = "NORMAL";
            node.setRight(deleteRec(node.getRight(), sucesor.getValue()));
        }
        return node;
    }
 
    private BSTNode<T> minimoNodo(BSTNode<T> node) {
        while (node.getLeft() != null) node = node.getLeft();
        return node;
    }
 
    // ── UTILIDADES ────────────────────────────
    public void resetEstados() { resetRec(root); }
 
    private void resetRec(BSTNode<T> node) {
        if (node == null) return;
        node.estado = "NORMAL";
        resetRec(node.getLeft());
        resetRec(node.getRight());
    }
 
    public List<BSTNode<T>> getTodosNodos() {
        List<BSTNode<T>> lista = new ArrayList<>();
        inorden(root, lista);
        return lista;
    }
 
    private void inorden(BSTNode<T> n, List<BSTNode<T>> lista) {
        if (n == null) return;
        inorden(n.getLeft(), lista);
        lista.add(n);
        inorden(n.getRight(), lista);
    }
 
    public void calcularPosiciones(BSTNode<T> nodo, int x, int y, int spread) {
        if (nodo == null) return;
        nodo.x = x;
        nodo.y = y;
        calcularPosiciones(nodo.getLeft(),  x - spread, y + 60, Math.max(spread / 2, 28));
        calcularPosiciones(nodo.getRight(), x + spread, y + 60, Math.max(spread / 2, 28));
    }
}
