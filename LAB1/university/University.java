package university;
import java.util.Arrays;
import java.util.logging.Logger;

/**
 * This class represents a university education system.
 * 
 * It manages students and courses.
 *
 */
public class University {
	private String nome;
	private String nomeR;
	private String cognomeR;
	private int nStud;
	private Studente[] studenti;
	private Corso[] corsi;
	private int nCorsi;
	private static final int MAT = 10000;
	private static final int CORSO_IN = 10;

// R1
	/**
	 * Constructor
	 * @param name name of the university
	 */
	public University(String name){
		// Example of logging
		// logger.info("Creating extended university object");
		this.nome = name;
		this.studenti = new Studente[100]; // inizializza a null 100 puntatori a classe studente
		this.corsi = new Corso[50];
		this.nCorsi = 0;
		this.nStud = 0;
	}
	
	/**
	 * Getter for the name of the university
	 * 
	 * @return name of university
	 */
	public String getName(){
		return this.nome;
	}
	
	/**
	 * Defines the rector for the university
	 * 
	 * @param first first name of the rector
	 * @param last	last name of the rector
	 */
	public void setRector(String first, String last){
		this.nomeR = first;
		this.cognomeR = last;
	}
	
	/**
	 * Retrieves the rector of the university with the format "First Last"
	 * 
	 * @return name of the rector
	 */
	public String getRector(){
		
		return this.nomeR+ " " + this.cognomeR;
	}
	
// R2
	/**
	 * Enrol a student in the university
	 * The university assigns ID numbers 
	 * progressively from number 10000.
	 * 
	 * @param first first name of the student
	 * @param last last name of the student
	 * 
	 * @return unique ID of the newly enrolled student
	 */
	public int enroll(String first, String last){
		if(nStud < 100){
			this.studenti[nStud] = new Studente(first, last, MAT+nStud);
			nStud++;
			return this.studenti[nStud-1].getID();
		}
		else{
			return -1;
		}
	}
	
	/**
	 * Retrieves the information for a given student.
	 * The university assigns IDs progressively starting from 10000
	 * 
	 * @param id the ID of the student
	 * 
	 * @return information about the student
	 */

	public Studente trovaStud(int ID){
		if((ID-MAT) < nStud && nStud != 0){
			return this.studenti[ID-MAT];
		}
		else{
			return null;
		}
        
    }
	public String student(int id){
		Studente s = this.trovaStud(id);
		if(s != null){
			return s.getStudent();
		}
		else{
			return null;
		}
	}
	
// R3
	/**
	 * Activates a new course with the given teacher
	 * Course codes are assigned progressively starting from 10.
	 * 
	 * @param title title of the course
	 * @param teacher name of the teacher
	 * 
	 * @return the unique code assigned to the course
	 */
	public int activate(String title, String teacher){
		if(nCorsi < 50){
			this.corsi[nCorsi] = new Corso(title, teacher, CORSO_IN+nCorsi);
			nCorsi++;
			return this.corsi[nCorsi-1].getCodice();
		}
		else{
			return -1;
		}
	}
	
	/**
	 * Retrieve the information for a given course.
	 * 
	 * The course information is formatted as a string containing 
	 * code, title, and teacher separated by commas, 
	 * e.g., {@code "10,Object Oriented Programming,James Gosling"}.
	 * 
	 * @param code unique code of the course
	 * 
	 * @return information about the course
	 */
	public Corso trovaCorso(int id){
		if((id-CORSO_IN) < nCorsi && nCorsi != 0){
			return this.corsi[id-CORSO_IN];
		}
		return null;
	}
	public String course(int code){
		Corso c = trovaCorso(code);
		if(c != null){
			c.getCorso();
		}
		
		return null;
	}
	
// R4
	/**
	 * Register a student to attend a course
	 * @param studentID id of the student
	 * @param courseCode id of the course
	 */
	public void register(int studentID, int courseCode){
		Studente s = this.trovaStud(studentID);
		Corso c = this.trovaCorso(courseCode);
		if(s != null && c != null){
			if(s.getNumCorsiSeguiti() < 25 && c.getNumStudenti() < 100){
				s.setCorsi(c);
				c.setNuovoStud(s);
			}
			else{
				System.out.println("Impossibile aggiungere lo studente al corso deisderato, limite raggiunto");
			}
			return;
		}
		System.out.println("Studente o Corso non trovati");
	}
	
	/**
	 * Retrieve a list of attendees.
	 * 
	 * The students appear one per row (rows end with `'\n'`) 
	 * and each row is formatted as describe in in method {@link #student}
	 * 
	 * @param courseCode unique id of the course
	 * @return list of attendees separated by "\n"
	 */
	public String listAttendees(int courseCode){
		Corso c = trovaCorso(courseCode);
		if(c != null){
			String listaS = c.getStudents();
			return listaS;
		}
		else{
			return null;
		}
		
	}

	/**
	 * Retrieves the study plan for a student.
	 * 
	 * The study plan is reported as a string having
	 * one course per line (i.e. separated by '\n').
	 * The courses are formatted as describe in method {@link #course}
	 * 
	 * @param studentID id of the student
	 * 
	 * @return the list of courses the student is registered for
	 */
	public String studyPlan(int studentID){
		Studente s = trovaStud(studentID);
		if(s != null){
			String listaC = s.getCorsi();
			return listaC;
		}
		return null;
	}

// R5
	/**
	 * records the grade (integer 0-30) for an exam can 
	 * 
	 * @param studentId the ID of the student
	 * @param courseID	course code 
	 * @param grade		grade ( 0-30)
	 */
	public void exam(int studentId, int courseID, int grade) {
		Studente s = this.trovaStud(studentId);
		Corso c = this.trovaCorso(courseID);
		if(s != null && c != null){
			s.setEsami(courseID, grade);
			c.setVoti(studentId, grade);
			return;
		}
		else{
			System.out.println("errore, studente o corsi non trovati");
		}
		
	}

	/**
	 * Computes the average grade for a student and formats it as a string
	 * using the following format 
	 * 
	 * {@code "Student STUDENT_ID : AVG_GRADE"}. 
	 * 
	 * If the student has no exam recorded the method
	 * returns {@code "Student STUDENT_ID hasn't taken any exams"}.
	 * 
	 * @param studentId the ID of the student
	 * @return the average grade formatted as a string.
	 */
	public String studentAvg(int studentId) {
		Studente s = trovaStud(studentId);
		String stringa;
		if(s != null){
			float media = s.calcoloMedia();
			if(media != -1){
				stringa = "Student " + s.getID() + " : " + media;
				return stringa;
			}
			stringa = "Student"+studentId +"hasn't taken any exams";
			return stringa;
		}
		stringa = "Studente non trovato";
		return stringa;
		
	}
	
	/**
	 * Computes the average grades of all students that took the exam for a given course.
	 * 
	 * The format is the following: 
	 * {@code "The average for the course COURSE_TITLE is: COURSE_AVG"}.
	 * 
	 * If no student took the exam for that course it returns {@code "No student has taken the exam in COURSE_TITLE"}.
	 * 
	 * @param courseId	course code 
	 * @return the course average formatted as a string
	 */
	public String courseAvg(int courseId) {
		Corso c = trovaCorso(courseId);
		String stringa;
		if(c != null){
			float media = c.mediaCorso();
			if(media != -1){
				stringa = "The average for the course" + c.getNomeC()+ " is:" + media;
				return stringa;
			}
			stringa = "No student has taken the exam in" + c.getNomeC();
			return stringa;
		}
		stringa = "Corso non trovato";
		return stringa;
		
	}
	

// R6
	/**
	 * Retrieve information for the best students to award a price.
	 * 
	 * The students' score is evaluated as the average grade of the exams they've taken. 
	 * To take into account the number of exams taken and not only the grades, 
	 * a special bonus is assigned on top of the average grade: 
	 * the number of taken exams divided by the number of courses the student is enrolled to, multiplied by 10.
	 * The bonus is added to the exam average to compute the student score.
	 * 
	 * The method returns a string with the information about the three students with the highest score. 
	 * The students appear one per row (rows are terminated by a new-line character {@code '\n'}) 
	 * and each one of them is formatted as: {@code "STUDENT_FIRSTNAME STUDENT_LASTNAME : SCORE"}.
	 * 
	 * @return info on the best three students.
	 */
	public String topThreeStudents() {
		for(int i = 0; i<nStud; i++){
			this.studenti[i].calcolaMerito();
		}
		Arrays.sort(studenti);
		
		return null;
	}

// R7
    /**
     * This field points to the logger for the class that can be used
     * throughout the methods to log the activities.
     */
    public static final Logger logger = Logger.getLogger("University");

}
