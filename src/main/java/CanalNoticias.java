import java.util.ArrayList;
import java.util.List;

public class CanalNoticias implements Subject {
    private List<Observer> observadores;
    private String ultimaNoticia;

    public CanalNoticias() {
        observadores = new ArrayList<>();
    }

    @Override
    public void registrarObservador(Observer o) {
        observadores.add(o);
    }

    @Override
    public void eliminarObservador(Observer o) {
        observadores.remove(o);
    }

    @Override
    public void notificarObservadores() {
        for (Observer o : observadores) {
            o.update(ultimaNoticia);
        }
    }

    // Método para publicar una nueva noticia
    public void publicarNoticia(String noticia) {
        this.ultimaNoticia = noticia;
        System.out.println("\n[Canal] Nueva noticia publicada: " + noticia);
        notificarObservadores();
    }
}
