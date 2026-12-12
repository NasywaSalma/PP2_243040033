package Pertemuan5;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Db {

    private Db() {
    }

    public static Connection buka() throws SQLException {
        return DriverManager.getConnection(
            "jdbc:mysql://localhost:3306/latihan_p2_243040033",
            "root",
            ""
        );
    }
}

