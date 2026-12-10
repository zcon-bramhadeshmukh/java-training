import java.io.Serializable;

//serialization is a mechanism for writing an object's state into a byte stream.
//The reverse operation of serialization is called deserialization,
//where the byte stream is converted into an object.
//Serializable is a markup interface (has no data member and method)

public class StudentData implements Serializable {
    //    private static final long serialVersionUID = 86834258119L;
    int rollNo;
    String name;

    public StudentData(int rollNo, String name) {
        this.rollNo = rollNo;
        this.name = name;
    }

    public int getRollNo() {
        return rollNo;
    }

    public void setRollNo(int rollNo) {
        this.rollNo = rollNo;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return "StudentData{" +
                "RollNo=" + rollNo +
                ", name='" + name + '\'' +
                '}';
    }
}
