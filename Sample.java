class A {
    public void show() {

        System.out.println("In A Show");
    }
}

class B {
    public void show() {
        System.out.println("In B show");
    }
}

class Sample {
    public static void main(String args) {
        A obj = new A();
        B obj1 = new B();
        obj.show();
        obj1.show();
        System.out.println("Hello World");
    }
}