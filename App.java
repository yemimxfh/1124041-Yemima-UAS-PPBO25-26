import controllers.DeviceControllers;
import controllers.IDeviceController;
import models.Device;
import views.DeviceView;

public class App {
    IDeviceController deviceController = new DeviceControllers();
    DeviceView deviceView = new DeviceView(deviceController);
    deviceView.render();
}
