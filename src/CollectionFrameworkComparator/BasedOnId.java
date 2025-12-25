package CollectionFrameworkComparator;

import java.util.Comparator;
public class BasedOnId implements Comparator<Employee>{
	public int Compare(Employee e1, Employee e2) {
		 return e1.id-e2.id;
	 }


}
