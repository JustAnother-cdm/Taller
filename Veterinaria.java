package visuales_fx_taller;

public class Veterinaria {
    private String nombre;
    private String nit;

    private Mascota[] listMascota;

    public Veterinaria(String nombre, String nit) {
        this.nombre = nombre;
        this.nit = nit;
        listMascota = new Mascota[10];
    }

    public boolean agregarMascota (String nombreMascota, String numIdentificacion, String especie, String raza, String nombrePropietario, String numPropietario,int edad){
        Mascota nuevoMascota =
                new Mascota(nombreMascota, numIdentificacion, especie, raza, nombrePropietario, numPropietario, edad);

        for (int i = 0; i<listMascota.length;i++){
            if(listMascota[i] != null && listMascota[i].getNumIdentificacion().equals(numIdentificacion)){
                return false;
            }
        }
        for (int i = 0; i<listMascota.length; i++){
            if(listMascota[i]== null){
                listMascota[i]=nuevoMascota;
                return true;
            }
        }
        return false;
    }
    private int obtenerPosicionMascota (String numIdentificacion){
        for (int i=0; i<listMascota.length; i++){
            if(listMascota[i]!=null && listMascota[i].getNumIdentificacion().equals(numIdentificacion)){
                return i;
            }
        }
        return -1;
    }
    public boolean eliminarMascota(String numIdentificacion){
        int indexMascota = obtenerPosicionMascota(numIdentificacion);
        if (indexMascota==-1) return false;
        listMascota[indexMascota] = null;
        return true;
    }
    
    public boolean actualizarMascota(String nombreMascota, String numIdentificacion, String especie, String raza, String nombrePropietario, String numPropietario,int edad){
        int indexMascota = obtenerPosicionMascota(numIdentificacion);
        if(indexMascota==-1) return false;

        Mascota actualizarMascota = listMascota[indexMascota];

        actualizarMascota.setNombreMascota(nombreMascota);
        actualizarMascota.setEspecie(especie);
        actualizarMascota.setRaza(raza);
        actualizarMascota.setNombrePropietario(nombrePropietario);
        actualizarMascota.setNumPropietario(numPropietario);
        actualizarMascota.setEdad(edad);
        return true;
    }

    public Mascota obtenerMascota(String numIdentificacion){
        int indexMascota = obtenerPosicionMascota(numIdentificacion);
        if(indexMascota==-1) return null;
        return listMascota[indexMascota];
    }

    public Mascota[] obtenerListaMascotas(){
        return listMascota;
    }

    //setter y getters

    public String getNombre(){
        return nombre;
    }

    public String getNit(){
        return nit;
    }

    public void setNombre(String nombre){
        this.nombre=nombre;
    }

    public void setNit(String nit){
        this.nit=nit;
    }

}

