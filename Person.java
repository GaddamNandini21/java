class Person {
    private int age;
    public void setAge(int a) {
        if (a >= 0) {
            age = a;
        } else {
            System.out.println("Invalid age. Age cannot be negative.");
        }
    }
    public int getAge() {
        return age;
    }
    public static void main(String[] args) {
        Person person = new Person();
        person.setAge(25);
        System.out.println("Valid age set: " + person.getAge());
        person.setAge(-5);
        System.out.println("After attempting to set invalid age: " + person.getAge());
    }
}

// Static factory method: Create User with a private construtor. Add a public static User
// create Admin(String name) that calls th private constructor to create a user with role "ADMIN".
