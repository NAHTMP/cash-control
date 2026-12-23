# cash-control

Java desktop application (JavaFX + MySQL) for personal finance management, including transactions, dashboards, savings, and investments.

## Requirements

- JDK 21
- Maven 3.9+
- MySQL 8.x running on `localhost:3306`

## Database setup

1. Start MySQL on `localhost:3306`.
2. Create the schema and tables. From Command Prompt:

   ```cmd
   mysql -u root -p < src/main/java/com/unal/cash/Database/cashBuild.sql
   ```

   In PowerShell, use `Get-Content src\main\java\com\unal\cash\Database\cashBuild.sql | mysql -u root -p`.

   **Warning:** this script drops and recreates the `cashcontroldb` schema. Back up any existing data first.
3. `Conexion.java` currently connects to `jdbc:mysql://localhost:3306/test` with user `root` and password `admin`. The SQL script creates `cashcontroldb`, not `test`. To use the schema created by the script, change the JDBC URL in `src/main/java/com/unal/cash/Database/datos/Conexion.java` to use `cashcontroldb`; alternatively, create and populate the `test` schema.

## Run

```powershell
mvn javafx:run
```

## Build

```powershell
mvn -DskipTests package
```

## Notes

- If MySQL is unavailable, login and registration display an error instead of proceeding as if the operation succeeded.
- The optional registration placeholder `no` is treated as `0.0`.

## Known limitations

- Database credentials are hardcoded in `Conexion.java`.
- The JSON transaction file path is derived from `user.dir` and the repository layout.

## License

License: not yet specified.
