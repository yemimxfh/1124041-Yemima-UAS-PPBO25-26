package controllers;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

import exception.EmptyListException;
import models.Device;

public class DeviceControllers implements IDeviceController {
    private List<Device> devices;

    public DeviceControllers() {
        devices = new ArrayList<>();
    }

    private void validateArrayContent() throws EmptyListException {
        if (devices.size() == 0) {
        throw new EmptyListException();
        }

    }

    public List<Device> getListDevices() throws EmptyListException {
        validateArrayContent();
        return this.devices;
    }

    public void sorting() throws EmptyListException{
        validateArrayContent();
        List<Device> tempDevices = new ArrayList<>(devices);
        tempDevices.sort(new Comparator<String>() {
            @Override
            public int compare(String o1, String o2) {
                if (o1.tempDevices.getOS() > o2.doubleValue()) {
                    return 1;
                }

                return 0;
            }
            
        }

            
    }

    @Override
    public void create(String version) {
        
    }



}
