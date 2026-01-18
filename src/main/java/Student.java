public class Student {

    private String name;
    private int age;
    private String birthDate;

    public Student(String name, int age, String birthDate) {
        this.name = name;
        this.age = age;
        this.birthDate = birthDate;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public String getBirthDate() {
        return birthDate;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String toString() {
        return name + " " + age + " " + birthDate;
    }

    public static Student parse(String line) {
        String[] data = line.split(" ");
        if (data.length != 4) {
            return new Student("Parse_Error", -1, "N/A");
        }

        return new Student(
                data[0] + " " + data[1],
                Integer.parseInt(data[2]),
                data[3]
        );
    }
}
