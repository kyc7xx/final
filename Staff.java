package sis.models;

// Ito yung Staff model class guys
// Ginagamit natin to para i-represent yung staff member sa system
// May complete information - name, contact details, department, at status
public class Staff {
    // Private fields - yung properties ng staff
    private String name;        // Full name ng staff
    private String email;       // Email address
    private String phone;       // Phone number
    private String department;  // Department assignment (e.g., COECS, CAS)
    private String status;      // Employment status (Active, On Leave, Retired)
    
    // Constructor - para gumawa ng bagong Staff object
    // Kailangan i-provide lahat ng information upon creation
    public Staff(String name, String email, String phone, String department, String status) {
        // I-assign lahat ng parameters sa instance variables
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.department = department;
        this.status = status;
    }
    
    // Getter methods - para ma-access yung private fields
    // One getter per field
    
    public String getName() { 
        return name; 
    }
    
    public String getEmail() { 
        return email; 
    }
    
    public String getPhone() { 
        return phone; 
    }
    
    public String getDepartment() { 
        return department; 
    }
    
    public String getStatus() { 
        return status; 
    }
    
    // Setter methods - para mag-update ng values
    // Useful kung mag-edit ng staff information
    
    public void setName(String name) { 
        this.name = name; 
    }
    
    public void setEmail(String email) { 
        this.email = email; 
    }
    
    public void setPhone(String phone) { 
        this.phone = phone; 
    }
    
    public void setDepartment(String department) { 
        this.department = department; 
    }
    
    public void setStatus(String status) { 
        this.status = status; 
    }
}
