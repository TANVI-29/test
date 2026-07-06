package test;

public class Utility {
	public int Multiply(int a) throws Exception {
		int ans=a*87;
		if(ans>=100) {
			throw new Exception("value is greater than 100");
			
		}
		
		return ans;
		
	}

}
