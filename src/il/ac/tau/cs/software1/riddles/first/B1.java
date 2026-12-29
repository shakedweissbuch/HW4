package il.ac.tau.cs.software1.riddles.first;

public class B1 extends A1 {
    @Override
    public String foo() {
        C1 c = new C1();
        String res = c.foo();
        return res.substring(0, res.length()-1); 
        	
}
}
