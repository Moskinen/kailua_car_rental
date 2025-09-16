import java.sql.*;
import java.sql.Date;

public class Car {

    private int car_ID;
    private int type_ID;
    private String brand;
    private String model;
    private String fuel_type;
    private String registration_number;
    private Date first_registration;
    private int odometer;

    public Car(int car_ID, int type_ID, String brand, String model, String fuel_type, String registration_number, Date first_registration, int odometer) {
        this.car_ID = car_ID;
        this.type_ID = type_ID;
        this.brand = brand;
        this.model = model;
        this.fuel_type = fuel_type;
        this.registration_number = registration_number;
        this.first_registration = first_registration;
        this.odometer = odometer;
    }

    public Car() {
    }

    public int getCar_ID() {
        return car_ID;
    }

    public int getType_ID() {
        return type_ID;
    }

    public String getBrand() {
        return brand;
    }

    public String getModel() {
        return model;
    }

    public String getFuel_type() {
        return fuel_type;
    }

    public String getRegistration_number() {
        return registration_number;
    }

    public Date getFirst_registration() {
        return first_registration;
    }

    public int getOdometer() {
        return odometer;
    }

    public void setCar_ID(int car_ID) {
        this.car_ID = car_ID;
    }

    public void setType_ID(int type_ID) {
        this.type_ID = type_ID;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public void setFuel_type(String fuel_type) {
        this.fuel_type = fuel_type;
    }

    public void setRegistration_number(String registration_number) {
        this.registration_number = registration_number;
    }

    public void setFirst_registration(Date first_registration) {
        this.first_registration = first_registration;
    }

    public void setOdometer(int odometer) {
        this.odometer = odometer;
    }

    public void insertCar() {
        String insertCarDML = "INSERT INTO car (type_ID, brand, model, fuel_type, registration_number,first_registration, odometer) VALUES (?,?,?,?,?,?,?)";

        try (Connection con = database_connection.getConnection();
             PreparedStatement ps = con.prepareStatement(insertCarDML)) {

            ps.setInt(1, type_ID);
            ps.setString(2, brand);
            ps.setString(3, model);
            ps.setString(4, fuel_type);
            ps.setString(5, registration_number);
            ps.setDate(6, first_registration);
            ps.setInt(7, odometer);

            ps.executeUpdate();


        } catch (SQLException sqlex) {
            System.out.println(sqlex.getMessage());
            System.exit(1);

        }
    }

    public static void showAllCars() {
        String showCarDML = "SELECT * FROM car";

        try (Connection con = database_connection.getConnection();
             PreparedStatement s = con.prepareStatement(showCarDML);
             ResultSet rs = s.executeQuery()) {

            System.out.printf("%-5s | %-8s | %-12s | %-12s | %-8s | %-12s | %-15s | %-8s%n",
                    "ID", "TypeID", "Brand", "Model", "Fuel", "Reg. Number", "First Reg.", "Odometer");
            System.out.println("-------------------------------------------------------------------------------------");

            while (rs.next()) {
                System.out.printf("%-5d | %-8d | %-12s | %-12s | %-8s | %-12s | %-15s | %-8d%n",
                        rs.getInt("car_ID"),
                        rs.getInt("type_ID"),
                        rs.getString("brand"),
                        rs.getString("model"),
                        rs.getString("fuel_type"),
                        rs.getString("registration_number"),
                        rs.getDate("first_registration"),
                        rs.getInt("odometer"));
            }


        } catch (SQLException sqlex) {
            System.out.println(sqlex.getMessage());
            System.exit(1);
        }
    }

    public static void deleteCar(int car_ID) {
        String sql = "DELETE FROM car WHERE car_ID = ?";

        try (Connection con = database_connection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, car_ID);
            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
