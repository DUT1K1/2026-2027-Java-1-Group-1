public class Main {
    static void main() {
        Student[] students = {
                new Student("1", "1", 18, 1, 1.0),
                new Student("2", "2", 19, 2, 2.0),
                new Student("3", "3", 20, 3, 3.0),
                new Student("4", "4", 21, 4, 4.0),
                new Student("5", "5", 22, 5, 5.0),
        };
        System.out.println(bestStudentName(students));
    }

    static String bestStudentName(Student[] students) {
        Student bestStudent = students[0];
        for (Student student : students) {
            if (student.getGpa() > bestStudent.getGpa()) {
                bestStudent = student;
            }
        }

        return bestStudent.getFirstName() +  " " + bestStudent.getLastName();
    }
}
