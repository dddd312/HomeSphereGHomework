package AutomaticationAndScene.DeviceCommand;

import DeviceMange.Device;

public interface Command {
    public void execute();
    public void setReceiver(Device receiver);
    public void setAttribute(Device receiver, String parameters);
    public String getDescription();
    public Device getReceiver();
    public  Command copy();
}
