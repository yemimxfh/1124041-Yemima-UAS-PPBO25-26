package models;

public class Ubuntu extends Linux {

    public Ubuntu(String version, String desktopEnvironmentName) {
        super(version, desktopEnvironmentName);
    }

    public Ubuntu(String version) {
        super(version, "KDE Plasma");
    }

    @Override
    public String getBootInfo() {
        return "Ubuntu" + super.getBootInfo();
    }
    
}
