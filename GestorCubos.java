import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class GestorCubos {
    ArrayList<Cubo> cubos = new ArrayList<>();

    public GestorCubos(){
        cubos = new ArrayList<>();
    }
    public void agregarCubo(Cubo cubo){
        cubos.add(cubo);
    }

    public void ordenarPorVolumen() {
        Collections.sort(cubos, Comparator.comparing(Cubo::calcularVolumen));
    }
    public boolean cabeDentro (Cubo a, Cubo b){
        return a.getLado() < b.getLado();
    }

    public ArrayList<Cubo> getCubos() {
        return cubos;
    }
}
