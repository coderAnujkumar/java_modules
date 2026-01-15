package example.jdbc;

public class DataUpdatetionMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		DaoInterface<Student,Integer> daoRef=new StudentDao();
		Student foundStudent=daoRef.getOne(5);
		if(foundStudent !=null) {
			foundStudent.setName("Sameer s naik");
			foundStudent.setCity("Kolapur");
			daoRef.Update(foundStudent);
			
		}
		else {
			System.out.println("Student with given Id does not exit.");
		}

	}

}
