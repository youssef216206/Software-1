class Person {
    int id;
    String name;
    String password;

    Person(int id, String name, String password) {
        this.id = id;
        this.name = name;
        this.password = password;
    }

    boolean login(int enteredId, String enteredPassword) {
        return this.id == enteredId && this.password.equals(enteredPassword);
    }
}
