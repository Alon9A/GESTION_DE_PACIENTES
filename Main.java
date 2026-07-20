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

    // ==========================================
    // NUEVAS CLASES DERIVADAS (ACTIVIDAD 3 - HERENCIA)
    // ==========================================

    // Paciente que requiere internamiento en piso hospitalario
    static class PacienteHospitalizado extends Paciente {
        int numeroCama;
        int diasInternado;

        public PacienteHospitalizado(String nombrePaciente, int edadPaciente, String enfermedadInicial, int numeroCama, int diasInternado) {
            super(nombrePaciente, edadPaciente, enfermedadInicial); // Reutiliza el constructor de la clase base
            this.numeroCama = numeroCama;
            this.diasInternado = diasInternado;
        }

        @Override // Sobreescritura para complementar la ficha con datos de hospitalización
        public void fichaClinica() {
            super.fichaClinica(); // Llama a la ficha básica original
            System.out.println("Estado: Hospitalizado en Piso");
            System.out.println("Cama Asignada: " + numeroCama);
            System.out.println("Días Internado: " + diasInternado);
            System.out.println("--------------------------");
        }

        // Método exclusivo para dar de alta en el entorno de enfermería
        public void registrarAlta() {
            System.out.println(">> ¡Atención! El paciente " + nombre + " de la cama " + numeroCama + " tiene orden de alta médica.");
        }
    }

    // Paciente que acude solo por consulta externa o procedimiento ambulatorio
    static class PacienteAmbulatorio extends Paciente {
        String horaCita;
        int consultorio;

        public PacienteAmbulatorio(String nombrePaciente, int edadPaciente, String enfermedadInicial, String horaCita, int consultorio) {
            super(nombrePaciente, edadPaciente, enfermedadInicial); // Reutiliza el constructor de la clase base
            this.horaCita = horaCita;
            this.consultorio = consultorio;
        }

        @Override // Sobreescritura para complementar la ficha con datos de consulta externa
        public void fichaClinica() {
            super.fichaClinica(); // Llama a la ficha básica original
            System.out.println("Estado: Ambulatorio (Consulta)");
            System.out.println("Horario de Cita: " + horaCita);
            System.out.println("Consultorio: " + consultorio);
            System.out.println("--------------------------");
        }

        // Método exclusivo para reagendar el flujo de citas externas
        public void reagendarCita(String nuevaHora) {
            this.horaCita = nuevaHora;
            System.out.println(">> Cita de " + nombre + " reprogramada exitosamente para las " + nuevaHora + ".");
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
        
        System.out.println("\n=======================================================");
        System.out.println("DEMOSTRACIÓN DE CLASES DERIVADAS (HERENCIA Y SOBREESCRITURA)");
        System.out.println("=======================================================\n");

        // 1. Probando el comportamiento de un Paciente Hospitalizado
        PacienteHospitalizado pacienteHosp = new PacienteHospitalizado("Yojan Arvizu", 23, "Recuperación Post-Op", 104, 3);
        System.out.println("Cargando ficha de paciente internado:");
        pacienteHosp.fichaClinica(); // Ejecuta el método sobreescrito
        pacienteHosp.registrarAlta(); // Ejecuta su método único

        System.out.println();

        // 2. Probando el comportamiento de un Paciente Ambulatorio
        PacienteAmbulatorio pacienteAmb = new PacienteAmbulatorio("Carlos Gómez", 45, "Control General", "10:30 AM", 4);
        System.out.println("Cargando ficha de paciente ambulatorio:");
        pacienteAmb.fichaClinica(); // Ejecuta el método sobreescrito
        pacienteAmb.nuevoDiagnostico("Hipertensión Crónica"); // Utiliza el método heredado de la Unidad 2
        pacienteAmb.reagendarCita("12:15 PM"); // Ejecuta su método único
        
        System.out.println("\nFicha del paciente ambulatorio tras actualizaciones:");
        pacienteAmb.fichaClinica();
    }
}
