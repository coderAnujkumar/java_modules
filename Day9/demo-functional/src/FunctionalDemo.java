import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class FunctionalDemo {
	public static void main(String[] args) {
		Predicate<String> p;
		p=(s)->s.equals("mumbai");
		System.out.println(p.test("mumbai"));
		Function<String,Integer> f;
		f=s->s.length();
		System.out.println(f.apply("mumbai"));
		Supplier<String> s;
		s=()->"mumbai";
		System.out.println(s.get());
		
		Consumer<String> c;
		c=str->System.out.println(str);
		c.accept("Mumbai");
		
	}

}
