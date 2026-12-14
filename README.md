# demoJaxWSDWM

A SOAP web service (JAX-WS) for student CRUD, with Spring IoC and MySQL.

## Technologies

| Technology | Used for |
|---|---|
| Java 17, Maven | Language and build (packaged as a WAR) |
| Tomcat | Runs the web application |
| JAX-WS (`jaxws-rt` 4.0.0) | SOAP web service and WSDL |
| Spring (`spring-context` 6.2.1) | IoC container |
| MySQL 8, JDBC | Data storage |

## Run it

1. Create the database in MySQL:

```sql
CREATE DATABASE DB_DWM_JEE;
CREATE TABLE DB_DWM_JEE.student (
    id         BIGINT AUTO_INCREMENT PRIMARY KEY,
    first_name VARCHAR(255),
    last_name  VARCHAR(255),
    date_birth DATE
);
```

2. Set your database URL, user and password in `src/main/resources/applicationContext.xml`.
3. Deploy the project on Tomcat with the context path `/demoJaxWSDWM`.
4. Open the WSDL: <http://localhost:8080/demoJaxWSDWM/demoWsSoap?wsdl>
5. Import that URL into SoapUI.

## Operations

| Operation | Input | Returns |
|---|---|---|
| `addStudent` | `student` | all students |
| `getAll` | none | all students |
| `getById` | `id` | one student |
| `updateStudent` | `student`, `id` | all students |
| `deleteById` | `id` | all students |
| `helloWorld` | none | a greeting |
| `add` | `a`, `b` | their sum |

Example student (the date format is `yyyy-MM-dd`, and MySQL generates the `id`):

```xml
<student>
    <firstName>Sara</firstName>
    <lastName>Alami</lastName>
    <dateBirth>2000-05-14</dateBirth>
</student>
```

## Project structure

```
pom.xml                               dependencies and build
src/main/
  java/isga/com/
    ExampleWebservice.java            SOAP operations
    dao/
      Student.java                    one student
      IDao.java                       what can be done with students
      DaoImpl.java                    how it is done (SQL)
      TestDao.java                    tests the DAO without Tomcat
  resources/
    applicationContext.xml            Spring beans and database settings
  webapp/WEB-INF/
    web.xml                           declares the JAX-WS listener and servlet
    sun-jaxws.xml                     links /demoWsSoap to ExampleWebservice
```

## How the files talk to each other

```
SoapUI
  |  SOAP request (XML)
  v
Tomcat ........... web.xml starts JAX-WS
  |
JAX-WS ........... sun-jaxws.xml selects the class
  |
  v
ExampleWebservice ---- getBean(IDao.class) ----> Spring context
  |                                                  |  reads applicationContext.xml
  |  calls IDao methods                              |
  v                                                  |
DaoImpl <------------ creates and configures --------+
  |  SQL (JDBC)
  v
MySQL: DB_DWM_JEE.student
```

One `getById` request, step by step:

1. Tomcat receives the request on `/demoWsSoap`.
2. JAX-WS turns the XML into a call to `ExampleWebservice.getById(id)`.
3. `ExampleWebservice` calls `d.getStudentById(id)`.
4. `DaoImpl` runs a `SELECT` and builds a `Student` from the row.
5. JAX-WS turns that `Student` back into XML.

`Student` is the object passed between all these layers.

## Where Spring IoC and the Spring context are used

**IoC (Inversion of Control):** the classes do not create the DAO with `new DaoImpl()`. Spring creates it.

**Spring context:** the container that reads the XML file, creates the objects (beans) and keeps them.

### 1. The bean is declared: `applicationContext.xml`

```xml
<bean id="dao" class="isga.com.dao.DaoImpl">
    <property name="url" value="..."/>
    <property name="user" value="..."/>
    <property name="password" value="..."/>
</bean>
```

### 2. Spring injects the settings: `DaoImpl.java`

For each `<property>`, Spring calls the matching setter (`setUrl`, `setUser`, `setPassword`). This is **setter injection**.

### 3. The context is created: `ExampleWebservice.java`

```java
private static final ApplicationContext context =
        new ClassPathXmlApplicationContext("applicationContext.xml");
```

### 4. The DAO is requested from the context: `ExampleWebservice.java`

```java
private final IDao d = context.getBean(IDao.class);
```

The service knows only the `IDao` interface. To use another implementation, change the `class` in the XML file.

`TestDao.java` gets its DAO the same way.

**Note:** JAX-WS creates `ExampleWebservice`, not Spring. That is why the service asks the context for the DAO instead of having it injected.
