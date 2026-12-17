public class ComicBook {
   private String name;
   private int year;
   private int issueNum;
   private double value;
   private String mainCharacter;
   private boolean complete;
   
   public ComicBook() {
      name = "Action Comics #1";
      year = 1948;
      issueNum = 1;
      value = 1250000.00;
      mainCharacter = "superman";
      complete = true;
   }
   
   public ComicBook(String name, int year, int issueNum, double value, String mainCharacter, boolean complete) {
      this.name = name;
      this.year = year;
      this.issueNum = issueNum;
      this.value = value;
      this.mainCharacter = mainCharacter;
      this.complete = complete;
   }
   
   //getter methods
   public String getName() {
      return name;
   }
   public int getYear() {
      return year;
   }
   public int getIssueNum() {
      return issueNum;
   }
   public double getValue() {
      return value;
   }
   public String getMainCharacter() {
      return mainCharacter;
   }
   public boolean isComplete() {
      return complete;
   }
   
   //setter functions
   public void setName(String name) {
      this.name = name;   
   }
   public void setYear(int year) {
      this.year = year;   
   }
   public void setIssueNum(int issueNum) {
      this.issueNum = issueNum;   
   }
   public void setValue(double value) {
      this.value = value;   
   }
   public void setMainCharacter(String mainCharacter) {
      this.mainCharacter = mainCharacter;   
   }
   public void setComplete(boolean complete) {
      this.complete = complete;
   }
   
   //tostring method
   public String toString(){
      return "name: "+name+"| year: "+year+"| issue number: "+issueNum+" | value: "+value+" | main character: "+mainCharacter+"| is complete?: "+complete;
   }
   
}