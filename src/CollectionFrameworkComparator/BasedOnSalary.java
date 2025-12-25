package CollectionFrameworkComparator;

import java.util.Comparator;

public class BasedOnSalary implements Comparator<Employee> {

	 public int Compare(Employee e1, Employee e2) {
		 return (int) (e1.id-e2.id);
	 }

}
