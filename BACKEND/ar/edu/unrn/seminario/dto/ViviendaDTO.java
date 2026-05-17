package ar.edu.unrn.seminario.dto;

public class ViviendaDTO {
    private String calle;
    private int numDir;

    public ViviendaDTO(String calle, int numDir) {
        this.calle = calle;
        this.numDir = numDir;
    }

    public String getCalle() {
        return calle;
    }
    
   public int getNumDir() {
        return numDir;
    }
   
    public void setCalle(String calle) {
	this.calle = calle;
}

   public void setNumDir(int numDir) {
	this.numDir = numDir;
   }

	@Override
    public String toString() {
        return "ViviendaDTO [calle=" + calle + ", numDir=" + numDir + "]";
    }
}
