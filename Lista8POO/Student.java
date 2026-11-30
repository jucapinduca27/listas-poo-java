public class Student {
        private String name;
        private int age;
        public  Student(String name, int age){
            if(age < 0){
                throw new IllegalArgumentException("Invalid age entry");
            }
            this.name = name;
            this.age = age ;
        }
        public void showData(){
            System.out.println("Student's name: " + name);
            System.out.println("Student's age: " + age);
        }
}
