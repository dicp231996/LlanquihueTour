package model.valueobjects;

/**
 * Clase que representa una dirección física como un Objeto de Valor (Value Object).
 * Encapsula los componentes de una dirección chilena, incluyendo calle, número,
 * comuna y región.
 */

public class Direccion {
    
    private String calle;
    private String numero;
    private String comuna;
    private Region region;

    /**
     * Enumeración que representa las diferentes regiones de Chile.
     * Utiliza como identificador la capital regional o ciudad principal,
     * y almacena el nombre oficial de la región.
     */

    public enum Region {
        ARICA("Arica y Parinacota"),IQUIQUE("Tarapacá"),ANTOFAGASTA("Antofagasta"),COPIAPO("Atacama"),
        LA_SERENA("Coquimbo"),VALPARAISO("Valparaíso"),SANTIAGO("Metropolitana de Santiago"),RANCAGUA("Libertador General Bernardo O'Higgins"),
        TALCA("Maule"),CHILLAN("Ñuble"),CONCEPCION("Biobío"),TEMUCO("La Araucanía"),
        VALDIVIA("Los Ríos"),PUERTO_MONTT("Los Lagos"),COYHAIQUE("Aysén del General Carlos Ibáñez del Campo"),PUNTA_ARENAS("Magallanes y de la Antártica Chilena");
        
        private String region;

        /**
         * Constructor de la enumeración Region.
         *
         * @param region El nombre oficial y completo de la región.
         */
        
        Region(String region) {
            this.region = region;
        }

        /**
         * Obtiene el nombre oficial de la región.
         *
         * @return El nombre de la región como cadena de texto.
         */
        
        public String getRegion() {
            return region;
        }
    }
    
    //Constructor por defecto

    /**
     * Constructor por defecto.
     * Inicializa la calle, número y comuna como cadenas de texto vacías,
     * y establece la región por defecto como SANTIAGO.
     */
    
    public Direccion() {
        this.calle = "";
        this.numero = "";
        this.comuna = "";
        this.region = Region.SANTIAGO;        
    }
    
    //Constructor con atributos

    /**
     * Constructor que inicializa una dirección con los atributos especificados.
     *
     * @param calle  El nombre o designación de la calle.
     * @param numero El número correspondiente a la propiedad o domicilio.
     * @param comuna La comuna en la que se ubica la dirección.
     * @param region La región de Chile asignada (tipo Enum Region).
     * @throws IllegalArgumentException si la región proporcionada es nula.
     */
    
    public Direccion(String calle, String numero, String comuna,Region region) {

        this.calle = calle;
        this.numero = numero;
        this.comuna = comuna;  
        this.setRegion(region);        
    }
    

    //Metodos de [calle]

    /**
     * Obtiene el nombre de la calle de la dirección.
     *
     * @return El nombre de la calle.
     */
    
    public String getCalle() {
        return calle;
    }

    /**
     * Establece el nombre de la calle de la dirección.
     *
     * @param calle El nombre de la calle a asignar.
     */
    
    public void setCalle(String calle) {
        this.calle = calle;
    }
    
    //Metodos de [número]

    /**
     * Obtiene el número de la dirección.
     *
     * @return El número de la dirección.
     */
    
    public String getNumero() {
        return numero;
    }

    /**
     * Establece el número de la dirección.
     *
     * @param numero El número a asignar.
     */
    
    public void setNumero(String numero) {
        this.numero = numero;
    }
    
    //Metodos de [comuna]

    /**
     * Obtiene la comuna de la dirección.
     *
     * @return El nombre de la comuna.
     */
    
    public String getComuna() {
        return comuna;
    }

    /**
     * Establece la comuna de la dirección.
     *
     * @param comuna La comuna a asignar.
     */
    
    public void setComuna(String comuna) {
        this.comuna = comuna;
    }
        
    //Metodos de [region]

    /**
     * Obtiene la región asociada a la dirección.
     *
     * @return La región actual (Enum Region).
     */
    
    public Region getRegion() {
        return region;        
    }

    /**
     * Establece la región de la dirección con su respectiva validación.
     *
     * @param region La nueva región a asignar.
     * @throws IllegalArgumentException si el valor de region es null.
     */
    
    public void setRegion(Region region) {
        if (region == null) {
            throw new IllegalArgumentException("Región no definida");
        }
        this.region = region;
    }

    //Instancia de objeto

    /**
     * Retorna una representación en formato de texto de la dirección completa.
     * El formato devuelto es: "[calle] [número], [comuna], [nombre oficial de la región]".
     *
     * @return Una cadena de texto que representa la dirección formateada.
     */
    
    @Override
    public String toString() {
        StringBuilder direccionFormato = new StringBuilder();
        
        direccionFormato.append(this.calle).append(" ");
        direccionFormato.append(this.numero).append(", ");
        direccionFormato.append(this.comuna).append(", ");
        direccionFormato.append(this.region.getRegion());
        
        return direccionFormato.toString();
    }
        
}