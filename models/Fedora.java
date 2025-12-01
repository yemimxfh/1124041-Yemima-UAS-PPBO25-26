package models;

public class Fedora extends Linux {

    public Fedora(String version, String desktopEnvironmentName) {
        super(version, desktopEnvironmentName);
    }
    public Fedora(String version) {
        super(version, "Gnome");
    }

    @Override
    public String getBootInfo() {
        return "Fedora" + super.getBootInfo();
    }
}
