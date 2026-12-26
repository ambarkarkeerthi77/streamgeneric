package streamgeneric;
import java.util.*;
public class Demo4 {
	public static void main(String[] args) {
		List<Integer> number=Arrays.asList(10,20,30,40,50,20,10);
		number.stream()
		.distinct()
		.forEach(System.out::println);
	}
}
