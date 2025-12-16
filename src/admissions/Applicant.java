package admissions;


//Applicant is an abstract base class that stores common student details like id, name, category and marks. 
//We don’t create objects of this class directly.
//An abstract method is used to make subclasses to provide their own implementation and 
//makes child classes to calculate total score in their own way..
//Encapsulation is used by wrapping student data and related methods inside the Applicant class 
//and restricting direct access to the data.


public abstract class Applicant {
    protected int id;
    protected String name;
    protected String category;
    protected double examScore;
    protected double interviewScore;
    protected double totalScore;

    public Applicant(int id, String name, String category,
                     double examScore, double interviewScore) {
        this.id = id;
        this.name = name;
        this.category = category;
        this.examScore = examScore;
        this.interviewScore = interviewScore;
    }

    public abstract void computeTotal(ScoringPolicy policy);

    public String getCategory() {
        return category;                      
    }

    public double getTotalScore() {
        return totalScore;
    }

    @Override
    public String toString() {
        return id + "," + name + "," + category + "," + totalScore;
    }
}
