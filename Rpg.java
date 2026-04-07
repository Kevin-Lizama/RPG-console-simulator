import java.util.Random;
import java.util.Scanner;

public class Rpg {
    public static void main(String[] args) {
        // scanner
        Scanner scan = new Scanner(System.in);
        // se llama random para crear vida y fuerza aleatoria al enemigo
        Random random = new Random();

        // variables
        int vida = 0;
        String nombre = "";
        int rol;
        int fuerza = 0;
        String clase = "";
        int entrenamiento = 1;
        int vidaEnemigo= random.nextInt(50, 60); // se crea vida aleatoria
        int fuerzaEnemigo= random.nextInt(10, 30); // se crea fuerza aleatoria
        int turno;
        String[] inventario = {"Poción", "Hierro", "Pergamino", "Llave Antigua"};
        boolean activo = true;

        do {
            System.out.println();
            System.out.println("======== RPG Console Simulator =========");
            System.out.println("Menu principal");
            System.out.println("¿Qué quieres hacer?");
            System.out.println("1. Crear Personaje");
            System.out.println("2. Entrenar");
            System.out.println("3. Batalla");
            System.out.println("4. Inventario");
            System.out.println("5. Estado del personaje");
            System.out.println("6. Salir");
            System.out.print("Selecciona una opcion:");
            int opcion = scan.nextInt();
            scan.nextLine();  //Limpiar el salto de línea del buffer

            switch (opcion) {
                case 1 -> {
                    System.out.println("Ingrese el nombre del heroe: ");
                    nombre = scan.nextLine();
                    
                    boolean rolValido = true;
                    do {
                        System.out.println("Ingrese el rol del heroe: ");
                        System.out.println("1. Mago");
                        System.out.println("2. Guerrero");
                        System.out.println("3. Arquero");
                        System.out.println("4. Asesino");
                        System.out.println("5. Paladin");
                        rol = scan.nextInt();

                        switch (rol) {
                            case 1 -> {
                                clase = "Mago";
                                vida = 50;
                                fuerza = 100;
                                rolValido = false;
                            }
                            case 2 -> {
                                clase = "Guerrero";
                                vida = 100;
                                fuerza = 50;
                                rolValido = false;
                            }
                            case 3 -> {
                                clase = "Arquero";
                                vida = 75;
                                fuerza = 75;
                                rolValido = false;
                            }
                            case 4 -> {
                                clase = "Asesino";
                                vida = 60;
                                fuerza = 90;
                                rolValido = false;
                            }
                            case 5 -> {
                                clase = "Paladin";
                                vida = 120;
                                fuerza = 40;
                                rolValido = false;
                            }
                            default -> {
                                System.out.println("Opción no válida. Elige nuevamente.");
                            }
                        } // switch cerrado.
                        if (!rolValido) {
                            System.out.println("Has creado un " + clase + " llamado " + nombre + " con " + vida + " de vida y " + fuerza + " de fuerza.");
                        }                        
                    } while (rolValido); // te hace volver si no haz elegido una opcion valida.
                
                }case 2 -> {
                        
                    while (entrenamiento != 0) {
                        System.out.println("\n--- ENTRENAMIENTO ---");
                        System.out.println("1. +5 fuerza");
                        System.out.println("2. +10 vida");
                        System.out.println("0. Terminar");
                        entrenamiento = scan.nextInt();
                        
                        if (entrenamiento == 1) {
                            fuerza += 5;
                            System.out.println("Fuerza aumentada.");
                        } else if (entrenamiento == 2) {
                            vida += 10;
                            System.out.println("Vida aumentada.");
                        } else if (entrenamiento != 0) {
                            System.out.println("Opción inválida.");
                        }
                        
                        System.out.println("Tus stats actuales son:" + "\nVida: " + vida + "\nFuerza: " + fuerza);
                    };
                    
                } case 3 -> {
                    System.out.println("Batalla, espero que sobrevivas xdd");

                    for (turno = 1; turno <= 5; turno++){
                        System.out.println("Vida de nuestro guerrero: " + vida + " y nuestra fuerza es " + fuerza);
                        System.out.println("Vida de nuestro enemigo: " + vidaEnemigo + " y su fuerza es " + fuerzaEnemigo);
                     
                        vida -= fuerzaEnemigo;
                        vidaEnemigo -= fuerza;

                        if (vida <= 0) {
                            System.out.println(" ERAI Compare");
                            break;
                        } else if (vidaEnemigo <= 0) {
                            System.out.println(" GANASTE Prro ");
                            break;
                        } else {
                            System.out.println("El combate continúa...");
                        }
                    }
                    
                }case 4 -> {
                    System.out.println("\n INVENTARIO:");
                    for ( String item : inventario) {
                        System.out.println("- " + item);
                    }
                    System.out.print("\n");




                }case 5 -> {
                    System.out.println("Tu nombre es: " + nombre);
                    System.out.println("Tu clase es: " + clase);
                     
                    
                    if ( vida >= 80 ) {
                        System.out.println( "Tu vida es de: "+ vida  + "Estas en excelente estado, sigue así!");
                    } else if (vida >= 50) {
                        System.out.println("Tu vida es de: " + vida + ". Estas en buen estado, pero ten cuidado.");
                    } else if (vida >= 20) {
                        System.out.println("Tu vida es de"+ vida + "Estas herido, busca una poción o descansa.");
                    } else {
                        System.out.println("Estas gravemente herido, entrena por favor");
                    }
                    System.out.println("Tu fuerza es: " + fuerza);
                    System.out.println("");  

                } case 6 -> {
                    System.out.println("Saliendo del juego...");
                    activo = false;
                }
            }

        } while (activo);
        scan.close();

    }

}