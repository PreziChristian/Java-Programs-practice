package practicebyme;

public class ConstDemo3 {
	
	int accNo;
	String holderName;
	float balance;
	
	ConstDemo3(int accNo,String holderName,float balance){
		this.accNo=accNo;
		this.balance=balance;
		this.holderName=holderName;
	}

	void getData() {
		System.out.println(this.accNo+" "+ this.balance+" "+this.holderName);
		
	}
	public static void main(String[] args) {
		ConstDemo3  c=new ConstDemo3(264,"Prezi",60);
		ConstDemo3  c1=new ConstDemo3(264,"Prezi christian",60);
		
		c.getData();
		c1.getData();
		
	}

}
