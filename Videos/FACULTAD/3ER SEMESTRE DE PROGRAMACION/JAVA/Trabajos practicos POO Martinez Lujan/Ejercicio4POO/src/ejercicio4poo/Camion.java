package ejercicio4poo;

public class Camion {
    private String patente;
    private String chofer;
    private String carga;
    private String hora;

    public Camion(String patente, String chofer, String carga, String hora) {
        this.patente = patente;
        this.chofer = chofer;
        this.carga = carga;
        this.hora = hora;
    }

    public void mostrarDatos() {
        System.out.println("Patente: " + patente);
        System.out.println("Chofer: " + chofer);
        System.out.println("Tipo de carga: " + carga);
        System.out.println("Hora de egreso: " + hora);
        System.out.println("-----------------------------");
    }

    public String getPatente() {
        return patente;
    }

    public void setPatente(String patente) {
        this.patente = patente;
    }

    public String getChofer() {
        return chofer;
    }

    public void setChofer(String chofer) {
        this.chofer = chofer;
    }

    public String getCarga() {
        return carga;
    }

    public void setCarga(String carga) {
        this.carga = carga;
    }

    public String getHora() {
        return hora;
    }

    public void setHora(String hora) {
        this.hora = hora;
    }
}
