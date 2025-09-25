import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

interface SchoolOperation{
    void addStudent();
    void viewAllStudents();
    void updateStudent();
    void deleteStudent();
    void addSelectSubject();
    void showSchedule();
}

class Student {
    // Student info
    private String id;
    private String name;
    private Integer age;
    private String major;
    private String generalSubjectI;
    private String generalSubjectII;
    // Course
    private String fundamental;
    private String calculus;
    private String dataStructure;
    private String oop;
    private String design;
    private String adobe;
    private String database;
    private String business;
    private String video;
    private String software;

    // Info Constructor
    public Student(String id, String name, Integer age, String major, String generalSubjectI, String generalSubjectII){
        this.id = id;
        this.name = name;
        this.age = age;
        this.major = major;
        this.generalSubjectI = generalSubjectI;
        this.generalSubjectII = generalSubjectII;
    }

    // Course Constructor
    public Student(String fundamental, String software, String calculus, String dataStructure, String oop,
                   String design, String adobe, String database, String business, String video) {
        this.fundamental = fundamental;
        this.software = software;
        this.calculus = calculus;
        this.dataStructure = dataStructure;
        this.oop = oop;
        this.design = design;
        this.adobe = adobe;
        this.database = database;
        this.business = business;
        this.video = video;
    }

    // Setter
    public String getName(){
        return name;
    }
    public String getId(){
        return id;
    }
    public Integer getAge(){
        return age;
    }
    public String getMajor(){
        return major;
    }

    public String getGeneralSubjectI() {
        return generalSubjectI;
    }

    public String getGeneralSubjectII() {
        return generalSubjectII;
    }

    public String getFundamental() {
        return fundamental;
    }

    public String getCalculus() {
        return calculus;
    }

    public String getDataStructure() {
        return dataStructure;
    }

    public String getOop() {
        return oop;
    }

    public String getDesign() {
        return design;
    }

    public String getAdobe() {
        return adobe;
    }

    public String getDatabase() {
        return database;
    }

    public String getBusiness() {
        return business;
    }

    public String getVideo() {
        return video;
    }

    public String getSoftware() {
        return software;
    }
    // Setter
    public void setName(String name){
        this.name = name;
    }
    public void setAge(Integer age){
        this.age = age;
    }
    public void setMajor(String major){
        this.major = major;
    }
    public void setGeneralSubjectI(String generalSubjectI) {
        this.generalSubjectI = generalSubjectI;
    }
    public void setGeneralSubjectII(String generalSubjectII) {
        this.generalSubjectII = generalSubjectII;
    }

    public void setFundamental(String fundamental) {
        this.fundamental = fundamental;
    }

    public void setCalculus(String calculus) {
        this.calculus = calculus;
    }

    public void setDataStructure(String dataStructure) {
        this.dataStructure = dataStructure;
    }

    public void setOop(String oop) {
        this.oop = oop;
    }

    public void setDesign(String design) {
        this.design = design;
    }

    public void setAdobe(String adobe) {
        this.adobe = adobe;
    }

    public void setDatabase(String database) {
        this.database = database;
    }

    public void setBusiness(String business) {
        this.business = business;
    }

    public void setVideo(String video) {
        this.video = video;
    }

    public void setSoftware(String software) {
        this.software = software;
    }
}

class StudentManagement implements SchoolOperation {
    Scanner scn = new Scanner(System.in);
    // Create Empty Array
    List<Student> students = new ArrayList<>();

    @Override
    public void addStudent() {
        boolean isFoundId = false;
        System.out.println("===== Creating Student =====");
        System.out.print("Enter Student ID : ");
        String id = scn.nextLine();
        for (Student student : students){
            if(student.getId().equals(id)){
                System.out.println("ID : " + id + " is already have in our School System,Please Choose New ID!\n");
                isFoundId = true;
                return;
            }
        }
        System.out.print("Enter Student Name : ");
        String name = scn.nextLine();
        System.out.print("Enter Student Age : ");
        Integer age = scn.nextInt();
        scn.nextLine();
        System.out.print("Select your Major : ");
        String major = scn.nextLine();
        // Add info to array
        students.add(new Student(id, name, age,major,null, null));
    }

    @Override
    public void viewAllStudents() {
        System.out.println("===== View all Students =====");
        if(students.isEmpty()){
            System.out.println("\nNo Student in School System List!!\n");
            return;
        }
        for (Student student : students) {
            System.out.println("Student ID : " + student.getId());
            System.out.println("Student Name : " + student.getName());
            System.out.println("Student Age : " + student.getAge());
            System.out.println("Major : " + student.getMajor());
            if(student.getGeneralSubjectI() != null && student.getGeneralSubjectII() != null){
                System.out.println("First General Subject : " + student.getGeneralSubjectI());
                System.out.println("Second General Subject : " + student.getGeneralSubjectII());
                System.out.println();
            } else {
                System.out.println("You're not Choose General Subject yet, Please Choose Subject in Menu Number 5.\n");
            }
        }
    }

    @Override
    public void updateStudent() {
        boolean isFound = false;
        System.out.println("===== Update Student =====");
        System.out.print("Enter Student ID : ");
        String id = scn.nextLine();
        for (Student student : students) {
            if (student.getId().equals(id)) {
                System.out.print("Enter New Student Name : ");
                String name = scn.nextLine();
                System.out.print("Enter New Student Age : ");
                int age = scn.nextInt();
                scn.nextLine();
                System.out.print("Enter New Major : ");
                String major = scn.nextLine();
                // Update Value of the elements
                student.setName(name);
                student.setAge(age);
                student.setMajor(major);
                isFound = true;
                // Check isFound = true this loop will break
                break;
            }
        }
        if (!isFound) {
            System.out.println("Cannot Find Student with ID " + id + " in our School System.\n");
            return;
        }
        System.out.println("Successfully Update Student ID : " + id + " .\n");
    }

    @Override
    public void deleteStudent() {
        boolean isFound = false;
        System.out.println("===== Deleting Student =====");
        System.out.print("Enter Student ID : ");
        String id = scn.nextLine();
        for (Student student : students) {
            if (student.getId().equals(id)) {
                students.remove(student);
                isFound = true;
                break;
            }
        }
        if(!isFound){
            System.out.println("Cannot Found Student ID " + id + " in our School System.\n");
            return;
        }
        System.out.println("Student ID : " + id + " Successfully Delete from School System.\n");
    }
    @Override
    public void addSelectSubject(){
        boolean isFound = false;
        System.out.print("Enter ID : ");
        String id = scn.nextLine();
        for(Student student : students){
            if(student.getId().equals(id)){
                System.out.print("Select First General Subject : ");
                String generalSubjectI = scn.nextLine();
                System.out.print("Select Second General Subject : ");
                String generalSubjectII = scn.nextLine();
                student.setGeneralSubjectI(generalSubjectI);
                student.setGeneralSubjectII(generalSubjectII);
                isFound = true;
                break;
            }
        }
        if(!isFound) {
            System.out.println("Cannot Found id " + id + " in our School System!\n");
            return;
        }
        System.out.println("Successfully Select Subject for Student ID : " + id + " .\n");
    }
    public void showSchedule(){
        boolean isFound = false;
        System.out.println("===== Show Schedule =====");
        System.out.print("Enter Student ID : ");
        String id = scn.nextLine();
        // Check ID, If id was found will continuous to input major
        for (Student student : students){
            if(student.getId().equals(id)){
                isFound = true;
                break;
            }
        }
        // If ID not found will display and then return this function
        if(!isFound){
            System.out.println("Cannot Found Student with id : " + id + " in our School System!\n");
            return;
        }
        System.out.print("Enter your Major : ");
        String major = scn.nextLine();
        for (Student student : students){
            if(student.getId().equals(id)){
                if(!student.getMajor().equals(major)){
                    System.out.println("Your Major that you Input is not much with Major in our School System, Please Input Again!!\n");
                    return;
                }
                switch (major){
                    case "Computer Science" -> {
                        System.out.println("==== Name : " + student.getName() + "                 ID : "
                                + student.getId() +"            Age : " + student.getAge() + " ====\n");
                        System.out.println("========== Schedule Major : " + student.getMajor() + " ==========");
                        System.out.println("================= Core Course ==================");
                        student.setDataStructure("Data Structure and Algorithm");
                        student.setDatabase("Database");
                        student.setFundamental("Fundamental of Computer Science");
                        student.setSoftware("Fullstack Web/App");
                        student.setOop("Java / PHP Programming");
                        System.out.println("Subject : " + student.getFundamental());
                        System.out.println("Subject : " + student.getDatabase());
                        System.out.println("Subject : " + student.getDataStructure());
                        System.out.println("Subject : " + student.getOop());
                        System.out.println("Subject : " + student.getSoftware());
                        System.out.println();
                        System.out.println("================= General Course ===============");
                        System.out.println("General Subject : " + student.getGeneralSubjectI());
                        System.out.println("General Subject : " + student.getGeneralSubjectII());
                        System.out.println();
                    }
                    case "Graphic Design" -> {
                        System.out.println("==== Name : " + student.getName() + "                 ID : "
                                + student.getId() +"            Age : " + student.getAge() + " ====\n");
                        System.out.println("========== Schedule Major : " + student.getMajor() + " ==========");
                        System.out.println("================= Core Course ==================");
                        student.setFundamental("Fundamental of Graphic Design");
                        student.setVideo("Video Editor");
                        student.setAdobe("Color Theory");
                        student.setDesign("UX/UI");
                        student.setBusiness("Marketing & Advertising");
                        System.out.println("Subject : " + student.getFundamental());
                        System.out.println("Subject : " + student.getVideo());
                        System.out.println("Subject : " + student.getAdobe());
                        System.out.println("Subject : " + student.getDesign());
                        System.out.println("Subject : " + student.getBusiness());
                        System.out.println();
                        System.out.println("================= General Course ===============");
                        System.out.println("General Subject : " + student.getGeneralSubjectI());
                        System.out.println("General Subject : " + student.getGeneralSubjectII());
                        System.out.println();
                    }
                    case "Business IT" -> {
                        System.out.println("==== Name : " + student.getName() + "                 ID : "
                                + student.getId() +"            Age : " + student.getAge() + " ====\n");
                        System.out.println("========== Schedule Major : " + student.getMajor() + " ==========");
                        System.out.println("================= Core Course ==================");
                        student.setFundamental("Financial and Accounting");
                        student.setOop("C# Programming Language");
                        student.setBusiness("Fundamental of Digital Marketing");
                        student.setVideo("Video Editor");
                        student.setDesign("Graphic Design");
                        System.out.println("Subject : " + student.getFundamental());
                        System.out.println("Subject : " + student.getOop());
                        System.out.println("Subject : " + student.getBusiness());
                        System.out.println("Subject : " + student.getVideo());
                        System.out.println("Subject : " + student.getDesign());
                        System.out.println();
                        System.out.println("================= General Course ===============");
                        System.out.println("General Subject : " + student.getGeneralSubjectI());
                        System.out.println("General Subject : " + student.getGeneralSubjectII());
                        System.out.println();
                    }
                    case "Data Science" ->{
                        System.out.println("==== Name : " + student.getName() + "                 ID : "
                                + student.getId() +"            Age : " + student.getAge() + " ====\n");
                        System.out.println("========== Schedule Major : " + student.getMajor() + " ==========");
                        System.out.println("================= Core Course ==================");
                        student.setFundamental("Fundamental of Data Science");
                        student.setDatabase("SQL Server");
                        student.setCalculus("Statistic Math and Critical Thinking");
                        student.setSoftware("System Analyze");
                        student.setOop("Python Programming");
                        System.out.println("Subject : " + student.getFundamental());
                        System.out.println("Subject : " + student.getDatabase());
                        System.out.println("Subject : " + student.getCalculus());
                        System.out.println("Subject : " + student.getSoftware());
                        System.out.println("Subject : " + student.getOop());
                        System.out.println();
                        System.out.println("================= General Course ===============");
                        System.out.println("General Subject : " + student.getGeneralSubjectI());
                        System.out.println("General Subject : " + student.getGeneralSubjectII());
                        System.out.println();
                    }
                    case "Software Engineering" -> {
                        System.out.println("==== Name : " + student.getName() + "                 ID : "
                                + student.getId() +"            Age : " + student.getAge() + " ====\n");
                        System.out.println("========== Schedule Major : " + student.getMajor() + " ==========");
                        System.out.println("================= Core Course ==================");
                        student.setFundamental("Fundamental of Software Engineering");
                        student.setCalculus("Operating System");
                        student.setDataStructure("Advance Data Structure and Algorithm");
                        student.setOop("Java / JavaScript");
                        student.setDesign("UX/UI");
                        student.setDatabase("SQL Server");
                        student.setSoftware("Design Pattern");
                        System.out.println("Subject : " + student.getFundamental());
                        System.out.println("Subject : " + student.getCalculus());
                        System.out.println("Subject : " + student.getDataStructure());
                        System.out.println("Subject : " + student.getOop());
                        System.out.println("Subject : " + student.getDesign());
                        System.out.println("Subject : " + student.getDatabase());
                        System.out.println();
                        System.out.println("================= General Course ===============");
                        System.out.println("General Subject : " + student.getGeneralSubjectI());
                        System.out.println("General Subject : " + student.getGeneralSubjectII());
                        System.out.println();
                    }
                    case "Artificial Intelligence" -> {
                        System.out.println("==== Name : " + student.getName() + "                 ID : "
                                + student.getId() +"            Age : " + student.getAge() + " ====\n");
                        System.out.println("========== Schedule Major : " + student.getMajor() + " ==========");
                        System.out.println("================= Core Course ==================");
                        student.setFundamental("Fundamental to AI");
                        student.setOop("Python Programming");
                        student.setCalculus("Mathematical");
                        student.setSoftware("Machine Learning & Deep Learning");
                        student.setDataStructure("Data analytics and Statistic");
                        System.out.println("Subject : " + student.getFundamental());
                        System.out.println("Subject : " + student.getOop());
                        System.out.println("Subject : " + student.getCalculus());
                        System.out.println("Subject : " + student.getSoftware());
                        System.out.println("Subject : " + student.getDataStructure());
                        System.out.println();
                        System.out.println("================= General Course ===============");
                        System.out.println("General Subject : " + student.getGeneralSubjectI());
                        System.out.println("General Subject : " + student.getGeneralSubjectII());
                        System.out.println();
                    }
                    case "Information Technology" -> {
                        System.out.println("==== Name : " + student.getName() + "                 ID : "
                                + student.getId() +"            Age : " + student.getAge() + " ====\n");
                        System.out.println("========== Schedule Major : " + student.getMajor() + " ==========");
                        System.out.println("================= Core Course ==================");
                        student.setFundamental("Computer Architecture");
                        student.setDataStructure("Data Structure and Algorithm");
                        student.setOop("C++ Programming language");
                        student.setCalculus("Advance Mathematical");
                        student.setSoftware("Advance Networking");
                        System.out.println("Subject : " + student.getFundamental());
                        System.out.println("Subject : " + student.getDataStructure());
                        System.out.println("Subject : " + student.getCalculus());
                        System.out.println("Subject : " + student.getOop());
                        System.out.println("Subject : " + student.getSoftware());
                        System.out.println();
                        System.out.println("================= General Course ===============");
                        System.out.println("General Subject : " + student.getGeneralSubjectI());
                        System.out.println("General Subject : " + student.getGeneralSubjectII());
                        System.out.println();
                    }
                    case "Cyber Security" -> {
                        System.out.println("==== Name : " + student.getName() + "                 ID : "
                                + student.getId() +"            Age : " + student.getAge() + " ====\n");
                        System.out.println("========== Schedule Major : " + student.getMajor() + " ==========");
                        System.out.println("================= Core Course ==================");
                        student.setFundamental("Fundamental of Cyber Security");
                        student.setBusiness("Relationship with Business Cyber Security");
                        student.setDataStructure("Ethical Hacking/Penetration Testing");
                        student.setOop("Python Programming");
                        student.setDatabase("SQL Server / PowerShell");
                        student.setSoftware("Network Security");
                        System.out.println("Subject : " + student.getFundamental());
                        System.out.println("Subject : " + student.getBusiness());
                        System.out.println("Subject : " + student.getDataStructure());
                        System.out.println("Subject : " + student.getOop());
                        System.out.println("Subject : " + student.getDatabase());
                        System.out.println("Subject : " + student.getSoftware());
                        System.out.println();
                        System.out.println("================= General Course ===============");
                        System.out.println("General Subject : " + student.getGeneralSubjectI());
                        System.out.println("General Subject : " + student.getGeneralSubjectII());
                        System.out.println();
                    }
                }
                System.out.println("Schedule shown successfully!");
                return;
            }
        }
    }
}
public class Main {
    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);
        int choice;
        StudentManagement student = new StudentManagement();
        do {
            menu();
            choice = scn.nextInt();
            scn.nextLine();
            switch (choice) {
                case 1 -> {
                    student.addStudent();
                }
                case 2 -> {
                    student.viewAllStudents();
                }
                case 3 -> {
                    student.updateStudent();
                }
                case 4 -> {
                    student.deleteStudent();
                }
                case 5 -> {
                    student.addSelectSubject();
                }
                case 6 -> {
                    student.showSchedule();
                }
                case 7 -> {
                    System.out.println("Exiting....");
                }
                default -> System.out.println("Invalid Choice!!");
            }
        } while (choice != 7);
    }
    public static void menu() {
        System.out.println("==== Student Management System ====");
        System.out.println("1. Add Student");
        System.out.println("2. View All Student");
        System.out.println("3. Update Student");
        System.out.println("4. Delete Student");
        System.out.println("5. Add General Subject");
        System.out.println("6. Show Schedule");
        System.out.println("7. Exiting....\n");
        System.out.print("Enter Choice Number : ");
    }
}
