package oops;

class Book{
	String name;
	String author;
	double price;
}

public class BookDetails {
	public static void main(String[] args) {
		Book b=new Book();
		System.out.println(b);
		System.out.println(b.author);
		b.author="abc";
		System.out.println(b.author);
		System.out.println(b.price);
		b.price=1000;
		System.out.println(b.price);
	}

}
