
package pkg25550688_exa1;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
int natacion, ciclismo, carrera;
Scanner robot = new Scanner(System.in);
System.out.println("Cual fue tu tiempo en minutos en natacion?");
natacion = robot.nextInt();

System.out.println("Cual fue tu tiempo en minutos en ciclismo?");
ciclismo = robot.nextInt();

System.out.println("Cual fue tu tiempo en minutos en carrera?");
carrera = robot.nextInt();

int resultado = natacion + ciclismo + carrera;

if((resultado => 120) && (resultado => 60)){
   System.out.println("Excelente");
}
    }
}


    
