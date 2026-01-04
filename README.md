# HRAgentDemo

This project provides a simple Employees REST API wired to an HR schema.

## Building

The project defaults to using an embedded H2 driver for local builds so it can compile and package without Oracle JDBC. To build the jar:

```powershell
mvn -DskipTests=true package
```

## Running against Oracle

1) Obtain the Oracle JDBC driver (ojdbc11.jar) from Oracle (requires Oracle account / license).

2) Install the driver into your local Maven repository (example):

```powershell
mvn install:install-file -Dfile=path\to\ojdbc11.jar -DgroupId=com.oracle.database.jdbc -DartifactId=ojdbc11 -Dversion=23.3.0.0 -Dpackaging=jar
```

3) Build the project activating the `oracle` profile to include the driver (optional but recommended):

```powershell
mvn -Poracle -DskipTests=true package
```

4) Configure `src/main/resources/application.properties` with your Oracle JDBC URL and credentials. Example:

```
spring.datasource.url=jdbc:oracle:thin:@//db-host:1521/ORCLPDB1
spring.datasource.username=hr_user
spring.datasource.password=secret
```

5) Run the application:

```powershell
mvn spring-boot:run -Poracle
```

or

```powershell
java -jar target/HRAgentDemo-0.0.1-SNAPSHOT.jar
```

## Quick dev tip: run without DB autoconfiguration

If you want to run the app without wiring a DataSource (e.g., to test controllers in isolation), add `spring.autoconfigure.exclude=org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration` to an `application-local.properties` and start with `--spring.profiles.active=local`.


If you want, I can add a Flyway migration for the `HR.EMPLOYEES` table and simple unit tests next.

