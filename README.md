
---

## ⚙️ Technologies Used
- **Java SE & EE (Jakarta Servlets)**  
- **MySQL Database** with **JDBC Connector** (`mysql-connector-java-8.0.18.jar`)  
- **NetBeans IDE** (Maven project structure)  
- **HTML/CSS** for frontend pages  

---

## 🛠 Features
- **Add Employee** – via `save1.java`
- **View All Employees** – via `ViewServlet.java`
- **View Specific Employee** – via `SpecificEmployee.java`
- **Edit Employee** – via `EditServlet.java` (loads form) and `EditSave.java` (updates record)
- **Delete Employee** – via `DeleteServlet.java`
- **Employee Data Structure** – `EmpData.java` POJO  
- **Database Access Layer** – `sqlQuery.java`

---

## 📦 Setup Instructions

### 1. Clone the project
```bash
git clone https://github.com/your-username/CRUDserv.git
```

```Mysql Command
Create Database Employee;
use Employee;
create table data(
	id Int Primary Key auto_increment,
    name varchar(50),
    password varchar(50),
    email varchar(50) unique,
    country varchar(50)
);

show tables;
desc data;

select * from data;
```

### 2. Download mysql-connector-java-8.0.18.jar

### 3. Create lib folder in WEB-INF and andd add your jar file

### 3. Edit sqlQuery.java 
```
con = DriverManager.getConnection("jdbc:mysql://localhost:3306/employee", "Your_UserNamw", "Your_Password.");
```

### 4. Deploy & Run
- Right click project → Run.
- Access in browser:

```
http://localhost:8080/CRUDserv/index.html
```
