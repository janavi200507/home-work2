class Box<T> {
    private T value;

    // setter method
    public void set(T value) {
        this.value = value;
    }

    // getter method
    public T get() {
        return value;
    }
}

class Main3 {
    public static void main(String[] args) {

        Box<Integer> intBox = new Box<>();
        intBox.set(123);
        System.out.println(intBox.get());

        Box<String> strBox = new Box<>();
        strBox.set("Hello");
        System.out.println(strBox.get());
    }
}