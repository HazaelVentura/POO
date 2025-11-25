import java.util.Scanner;

class Service{
    public static void Datos(){
        Scanner sca = new Scanner (System.in);
        Biblioteca b1 = new Biblioteca();
        Hospital h1 = new Hospital();
        Estacionamiento e1 =new Estacionamiento();

        System.out.println("|| Datos del la Biblioteca ||");
        System.out.println("Dame el nombre de la biblioteca: ");
        String nombreb = sca.nextLine();

        System.out.println("Dame la direccion de la biblioteca: ");
        String direccionb = sca.nextLine();

        System.out.println("Dame el numero de libros de la biblioteca: ");
        int numLibrosb = sca.nextInt();
        sca.nextLine();

        System.out.println("Dame el horario de la biblioteca: ");
        String horariob = sca.nextLine();

        System.out.println("Dame el precio de la entrada a la biblioteca: ");
        double precioEntradab= sca.nextDouble();
        sca.nextLine();

        System.out.println("\n|| Datos del Hospital ||");
        System.out.println("Dame el nombre del hospital: ");
        String nombreh = sca.nextLine();

        System.out.println("Dame el numero de camas del hospital: ");
        int numCamash = sca.nextInt();
        sca.nextLine();

        System.out.println("Dame el numero de doctores del hospital: ");
        int numDoctoresh = sca.nextInt();
        sca.nextLine();

        System.out.println("Dame el numero de pisos del hospital: ");
        int numPisosh = sca.nextInt();
        sca.nextLine();

        System.out.println("Dame la direccion del hospital: ");
        String direccionh = sca.nextLine();

        System.out.println("\n|| Datos del Estacionamiento ||");
        System.out.println("Dame el nombre del estacionamiento: ");
        String nombree = sca.nextLine();

        System.out.println("Dame la ubicacion del estacionamiento: ");
        String ubicacione = sca.nextLine();
        
        System.out.println("Dame el horario del estacionamiento: ");
        String horarioe = sca.nextLine();

        System.out.println("Dame la capacidad de autos del estacionamiento: ");
        int capacidade = sca.nextInt();
        sca.nextLine();

        System.out.println("Dame el costo por hora del estacionamiento: ");
        double CostoxHorae = sca.nextDouble();
        sca.nextLine();

        b1.setNombre(nombreb);
        b1.setDireccion(direccionb);
        b1.setHorario(horariob);
        b1.setPrecioEntrada(precioEntradab);
        b1.setNumLibros(numLibrosb);

        h1.setNombre(nombreh);
        h1.setDireccion(direccionh);
        h1.setNumCamas(numCamash);
        h1.setNumDoctores(numDoctoresh);
        h1.setNumPisos(numPisosh);

        e1.setNombre(nombree);
        e1.setUbicacion(ubicacione);
        e1.setHorario(horarioe);
        e1.setCostoxHora(CostoxHorae);
        e1.setCapacidad(capacidade);

        System.out.println("\n|| BIBLIOTECA ||");
        System.out.println("El nombre de la biblioteca es: "+b1.getNombre()+ "\nLa direccion es: "+b1.getDireccion()+"\nEl horario es: "+b1.getHorario()+"\nEl precio de entrada es de: "+b1.getPrecioEntrada()+"pesos mexicanos"+ "\nY tiene un total de "+b1.getNumLibros()+" libros");

        System.out.println("\n|| HOSPITAL ||");
        System.out.println("El nombre del hospital es: "+h1.getNombre()+"\nLa direccion es: "+h1.getDireccion()+"\nCon un total de "+h1.getNumCamas()+" camas, "+h1.getNumDoctores()+" doctores, y "+h1.getNumPisos()+" pisos");

        System.out.println("\n|| ESTACIONAIENTO ||");
        System.out.println("El nombre del estacionamiento es: "+e1.getNombre()+"\nSu ubicacion es: "+e1.getUbicacion()+"\nSu horario es:"+e1.getHorario()+" Con un costo de: "+e1.getCostoxHora()+"pesos por hora"+"\nY una capacidad total de: "+e1.getCapacidad()+" autos");
    }
}
