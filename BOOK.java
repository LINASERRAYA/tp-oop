package src;

public class BOOK {
		
	
		 // 1. Private Attributes ( Encapsulation )
		 private String title ;
		 private String author ;
		 private double price ;
		 private int Year ;
		
		
		// 2. Getters ( public read access )
		 public String getTitle () { return title ; }
		public String getAuthor () { return author ; }
		public double getPrice () { return price ; }
		public double getYear () { return Year ; }
		 // 3. Setters ( public write access )
		 public void setTitle ( String title ) { this . title = title ; }
		public void setAuthor ( String author ) { this . author = author ; }
		 public void setPrice ( double price ) { this . price = price ; }
		 public void setYear(int Year) { this . Year = Year ; }
	 // 4. Behavior
		 public void displayInfo () {
		System . out . println (" Title : " + title ) ;
		System . out . println (" Author : " + author ) ;
		System . out . println (" Price : " + price + " DA") ;
		System . out . println (" Year: " +  Year) ;
		 System . out . println (" ---------------------------") ;
		 
		 }
}
