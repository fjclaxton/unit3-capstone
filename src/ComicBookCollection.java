public class ComicBookCollection {
   private String name;
   private String owner;
   private int numOfComics;
   private String favoriteCharacter;
   private ComicBook favoriteComic;
   private double totalValue;
   private boolean isInsured;
   
   private static int comicCount;
   
   public ComicBookCollection() {
      name = "John's collection";
      owner = "John";
      numOfComics = 20;
      favoriteCharacter = "Hulk";
      favoriteComic = new ComicBook("Incredible Hulk #340", 1988, 340, 450.00, "hulk", true);
      totalValue = 605.99;
      isInsured = false; 
   }
   
   public ComicBookCollection(String owner, int numOfComics, double totalValue, boolean isInsured) {
      this.owner = owner;
      this.numOfComics = numOfComics;
      this.totalValue = totalValue;
      this.isInsured = isInsured;
      
      comicCount++;
   }
   
   public ComicBookCollection(String owner, int numOfComics, ComicBook favoriteComic, double totalValue) {
      this.owner = owner;
      this.numOfComics = numOfComics;
      this.favoriteComic = favoriteComic;
      this.totalValue = totalValue;
      
      comicCount++;
   }
   
   public ComicBookCollection(String name, String owner, int numOfComics, String favoriteCharacter, ComicBook favoriteComic, double totalValue, boolean isInsured) {
      this.name = name;
      this.owner = owner;
      this.numOfComics = numOfComics;
      this.favoriteCharacter = favoriteCharacter;
      this.favoriteComic = favoriteComic;
      this.totalValue = totalValue;
      this.isInsured = isInsured;
      
      comicCount++;
   }
   
   //getters
   public String getName() {
      return name;
   }
   public String getOwner() {
      return owner;
   }
   public int getNumOfComics() {
      return numOfComics;
   }
   public String getFavoriteCharacter() {
      return favoriteCharacter;
   }
   public ComicBook getFavoriteComic() {
      return favoriteComic;
   }
   public double getTotalValue() {
      return totalValue;
   }
   public boolean getIsInsured() {
      return isInsured;
   }
   
   //setters
   public void setName(String name) {
      this.name = name;
   }
   public void setOwner(String owner) {
      this.owner = owner;
   }
   public void setNumOfComics(int numOfComics) {
      this.numOfComics = numOfComics;
   }
   public void setFavoriteCharacter(String favoriteCharacter) {
      this.favoriteCharacter = favoriteCharacter;
   }
   public void setFavoriteComic(ComicBook favoriteComic) {
      this.favoriteComic = favoriteComic;
   }
   public void setTotalValue(double totalValue) {
      this.totalValue = totalValue;
   }
   public void setIsInsured(boolean isInsured) {
      this.isInsured = isInsured;
   }
   
   //to String method
   public String toString() {
      return "name: "+name+" | owner: "+owner+" | number of comics: "+numOfComics+" | favorite character: "+favoriteCharacter+" | favorite comic: "+favoriteComic.toString()+" | total value: "+totalValue+"| is insured?: " +isInsured;
   }
   
   //return comic counter
   public static int getComicCounter() {
      return comicCount;
   }
}