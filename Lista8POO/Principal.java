public class Principal {
        public static void main(String[] args) {
        try {
            Student a1 = new Student("João", 20);
            a1.showData();
            Student a2 = new Student("John", -3);
            a2.showData();
        }
        catch (IllegalArgumentException x){
            System.out.println("Sign-Up Error:"+ x.getMessage());
        }
        System.out.println("Program ended!");
    }
}
