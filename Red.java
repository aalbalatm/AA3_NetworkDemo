import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;

public class Red {
    ArrayList<Nodo> nodos;

    public Red() {
        nodos = new ArrayList<>();
    }

    public void agregarNodo(Nodo n) {
        if (!nodos.contains(n)) nodos.add(n);
    }

    public void conectar(Nodo a, Nodo b) {
        a.conectar(b);
        b.conectar(a);
    }

    public void mostrar() {
        System.out.println("=== GRAFO ===");
        for (Nodo n : nodos) {
            System.out.println(n + " --> " + listarVecinosDe(n));
        }
    }

    void resetCompromisos() {
        for (Nodo n : nodos) {
            n.setComprometido(false);
        }
    }

    void escanearDesde(Nodo origen) {
        resetCompromisos();
        Queue<Nodo> cola = new LinkedList<>();
        cola.add(origen);
        origen.setComprometido(true);

        while (!cola.isEmpty()) {
            Nodo actual = cola.poll();
            for (Nodo v : actual.getVecinosList()) {
                if (!v.isComprometido() && v.isVulnerable() && !v.firewall) {
                    v.setComprometido(true);
                    cola.add(v);
                }
            }
        }
    }

    Nodo buscarPorIP(String ip) {
        for (Nodo n : nodos)
            if (n.getIp().equals(ip)) return n;
        return null;
    }

    int contarVulnerablesAlcanzables(Nodo origen) {
        int count = 0;
        Queue<Nodo> cola = new LinkedList<>();
        ArrayList<Nodo> visitados = new ArrayList<>();

        cola.add(origen);
        visitados.add(origen);

        while (!cola.isEmpty()) {
            Nodo n = cola.poll();
            for (Nodo v : n.getVecinosList()) {
                if (!visitados.contains(v)) {
                    visitados.add(v);
                    cola.add(v);
                    if (v.isVulnerable()) count++;
                }
            }
        }
        return count;
    }

    String listarVecinosDe(Nodo n) {
        String s = "";
        for (Nodo v : n.getVecinosList()) {
            s += "[" + v.getNombre() + "] ";
        }
        return s;
    }

    ArrayList<Nodo> nodosAislados() {
        ArrayList<Nodo> aislados = new ArrayList<>();
        for (Nodo n : nodos)
            if (n.getVecinosList().isEmpty()) aislados.add(n);
        return aislados;
    }
}
