package models;

public abstract class OperatingSystem {
    private Name name;
    private String version;

    public OperatingSystem(Name name, String version) {
        this.name = name;
        this.version = version;
    }

    public String getBootInfo() {
        return this.version;
    }

    public Name getName() {
        return name;
    }

    public String getVersion() {
        return version;
    }
    
}
