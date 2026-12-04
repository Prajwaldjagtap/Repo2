public class Rectangle{
	
	private double ll;
	private double bb;
	private double area;
	
	public Rectangle(){
		ll=bb=0;
	}
	public Rectangle(double ll,double bb){
		this.ll=ll;
		this.bb=bb;
	}
		public void display(){
		System.out.println("length:"+ll);
		System.out.println("breadth:"+bb);
	}
	public double calArea(){
		area=ll*bb;
		System.out.println("Area:"+area);
		return area;
	 }

	
}

		
		