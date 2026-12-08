package encapsulation;

public class Bank {
	private int accno;
	public String name;
	private int internetid;
	private String password;
	
	public int getAccno() {
		return accno;
	}
	public void setAccno(int accno) {
		this.accno=accno;
	}
	public int getInternetid() {
		return internetid;
	}
	public void setInternetid(int internetid) {
		this.internetid=internetid;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password=password;
	}
	
}
