import java.util.ArrayList;

public class Nodo {
    String nombre;
    String ip;
    boolean firewall;
    boolean vulnerable;
    boolean comprometido;
    ArrayList<Nodo> vecinos;

    public Nodo(String nombre, String ip, boolean firewall, boolean vulnerable) {
        this.nombre = nombre;
        this.ip = ip;
        this.firewall = firewall;
        this.vulnerable = vulnerable;
        this.comprometido = false;
        this.vecinos = new ArrayList<>();
    }

    void conectar(Nodo otro) {
        if (!vecinos.contains(otro)) {
            vecinos.add(otro);
        }
    }

    public String getNombre() {
         return nombre; 
    }
    public String getIp() { 
        return ip; 
    
    }
    public boolean isVulnerable() { 
        return vulnerable; 
    }
    public boolean isComprometido() { 
        return comprometido;
     }
    public ArrayList<Nodo> getVecinosList() { 
        return vecinos; 
    }

    public void setComprometido(boolean v) {
        comprometido = v;
    }

    @Override
    public String toString() {
        String s = nombre + " (" + ip + ")";
        if (firewall) s += " [FW]";
        if (vulnerable) s += " [VULN]";
        if (comprometido) s += " [PWN]";
        return s;
    }
}
