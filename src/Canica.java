// Esta sera la clase que representara a una canica en el juego,
// cada canica sera un hilo independiente que se movera a traves de una superficie.
// La canica realizará 10 movimientos.
//Cada movimiento será establecido por un número al azar entre 1 y 100 que representará la superficie recorrida por la canica.
public class Canica extends Thread{

    //Creamos las variables de canica
    private String nombre;
    private int totalRecorrido = 0; // Variable para almacenar la distancia total recorrida por la canica

    //Constructor de la clase canica
    public Canica(String nombre) {
        this.nombre = nombre;
    }

    //Metodo run que se ejecutara al iniciar el hilo
    @Override
    public void run() {
        for (int i = 0; i <= 10; i++) {
            int movimiento = (int)(Math.random() * 100) + 1; // Genera un número aleatorio entre 1 y 100
            totalRecorrido += movimiento;
            System.out.println(nombre + " se movió " + movimiento + " centímetros. Total recorrido: " + totalRecorrido);
            try {
                Thread.sleep(1000); // Pausa de 1000 milisegundos entre movimientos
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
    //Metodo para obtener el nombre de la canica
    public String getNombre() {
        return nombre;
    }
    //Metodo para obtener el total recorrido por la canica
    public int getTotalRecorrido() {
        return totalRecorrido;
    }
}
