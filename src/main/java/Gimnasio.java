import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class Gimnasio {
    static Scanner e = new Scanner(System.in);

    //Constantes
    static final String NOMBRE_DEL_ENCARGADO = "Salomon";
    static final String PASS = "Gym123";
    static final int MAX_INTENTOS = 3;
    static final int MAX_SOCIOS=500;

    //Estadisticas
    static int sociosRenovados = 0;
    static int totalAsistencias = 0;
    static int totalGenerado = 0;

    //arreglos
    static String[] nombre = new String[MAX_SOCIOS];
    static int[] tipoDeMembresia = new int[MAX_SOCIOS];
    static int[] tipoDeClases= new int[MAX_SOCIOS];
    static int[][] asistencia= new int[MAX_SOCIOS][2];

    static boolean[][] inscrito = new boolean[MAX_SOCIOS][3];
    static int[] clasesInscritas = new int[MAX_SOCIOS];

    //Fecha
    static String[] fecha = new String[MAX_SOCIOS];
    static String[] vencimiento = new String[MAX_SOCIOS];
    static String[] actulizada = new String[MAX_SOCIOS];

    //No se como explicarlo pero funciona como el decimalFormat pero para fechas
    static final DateTimeFormatter FMT = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    static Object[][] membresias = {
            {"Mensual", 30, 450},
            {"Trimestral", 90, 1200},
            {"Anual", 365, 4200}
    };

    static Object[][] clases = {
            {"Yoga",4,4},
            {"Spinning",6,6},
            {"Funcional",5,5}
    };

    //No se como nombrar esta parte pero es la cantidad de usuarios que tenemos ahorita
    static int llave = 0;

    /*Pruebas
    static {
        nombre[0] = "Ana";
        tipoDeMembresia[0] = 1; // 1 equivale a Mensual en tu logica actual
        fecha[0] = "04/12/2026";
        vencimiento[0] = "03/01/2027";
    }*/

    static boolean opcionValida = true;

    public static void main(String[] args) {
        String nombreAdmin, pass;
        boolean entrada = true;
        int intentos = 0;
        int opcion, id;
        int idSocio;

        System.out.println("=== SISTEMA DE GESTIÓN DE GIMNASIO ===");
        do {
            System.out.println("Ingresa el nombre del administrador:");
            nombreAdmin = e.next();
            System.out.println("Ingresa la contraseña:");
            pass = e.next();
            if (nombreAdmin.equalsIgnoreCase(NOMBRE_DEL_ENCARGADO) && pass.equals(PASS)) {
                entrada = false;
                break;
            }
            System.out.println("Usuario o contraseña incorrecto");
            intentos += 1;
            if (intentos >= MAX_INTENTOS) {
                System.out.println("Maximo de intentos logrado");
                System.exit(0);
            }
        } while (entrada);

        System.out.println("Bienvenido " + NOMBRE_DEL_ENCARGADO);

        do {
            System.out.println("¿QUE HAREMOS HOY?");
            opcion = menu();
            entrada = true;
            switch (opcion) {
                case 1:
                    //Registrar socio
                    agrgarNuevoSocio();
                    break;
                case 2:
                    //Consultar lista de socios
                    listaDeSocios();
                    break;
                case 3:
                    //Buscar socio
                    System.out.println("----- INFORMACION DEL SOCIO -----");
                    System.out.println("Ingresa el id:");
                    idSocio=e.nextInt();
                    informacionDelSocio(idSocio);
                    break;
                case 4:
                    //Renovar membresía
                    System.out.println("------ RENOVAR SOCIO ------");
                    System.out.println("Id del Socio:");
                    idSocio=e.nextInt();
                    actualizarSocio(idSocio);
                    break;
                case 5:
                    //Registrar entrada
                    System.out.println("------ REGISTRAR ENTRADA ------");
                    System.out.println("Id del Socio:");
                    idSocio=e.nextInt();
                    registrarEntreda(idSocio);
                    break;
                case 6:
                    //Inscribir socio a clase grupal
                    System.out.println("------ INSCRIPCION DE CLASES ------");
                    System.out.println("Id del Socio:");
                    idSocio=e.nextInt();
                    clases(idSocio);
                    break;
                case 7:
                    //Ver clases grupales
                    verClases();
                    break;
                case 8:
                    //Salir
                    System.out.println("Haz terminado");
                    entrada = false;
                    break;
            }
        } while (entrada);
        mostrarEstadisticas();
    }

    //Menu principal
    public static int menu() {
        System.out.println("\n===== MENÚ PRINCIPAL =====");
        System.out.println("1. Registrar socio");
        System.out.println("2. Consultar lista de socios");
        System.out.println("3. Buscar socio");
        System.out.println("4. Renovar membresía");
        System.out.println("5. Registrar entrada");
        System.out.println("6. Inscribir socio a clase grupal");
        System.out.println("7. Ver clases grupales");
        System.out.println("8. Salir");
        System.out.println("Elije una opcion:");
        return e.nextInt();
    }

    // Es el memu de las membresias
    public static int menuMembresia(){
        System.out.println("Tipo de membresias:");
        System.out.println("1.- Mensual: 30 días $450");
        System.out.println("2.- Trimestral: 90 días $1200");
        System.out.println("3.- Anual: 365 dias $4200");
        System.out.print("Elije una opcion:");
        return e.nextInt();
    }

    // Agreaga un nuevo socio  y imprime y creo que es todo lo que hace
    public static void agrgarNuevoSocio() {
        Object[] resultado = null;
        opcionValida = true;
        System.out.println("Agregas nuevo socio");
        System.out.println("Ingresa el nombre del socio:");
        String nom = e.next();
        for(int i=0;i<=llave;i++) {
            boolean validar=repertirNombrebre(nom,i);
            if (validar) {
                return;
            }
        }
        nombre[llave] = nom;



        do {
            tipoDeMembresia[llave]=menuMembresia();
            resultado = imprimirInscripccion(tipoDeMembresia[llave]);
        } while (opcionValida);

        int indiceMembresia = tipoDeMembresia[llave] - 1;
        int total = (int) resultado[0];

        System.out.println("=====================================");
        System.out.println("         DATOS DEL REGISTRO");
        System.out.println("=====================================");

        System.out.println("Socio #" + (llave + 1));
        System.out.println("Nombre: " + nombre[llave]);
        System.out.println("Membresia: " + membresias[indiceMembresia][0]);
        System.out.println("Coste: " + membresias[indiceMembresia][2] + "$");
        System.out.println("Inscripcion: 200$");
        System.out.println("Total: " + total);
        System.out.println("Fecha de ingreso: " + fecha[llave]);
        System.out.println("Vence: " + vencimiento[llave]);
        totalGenerado += total;
        llave++;
    }

    public static boolean repertirNombrebre(String nom, int id){
            if(nom.equalsIgnoreCase(nombre[id])){
                System.out.println("El nombre ya existe");
                return true;
            }
            return false;
    }

    //-----------------Calcula la Fecha y tipo de membresia -------------------
    public static Object[] imprimirInscripccion(int membresia) {
        int indice = membresia - 1;
        if (indice < 0 || indice >= membresias.length) {
            System.out.println("Opcion no valida");
            return null;
        }

        int total = (int) membresias[indice][2] + 200;
        LocalDate hoy = LocalDate.now();
        fecha[llave] = hoy.format(FMT);
        vencimiento[llave] = hoy.plusDays((int) membresias[indice][1]).format(FMT);
        opcionValida = false;
        return new Object[]{total};
    }

    public static String vigencia(int id){
        LocalDate hoy = LocalDate.now();
        LocalDate vence = LocalDate.parse(vencimiento[id], FMT);
        if(hoy.isAfter(vence)){
            return "Vencido";
        }else {
            return "Vigente";
        }
    }

    public static void listaDeSocios(){
        if (llave == 0) {
            System.out.println("no hay usuarios");
            return;
        }

        //Tabla
        System.out.println("----- LISTA DE SOCIOS -----");
        System.out.println("ID\tNombre\t\t\tEstado");
        for (int i=0;i<llave;i++) {
            String estado=vigencia(i);
            System.out.println("#" + (i+1) + "\t" + nombre[i] + "\t\t\t" + estado);
        }
    }

    public static boolean noHaySocios(int id){
        if (id<1 || id>llave ) {
            System.out.println("no hay usuarios");
            return true;
        }
        return false;
    }

    public static void informacionDelSocio(int id){
        if (noHaySocios(id)) {
            return;
        }

        id-=1;
        String estado= vigencia(id);

        //Tabla
        System.out.println("ID\tNombre\t\t\tMembresia\tVence\t\tEstado");
        System.out.println("#" + (id+1) + "\t" + nombre[id] + "\t\t\t" + membresias[tipoDeMembresia[id]-1][0] + "\t\t" + vencimiento[id] + "\t" + estado);

    }

    public static void actualizarSocio(int id){
        if (noHaySocios(id)) {
            return;
        }

        id-=1;
        String estado=vigencia(id);

        System.out.println("Nombre del socio " + nombre[id] + ":" + " Estado(" + estado + ")");
        int opcion=menuMembresia();
        int indice = opcion - 1;

        //Nuevo Vencimiento
        int total = (int) membresias[indice][2];
        totalGenerado += total;
        sociosRenovados++;
        LocalDate vence = LocalDate.parse(vencimiento[id], FMT);

        //Fecha de actualizacion
        LocalDate hoy = LocalDate.now();
        actulizada[id] = hoy.format(FMT);


        int dias = (int) membresias[indice][1];


        if(estado.equalsIgnoreCase("Vencido")){
            vencimiento[id] = hoy.plusDays(dias).format(FMT);
        }else {
            vencimiento[id] = vence.plusDays(dias).format(FMT);
        }

        System.out.println("=====================================");
        System.out.println("         DATOS ACTUALIZADOS");
        System.out.println("=====================================");

        System.out.println("Socio #" + (id + 1));
        System.out.println("Nombre: " + nombre[id]);
        System.out.println("Membresia: " + membresias[indice][0]);
        System.out.println("Coste: " + membresias[indice][2] + "$");
        System.out.println("Total: " + total);
        System.out.println("Fecha de renovacion: " + actulizada[id]);
        System.out.println("Vence: " + vencimiento[id]);
    }

    //Asistencias
    public static void sumarAsistencia(int i) {
        asistencia[i][1]++;
        totalAsistencias++;
    }

    public static void registrarEntreda(int id){
        if (noHaySocios(id)) {
            return;
        }

        id-=1;
        String socioVigente=vigencia(id);

        if (socioVigente.equalsIgnoreCase("Vencido")){
            System.out.println("Tu membresia expiro el " + vencimiento[id] +". Actualizara por favor");
            return;
        }

        sumarAsistencia(id);
        System.out.println("Bienvenido(a) " + nombre[id]);
        System.out.println("Asistencias: " + asistencia[id][1]);

    }

    /*
        1.-Son tres clases Yoga,Spinning,Funcional(COMPLETADO)
        yoga=4
        spnniger=6
        funcional=5

        2.-Solo se pueda ejecutar si la membresia esta vigente(COMPLETADO)

        3.-no se puede inscribir dos veces a la misma clase

        4.-Solo puede estar en dos clases

        5.-Se tiene que restar el acceso de usuarios a las clases

        5.- tener fe ;v
     */

    public static int menuClases(){
        System.out.println("Tipo de clases:");
        for (int i = 0; i < clases.length; i++) {
            System.out.println((i + 1) + ".- " + clases[i][0] + " " + clases[i][1] + "/" + clases[i][2]);
        }
        System.out.print("Elije una opcion:");
        return e.nextInt();
    }

    public static void clases(int id){
        if (noHaySocios(id)) {
            return;
        }

        id -= 1;

        // Solo con membresía vigente
        if (vigencia(id).equalsIgnoreCase("Vencido")){
            System.out.println("Tu membresia expiro el " + vencimiento[id] + ". Actualizara por favor");
            return;
        }

        if (clasesInscritas[id] >= 2) {
            System.out.println("Ya tiene el maximo de 2 clases.");
            return;
        }

        int opcion = menuClases();
        int indice = opcion - 1;

        if (indice < 0 || indice >= clases.length) {
            System.out.println("Opcion no valida");
            return;
        }

        if (inscrito[id][indice]) {
            System.out.println("Ya esta inscrito en " + clases[indice][0] + ".");
            return;
        }

        int disponibles = (int) clases[indice][2];
        if (disponibles == 0) {
            System.out.println("Clase llena: " + clases[indice][0]);
            return;
        }

        inscrito[id][indice] = true;
        clasesInscritas[id]++;
        clases[indice][2] = disponibles - 1;

        System.out.println(nombre[id] + " inscrito(a) en " + clases[indice][0]);
        System.out.println("Lugares restantes: " + clases[indice][2]);
    }

    public static void verClases(){
        System.out.println("----- CLASES GRUPALES -----");

        for (int c = 0; c < clases.length; c++) {
            System.out.println(clases[c][0] + " (lugares disponibles: " + clases[c][2] + "/" + clases[c][1] + ")");

            boolean hayInscritos = false;
            for (int i = 0; i < llave; i++) {
                if (inscrito[i][c]) {
                    System.out.println("   - #" + (i + 1) + " " + nombre[i]);
                    hayInscritos = true;
                }
            }
            if (!hayInscritos) {
                System.out.println("   Sin inscritos");
            }
        }
    }

    public static void mostrarEstadisticas(){
        System.out.println("\n===== ESTADISTICAS DE LA SESION =====");
        System.out.println("Socios registrados: " + llave);
        System.out.println("Socios que renovaron: " + sociosRenovados);
        System.out.println("Total de asistencias: " + totalAsistencias);
        System.out.println("Total generado: " + totalGenerado + "$");
        System.out.println("=====================================");
    }

}