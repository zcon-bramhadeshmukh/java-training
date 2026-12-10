import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class ExSerialization {
    public static void main(String[] args) {

        List<StudentData> students = new ArrayList<>();

        students.add(new StudentData(101, "XYZ"));
        students.add(new StudentData(102, "ABC"));
        students.add(new StudentData(103, "Bramha Deshmukh"));
        students.add(new StudentData(104, "PQR"));
        students.add(new StudentData(105, "LMN"));
        try {
            FileOutputStream fout = new FileOutputStream("student.txt");
            ObjectOutputStream out = new ObjectOutputStream(fout);
            System.out.println("Writing data to file....");
            out.writeObject(students);//writes data to file
            out.flush();//cleans memory loaded with data from file
            out.close();//closes the output stream
            System.out.println("Write completed");
            students.clear();
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }

        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream("student.txt"))) {
            Object stud = in.readObject();

            if (stud instanceof List<?>) {
                List<?> rawList = (List) stud;
                for (Object item : rawList) {
                    if (item instanceof StudentData student) {
                        students.add(student);
                    }
                }
            }

            System.out.println(students);
        } catch (IOException | ClassNotFoundException e) {
            System.out.println(e.getMessage());
        }
    }
}

/*
output:
Writing data to file....
Write completed
[StudentData{RollNo=101, name='XYZ'}, StudentData{RollNo=102, name='ABC'}, StudentData{RollNo=103, name='Bramha Deshmukh'}, StudentData{RollNo=104, name='PQR'}, StudentData{RollNo=105, name='LMN'}]

 */