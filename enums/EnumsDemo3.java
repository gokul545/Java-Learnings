package enums;

enum Status {
	SUCCESS(200), NOTFOUND(404), INTERNALSERVERERROR(500);

	private int code;

	Status(int code) {
		this.code = code;
	}
	
	public int getCode() {
		return code;
	}
}

public class EnumsDemo3 {


	public static void main(String[] args) {
		Status s = Status.SUCCESS;
		System.out.println(s.getCode());
	}
}
