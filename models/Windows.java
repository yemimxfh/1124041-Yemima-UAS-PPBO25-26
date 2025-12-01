package models;

public class Windows extends OperatingSystem {

    public Windows(String version) {
        super(Name.WINDOWS, version);
    }
    @Override
    public String getBootInfo() {
        return "Windows" + super.getBootInfo();
    }
}
