package fonctionnement;


public class Operation {
    private int idOperation;
    private String designation;
    private TypeOperation type;

    public Operation(int idOperation, String designation, TypeOperation type) {
        this.idOperation = idOperation;
        this.designation = designation;
        this.type = type;
    }

    public Operation(String designation, TypeOperation type) 
    { 
        this(-1, designation, type); 
    }

    public int getIdOperation() 
    { 
        return idOperation; 
    }
    
    public String getRefOperation() 
    { 
        return "OPE" + idOperation; 
    }
    
    public String getDesignation() 
    { 
        return designation; 
    }
    
    public void setDesignation(String d) 
    { 
        designation = d; 
    }
    
    public TypeOperation getType() 
    { 
        return type; 
    }

    @Override public String toString() 
    { 
        return getRefOperation() + " " + designation; 
    }
}
