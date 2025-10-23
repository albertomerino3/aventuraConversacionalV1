/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package aventuraconversacionalv1;
import java.util.Scanner;
/**
 *
 * @author EAG
 */
public class AventuraConversacionalV1 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        //mensaje de bienvenida
        Scanner sc = new Scanner (System.in);
        boolean salir = false;
        boolean leer = false;
        int energia = 0;
        int opcionElegida= 6;
        int opcionDescanso = 1;
        String opcionPasillo = "izquierda";
        int opcionCarta = 1;
        int opcionFinal = 1;
        double resultado = 0;
        String panelOpcionesClase = "Qué decides hacer? \n"
                + "1) Volver a dormir \n"
                + "2)Jugar a un juego \n"
                + "3)Salir al pasillo \n"
                + "4) Abrir ChatGPT \n"
                + "5) Hacer una llamada \n"
                + "6)Introduce el numero";
        
        String panelPasillo = "Qué decides hacer? (escribe la palabra): \n"
                + "ESCRIBE) izquierda \n"
                + "ESCRIBE) derecha";
        
        String panelDescanso = "QUE PREFIERES \n"
                + "1) leerla \n"
                + "2) NO LEERLA \n";
        
        String panelCarta = "QUIERES SEGUIR ?? \n"
                + "1) volver a dormir... \n"
                + "2) seguir pasillo!!!!";
        
               
        System.out.println("Es de noche, de repente te despiertas en el AULA 6 de EAG, todo está oscuro \n"
                + "y ves un ordenador encendido. Te has quedado dormido en clase, sabes que hay una salida pero noseque\n");
        System.out.println(panelOpcionesClase);
        opcionElegida = sc.nextInt();
        
        switch (opcionElegida){
            case 1:
                System.out.println("Buenas noches... Fin del juego.");
                break;
            case 2:
                System.out.println("NO HAY TIEMPO...Fin del juego.");
                break;

                
            case 3: {
                System.out.println ("!! Elegiste bien !! Salir por la puerta es la mejor opción, no crees?");
                System.out.println(panelPasillo);
                sc.nextLine();
                opcionPasillo = sc.nextLine();
                
                if (opcionPasillo.equals("izquierda")){
                    System.out.println("!! Genial llegaste a la zona DESCANSO !!"
                            + "Encuentras una carta en un libro...");
                    System.out.println(panelDescanso);
                    opcionDescanso = sc.nextInt();
                    
                    if (opcionCarta == 1){
                        System.out.println("    __________________   __________________\n" +
                                        ".-/|                  \\ /                  |\\-.\n" +
                                        "||||                   |                   ||||\n" +
                                        "||||                   |       ~~*~~       ||||\n" +
                                        "||||    --==*==--      |   SI QUIERES      ||||\n" +
                                        "||||    TE QUEDASTE    |    SALIR...       ||||\n" +
                                        "||||                   |                   ||||\n" +
                                        "||||        DORMIDO... |     --==*==--     ||||\n" +
                                        "||||                   |                   ||||\n" +
                                        "||||                   |     SIGUE         ||||\n" +
                                        "||||                   |    EL PASILLO...  ||||\n" +
                                        "||||                   |                   ||||\n" +
                                        "||||__________________ | __________________||||\n" +
                                        "||/===================\\|/===================\\||\n" +
                                        "`--------------------~___~-------------------''");
                        System.out.println(panelCarta);
                        opcionFinal = sc.nextInt();
                        
                        if (opcionFinal == 2){
                            System.out.println("Genial, te has encontrado a REDU en su despacho... "
                                    + "Te ha dado una colleja y te ha dicho buenas noches.");
                        }
                        else {
                            System.out.println("Estás perezoso, a un paso solamente... Fin del juego.");
                        }

                    }
                    else {
                        System.out.println("¿no te gusta leer?...Fin del juego"); //opcionCarta derecha
                    }
                    
                    
                }
                else{
                    System.out.println("Está cerrada, debes volver a PASILLO"); //opcionPasillo2
                }
            }
                break;

            
            case 4 :
                System.out.println("ChatGPT: Gracias por preguntarme , lo mejor sería que salieras del aula no crees? \n"
                        + "!! HAS SALIDO AL PASILLO !!");
                System.out.println(panelPasillo);
                opcionPasillo = sc.nextLine();
                
                if (opcionPasillo.equals("izquierda")){
                    System.out.println("!! Genial llegaste a la zona DESCANSO !!"
                            + "Encuentras una carta en un libro...");
                    System.out.println(panelDescanso);
                    opcionDescanso = sc.nextInt();
                    
                    if (opcionCarta == 1){
                        System.out.println("    __________________   __________________\n" +
                                        ".-/|                  \\ /                  |\\-.\n" +
                                        "||||                   |                   ||||\n" +
                                        "||||                   |       ~~*~~       ||||\n" +
                                        "||||    --==*==--      |   SI QUIERES      ||||\n" +
                                        "||||    TE QUEDASTE    |    SALIR...       ||||\n" +
                                        "||||                   |                   ||||\n" +
                                        "||||        DORMIDO... |     --==*==--     ||||\n" +
                                        "||||                   |                   ||||\n" +
                                        "||||                   |     SIGUE         ||||\n" +
                                        "||||                   |    EL PASILLO...  ||||\n" +
                                        "||||                   |                   ||||\n" +
                                        "||||__________________ | __________________||||\n" +
                                        "||/===================\\|/===================\\||\n" +
                                        "`--------------------~___~-------------------''");
                        System.out.println(panelCarta);
                        opcionFinal = sc.nextInt();
                        
                        if (opcionFinal == 2){
                            System.out.println("Genial, te has encontrado a REDU en su despacho... "
                                    + "Te ha dado una colleja y te ha dicho buenas noches.");
                        }
                        else {
                            System.out.println("Estás perezoso, a un paso solamente... Fin del juego.");
                        }

                    }
                    else {
                        System.out.println("¿no te gusta leer?...Fin del juego"); //opcionCarta derecha
                    }
                    
                    
                }
                else{
                    System.out.println("Está cerrada, debes volver a PASILLO"); //opcionPasillo2
                }
            }
                   
                
                
                break;
            
            case 5 :
                System.out.println("Tienes el móvil apagado, era tu última opción.");
                break;

            case 6 :
               
        }
            
    }

   
