public class ComicBookCollectionTester {
   public static void main(String[] args) {
      ComicBook myComic = new ComicBook();
      
      ComicBookCollection myCollection = new ComicBookCollection("my collection", "myself", 10, "Superman", myComic, 100.00, false);
      
      System.out.println(myCollection.getName());
      System.out.println(myCollection.getNumOfComics());
      
      
      ComicBookCollection johnsCollection = new ComicBookCollection();
   }
}