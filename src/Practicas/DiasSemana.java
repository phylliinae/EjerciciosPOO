package Practicas;

public class DiasSemana {
    static void main(String[] args) {

        int dia = 3;

        switch (dia) {
            case 1:
                System.out.println("Lunes");
                break;
            case 2:
                System.out.println("Martes");
                break;
            case 3:
                System.out.println("Miércoles");
                break;
            case 4:
                System.out.println("Jueves");
                break;
            case 5:
                System.out.println("Viernes");
                break;
            case 6:
                System.out.println("Sábado");
                break;
            case 7:
                System.out.println("Domingo");
                break;
            default:
                System.out.println("Día inválido");
        }

        int dia2 = 3;

        if (dia2 == 1) {
            System.out.println("Lunes");
        } else if (dia2 == 2) {
            System.out.println("Martes");
        } else if (dia2 == 3) {
            System.out.println("Miércoles");
        } else if (dia2 == 4) {
            System.out.println("Jueves");
        } else if (dia2 == 5) {
            System.out.println("Viernes");
        } else if (dia2 == 6) {
            System.out.println("Sábado");
        } else if (dia2 == 7) {
            System.out.println("Domingo");
        } else {
            System.out.println("Día inválido");
        }



    }

}
