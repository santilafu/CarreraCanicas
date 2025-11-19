# 🟢 Carrera de Canicas – Actividad 3 (Programación Multitarea)
## 📌 Descripción de la actividad

En esta actividad se desarrolla un programa en Java que simula una carrera de canicas utilizando programación multitarea.
Cada canica se ejecuta como un hilo independiente y realiza una serie de movimientos aleatorios.

El objetivo es practicar el uso de hilos, pausas, sincronización básica (join) y la comunicación de resultados.

## 🎯 Funcionamiento general

- En la carrera participan 4 canicas.

- Cada canica realiza 10 movimientos.

- Cada movimiento avanza una cantidad aleatoria entre 1 y 100 unidades.

- Después de cada movimiento, el hilo duerme 1 segundo.

- Cada canica acumula su distancia total recorrida.

- Cuando todas finalizan, se determina la ganadora, que es la que más distancia ha recorrido.

## 🧵 Clase Canica

La clase Canica extiende de Thread y representa un participante de la carrera.

- Responsabilidades:

  - Generar 10 movimientos aleatorios.

  - Acumular la distancia recorrida.

  - Dormir 1 segundo entre movimientos.

  - Mostrar el avance por consola.

  - Permitir consultar el nombre y la distancia total mediante getters.

## 🧠 Clase Principal

- La clase Principal es la encargada de:

  - Crear las 4 canicas.

  - Iniciar la carrera ejecutando los hilos.

  - Esperar a que todas terminen mediante join().

  - Calcular la canica ganadora comparando sus recorridos.

  - Mostrar el resultado final por consola.

## 📄 Código de la actividad
```java

Clase Canica
public class Canica extends Thread {

    private String nombre;
    private int totalRecorrido = 0;

    public Canica(String nombre) {
        this.nombre = nombre;
    }

    @Override
    public void run() {
        for (int i = 1; i <= 10; i++) {

            int movimiento = (int) (Math.random() * 100) + 1;
            totalRecorrido += movimiento;

            System.out.println(nombre + " avanzó " + movimiento + 
                    " unidades. Total: " + totalRecorrido);

            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                System.out.println(nombre + " fue interrumpida.");
            }
        }

        System.out.println(nombre + " terminó con un total de " 
                + totalRecorrido + " unidades.");
    }

    public int getTotalRecorrido() {
        return totalRecorrido;
    }

    public String getNombreCanica() {
        return nombre;
    }
}
```
```java
Clase Principal
public class Principal {
public static void main(String[] args) {

        Canica c1 = new Canica("Canica 1");
        Canica c2 = new Canica("Canica 2");
        Canica c3 = new Canica("Canica 3");
        Canica c4 = new Canica("Canica 4");

        c1.start();
        c2.start();
        c3.start();
        c4.start();

        try {
            c1.join();
            c2.join();
            c3.join();
            c4.join();
        } catch (InterruptedException e) {
            System.out.println("Error esperando a las canicas.");
        }

        Canica ganador = c1;

        if (c2.getTotalRecorrido() > ganador.getTotalRecorrido()) ganador = c2;
        if (c3.getTotalRecorrido() > ganador.getTotalRecorrido()) ganador = c3;
        if (c4.getTotalRecorrido() > ganador.getTotalRecorrido()) ganador = c4;

        System.out.println("\nLa canica ganadora es: " 
                + ganador.getNombreCanica() +
                " con " + ganador.getTotalRecorrido() +
                " unidades recorridas.");
    }
}
```
## 🏁 Resultado final

Al ejecutar el programa:

- Se muestran los avances de cada canica en tiempo real.

- Al finalizar las cuatro, se indica qué canica ha recorrido la mayor distancia.

- El programa demuestra el uso correcto de hilos, pausas, generación aleatoria y sincronización con join.