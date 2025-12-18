import java.util.ArrayList;

public class Nodo {
    String nombre;
    String ip;
    boolean firewall;
    boolean vulnerable;
    boolean comprometido;
    ArrayList<Nodo> vecinos;

    Nodo(String nombre, String ip, boolean firewall, boolean vulnerable) {
        this.nombre = nombre;
        this.vecinos = new ArrayList<>();
        this.ip = ip;
        this.firewall = firewall;
        this.vulnerable = vulnerable;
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
    
    public boolean getVulnerable() {
        return vulnerable;
    }

    public boolean getComprometido() {
        return comprometido;
    }
    
     public String getVecinos() {
        String tmp = "";
        for (Nodo v : vecinos) {
            tmp += "[" + v.getNombre() + "] ";
        }
        return tmp;
    }

    @Override
    public String toString() {
        // TODO: devolver algo tipo:
        // "WebServer (172.16.0.10) [VULN] [PWN]" etc.
        return "WebServer" + ip + "[" + vulnerable + "]" + "[" + comprometido + "]";
    }
}