package lista05.exercicio03;

public class Student {
	public String name;
	public double note1;
	public double note2;
	public double note3;
	public final double MINIMUM_NOTE = 60;
	
	public double getFinalGrade() {
		return note1 + note2 + note3;
	}
	
	public boolean checkPass() {
		return getFinalGrade() >= MINIMUM_NOTE;
	}
	
	public double getMissingPoints() {
		return MINIMUM_NOTE - getFinalGrade();
	}
}
