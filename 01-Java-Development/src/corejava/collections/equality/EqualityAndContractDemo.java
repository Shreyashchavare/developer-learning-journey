package corejava.collections.equality;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

//1. Immutable key following the strict equals() and hashCode() contract
final class EmployeeKey{
    private final int id;
    private final String department;

    public EmployeeKey(int id, String department){
        this.id = id;
        this.department = department;
    }

    @Override
    public boolean equals(Object o){
        if (this == o) return true;// Reflexive Check
        if(!(o instanceof EmployeeKey)) return false; //Null and TypeCheck
        EmployeeKey that = (EmployeeKey) o;
        return id == that.id && Objects.equals(department, that.department);
    }

    @Override
    public int hashCode(){
        return Objects.hash(id, department);
    }

    @Override
    public String toString(){
        return "EmployeeKey{id=" +  id + ", dept=" + department + "'}";
    }
}

// 2. Mutable key demonstrating the mutable key anti-pattern
class MutableProductKey{
    private String sku;
    public  MutableProductKey(String sku){
        this.sku = sku;
    }
    public void setSku(String sku){
        this.sku = sku;
    }
    @Override
    public boolean equals(Object o){
        if (this == o) return true;
        if (!(o instanceof MutableProductKey)) return false;
        MutableProductKey that = (MutableProductKey) o;
        return Objects.equals(sku, that.sku);
    }

    @Override
    public int hashCode(){
        return Objects.hash(sku);
    }
}

public class EqualityAndContractDemo {
    public static void main(String[] args) {
        // --- Part A: Contract Verification
        EmployeeKey k1 = new EmployeeKey(101, "Engineering");
        EmployeeKey k2 = new EmployeeKey(101, "Engineering");

        System.out.println("k1.equals(k2): " + k1.equals(k2)); // true
        System.out.println("Same hashCode: " + (k1.hashCode() == k2.hashCode())); // true

        Map<EmployeeKey, String> employeeRoles = new HashMap<>();
        employeeRoles.put(k1, "Backend Developer");
        // Retrieves value using distinct instance with identical logical state
        System.out.println("Lookup with k2: " +  employeeRoles.get(k2));

        // --- Part B: Mutable key problem ---
        Map<MutableProductKey, Double> priceCatalog = new HashMap<>();
        MutableProductKey laptopKey = new MutableProductKey("SKUz-100");
        priceCatalog.put(laptopKey, 1200.00);

        System.out.println("\nBefore Mutation get(): " + priceCatalog.get(laptopKey));

        // Mutating a field used in hashCode() changes the target bucket index
        laptopKey.setSku("SKU-999");

        System.out.println("After Mutation get(): " + priceCatalog.get(laptopKey)); //null
        System.out.println("Map size (entry still trapped): " + priceCatalog.size()); //1



    }
}
