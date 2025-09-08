import java.util.Scanner;

 class Trabajo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("=== MENÚ PRINCIPAL ===");
            System.out.println("1. Ejemplo 1 - Void");
            System.out.println("2. Ejemplo 2 - Void");
            System.out.println("3. Ejemplo 1 - Static");
            System.out.println("4. Ejemplo 2 - Static");
            System.out.println("5. Ejemplo 1 - Intancia");
            System.out.println("6. Ejemplo 2 - Instancia");
            System.out.println("7. Ejemplo 1 - Main");
            System.out.println("8. Ejemplo 2 - Main");
            System.out.println("9. Salir");
            opcion = sc.nextInt();

            switch (opcion) {
                case 1:
                    EjVoid1();
                    break;
                case 2:
                    Ejvoid2();
                    break;
                case 3:
                    Ejstatic1();
                    break;
                case 4:
                    Ejstatic2();
                    break;
                case 5:
                    EjInstancia1();
                    break;
                case 6:
                    EjInstancia2();
                    break;
                case 7:
                    Ejmain1();
                    break;
                case 8:
                    Ejmain2();
                    break;
                case 9:
                    System.out.println("Saliendo del programa...");
                    break;
                default:
                    System.out.println("Opción no válida. Intente de nuevo.");
            }
        } while (opcion != 9);

        sc.close();
    }

    static void EjVoid1() {
        System.out.println("[Evento]");
    }

    static void Ejvoid2() {
        System.out.println("hola mundo");
    }

    static void Ejstatic1() {
        int resultado= 2 + 3;
        System.out.println(resultado);
    }
    static void mostrarresultado() {
        Ejstatic1();
    }

    static void Ejstatic2() {
        int resultado = dividir(6, 2);
        System.out.println("el resultado es"+resultado);
    }
    static int dividir(int x, int y) {
        return x/y;
    }

    static void EjInstancia1() {
        class Persona {
            String nombre;

            public Persona(String nombre) {
                this.nombre = nombre;
            }

            public void mostrarNombre() {
                System.out.println("me llamo "+nombre );
            }
        }
        Persona p = new Persona("carlos");
        p.mostrarNombre();

    }
    static void EjInstancia2() {
         class Persona {
            int edad;

            public Persona(int edad) {
                this.edad = edad;
            }

            public void mostrarEdad() {
                System.out.println("Tengo " + edad + " años.");
            }
        }
        Persona p = new Persona(25);
        p.mostrarEdad();
    }

    static void Ejmain1() {
         class SistemaUsuarios {
             public static void main(String[] args) {
                GestorUsuarios gestor = new GestorUsuarios();
                gestor.iniciarSesion();
            }
        }
        GestorUsuarios gestor = new GestorUsuarios();
        gestor.iniciarSesion();
    }

    static void Ejmain2() {
         class SistemaTareas {
            public static void main(String[] args) {
                GestorTareas tareas = new GestorTareas();
                tareas.mostrarTareas();
            }
        }
        GestorTareas tareas = new GestorTareas();
        tareas.mostrarTareas();
    }

}

// clases de apoyo
class GestorUsuarios {
    public void iniciarSesion() {
        System.out.println("=== Sistema de Usuarios ===");
        System.out.println("Iniciando sesión...");
        System.out.println("Usuario autenticado correctamente.");
    }
}
class GestorTareas {
    public void mostrarTareas() {
        System.out.println("=== Lista de Tareas ===");
        String[] tareas = {"Tarea 1: Estudiar Java", "Tarea 2: Hacer ejercicio", "Tarea 3: Leer un libro"};
        for (String tarea : tareas) {
            System.out.println(tarea);
        }
    }
}
