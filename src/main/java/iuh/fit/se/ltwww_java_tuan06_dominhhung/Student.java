package iuh.fit.se.ltwww_java_tuan06_dominhhung;

public class Student {
    private Long id;
    private String name;
    private Class myclass;
    public Student(Long id, String name, Class myclass) {
        this.id = id;
        this.name = name;
    }

    public Class getMyclass() {
        return myclass;
    }

    public void setMyclass(Class myclass) {
        this.myclass = myclass;
    }

    public Student() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return "Student{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", myClass=" + myclass +
                '}';
    }
}
