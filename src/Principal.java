//Clase Principal
public class Principal {
    public static void main(String[] args) {
        //Creamos las canicas
        Canica canica1 = new Canica("Canica 1");
        Canica canica2 = new Canica("Canica 2");
        Canica canica3 = new Canica("Canica 3");
        Canica canica4 = new Canica("Canica 4");
        //Iniciamos las canicas
        canica1.start();
        canica2.start();
        canica3.start();
        canica4.start();
        //Esperamos a que terminen las canicas
        try {
            canica1.join();
            canica2.join();
            canica3.join();
            canica4.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        //Elegimos al ganador
        Canica ganadora = canica1;
        if (canica2.getTotalRecorrido() > ganadora.getTotalRecorrido()) {
            ganadora = canica2;
        }
        if (canica3.getTotalRecorrido() > ganadora.getTotalRecorrido()) {
            ganadora = canica3;
        }
        if (canica4.getTotalRecorrido() > ganadora.getTotalRecorrido()) {
            ganadora = canica4;
        }
        //Mostramos el ganador
        System.out.println("La canica ganadora es: " + ganadora.getNombre() + " con un recorrido de " + ganadora.getTotalRecorrido() + " centímetros.");
    }
}
