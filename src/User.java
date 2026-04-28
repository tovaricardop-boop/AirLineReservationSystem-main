/*
 * This class is intended to be the main class for this Project. All necessary methods are getting calls from this class.
 *
 *
 */

import java.util.ArrayList; //importa la lista de arrays
import java.util.List;      //importa la lista que permite ordenar los elementos
import java.util.Scanner;   //importa el scanner para ingresar texto

public class User {         //Crea la clase publica user

    //        ************************************************************ Fields ************************************************************

    /*2D Array to store admin credentials. Default credentials are stored on [0][0] index. Max num of admins can be 10....*/
    static String[][] adminUserNameAndPassword = new String[10][2];     //Crea un arreglo para el usuario y contraseña admin
    private static List<Customer> customersCollection = new ArrayList<>();  //Crea una lista privada estatica de clientes

    //        ************************************************************ Behaviours/Methods ************************************************************

    /**
     * Punto de entrada principal del sistema en consola.
     * Controla el flujo de menus para admin y pasajero.
     */
    public static void main(String[] args) {        //Clase principal
        int countNumOfUsers = 1;        //
        RolesAndPermissions r1 = new RolesAndPermissions(); //crear un objeto de la clase RolesAndPermissions para poder usar sus métodos
        Flight f1 = new Flight(); //Crear un obejto de la clase flight para usar sus métodos.
        FlightReservation bookingAndReserving = new FlightReservation(); //Crea un objeto de la clase FligthReservation para usar sus métodos.
        Customer c1 = new Customer();   //Crea un objeto de la clase Coustomer para usar sus métodos.
        f1.flightScheduler();   //Llama al objeto f1 y le asigna el metodo flightSchedule
        Scanner read = new Scanner(System.in); //Crea el objeto de la clase Scanner para usar sus métodos.


        welcomeScreen(1);           //Bienvenido a la pantalla.
        System.out.println("\n\t\t\t\t\t+++++++++++++ Welcome to BAV AirLines +++++++++++++\n\nTo Further Proceed, Please enter a value.");
        System.out.println("\n***** Default Username && Password is root-root ***** Using Default Credentials will restrict you to just view the list of Passengers....\n");
        displayMainMenu();  //Desplegar el menu principal
        int desiredOption = read.nextInt(); //Crea un valor entero y lo lee
        while (desiredOption < 0 || desiredOption > 5) //Mientras que desireoption sea menor que cero o mayor que cinco...
        {
            System.out.print("ERROR!! Please enter value between 0 - 5. Enter the value again :\t");//error 0-5
            desiredOption = read.nextInt(); //Validación de entrada de nuevo
        }


        do {
            Scanner read1 = new Scanner(System.in); //Crea un nuevo objeto scanner
            /* If desiredOption is 1 then call the login method.... if default credentials are used then set the permission
             * level to standard/default where the user can just view the customer's data...if not found, then return -1, and if
             * data is found then show the user display menu for adding, updating, deleting and searching users/customers...
             * */
            switch (desiredOption) {
                case 1 ->                     {
                        //Si la opción deseada es uno...
                        
                        /*Default username and password....*/
                        adminUserNameAndPassword[0][0] = "root";    //Asigna en el arreglo bidimensional el usuario root en la posición [0][0]
                        adminUserNameAndPassword[0][1] = "root";    //Asigna en el arreglo bidimensional la contraseña root en la posición [0][1]
                        printArtWork(1);    //
                        System.out.print("\nEnter the UserName to login to the Management System :     ");
                        String username = read1.nextLine(); //Guarda la entrada del usuario en username
                        System.out.print("Enter the Password to login to the Management System :    ");
                        String password = read1.nextLine(); //Guarda la entrada del usuario en password
                        System.out.println();   //Imprime salto de línea
                        /*Checking the RolesAndPermissions......*/
                        switch (r1.isPrivilegedUserOrNot(username, password)) {
                            case -1 -> //Revisa si el usuario está registrado
                                System.out.printf("\n%20sERROR!!! Unable to login Cannot find user with the entered credentials.... Try Creating New Credentials or get yourself register by pressing 4....\n", "");
                            case 0 -> { //Si está registrado dice si es usuario normal (0) o administrador (deffault)
                                System.out.println("You've standard/default privileges to access the data... You can just view customers data..." + "Can't perform any actions on them....");
                                c1.displayCustomersData(true);
                            }
                            default -> {
                                System.out.printf("%-20sLogged in Successfully as \"%s\"..... For further Proceedings, enter a value from below....", "", username); //Imprimir con formato
                                /*Going to Display the CRUD operations to be performed by the privileged user.....Which includes Creating, Updating
                                * Reading(Searching) and deleting a customer....
                                * */
                                do {
                                    System.out.printf("\n\n%-60s+++++++++ 2nd Layer Menu +++++++++%50sLogged in as \"%s\"\n", "", "", username);
                                    System.out.printf("%-30s (a) Enter 1 to add new Passenger....\n", "");
                                    System.out.printf("%-30s (b) Enter 2 to search a Passenger....\n", "");
                                    System.out.printf("%-30s (c) Enter 3 to update the Data of the Passenger....\n", "");
                                    System.out.printf("%-30s (d) Enter 4 to delete a Passenger....\n", "");
                                    System.out.printf("%-30s (e) Enter 5 to Display all Passengers....\n", "");
                                    System.out.printf("%-30s (f) Enter 6 to Display all flights registered by a Passenger...\n", "");
                                    System.out.printf("%-30s (g) Enter 7 to Display all registered Passengers in a Flight....\n", "");
                                    System.out.printf("%-30s (h) Enter 8 to Delete a Flight....\n", "");
                                    System.out.printf("%-30s (i) Enter 0 to Go back to the Main Menu/Logout....\n", "");
                                    System.out.print("Enter the desired Choice :   ");
                                    desiredOption = read.nextInt();
                                    /*If 1 is entered by the privileged user, then add a new customer......*/
                                    if (desiredOption == 1) {   //Opción 1
                                        c1.displayArtWork(1); //displayartowork es poder mostrar imagenes por medio de ASCII
                                        c1.addNewCustomer();
                                    } else if (desiredOption == 2) {    //Opción 2
                                        /*If 2 is entered by the privileged user, then call the search method of the Customer class*/
                                        c1.displayArtWork(2);/**Se muestra showheader porque no está dentro del if,
                                        el que se muestra es el displayartwork*/
                                        c1.displayCustomersData(false);
                                        System.out.print("Enter the CustomerID to Search :\t");
                                        String customerID = read1.nextLine();
                                        System.out.println();
                                        c1.searchUser(customerID);
                                    } else if (desiredOption == 3) {    //Opción 3
                                        /*If 3 is entered by the user, then call the update method of the Customer Class with required
                                        * arguments.....
                                        * */
                                         
                                        System.out.print("Enter the CustomerID to Update its Data :\t");    //
                                        String customerID = read1.nextLine();   //Lee una cadena
                                        if (customersCollection.size() > 0) {   //Si la coleccion de pasajero es mayor a cero
                                            c1.editUserInfo(customerID);
                                        } else {
                                            System.out.printf("%-50sNo Customer with the ID %s Found...!!!\n", " ", customerID);
                                        }
                                        
                                    } else if (desiredOption == 4) {    //Opción 4
                                        /*If 4 is entered, then ask the user to enter the customer id, and then delete
                                        * that customer....
                                        * */
                                        bookingAndReserving.displayArtWork(3);  //Llama el objeto bookingandreserving con su metodo displayartwork
                                        c1.displayCustomersData(false);     /**Se muestra showheader porque no está dentro del if,
                                        el que se muestra es el displayartwork*/
                                        System.out.print("Enter the CustomerID to Delete its Data :\t");    //Ingrese el id del cliente para borrarlo
                                        String customerID = read1.nextLine();
                                        if (customersCollection.size() > 0) {   //Si hay mas de 0 clientes
                                            c1.deleteUser(customerID);  //Elimine el pasajero
                                        } else {
                                            System.out.printf("%-50sNo Customer with the ID %s Found...!!!\n", " ", customerID);    //Aplica formato a la cadena de texto
                                            //Texto cadena, alinea texto a la izquierda y agrega 50 espacios
                                        }
                                    } else if (desiredOption == 5) {
                                        /*Call the Display Method of Customer Class....*/
                                        c1.displayArtWork(3);           /**Se muestra showheader porque no está dentro del if,
                                        el que se muestra es el displayartwork*/
                                        c1.displayCustomersData(false);
                                    } else if (desiredOption == 6) {
                                        bookingAndReserving.displayArtWork(6);/**Se muestra showheader porque no está dentro del if,
                                        el que se muestra es el displayartwork*/
                                        c1.displayCustomersData(false);
                                        System.out.print("\n\nEnter the ID of the user to display all flights registered by that user...");
                                        //Ingrese el id del usuario para desplegar todos los vuelos registrados por este
                                        String id = read1.nextLine();   //Lee la entrada en un string
                                        bookingAndReserving.displayFlightsRegisteredByOneUser(id);  //
                                    } else if (desiredOption == 7) {
                                        c1.displayArtWork(4);
                                        System.out.print("Do you want to display Passengers of all flights or a specific flight.... 'Y/y' for displaying all flights and 'N/n' to look for a" +
                                                " specific flight.... ");
                                        char choice = read1.nextLine().charAt(0);
                                        if ('y' == choice || 'Y' == choice) {   //Si la opcion es Y o y desplegar todo los usuarios registrados
                                            bookingAndReserving.displayRegisteredUsersForAllFlight();
                                        } else if ('n' == choice || 'N' == choice) {    //Si la opcion es n o N desplegar el horario de vuelo
                                            f1.displayFlightSchedule();
                                            System.out.print("Enter the Flight Number to display the list of passengers registered in that flight... ");
                                            String flightNum = read1.nextLine();
                                            bookingAndReserving.displayRegisteredUsersForASpecificFlight(flightNum);
                                        } else {
                                            System.out.println("Invalid Choice...No Response...!");
                                        }
                                    } else if (desiredOption == 8) {
                                        c1.displayArtWork(5);   //Despliega el artwork
                                        f1.displayFlightSchedule();     //Despliega el horario de vuelo
                                        System.out.print("Enter the Flight Number to delete the flight : ");
                                        //Ingrese el número del vuelo para cancelarlo
                                        String flightNum = read1.nextLine();    //Leer el número de vuelo
                                        f1.deleteFlight(flightNum); //Elimina el vuelo
                                        
                                    } else if (desiredOption == 0) {
                                        bookingAndReserving.displayArtWork(22);
                                        System.out.println("Thanks for Using BAV Airlines Ticketing System...!!!");
                                        
                                    } else {
                                        System.out.println("Invalid Choice...Looks like you're Robot...Entering values randomly...You've Have to login again...");
                                        bookingAndReserving.displayArtWork(22);
                                        desiredOption = 0;
                                    }
                                    
                                } while (desiredOption != 0);
                            }
                        }                          }
                case 2 ->                     {
                        printArtWork(2);
                        /*If desiredOption is 2, then call the registration method to register a user......*/
                        System.out.print("\nEnter the UserName to Register :    ");
                        String username = read1.nextLine();
                        System.out.print("Enter the Password to Register :     ");
                        String password = read1.nextLine(); 
                        while (r1.isPrivilegedUserOrNot(username, password) != -1) {    //Roles and permission r1 objeto
                            System.out.print("ERROR!!! Admin with same UserName already exist. Enter new UserName:   ");    /*admin con el mismo username
                             ya existe*/
                            username = read1.nextLine();
                            System.out.print("Enter the Password Again:   ");
                            password = read1.nextLine();
                        }       /*Setting the credentials entered by the user.....*/
                        adminUserNameAndPassword[countNumOfUsers][0] = username;
                        adminUserNameAndPassword[countNumOfUsers][1] = password;
                        /*Incrementing the numOfUsers */
                        countNumOfUsers++;
                    }
                case 3 ->                     {
                        printArtWork(3);
                        System.out.print("\n\nEnter the Email to Login : \t");
                        String userName = read1.nextLine();
                        System.out.print("Enter the Password : \t");
                        String password = read1.nextLine();
                        String[] result = r1.isPassengerRegistered(userName, password).split("-");  //Llama el metodo isPassengerregistered y usa el metodo split para separa el texto donde haya un guion
                        if (Integer.parseInt(result[0]) == 1) {     //Si el arreglo resultado en la posición cero en int por el metodo parseint es verdadero...
                            int desiredChoice;
                            System.out.printf("\n\n%-20sLogged in Successfully as \"%s\"..... For further Proceedings, enter a value from below....", "", userName);
                            do {
                                System.out.printf("\n\n%-60s+++++++++ 3rd Layer Menu +++++++++%50sLogged in as \"%s\"\n", "", "", userName);
                                System.out.printf("%-40s (a) Enter 1 to Book a flight....\n", "");  //Buscar un vuelo
                                System.out.printf("%-40s (b) Enter 2 to update your Data....\n", "");   //Actualizar datos
                                System.out.printf("%-40s (c) Enter 3 to delete your account....\n", "");       //Eliminar cuenta
                                System.out.printf("%-40s (d) Enter 4 to Display Flight Schedule....\n", "");    //desplegar horario de vuelos
                                System.out.printf("%-40s (e) Enter 5 to Cancel a Flight....\n", "");    //Cancelar vuelo
                                System.out.printf("%-40s (f) Enter 6 to Display all flights registered by \"%s\"....\n", "", userName); //desplegar vuelos registrados por usuario
                                System.out.printf("%-40s (g) Enter 0 to Go back to the Main Menu/Logout....\n", "");//Volver al menu principal
                                System.out.print("Enter the desired Choice :   ");
                                desiredChoice = read.nextInt();
                                if (desiredChoice == 1) {
                                    bookingAndReserving.displayArtWork(1); //Objeto de la clase flightreservation
                                    f1.displayFlightSchedule(); //Llama al objeto f1 para usar el metodo desplegar horario de vuelo
                                    System.out.print("\nEnter the desired flight number to book :\t "); //Ingrese el numero de vuelo deseado a buscar
                                    String flightToBeBooked = read1.nextLine(); //Guardar el numero de vuelo en una cadena de texto
                                    System.out.print("Enter the Number of tickets for " + flightToBeBooked + " flight :   ");       //Ingrese el número de tiquetes
                                    int numOfTickets = read.nextInt();  //Guarda el numero de tiquetes
                                    while (numOfTickets > 10) { //Mientras el numero de tiquetes sea mayor a 10
                                        //Error no puede asignar mas de 10 tiquetes
                                        System.out.print("ERROR!! You can't book more than 10 tickets at a time for single flight....Enter number of tickets again : ");
                                        numOfTickets = read.nextInt();
                                    }
                                    bookingAndReserving.bookFlight(flightToBeBooked, numOfTickets, result[1]);/*Prepara para crear un objeto bookflight con parametros flightbooked
                                    y num of ticket**/
                                } else if (desiredChoice == 2) {    //Sino opcion 2
                                    bookingAndReserving.displayArtWork(2);  //Desplegar opcion dos del metodo displayartwork
                                    c1.editUserInfo(result[1]);
                                } else if (desiredChoice == 3) {
                                    bookingAndReserving.displayArtWork(3);
                                    System.out.print("Are you sure to delete your account...It's an irreversible action...Enter Y/y to confirm...");
                                    char confirmationChar = read1.nextLine().charAt(0);
                                    if (confirmationChar == 'Y' || confirmationChar == 'y') {
                                        c1.deleteUser(result[1]);
                                        System.out.printf("User %s's account deleted Successfully...!!!", userName);
                                        desiredChoice = 0;
                                    } else {
                                        System.out.println("Action has been cancelled...");
                                    }
                                } else if (desiredChoice == 4) {
                                    bookingAndReserving.displayArtWork(4);
                                    f1.displayFlightSchedule();     //Muestra el horario de vuelos
                                    f1.displayMeasurementInstructions();    //Muestra las distancias
                                } else if (desiredChoice == 5) {
                                    bookingAndReserving.displayArtWork(5);
                                    bookingAndReserving.cancelFlight(result[1]);
                                } else if (desiredChoice == 6) {
                                    bookingAndReserving.displayArtWork(6);
                                    bookingAndReserving.displayFlightsRegisteredByOneUser(result[1]);
                                } else {
                                    bookingAndReserving.displayArtWork(7);
                                    if (desiredChoice != 0) {
                                        System.out.println("Invalid Choice...Looks like you're Robot...Entering values randomly...You've Have to login again...");
                                    }
                                    desiredChoice = 0;
                                }
                            } while (desiredChoice != 0);
                            
                        } else {
                            System.out.printf("\n%20sERROR!!! Unable to login Cannot find user with the entered credentials.... Try Creating New Credentials or get yourself register by pressing 4....\n", "");
                        }                          }
                case 4 -> {
                    printArtWork(4);
                    c1.addNewCustomer();
                }
                case 5 -> manualInstructions();
                default -> {
                }
            }

            displayMainMenu();
            desiredOption = read1.nextInt();
            while (desiredOption < 0 || desiredOption > 8) {
                System.out.print("ERROR!! Please enter value between 0 - 4. Enter the value again :\t");
                desiredOption = read1.nextInt();
            }
        } while (desiredOption != 0);
        welcomeScreen(-1);
    }

    /**
     * Imprime el menu principal del sistema.
     */
    static void displayMainMenu() {
        System.out.println("\n\n\t\t(a) Press 0 to Exit.");
        System.out.println("\t\t(b) Press 1 to Login as admin.");
        System.out.println("\t\t(c) Press 2 to Register as admin.");
        System.out.println("\t\t(d) Press 3 to Login as Passenger.");
        System.out.println("\t\t(e) Press 4 to Register as Passenger.");
        System.out.println("\t\t(f) Press 5 to Display the User Manual.");
        System.out.print("\t\tEnter the desired option:    ");
    }

    /**
     * Muestra instrucciones de uso separadas para admin y pasajero.
     */
    static void manualInstructions() {
        Scanner read = new Scanner(System.in);
        System.out.printf("%n%n%50s %s Welcome to BAV Airlines User Manual %s", "", "+++++++++++++++++", "+++++++++++++++++");
        System.out.println("\n\n\t\t(a) Press 1 to display Admin Manual.");
        System.out.println("\t\t(b) Press 2 to display User Manual.");
        System.out.print("\nEnter the desired option :    ");
        int choice = read.nextInt();
        while (choice < 1 || choice > 2) {
            System.out.print("ERROR!!! Invalid entry...Please enter a value either 1 or 2....Enter again....");
            choice = read.nextInt();
        }
        if (choice == 1) {
            System.out.println("\n\n(1) Admin have the access to all users data...Admin can delete, update, add and can perform search for any customer...\n");
            System.out.println("(2) In order to access the admin module, you've to get yourself register by pressing 2, when the main menu gets displayed...\n");
            System.out.println("(3) Provide the required details i.e., name, email, id...Once you've registered yourself, press 1 to login as an admin... \n");
            System.out.println("(4) Once you've logged in, 2nd layer menu will be displayed on the screen...From here on, you can select from variety of options...\n");
            System.out.println("(5) Pressing \"1\" will add a new Passenger, provide the program with required details to add the passenger...\n");
            System.out.println("(6) Pressing \"2\" will search for any passenger, given the admin(you) provides the ID from the table printing above....  \n");
            System.out.println("(7) Pressing \"3\" will let you update any passengers data given the user ID provided to program...\n");
            System.out.println("(8) Pressing \"4\" will let you delete any passenger given its ID provided...\n");
            System.out.println("(9) Pressing \"5\" will let you display all registered passenger...\n");
            System.out.println("(10) Pressing \"6\" will let you display all registered passengers...After selecting, program will ask, if you want to display passengers for all flights(Y/y) or a specific flight(N/n)\n");
            System.out.println("(11) Pressing \"7\" will let you delete any flight given its flight number provided...\n");
            System.out.println("(12) Pressing \"0\" will make you logged out of the program...You can login again any time you want during the program execution....\n");
        } else {
            System.out.println("\n\n(1) Local user has the access to its data only...He/She won't be able to change/update other users data...\n");
            System.out.println("(2) In order to access local users benefits, you've to get yourself register by pressing 4, when the main menu gets displayed...\n");
            System.out.println("(3) Provide the details asked by the program to add you to the users list...Once you've registered yourself, press \"3\" to login as a passenger...\n");
            System.out.println("(4) Once you've logged in, 3rd layer menu will be displayed...From here on, you embarked on the journey to fly with us...\n");
            System.out.println("(5) Pressing \"1\" will display available/scheduled list of flights...To get yourself booked for a flight, enter the flight number and number of tickets for the flight...Max num of tickets at a time is 10 ...\n");
            System.out.println("(7) Pressing \"2\" will let you update your own data...You won't be able to update other's data... \n");
            System.out.println("(8) Pressing \"3\" will delete your account... \n");
            System.out.println("(9) Pressing \"4\" will display randomly designed flight schedule for this runtime...\n");
            System.out.println("(10) Pressing \"5\" will let you cancel any flight registered by you...\n");
            System.out.println("(11) Pressing \"6\" will display all flights registered by you...\n");
            System.out.println("(12) Pressing \"0\" will make you logout of the program...You can login back at anytime with your credentials...for this particular run-time... \n");
        }
    }

    /**
     * Muestra arte ASCII de bienvenida o despedida segun la opcion.
     */
    static void welcomeScreen(int option) {
        String artWork;

        if (option == 1) {
            artWork = """

                    888       888          888                                                888                   888888b.          d8888 888     888              d8888 d8b         888 d8b                           \s
                    888   o   888          888                                                888                   888  "88b        d88888 888     888             d88888 Y8P         888 Y8P                           \s
                    888  d8b  888          888                                                888                   888  .88P       d88P888 888     888            d88P888             888                               \s
                    888 d888b 888  .d88b.  888  .d8888b  .d88b.  88888b.d88b.   .d88b.        888888  .d88b.        8888888K.      d88P 888 Y88b   d88P           d88P 888 888 888d888 888 888 88888b.   .d88b.  .d8888b \s
                    888d88888b888 d8P  Y8b 888 d88P"    d88""88b 888 "888 "88b d8P  Y8b       888    d88""88b       888  "Y88b    d88P  888  Y88b d88P           d88P  888 888 888P"   888 888 888 "88b d8P  Y8b 88K     \s
                    88888P Y88888 88888888 888 888      888  888 888  888  888 88888888       888    888  888       888    888   d88P   888   Y88o88P           d88P   888 888 888     888 888 888  888 88888888 "Y8888b.\s
                    8888P   Y8888 Y8b.     888 Y88b.    Y88..88P 888  888  888 Y8b.           Y88b.  Y88..88P       888   d88P  d8888888888    Y888P           d8888888888 888 888     888 888 888  888 Y8b.          X88\s
                    888P     Y888  "Y8888  888  "Y8888P  "Y88P"  888  888  888  "Y8888         "Y888  "Y88P"        8888888P"  d88P     888     Y8P           d88P     888 888 888     888 888 888  888  "Y8888   88888P'\s
                                                                                                                                                                                                                         \s
                                                                                                                                                                                                                         \s
                                                                                                                                                                                                                         \s
                    """;
        } else {
            artWork = """
                                        
                                        
                                        
                                        
                    d88888b db      db    db d888888b d8b   db  d888b       db   d8b   db d888888b d888888b db   db      d888888b d8888b. db    db .d8888. d888888b      \s
                    88'     88      `8b  d8'   `88'   888o  88 88' Y8b      88   I8I   88   `88'   `~~88~~' 88   88      `~~88~~' 88  `8D 88    88 88'  YP `~~88~~'      \s
                    88ooo   88       `8bd8'     88    88V8o 88 88           88   I8I   88    88       88    88ooo88         88    88oobY' 88    88 `8bo.      88         \s
                    88~~~   88         88       88    88 V8o88 88  ooo      Y8   I8I   88    88       88    88~~~88         88    88`8b   88    88   `Y8b.    88         \s
                    88      88booo.    88      .88.   88  V888 88. ~8~      `8b d8'8b d8'   .88.      88    88   88         88    88 `88. 88b  d88 db   8D    88         \s
                    YP      Y88888P    YP    Y888888P VP   V8P  Y888P        `8b8' `8d8'  Y888888P    YP    YP   YP         YP    88   YD ~Y8888P' `8888Y'    YP         \s
                                                                                                                                                                         \s
                                                                                                                                                                         \s
                    d88888b  .d88b.  d8888b.      d88888b d888888b db    db d88888b      d8888b. d88888b  .o88b.  .d8b.  d8888b. d88888b .d8888.                       db\s
                    88'     .8P  Y8. 88  `8D      88'       `88'   88    88 88'          88  `8D 88'     d8P  Y8 d8' `8b 88  `8D 88'     88'  YP                       88\s
                    88ooo   88    88 88oobY'      88ooo      88    Y8    8P 88ooooo      88   88 88ooooo 8P      88ooo88 88   88 88ooooo `8bo.                         YP\s
                    88~~~   88    88 88`8b        88~~~      88    `8b  d8' 88~~~~~      88   88 88~~~~~ 8b      88~~~88 88   88 88~~~~~   `Y8b.                         \s
                    88      `8b  d8' 88 `88.      88        .88.    `8bd8'  88.          88  .8D 88.     Y8b  d8 88   88 88  .8D 88.     db   8D      db db db db      db\s
                    YP       `Y88P'  88   YD      YP      Y888888P    YP    Y88888P      Y8888D' Y88888P  `Y88P' YP   YP Y8888D' Y88888P `8888Y'      VP VP VP VP      YP\s
                                                                                                                                                                         \s
                                                                                                                                                                         \s
                    """;
        }
        System.out.println(artWork);
    }

    /**
     * Muestra arte ASCII para los modulos de login/registro.
     */
    static void printArtWork(int option) {
        String artWork;
        if (option == 4) {
            artWork = """

                     .o88b. db    db .d8888. d888888b  .d88b.  .88b  d88. d88888b d8888b.      .d8888. d888888b  d888b  d8b   db db    db d8888b.\s
                    d8P  Y8 88    88 88'  YP `~~88~~' .8P  Y8. 88'YbdP`88 88'     88  `8D      88'  YP   `88'   88' Y8b 888o  88 88    88 88  `8D\s
                    8P      88    88 `8bo.      88    88    88 88  88  88 88ooooo 88oobY'      `8bo.      88    88      88V8o 88 88    88 88oodD'\s
                    8b      88    88   `Y8b.    88    88    88 88  88  88 88~~~~~ 88`8b          `Y8b.    88    88  ooo 88 V8o88 88    88 88~~~  \s
                    Y8b  d8 88b  d88 db   8D    88    `8b  d8' 88  88  88 88.     88 `88.      db   8D   .88.   88. ~8~ 88  V888 88b  d88 88     \s
                     `Y88P' ~Y8888P' `8888Y'    YP     `Y88P'  YP  YP  YP Y88888P 88   YD      `8888Y' Y888888P  Y888P  VP   V8P ~Y8888P' 88     \s
                                                                                                                                                 \s
                                                                                                                                                 \s
                    """;
        } else if (option == 3) {
            artWork = """

                     .o88b. db    db .d8888. d888888b  .d88b.  .88b  d88. d88888b d8888b.      db       .d88b.   d888b  d888888b d8b   db\s
                    d8P  Y8 88    88 88'  YP `~~88~~' .8P  Y8. 88'YbdP`88 88'     88  `8D      88      .8P  Y8. 88' Y8b   `88'   888o  88\s
                    8P      88    88 `8bo.      88    88    88 88  88  88 88ooooo 88oobY'      88      88    88 88         88    88V8o 88\s
                    8b      88    88   `Y8b.    88    88    88 88  88  88 88~~~~~ 88`8b        88      88    88 88  ooo    88    88 V8o88\s
                    Y8b  d8 88b  d88 db   8D    88    `8b  d8' 88  88  88 88.     88 `88.      88booo. `8b  d8' 88. ~8~   .88.   88  V888\s
                     `Y88P' ~Y8888P' `8888Y'    YP     `Y88P'  YP  YP  YP Y88888P 88   YD      Y88888P  `Y88P'   Y888P  Y888888P VP   V8P\s
                                                                                                                                         \s
                                                                                                                                         \s
                    """;
        } else if (option == 2) {
            artWork = """

                     .d8b.  d8888b. .88b  d88. d888888b d8b   db      .d8888. d888888b  d888b  d8b   db db    db d8888b.\s
                    d8' `8b 88  `8D 88'YbdP`88   `88'   888o  88      88'  YP   `88'   88' Y8b 888o  88 88    88 88  `8D\s
                    88ooo88 88   88 88  88  88    88    88V8o 88      `8bo.      88    88      88V8o 88 88    88 88oodD'\s
                    88~~~88 88   88 88  88  88    88    88 V8o88        `Y8b.    88    88  ooo 88 V8o88 88    88 88~~~  \s
                    88   88 88  .8D 88  88  88   .88.   88  V888      db   8D   .88.   88. ~8~ 88  V888 88b  d88 88     \s
                    YP   YP Y8888D' YP  YP  YP Y888888P VP   V8P      `8888Y' Y888888P  Y888P  VP   V8P ~Y8888P' 88     \s
                                                                                                                        \s
                                                                                                                        \s
                        \s""";
        } else {
            artWork = """

                     .d8b.  d8888b. .88b  d88. d888888b d8b   db      db       .d88b.   d888b  d888888b d8b   db\s
                    d8' `8b 88  `8D 88'YbdP`88   `88'   888o  88      88      .8P  Y8. 88' Y8b   `88'   888o  88\s
                    88ooo88 88   88 88  88  88    88    88V8o 88      88      88    88 88         88    88V8o 88\s
                    88~~~88 88   88 88  88  88    88    88 V8o88      88      88    88 88  ooo    88    88 V8o88\s
                    88   88 88  .8D 88  88  88   .88.   88  V888      88booo. `8b  d8' 88. ~8~   .88.   88  V888\s
                    YP   YP Y8888D' YP  YP  YP Y888888P VP   V8P      Y88888P  `Y88P'   Y888P  Y888888P VP   V8P\s
                                                                                                                \s
                                                                                                                \s
                    """;
        }

        System.out.println(artWork);
    }

    //        ************************************************************ Setters & Getters ************************************************************

    /**
     * Retorna la coleccion compartida de pasajeros del sistema.
     */
    public static List<Customer> getCustomersCollection() { //Obtener la lista de clientes desde otras clases
        return customersCollection;
    }
}
