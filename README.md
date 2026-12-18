# evaluation_spring
Java Spring Evaluation Project

## Versions

This project is being developed using :

1. IntelliJ IntelliJ IDEA: 2026.2.3
1. Java 17 from openjdk17
1. SonarQube: 13.4.0.95582
1. Maven 3. Version: 3.9.16
1. Maven compiler 3.16.0
1. Spring Boot Version: 4.2.0
1. Spring thymeleaf Version: 4.2.0
1. Lombok Version: 1.18.48
1. dotenv-java Version: 3.0.0
1. org.mariadb.jdbc Version: 3.5.11
1. hibernate Version: 7.4.15.final
1. io.github.git-commit-id Version: 9.2.0


## Project objective

Managing a contacts list: Contacts

This is a simple application that allows a user to add, delete, update
or search for a contact, whether or not it is categorised (e.g. work, personal, etc.). A contact
is defined by: surname, first name, email, telephone number, address and any other relevant information.

Bonus: Afterwards, it would be interesting to implement the sending and receiving of
messages to a contact (without managing the email server, of course)

## Start the project

What you need to do to get the project started.

### 1. First, clone the project using Git.

```bash
git clone https://github.com/albanmartel/evaluation_spring.git
```
### 2. Next, create an environment variables file named `.env`.

In the project root directory, create a new environment variables file named __".env"__

The `.env` file:
```text
DB_OS=MariaDB
DB_ENGINE=jdbc:mariadb
DB_HOST=localhost
DB_PORT=3306
DB_NAME=<database name>
DB_USERNAME=<username with write permissions for the database>
DB_PASSWORD=<your username's password>
```

## 3. Download the dependencies using Maven.

```bash
mvn clean install
```

## 4. Finally, run the Maven command.

```bash
mvn spring-boot:run
```
