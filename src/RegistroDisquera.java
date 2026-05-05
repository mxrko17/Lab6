import java.util.ArrayList;

public class RegistroDisquera {

    private static RegistroDisquera registroDisquera;

    ArrayList<String> nombreArt = new ArrayList<>();

    private RegistroDisquera() {
        nombreArt = new ArrayList<>();
    }

    public static RegistroDisquera getInstance() {
        if(registroDisquera == null) {
            registroDisquera = new RegistroDisquera();
        }
        return registroDisquera;
    }

    public void registrarArtista(String nombre) {
        nombreArt.add(nombre);
    }

    public void mostrarArtistas() {
        for (String a : nombreArt) {
            System.out.println(a);
        }
    }
}
