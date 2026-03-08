package hotel.domain;

import java.util.Objects;

public class Visitor {
    private int id;
    private String fullName;
    private String phoneNumber;

    public Visitor(int id, String fullName, String phoneNumber) {
        this.id = id;
        this.fullName = fullName;
        this.phoneNumber = phoneNumber;
    }

    // Геттери та Сеттери
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    // Метод equals для порівняння відвідувачів за їхнім унікальним ID
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Visitor visitor = (Visitor) o;
        return id == visitor.id;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    // Зручний вивід інформації про відвідувача
    @Override
    public String toString() {
        return "Visitor(" +
                "id=" + id +
                ", name='" + fullName + '\'' +
                ", phone='" + phoneNumber + '\'' +
                ')';
    }
}