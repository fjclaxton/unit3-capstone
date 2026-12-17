public class ComicBookCollectionTester {
   public static void main(String[] args) {
      ComicBook myComic = new ComicBook();
      
      ComicBookCollection myCollection = new ComicBookCollection("my collection", "myself", 10, "Superman", myComic, 100.00, false);
      
      System.out.println(myCollection.getName());
      System.out.println(myCollection.getNumOfComics());
      System.out.println(myCollection.getFavoriteComic().toString());
      
      ComicBookCollection johnsCollection = new ComicBookCollection();
      
      System.out.println(johnsCollection.getName());
      System.out.println(johnsCollection.getNumOfComics());
      System.out.println(johnsCollection.getFavoriteComic().toString());
   }
}