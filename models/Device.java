package models;

public class Device {
    private String namaPemilik;
    private OperatingSystem oS;

    
    public Device(String namaPemilik, OperatingSystem oS) {
        this.namaPemilik = namaPemilik;
        this.oS = oS;
    }

    public String getNamaPemilik() {
        return namaPemilik;
    }
    public OperatingSystem getoS() {
        return oS;
    }

    
    
}
