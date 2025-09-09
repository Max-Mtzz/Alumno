public class Alumno extends App{
    int id;
    String nombre;
    int calificacion;
    public Alumno(int id, String nombre, int calificacion) {
        this.id = id;
        this.nombre = nombre;
        this.calificacion = calificacion;
    }
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public int getCalificacion() {
        return calificacion;
    }
    public void setCalificacion(int calificacion) {
        this.calificacion = calificacion;
    }
    @Override
    public String toString() {
        return "Alumno [id=" + id + ", nombre=" + nombre + ", calificacion=" + calificacion + "]";
    }

}