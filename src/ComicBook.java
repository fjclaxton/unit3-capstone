public class ComicBook {
   private String name;
   private int year;
   private int issueNum;
   private double value;
   private String mainCharacter;
   private boolean complete;
   
   public static int comicCount;
   
   public ComicBook() {
      name = "Action Comics #1";
      issueNum = 1;
      value = 1250000.00;
      mainCharacter = "superman";
      complete = true;
      comicCount++;
   }
   
   public ComicBook(String name, int year, int issueNum, double value, String mainCharacter, boolean complete) {
      this.name = name;
      this.year = year;
      this.issueNum = issueNum;
      this.value = value;
      this.mainCharacter = mainCharacter;
      this.complete = complete;
      comicCount++;
   }
   
   public double getValue() {
      return value;
   }
   
}