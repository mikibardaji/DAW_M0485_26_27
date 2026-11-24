package jocpreguntes;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


import java.util.Scanner;

/**
 *
 * @author José Antonio
 */
public class prreguntasJose {

    public static String preguntaPrimera() {
        String resposta;
        Scanner scan = new Scanner(System.in);
        System.out.println("***Bienvenido al juego de las capitales***");
        System.out.println("Primera pregunta:");
        System.out.println("Cual es la capital de Francia:");
        System.out.println("Barcelona");
        System.out.println("Pekin");
        System.out.println("Paris");
        System.out.println("Marsella");
        resposta = scan.nextLine();
        if (resposta.equalsIgnoreCase("Barcelona")) {
            return resposta;
        } else if (resposta.equalsIgnoreCase("Pekin")) {
            return resposta;

        } else if (resposta.equalsIgnoreCase("Paris")) {
            return resposta;

        } else if (resposta.equalsIgnoreCase("Marsella")) {
            return resposta;

        }
        return resposta.toUpperCase();
    }

    public static int respostaPrimera(String resposta1) {
        if (resposta1.equalsIgnoreCase("Barcelona") || resposta1.equalsIgnoreCase("b.- Pekin")
                || resposta1.equalsIgnoreCase("c.- Paris") || resposta1.equalsIgnoreCase("d.- Marsella")) {
            if (resposta1.equalsIgnoreCase("Paris")) {
                System.out.println("¡¡¡CORRECTO!!!");
                return 1;
            }
            if (resposta1.equalsIgnoreCase("Barcelona")) {
                System.out.println("Incorrecto, la respuesta ermpiza por la P y termina  en s");
                return 0;
            }
            if (resposta1.equalsIgnoreCase("Pekin")) {
                System.out.println("¡¡NO!! casi, la respuesta correcta tambien empieza por la P");
                return 0;
            }
            if (resposta1.equalsIgnoreCase("Marsella")) {
                System.out.println("puff estudia un poco chaval, es Paris...");
                return 0;
            }
        } else {
            System.out.println("Respuesta no valida debe intrroducir una de las opciones...");
            return 0;

        }
        return 0;
    }
        public static String preguntaSegunda() {
        String resposta;
        Scanner scan = new Scanner(System.in);
        
        System.out.println("Segunda pregunta:");
        System.out.println("Cual es la capital de Australia:");
        System.out.println("Buenos aires");
        System.out.println("Austria");
        System.out.println("Londres");
        System.out.println("Camberra");
        resposta = scan.nextLine();
        if (resposta.equalsIgnoreCase("Buenos aires")) {
            return resposta;
        } else if (resposta.equalsIgnoreCase("Austria")) {
            return resposta;

        } else if (resposta.equalsIgnoreCase("Londres")) {
            return resposta;

        } else if (resposta.equalsIgnoreCase("Camberra")) {
            return resposta;

        }
        return resposta.toUpperCase();
    }
        public static int respostaSegunda(String resposta) {
        if (resposta.equalsIgnoreCase("Buenos aires") || resposta.equalsIgnoreCase("Austria")
                || resposta.equalsIgnoreCase("Londres") || resposta.equalsIgnoreCase("Camberra")) {
            if (resposta.equalsIgnoreCase("Londres")) {
                System.out.println("Incorrecto. Esta era trampa, Londres es la capital de Reino Unido");
                return 0;
            }
            if (resposta.equalsIgnoreCase("Buenos aires")) {
                System.out.println("Incorrecto, Buenos aires es lacpital de Argentina");
                return 0;
            }
            if (resposta.equalsIgnoreCase("Austria")) {
                System.out.println("¡¡NO!! Austria, aunque se parece muchoo el nombre es un pais");
                return 0;
            }
            if (resposta.equalsIgnoreCase("Camberra")) {
                System.out.println("¡¡¡CORRECTO!!!");
                return 1;
            }
        } else {
            System.out.println("Respuesta no valida debe introducir una de las opciones...");
            return 0;
        }
        return 0;
    }

}
