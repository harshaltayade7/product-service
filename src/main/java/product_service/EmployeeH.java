package product_service;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
class EmployeeH implements Comparable<EmployeeH> {
    String name;
    Integer salary;
    Integer marks;

    @Override
    public int compareTo(EmployeeH o) {
        return  o.salary - this.salary;
    }
}
