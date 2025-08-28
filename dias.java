import java.util.Scanner;

public class dias {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        // Pedir al usuario introduzca el numero de día
        System.out.print("Introduce número de día (1...7): ");
        int DIA = sc.nextInt();
        switch (DIA) {
            case 1: System.out.println("LUNES");
            break;
            case 2: System.out.println("MARTES");
            break;
            case 3: System.out.println("MIERCOLES");
            break;
            case 4: System.out.println("JUEVES");
            break;
            case 5: System.out.println("VIERNES");
            break;
            case 6: System.out.println("SABADO");
            break;
            case 7: System.out.println("DOMINGO");
            break;
        default: System.out.println("Error de captura");
            break;
        }

    }
}
