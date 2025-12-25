package Test;

import java.util.Comparator;

public class BasedOnId implements Comparator<Employee> {
  public int compare(Employee e1, Employee e2) {
	  return e1.id-e2.id;
  }
}
