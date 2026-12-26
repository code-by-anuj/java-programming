public class WrapperClasses {
    public static void main(String[] args) {
        Integer age = Integer.valueOf(21);
        Double price = Double.valueOf(99.50);
        Character grade = Character.valueOf('A');
        Boolean passed = Boolean.valueOf(true);

        System.out.println("Age: " + age);
        System.out.println("Price: " + price);
        System.out.println("Grade: " + grade);
        System.out.println("Passed: " + passed);
    }
}