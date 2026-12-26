package streamgeneric;
import java.util.function.IntBinaryOperator;
public class Demo7 {
	public static void main(String[] args) {
		IntBinaryOperator add=(a,b)->a+b;
		System.out.println(add.applyAsInt(50,20));
		
	}

}
