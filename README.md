# Personal Expense Tracker

A Spring Boot and MySQL application for recording expenses and viewing spending by category. [Upstream repository](https://github.com/goutham-hari/expense-tracker)

The application uses Java 17, Maven, Spring MVC, Spring Data JPA, Hibernate, Spring Security with BCrypt and JWT, HTML, CSS, vanilla JavaScript, and Chart.js. Spring Boot serves the pages and the API on the same port.

## Prerequisites

- Java 17 or later and Maven 3.6.3 or later.
- MySQL 8.0 running locally and a MySQL account with access to the app's schema.
- A modern browser. The app serves Chart.js locally.

## Run on Windows

In this configured workspace, the isolated MySQL instance listens on port 3307. If it is stopped, start it from the project root in PowerShell.

```powershell
$mysqlBin = 'C:/Program Files/MySQL/MySQL Server 8.0/bin'
$localDir = (Resolve-Path .local).Path
$mysqlArgs = '--no-defaults "--datadir={0}\mysql" --port=3307 --bind-address=127.0.0.1 --mysqlx=OFF "--log-error={0}\mysql.log"' -f $localDir
Start-Process "$mysqlBin/mysqld.exe" -ArgumentList $mysqlArgs -WindowStyle Hidden
```

Load the workspace settings, build and test, then run the JAR.

```powershell
. ./.local/env.ps1
$env:MAVEN_OPTS = '-Djavax.net.ssl.trustStoreType=Windows-ROOT -Djavax.net.ssl.trustStore=NONE'
mvn -B -ntp '-Dmaven.repo.local=.local/maven' clean package
java -jar target/expense-tracker-0.0.1-SNAPSHOT.jar
```

Open [http://127.0.0.1:8081/](http://127.0.0.1:8081/) and register an account. Use Ctrl+C in the application's terminal to stop it. If you are stopping the background app started during setup, use its saved process ID.

```powershell
Stop-Process -Id ([int](Get-Content .local/app.pid))
```

Then stop the project's MySQL instance.

```powershell
$mysqlBin = 'C:/Program Files/MySQL/MySQL Server 8.0/bin'
$adminConfig = (Resolve-Path .local/mysql-admin.ini).Path
& "$mysqlBin/mysqladmin.exe" "--defaults-file=$adminConfig" shutdown
```

The workspace-specific settings and database files live in the ignored `.local/` directory.

## Run with another MySQL instance

Create an `expense_tracker` database and grant a dedicated MySQL user access to read and write its data and create or update its tables and indexes. Set the connection details in PowerShell. Hibernate creates the tables and the app seeds the six default categories at startup.

```powershell
$env:DB_URL = 'jdbc:mysql://127.0.0.1:3306/expense_tracker'
$env:DB_USER = 'expense_tracker_app'
$env:DB_PASSWORD = [Net.NetworkCredential]::new('', (Read-Host 'MySQL app password' -AsSecureString)).Password
$env:PORT = '8080'
$env:APP_ADDRESS = '127.0.0.1'
mvn clean package
java -jar target/expense-tracker-0.0.1-SNAPSHOT.jar
```

Open [http://127.0.0.1:8080/](http://127.0.0.1:8080/). You can set `JWT_SECRET` to a Base64-encoded random key of at least 32 bytes. With an empty setting, the app generates a new signing key at startup and users sign in again after a restart. Logout clears the browser's token. JWTs expire after 24 hours.
