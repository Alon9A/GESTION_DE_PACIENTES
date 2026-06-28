public class Main {
    
    // Datos generales del paciente
    static class Paciente {
        String nombre;
        int edad;
        String enfermedad;
        String familiar;

    //Declaramos variables

        public Paciente(String nombrePaciente, int edadPaciente, String enfermedadInicial) {
            this.nombre = nombrePaciente;
            this.edad = edadPaciente;
            this.enfermedad = enfermedadInicial;
        }
        
    //La ficha clínicialmente de nuestro paciente con los datos ya ingresados por default
    
        public void fichaClinica() {
            System.out.println("--- Ficha del Paciente ---");
            System.out.println("Nombre: " + nombre);
            System.out.println("Edad: " + edad + " años");
            System.out.println("Padecimiento: " + enfermedad);
            System.out.println("--------------------------");
        }


    // Se actualizará automaticamente
    
        public void nuevoDiagnostico(String nuevaEnfermedad) {
            this.enfermedad = nuevaEnfermedad;
            System.out.println (">> El diagnóstico de " + nombre + " ha sido actualizado.");
        }
        
        // Se sugiere cambio de familiar como en unidades hospitalarias
        
        public void nuevoFamiliar(String nuevoFamiliar) {
            this.familiar = nuevoFamiliar;
            System.out.println("Sin acceso para que " + nombre + " pueda ingresar nuevo familiar.");
        }
    }

    // Esto arranca nuestro programa
    public static void main(String[] args) {
        // Creamos al paciente
        Paciente paciente1 = new Paciente("Gustavo Valdes Gonzalez", 43, "Cefalea");

        // Mostramos su ficha
        System.out.println("Mostrando ficha inicial:");
        paciente1.fichaClinica();

        System.out.println("\nEl enfermero revisa los estudios realizados...");
        
        // Actualizamos diagnóstico
        paciente1.nuevoDiagnostico("Ictus");

        // Mostramos la ficha actualizada
        System.out.println("\nMostrando ficha actualizada:");
        paciente1.fichaClinica();
        
        // Se solicita acceso a nuevo familiar
        System.out.println("\nNotificar al otro familiar para realizar cambio de cuidador");
    }
}