package app;

import java.time.LocalTime;
import java.util.ArrayList;
import model.entities.GuiaTuristico;
import model.entities.Turista;
import model.entities.GuiaTuristico.NivelDeIngles;
import model.valueobjects.Direccion;
import model.valueobjects.Rut;
import model.valueobjects.Direccion.Region;
import model.valueobjects.GrupoTuristico;

/**
 * Clase principal que actúa como punto de entrada de la aplicación LlanquihueTour.
 * Simula un sistema de gestión turística, instanciando guías, turistas y grupos de viaje
 * mediante datos de prueba ("Pseudo bases de datos"), para luego mostrar un resumen de los
 * grupos y sus participantes en consola.
 * @author Daniel Campos
 * @version 1.0.0
 */

public class LlanquihueTour {

    /**
     * Método principal que ejecuta la lógica de la aplicación.
     * Crea arreglos de datos simulados para generar objetos de dominio y muestra
     * la información resultante de los grupos turísticos configurados.
     *
     * @param args Argumentos de la línea de comandos (no utilizados en esta implementación).
     */

    public static void main(String[] args) {

        //Pseudo base de datos guias turisticos
        
        String[] nombresGuiasDB = {"Karina Andrea","Constanza Graciela","José Ignacio"};
        String[] apellidoPaternoGuiasDB = {"Epullanca","Arroyo","Caceres"};
        String[] apellidoMaternoGuiasDB = {"Melo","Donoso","Lopez"};
        String[] nacionalidadGuiasDB = {"Chilena","Chilena","Chilena"};
        String[] rutGuiasDB = {"15.456.852-7","18.419.784-9","15.277.712-7"};
        String[] calleGuiasDB = {"García Hurtado de Mendoza","Clemente Horn","Errázuriz"};
        String[] numeroGuiasDB = {"771","30","200"};
        String[] comunaGuiasDB = {"LLanquihue","Puerto Varas","Frutillar"};
        Region[] regionesGuiasDB = {Region.PUERTO_MONTT,Region.PUERTO_MONTT,Region.PUERTO_MONTT};
        NivelDeIngles[] nivelDeInglesGuiasDB = {NivelDeIngles.A2,NivelDeIngles.B1,NivelDeIngles.C2};
        String[] especialidadesGuiasDB = {"Zona Histórica","Ecoturismo","Alta Montaña"};
        boolean[] primerosAuxiliosGuiasDB = {false,false,true};
        boolean[] capacitadoParaRescateGuiasDB = {false,false,true};
        
        //Creación de instancias de Guia turistico
        
        ArrayList<GuiaTuristico> baseDatosGuias = new ArrayList<>();
        
        for (int i= 0; i< nombresGuiasDB.length; i++) {
            
            Rut rutGuia = new Rut(rutGuiasDB[i]);
            
            Direccion direccionGuia = new Direccion(calleGuiasDB[i],numeroGuiasDB[i],comunaGuiasDB[i],regionesGuiasDB[i]);
            
            
            GuiaTuristico nuevoGuia = new GuiaTuristico (
                    nombresGuiasDB[i],
                    apellidoPaternoGuiasDB[i],
                    apellidoMaternoGuiasDB[i],
                    nacionalidadGuiasDB[i],
                    rutGuia,
                    direccionGuia,
                    nivelDeInglesGuiasDB[i],
                    especialidadesGuiasDB[i], 
                    primerosAuxiliosGuiasDB[i],
                    capacitadoParaRescateGuiasDB[i]
            );
            
            baseDatosGuias.add(nuevoGuia);
        }
        
        //Pseudo base de datos de grupos turisticos
        
        int[] horaInicioDB = {8,10,13};
        int[] minutoInicioDB = {0,30,30};
        int[] horaTerminoDB = {10,13,16};
        int[] minutoTerminoDB = {30,30,0};
        String[] destinoDB = {"Monumento a los colonos Alemanes","Humedal el Loto","Ascenso al volcan Osorno"};
        
        //Creacion de instancias de grupos turisticos
        
        ArrayList<GrupoTuristico> baseDatosGruposTuristicos = new ArrayList<>();
        
        for (int i=0; i < baseDatosGuias.size();i++) {
            
            
            GrupoTuristico nuevoGrupo = new GrupoTuristico (
                    LocalTime.of(horaInicioDB[i],minutoInicioDB[i]),
                    LocalTime.of(horaTerminoDB[i],minutoTerminoDB[i]),
                    destinoDB[i],
                    baseDatosGuias.get(i)
            );
            
            baseDatosGruposTuristicos.add(nuevoGrupo);
        }


        //Pseudo base de datos turistas
        
        String[] nombresTuristasDB = {"Daniel Ignacio","Catalina Jaqueline","Vicente Andres","Katherine Alejandra","Mical Febe","Nadiezdha Scarlett","Zachenzka Janet","Jezhiel Jimena","Pablo Andres","Nicolas"};
        String[] apellidoPaternoTuristasDB = {"Campos","Espinoza","Espinoza","Gacitua","Venegas","Zapata","Zalem","Jimenez","Quezada","Urquiza"};
        String[] apellidoMaternoTuristasDB = {"Pérez","Valenzuela","Muñoz","Huerta","Epullanca","Norambuena","Castillo","Ramos","Roa","Cruz"};
        String[] nacionalidadTuristasDB = {"Chilena","Chilena","Chilena","Chilena","Chilena","Chilena","Chilena","Chilena","Chilena","Chilena"};
        String[] rutTuristasDB = {"12.345.678-5","19.876.543-0","21.334.556-k","15.998.112-4","17.443.221-8","11.223.344-5","20.556.778-9","14.112.233-1","16.887.990-2","22.111.444-K"};
        String[] calleTuristasDB = {"21 de Mayo","Av. Brasil","Francisco de Aguirre","Av. Libertad","Av. Pedro de Valdivia","Barros Arena","Av. Alemania","Los Robles","Baquedano","Bories"};
        String[] numeroTuristasDB = {"150","890","405","1200","33","550","102","300","77","901"};
        String[] comunaTuristasDB = {"Arica","Antofagasta","La serena","Viña del Mar","Providencia","Concepción","Temuco","Valdivia","Coyhaique","Punta Arenas"};
        Region[] regionesTuristasDB = {Region.ARICA,Region.ANTOFAGASTA,Region.LA_SERENA,Region.VALPARAISO,Region.SANTIAGO,Region.CONCEPCION,Region.TEMUCO,Region.VALDIVIA,Region.COYHAIQUE,Region.PUNTA_ARENAS}; 
        String[] habitacionReservada = {"D405","B202","A113","E505","C308","D403","A103","B208","E500","C315"};
        int[] diasReserva = {4,5,6,7,8,2,8,6,15,3};

        //Creación de instancias de turistas
        
        ArrayList<Turista> baseDatosTuristas = new ArrayList<>();
        
        for (int i= 0; i < nombresTuristasDB.length; i++) {
            Rut rutTurista = new Rut(rutTuristasDB[i]);
            Direccion direccionTurista = new Direccion(calleTuristasDB[i],numeroTuristasDB[i],comunaTuristasDB[i],regionesTuristasDB[i]);
            
            Turista nuevoTurista = new Turista(
                    nombresTuristasDB[i],
                    apellidoPaternoTuristasDB[i],
                    apellidoMaternoTuristasDB[i],
                    nacionalidadTuristasDB[i],
                    rutTurista,
                    direccionTurista,
                    habitacionReservada[i],
                    diasReserva[i],
                    baseDatosGruposTuristicos.get(2)                    
            );
            baseDatosTuristas.add(nuevoTurista);
        }
        
        for (Turista turistaInscrito : baseDatosTuristas) {
            baseDatosGruposTuristicos.get(2).inscribirParticipante(turistaInscrito);
        }
        
        //Salida de datos
       
        System.out.println("==== Registro guias turisticos ====\n");
        
        for (int i=0; i < baseDatosGruposTuristicos.size(); i++) {
            System.out.println("Grupo " + (i + 1));
            System.out.println(baseDatosGruposTuristicos.get(i).toString());
            System.out.println("----------------------------------------");
        }

    }
    
}
