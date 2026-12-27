public class PersonalGreeting {
	public static void main(String[]args) {
	
		PersonalGreeting object = new PersonalGreeting();
		
		object.greetStudent("John");
		object.greetStudent("Peter");
		object.greetStudent("David");
	}
	
	public void greetStudent(String name) {
		System.out.println("Hello " + name + ", welcome to Java!");
	}
}
