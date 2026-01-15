package first;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.stereotype.Component;

@Component
public class FirstComponent {
	public void doManage() {
		System.out.println("Managing first Component");
	}
	
}
