import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner cs = new Scanner(System.in);


        System.out.println("Ingresa tu nombre");
        String name = cs.nextLine();
        System.out.println("Ingresa tus horas trabajadas");
        double horas = cs.nextFloat();
        System.out.println("Ingresa tu pago por hora");
        double pagoporhora = cs.nextFloat();

        double bruto= horas*pagoporhora;
        double isr= bruto*.10;
        double salariofinal = bruto-isr;

        System.out.println("Emplado "+name+" Salario final "+salariofinal+" isr "+isr+" Sueldo bruto "+bruto);
        if(salariofinal>=12000){
            System.out.println("Empleado con ingresos altos");
        }
    }
}
