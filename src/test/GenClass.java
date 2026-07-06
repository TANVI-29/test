package test;

public class GenClass<i1,i2> {
	i1 a;
	i2 b;
	

	public GenClass(i1 a,i2 b) {
		this.a=a;
		this.b=b;
		
	}
    public i1 get1() {
    	return a;
    }
    public i2 get2() {
    	return b;
    }
}
