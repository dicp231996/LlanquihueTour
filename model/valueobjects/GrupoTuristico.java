package model.valueobjects;

import java.time.LocalTime;
import java.time.DateTimeException;
import java.time.format.DateTimeFormatter;

import model.entities.Turista;
import model.entities.GuiaTuristico;

/**
 * Clase que representa un grupo turístico.
 * Gestiona la información relacionada con un tour, incluyendo los participantes,
 * el horario, el destino y el guía a cargo.
 */

public class GrupoTuristico {
    
    private Turista[] participantes = new Turista[10];
    private LocalTime horaInicio;
    private LocalTime horaTermino;
    private String destino;
    private GuiaTuristico guiaEncargado;
    private int participantesInscritos = 0;
    
    
    //Contructor por defecto

    /**
     * Constructor por defecto.
     * Inicializa las horas de inicio y término en 00:00, asigna un texto
     * por defecto al destino e instancia un nuevo guía turístico básico.
     */
    
    public GrupoTuristico() {
        this.horaInicio = LocalTime.of(0, 0);
        this.horaTermino = LocalTime.of(0, 0);
        this.destino = "Sin destino asignado";
        this.guiaEncargado = new GuiaTuristico();
    }

    //Constructor con atributos

    /**
     * Constructor que inicializa un grupo turístico con los atributos especificados.
     *
     * @param horaInicio    La hora en la que comienza el tour.
     * @param horaTermino   La hora en la que finaliza el tour.
     * @param destino       El lugar o nombre del destino turístico.
     * @param guiaEncargado El guía turístico asignado para liderar el grupo.
     * @throws IllegalArgumentException si el guía turístico proporcionado es nulo.
     */
    
    public GrupoTuristico(LocalTime horaInicio, LocalTime horaTermino, String destino, GuiaTuristico guiaEncargado) {
        this.horaInicio = horaInicio;
        this.horaTermino = horaTermino;
        this.destino = destino;
        this.setGuiaEncargado(guiaEncargado);
        
    }
    
    //Metodos de [Lista de participantes]

    /**
     * Genera un reporte en texto con la lista de todos los turistas inscritos en el grupo.
     *
     * @return Una cadena de texto con los nombres completos enumerados de los participantes,
     * o un mensaje indicando que no hay inscritos si el grupo está vacío.
     */
    
    public String getListadoParticipantes(){
        if (this.participantesInscritos == 0) {
            return "El grupo no tiene participantes inscritos";
        }
        
        StringBuilder reporteParticipantes = new StringBuilder();
        reporteParticipantes.append("==== Lista de participantes del grupo 1 ====\n");
        
        for (int i = 0; i < this.participantesInscritos; i++ ) {
            Turista clienteActual = this.participantes[i];
            reporteParticipantes.append((i + 1)).append(". ").append(clienteActual.getNombres()).append(" ").append(clienteActual.getApellidoPaterno()).append(" ").append(clienteActual.getApellidoMaterno()).append("\n");
        }
        
        return reporteParticipantes.toString();
    }

    /**
     * Inscribe un nuevo turista al grupo.
     * El grupo tiene una capacidad máxima definida por el tamaño del arreglo (10 participantes).
     *
     * @param nuevoCliente El objeto {@code Turista} que se desea inscribir.
     * @throws IllegalStateException si se intenta inscribir un participante cuando el grupo ya está lleno.
     */
    
    public void inscribirParticipante(Turista nuevoCliente) {
        if (this.participantesInscritos >= this.participantes.length) {
            throw new IllegalStateException("Grupo lleno: no se pueden inscribir mas participantes");
        }
        
        this.participantes[this.participantesInscritos] = nuevoCliente;
        this.participantesInscritos++;
    }
    

    //Metodos de [Horario]

    /**
     * Obtiene una representación en texto del horario del tour.
     * Formatea las horas de inicio y término en el formato de 24 horas "HH:mm".
     *
     * @return Una cadena de texto con el rango horario del tour.
     */
    
    public String getHorario() {
        if (this.horaInicio == null || this.horaTermino == null) {
            return "Horario por definir";
        }
        
        DateTimeFormatter formato = DateTimeFormatter.ofPattern("HH:mm");
        
        String inicioStr = this.horaInicio.format(formato);
        String terminoStr = this.horaTermino.format(formato);
        
        return "Tour desde las " + inicioStr + " hrs hasta las " + terminoStr + " hrs";
    }

    /**
     * Establece manualmente el horario de inicio y término del tour.
     *
     * @param hInicio La hora de inicio (formato 0-23).
     * @param mInicio Los minutos de inicio (formato 0-59).
     * @param hFin    La hora de término (formato 0-23).
     * @param mFin    Los minutos de término (formato 0-59).
     * @throws IllegalArgumentException si los valores de horas o minutos están fuera de sus rangos válidos.
     */
    
    public void setHorarioTour(int hInicio, int mInicio, int hFin, int mFin) {
        try {
            LocalTime inicio = LocalTime.of(hInicio, mInicio);
            LocalTime fin = LocalTime.of(hFin, mFin);
            
            this.horaInicio = inicio;
            this.horaTermino = fin;
        } catch (DateTimeException e) {
            throw new IllegalArgumentException("Valores de tiempo inválidos. formato de 24 horas (0-23) y 60 minuitos (00-59)");
        }
    }
    
    //Metodos de [Destino]

    /**
     * Obtiene el destino del tour.
     *
     * @return El nombre del destino turístico.
     */
    
    public String getDestino() {
        return destino;
    }

    /**
     * Establece el destino del tour.
     *
     * @param destino El nombre del destino a asignar.
     */
    
    public void setDestino(String destino) {
        this.destino = destino;
    }

    //Metodos de [Guia turistico]

    /**
     * Obtiene el guía turístico encargado del grupo.
     *
     * @return El objeto {@code GuiaTuristico} asignado.
     */
    
    public GuiaTuristico getGuiaEncargado() {
        return this.guiaEncargado;
    }

    /**
     * Asigna un guía turístico para encargarse del grupo.
     *
     * @param guia El objeto {@code GuiaTuristico} a asignar.
     * @throws IllegalArgumentException si se intenta asignar un valor nulo.
     */
    
    public void setGuiaEncargado(GuiaTuristico guia) {
        if (guia == null) {
            throw new IllegalArgumentException("Guía aun no asignado para este tour");
        }        
        this.guiaEncargado = guia;
    }

    //Instancia de objeto

    /**
     * Retorna un resumen completo del tour en formato de texto.
     * Incluye el destino, el horario, el nombre completo del guía encargado
     * y el listado enumerado de los participantes inscritos.
     *
     * @return Una cadena de texto estructurada con toda la información del tour.
     */
    
    @Override
    public String toString() {
        StringBuilder resumen = new StringBuilder();
        
        resumen.append("=== Resumen del tour ===\n");
        resumen.append("Destino: ").append(this.destino).append("\n");
        
        resumen.append(this.getHorario()).append("\n");
        
        resumen.append("Guia encargado: ").append(this.getGuiaEncargado().getNombres()).append(" ").append(this.getGuiaEncargado().getApellidoPaterno()).append(" ").append(this.getGuiaEncargado().getApellidoMaterno()).append("\n");
        
        resumen.append("\n").append(this.getListadoParticipantes());
        
        return resumen.toString();
    }
    
}
