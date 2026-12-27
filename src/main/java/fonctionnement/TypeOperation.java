package fonctionnement;

public class TypeOperation 
{
    private int idType;
    private String libelle;

    public TypeOperation(int idType, String libelle) 
    {
        this.idType = idType;
        this.libelle = libelle;
    }

    public TypeOperation(String libelle) 
    { 
        this(-1, libelle); 
    }

    public int getIdType() { 
        return idType; 
    }
    
    public String getLibelle() 
    { 
        return libelle; 
    }
    
    public void setLibelle(String libelle) { 
        this.libelle = libelle; 
    }
    
    @Override public String toString() { 
        return libelle; 
    }
}
