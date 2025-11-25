import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Solicitar número de estudiantes
        System.out.print("Ingrese el número de estudiantes: ");
        int numEstudiantes = sc.nextInt();
        sc.nextLine(); // limpiar buffer

        // Solicitar número de preguntas del examen
        System.out.print("Ingrese el número de preguntas del examen: ");
        int numPreguntas = sc.nextInt();
        sc.nextLine(); // limpiar buffer

        char[] respuestasCorrectas = new char[numPreguntas];
        char[][] respuestasEstudiantes = new char[numEstudiantes][numPreguntas];
        int[] calificaciones = new int[numEstudiantes];

        // Ingresar respuestas correctas
        System.out.println("\nIngrese las respuestas correctas (solo letras A,B,C,D):");
        for (int i = 0; i < numPreguntas; i++) {
            System.out.print("Pregunta " + (i + 1) + ": ");
            respuestasCorrectas[i] = sc.nextLine().toUpperCase().charAt(0);
        }

        // Ingresar respuestas de cada estudiante
        for (int i = 0; i < numEstudiantes; i++) {
            System.out.println("\nRespuestas del estudiante " + (i + 1) + ":");
            for (int j = 0; j < numPreguntas; j++) {
                System.out.print("Pregunta " + (j + 1) + ": ");
                respuestasEstudiantes[i][j] = sc.nextLine().toUpperCase().charAt(0);
            }
        }

        // Calcular calificaciones
        for (int i = 0; i < numEstudiantes; i++) {
            int puntaje = 0;
            for (int j = 0; j < numPreguntas; j++) {
                if (respuestasEstudiantes[i][j] == respuestasCorrectas[j]) {
                    puntaje++;
                }
            }
            calificaciones[i] = puntaje;
        }

        // Calcular promedio
        double suma = 0;
        for (int c : calificaciones) {
            suma += c;
        }
        double promedio = suma / numEstudiantes;

        // Mostrar resultados
        System.out.println("\n===== RESULTADOS =====");
        for (int i = 0; i < numEstudiantes; i++) {
            System.out.println("Estudiante " + (i + 1) + ": " + calificaciones[i] + " aciertos");
        }

        System.out.println("\nPromedio del grupo: " + promedio);
        sc.close();
    }
}


    

