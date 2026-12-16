public class ComicBookCollectionTester {
   public static void main(String[] args) {
      ComicBook myComic = new ComicBook();
      
      ComicBookCollection myCollection = new ComicBookCollection("my collection", "myself", 10, "Superman", myComic, 100.00, false);
      
      ComicBookCollection johnsCollection = new ComicBookCollection();
   }
}