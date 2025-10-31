public class Suscriptor implements Observer {
    private String nombre;

    public Suscriptor(String nombre) {
        this.nombre = nombre;
    }
    @Override
    public void update(String noticia) {
        System.out.println(nombre + " ha recibido la noticia: " + noticia);
    }
}

