package CollectionFrameworkComparator;

import java.util.Comparator;

public class BasedOnName implements Comparator<Employee> {

	 public int Compare(Employee e1, Employee e2) {
		 return e1.name.compareTo(e2.name);
	 }

}
