package eclipse1.demo;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class streams {
	public static void main(String[] args) {
		
//		List<String> l1=new ArrayList<>();
//		l1.add("Radhika");
//		l1.add("Mohan");
//		l1.add("Siddharth Mehra");
//		l1.add("Soham");
//		l1.add("Deep Nailwal");
//		l1.add("Aditya");
//		l1.add("Akanksha Dhar");
//		l1.add("Sarthak");
//		l1.add("Abhishek");
//		Long lg=l1.stream().count();
//		System.out.println(lg);
//		l1.stream().filter(x-> x.startsWith("S")).forEach(System.out::println);
//		List<String> len_4_name=l1.stream().filter(x->x.length()>10).collect(Collectors.toList());
//		System.out.println(len_4_name);
//		
		
		
//		filter operation or inter operator should always give u true then only ternary operator will execute it ;
		
		
		
		
		List<Integer> ls_num=new ArrayList<>();
		ls_num.add(3);
		ls_num.add(35);
		ls_num.add(123);
		ls_num.add(53);
		ls_num.add(76);
		ls_num.add(11);
		ls_num.add(9);
		Long ev_count= ls_num.stream().filter(x->x%2!=0).count();
		System.out.println(ev_count);
	
		
//		ls_num.stream().map(x->x*x).forEach(x->System.out.println(x));
		List<Integer> a1=ls_num.stream().sorted().collect(Collectors.toList());
		System.out.println(a1);
	
	}
	
}
