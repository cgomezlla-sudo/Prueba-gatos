public class Gato {
//propiedades
    private String nombre;
    private int edad;
    private String comidafavorita;
//constructores a la hora de generar el gato
    public Gato (){}
//metodos
    public void maullar(){
        System.out.println("Dice miau");
    }

    public void jugar (){
        System.out.println("Esta jugando");
    }

    public void come (){
        System.out.println("esta comiendo");
    }
//getters y setters

    public String getNombre(){
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getEdad(){
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public String getComidafavorita() {
        return comidafavorita;
    }

    public void setComidafavorita(String comidafavorita) {
        this.comidafavorita = comidafavorita;
    }

   public String toString (){
       return "Este gato se llama: " + getNombre() + " ,años de vida: " + getEdad()+ " y su comida favorita es el: " + getComidafavorita();
    }

}
