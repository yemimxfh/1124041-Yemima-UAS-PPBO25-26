package models;

public class Linux extends OperatingSystem {
    private String desktopEnvirontmentName;

    public Linux( String version, String desktopEnvironmentName) {
        super(Name.LINUX, version);
        this.desktopEnvirontmentName = desktopEnvironmentName;
    }

    public String getDesktopEnvirontmentName() {
        return desktopEnvirontmentName;
    }

    @Override
    public String getBootInfo() {
        return "Linux " + super.getBootInfo();
    }

}
