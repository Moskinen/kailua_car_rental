import java.sql.Date;
import java.util.Scanner;

public class test {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int choice = -1;

        System.out.println("Velkommen to Kailua Car Rental. Her får du dine muligheder: ");

        while (choice != 0) {
            System.out.println("1. Tilføj en ny bil");
            System.out.println("2. Vis alle biler");
            System.out.println("3. Slet en bil");
            System.out.println("4. Tilføj en person som udlejer");
            System.out.println("5. Vis alle personer");
            System.out.println("6. Slet en person");
            System.out.println("0. Afslut programmet");
            System.out.println("Vælg mellem 1-5 eller 0");

            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    Car car = new Car();

                    System.out.println("Hvilken type bil er det? Tast 1 for luksus, 2 for familie og 3 for sport:");
                    car.setType_ID(scanner.nextInt());
                    scanner.nextLine();

                    System.out.println("Hvilket mærke er bilen du vil tilføje?");
                    car.setBrand(scanner.nextLine());

                    System.out.println("Hvilken model er bilen?");
                    car.setModel(scanner.nextLine());

                    System.out.println("Bruger bilen benzin, diesel eller el?");
                    car.setFuel_type(scanner.nextLine());

                    System.out.println("Hvad er nummerpladen på bilen?");
                    car.setRegistration_number(scanner.nextLine());

                    System.out.println("Hvornår blev bilen først registreret? YYYY-MM-DD");
                    car.setFirst_registration(Date.valueOf(scanner.nextLine()));

                    System.out.println("Hvor mange kilometer har bilen kørt?");
                    car.setOdometer(scanner.nextInt());
                    scanner.nextLine();


                    car.insertCar();

                    System.out.println("Bilen er blevet tilføjet til databasen");

                    break;

                case 2:
                    System.out.println("Her får du en liste over alle biler der er i systemet:");

                    Car.showAllCars();

                    break;

                case 3:
                    System.out.println("Hvilken bil vil du slette? Skriv id nummeret og tryk enter");
                    int carID = scanner.nextInt();
                    scanner.nextLine();
                    Car.deleteCar(carID);
                    System.out.println("Bilen er nu blevet slettet");
                    break;

                case 4:
                    Person p = new Person();

                    System.out.print("Navn: ");
                    p.setName(scanner.nextLine());

                    System.out.print("Adresse: ");
                    p.setAddress(scanner.nextLine());

                    System.out.print("Postnummer: ");
                    p.setZip_code(scanner.nextInt());
                    scanner.nextLine();

                    System.out.print("By: ");
                    p.setCity(scanner.nextLine());

                    System.out.print("Telefonnummer:");
                    p.setPhone_number(scanner.nextInt());
                    scanner.nextLine();

                    System.out.print("Email: ");
                    p.setEmail(scanner.nextLine());

                    System.out.print("Kørekortnummer: ");
                    p.setDriver_license_number(scanner.nextLine());

                    System.out.print("Kørt siden (YYYY-MM-DD): ");
                    p.setDriver_since_date(Date.valueOf(scanner.nextLine()));

                    Person.insertPerson(p);
                    System.out.println("Kunden er blevet oprettet i systemet.");
                    break;

                case 5:
                    Person.showAllPersons();
                    break;

                case 6:
                    System.out.println("Skriv id'et på personen du gerne vil slette");
                    int personToDelete = scanner.nextInt();
                    scanner.nextLine();
                    Person.deletePerson(personToDelete);
                    System.out.println("Personen er nu blevet slettet");
            }
        }
    }
}
