package sis.models;

// Guys, ito yung Student model class - heart ng system natin
// Dito natin ini-store lahat ng student information
// Similar sa Staff pero may ID at Course instead of Department
public class Student {
    // Private fields - yung student properties
    private String id;      // Student ID (e.g., C2025184921)
    private String name;    // Full name
    private String email;   // Email address
    private String phone;   // Contact number
    private String course;  // Enrolled course (e.g., Information Technology)
    private String status;  // Enrollment status (Active, Inactive, Graduated)
    
    // Constructor - para gumawa ng Student object
    // Required lahat ng fields upon creation
    public Student(String id, String name, String email, String phone, String course, String status) {
        // I-assign yung parameters
        this.id = id;
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.course = course;
        this.status = status;
    }
    
    // Getter methods - para ma-retrieve yung data
    
    public String getId() { 
        return id; 
    }
    
    public String getName() { 
        return name; 
    }
    
    public String getEmail() { 
        return email; 
    }
    
    public String getPhone() { 
        return phone; 
    }
    
    public String getCourse() { 
        return course; 
    }
    
    public String getStatus() { 
        return status; 
    }
    
    // Setter methods - para mag-update ng student info
    
    public void setId(String id) { 
        this.id = id; 
    }
    
    public void setName(String name) { 
        this.name = name; 
    }
    
    public void setEmail(String email) { 
        this.email = email; 
    }
    
    public void setPhone(String phone) { 
        this.phone = phone; 
    }
    
    public void setCourse(String course) { 
        this.course = course; 
    }
    
    public void setStatus(String status) { 
        this.status = status; 
    }
}
