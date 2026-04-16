
package minggu4;

public class Employee {
 private String name;
 private int id;
 
 public String getName() {
     return name;
 }
 
 public void setName (String name) {
     this.name = name; 
 }
 
 public int getId() {
     return id;
 }
 
 public void setId(int id) {
     this.id = id;
 }
 
 public void persona() {
     System.out.println("Hello,");
     System.out.println("I am" + getName());
     System.out.println("My id is" + getId());
 }
}
