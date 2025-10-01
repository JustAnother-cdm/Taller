package Veterinaria;

public class Mascota {
        private String nombreMascota;
        private String numIdentificacion;
        private String especie;
        private String raza;
        private String nombrePropietario;
        private String numPropietario;
        private int edad;
        
        public Mascota(String nombreMascota, String numIdentificacion, String especie, String raza, String nombrePropietario, String numPropietario,int edad){
            this.nombreMascota=nombreMascota;
            this.numIdentificacion=numIdentificacion;
            this.especie=especie;
            this.raza=raza;
            this.nombrePropietario=nombrePropietario;
            this.numPropietario=numPropietario;
            this.edad=edad;
        }
        
        public String toString(){
            return "Mascota \n Nombre : "+nombreMascota+"\n Numero Identificacion : "+ numIdentificacion+ "\n";
        }

        // getters 
        public String getNombreMasctota(){
            return nombreMascota;
        }
        public String getNumIdentificacion(){
            return numIdentificacion;
        }
        public String getEspecie(){
            return especie;
        }
        public String getRaza(){
            return raza;
        }
        public String getNombrePropietario(){
            return nombrePropietario;
        }
        public String getNumPropietario(){
            return numPropietario;
        }
        public int getEdad(){
            return edad;
        }

        //setter

        public void setNombreMascota(String nombreMascota){
            this.nombreMascota=nombreMascota;
        }
        public void setNumIdentificacion(String numIdentificacion){
            this.numIdentificacion=numIdentificacion;
        }
        public void setEspecie(String especie){
            this.especie=especie;
        }
        public void setRaza(String raza){
            this.raza=raza;
        }
        public void setNombrePropietario(String nombrePropietario){
            this.nombrePropietario=nombrePropietario;
        }
        public void setNumPropietario(String numPropietario){
            this.numPropietario=numPropietario;
        }
        public void setEdad(int edad){
            this.edad=edad;
        }
} 



