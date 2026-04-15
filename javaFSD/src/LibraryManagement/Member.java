package LibraryManagement;

import java.time.LocalDate;

public class Member {
	int memId;
	String name;
	Book issuedBook;
	LocalDate issueDate;
	LocalDate dueDate;
	public Member(int memId, String name) {
		super();
		this.memId = memId;
		this.name = name;
		this.issueDate=null;
		this.issueDate=null;
		this.dueDate=null;
	}
	@Override
	public String toString() {
		return "Member [memId=" + memId + ", name=" + name + ", issueDate=" + issueDate + ", dueDate=" + dueDate + "]";
	}
	
	
	
}
