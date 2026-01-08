package com;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController

public class Controller {
	
	//http://localhost:8080/get
	@GetMapping(value="/get")
	public String getHello() {
		return "Hello World";
	}
		
	//http://localhost:8080/getname/surya
	@GetMapping(value="/getname/{a}")
	public String getName(@PathVariable String a) {
	return "Hello "+a;	
	}
	
	//http://localhost:8080/getlogin?name=Surya&password=3108
	@GetMapping(value="/getlogin")
	public String getLogin(@RequestParam String name, @RequestParam String password) {
		if((name.equals("Surya"))&&(password.equals("3108"))) {
			return "Login success";
		}
		else {
			return "Access Denied";
		}
	}
	
	//http://localhost:8080/max/surya/prakash
	@GetMapping(value="/max/{a}/{b}")
	public String domax(@PathVariable String a, @PathVariable String b) {
		if(a.length()>b.length()) {
			return "MAXIMUM IS A";
		}
		else {
			return "MAXIMUM IS B";
		}
	}
	
	//http://localhost:8080/emdetail	//Do in postman :body->raw->text->JSON
	@GetMapping(value="/emdetail")
	public Employee employeedetails(@RequestBody Employee a) {
		return a;
	}
	
	//http://localhost:8080/emdetaillist
	@GetMapping(value="/emdetaillist")
	public List<Employee> detailsofem(@RequestBody List<Employee> a) {
	return a;	
	}
	
	//http://localhost:8080/dosum?a=1,2,3,4,5
	@GetMapping(value="/dosum")
	public Integer sum(@RequestParam List<Integer> a) {
		int sum=0;
		for(int i=0; i<a.size(); i++) {
			sum+=a.get(i);
		}
		return sum;
	}
	
	//http://localhost:8080/domax
	@GetMapping(value="/domax")
	public Employee getobj(@RequestBody List<Employee> a) {
		return a.stream().max(Comparator.comparing(Employee::getAge)).get();
	}
	
	//http://localhost:8080/above25
//	[{"name":"surya","age":"26","gender":"male","exp":"3","salary":"20000"},
//	 {"name":"prakash","age":"27","gender":"male","exp":"4","salary":"25000"},
//	 {"name":"sun","age":"32","gender":"male","exp":"2","salary":"30000"}]
	@GetMapping(value="/above25")
	public List<Employee> above25k(@RequestBody List<Employee> a) {
		return a.stream().filter(x -> x.getSalary()>25000).collect(Collectors.toList());
	}
	
	//http://localhost:8080/firlas?a=surya
	@GetMapping(value="/firlas")
	public String fila(@RequestParam String a) {
		if(a.charAt(0)==a.charAt(a.length()-1)) {
			return "FIRST AND LAST CHAR ARE SAME";
		}
		else {
			return "FIRST AND LAST CHAR ARE NOT SAME";
		}
	}

	
	
	
}
