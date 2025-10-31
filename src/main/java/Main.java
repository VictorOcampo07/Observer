public class Main {
    public static void main(String[] args) {
        CanalNoticias canal = new CanalNoticias();

        // Crear suscriptores
        Observer suscriptor1 = new Suscriptor("Ana");
        Observer suscriptor2 = new Suscriptor("Carlos");
        Observer suscriptor3 = new Suscriptor("Laura");

        // Registrarlos al canal
        canal.registrarObservador(suscriptor1);
        canal.registrarObservador(suscriptor2);
        canal.registrarObservador(suscriptor3);

        // Publicar noticias
        canal.publicarNoticia("Nuevo parque abre en la ciudad");
        canal.publicarNoticia("El precio del café sube un 10%");
    }
}

