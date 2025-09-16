import java.sql.Date;
import java.sql.*;

public class Person {

    private int person_ID;
    private String name;
    private String address;
    private int zip_code;
    private String city;
    private int phone_number;
    private String email;
    private String driver_license_number;
    private Date driver_since_date;

    public Person(int person_ID, String name, String address, int zip_code, String city, int phone_number, String email, String driver_license_number, Date driver_since_date) {
        this.person_ID = person_ID;
        this.name = name;
        this.address = address;
        this.zip_code = zip_code;
        this.city = city;
        this.phone_number = phone_number;
        this.email = email;
        this.driver_license_number = driver_license_number;
        this.driver_since_date = driver_since_date;
    }

    public Person() {
    }

    public int getPerson_ID() {
        return person_ID;
    }

    public void setPerson_ID(int person_ID) {
        this.person_ID = person_ID;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public int getZip_code() {
        return zip_code;
    }

    public void setZip_code(int zip_code) {
        this.zip_code = zip_code;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public int getPhone_number() {
        return phone_number;
    }

    public void setPhone_number(int phone_number) {
        this.phone_number = phone_number;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getDriver_license_number() {
        return driver_license_number;
    }

    public void setDriver_license_number(String driver_license_number) {
        this.driver_license_number = driver_license_number;
    }

    public Date getDriver_since_date() {
        return driver_since_date;
    }

    public void setDriver_since_date(Date driver_since_date) {
        this.driver_since_date = driver_since_date;
    }

    public static void insertPerson(Person p) {
        String sql = "INSERT INTO person_renting (name, address, zip_code, city, phone_number, email, driver_license_number, driver_since_date) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection con = database_connection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, p.getName());
            ps.setString(2, p.getAddress());
            ps.setInt(3, p.getZip_code());
            ps.setString(4, p.getCity());
            ps.setInt(5, p.getPhone_number());
            ps.setString(6, p.getEmail());
            ps.setString(7, p.getDriver_license_number());
            ps.setDate(8, p.getDriver_since_date());

            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static void showAllPersons() {
        String sql = "SELECT * FROM person_renting";

        try (Connection con = database_connection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                System.out.printf("%d | %s | %s | %s | %s%n",
                        rs.getInt("person_renting_ID"),
                        rs.getString("name"),
                        rs.getString("address"),
                        rs.getString("city"),
                        rs.getString("email"));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static void deletePerson(int person_ID) {
        String sql = "DELETE FROM person_renting WHERE person_renting_ID = ?";

        try (Connection con = database_connection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, person_ID);
            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}

