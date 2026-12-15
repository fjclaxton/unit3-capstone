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
   }
   
   public ComicBookCollection(String name, String owner, int numOfComics, String favoriteCharacter, ComicBook favoriteComic, double totalValue, boolean isInsured) {
      this.name = name;
      this.owner = owner;
      this.numOfComics = numOfComics;
      this.favoriteCharacter = favoriteCharacter;
      this.favoriteComic = favoriteComic;
      this.totalValue = totalValue;
      this.isInsured = isInsured;
   }
   
}