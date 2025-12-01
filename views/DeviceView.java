package views;

import java.util.List;

import controllers.IDeviceController;
import exception.EmptyListException;
import exception.InvalidInputException;
import exception.InvalidOSException;
import util.CLIUtil;

public class DeviceView {
    private IDeviceController deviceController;

    public DeviceView(IDeviceController deviceController) {
        this.deviceController = deviceController;
    }

    public int menu() throws InvalidInputException {
        System.out.println("Menu:");
        System.out.println("1. Tambah Device");
        System.out.println("2. Tampilkan semua device");
        System.out.println("3. Tampilkan semua device terurut");
        System.out.println("0. Exit");
        System.out.print("Your choice: ");
        Number input = CLIUtil.getInt();
        return input.intValue();
    }

    private void handleMenu(int menu) { 
        while (menu != 0) {
            try {
                switch (menu()) {
                    case 1:
                        this.handleTambahDevice();
                        break;
                    case 2:
                        this.
                        break;
                    } 
            }catch (InvalidOSException e) {
                System.out.println(menu);
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        }
        
    }

    private void handleTambahDevice() throws InvalidOSException {
        String namaPemilik = CLIUtil.askForString("Masukkan nama pengguna: ");
        System.out.println("Menu:");
        System.out.println("1. Windows");
        System.out.println("2. Linux");
        System.out.println("3. Fedora");
        System.out.println("4. Ubuntu");
        System.out.println("0. Exit");
        System.out.print("Your choice: ");
        Number input = CLIUtil.getInt();
        try {
            switch (input) {
                case 1:
                    
                    break;
            
                default:
                    break;
            }

        } catch (InvalidOSException e) {
            System.out.println(input);
        }
    }
}
