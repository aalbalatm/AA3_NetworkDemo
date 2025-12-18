import java.util.ArrayList;

public class Red {
        ArrayList<Nodo> nodos;

      public Red() {
        nodos = new ArrayList<>();
    }

    public void agregarNodo(Nodo n) {
        if (!nodos.contains(n)) {
            nodos.add(n);
        }
    }
    public void conectar(Nodo a, Nodo b) {
        a.conectar(b);
        b.conectar(a);
    }

    public void mostrar() {
        System.out.println("=== GRAFO ===");
        for (Nodo n : nodos) {
            System.out.println(n.getNombre() + " --> " + n.getVecinos());
        }
    }


     
    void resetCompromisos() {
        for (Nodo n : nodos){
            n.setComprometido(false);
            n.setVisitado(false);
        }
    }

    void escanearDesde(Nodo origen) {
        // TODO: BFS desde origen - https://www.geeksforgeeks.org/dsa/breadth-first-search-or-bfs-for-a-graph/
        // Reglas:
        // - si un nodo visitado es vulnerable => comprometido=true
        // - si un nodo visitado es firewall => NO se propaga a sus vecinos
    }

    Nodo buscarPorIP(String ip) {
        for( Nodo n : nodos){
            if (n.getIp().equals(ip)){
                return n;
            }
        }
        return null;
    }
  
        int contarVulnerablesAlcanzables(Nodo origen) {
            // Contar vulnerables alcanzables desde origen (BFS)
            return 0;
        }

        String listarVecinosDe(Nodo n) {
            // Listar vecinos (iterar vecinos)
            return "";
        }

        ArrayList<Nodo> nodosAislados() {
            // Obtener nodos aislados (vecinos.size()==0)
            return new ArrayList<>();
        }
}
