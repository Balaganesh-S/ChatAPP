package org.example.console;

import org.example.client.ApplicationContext;
import org.example.client.DataSender;
import org.json.JSONObject;

public class SendHeartBeatSignalCommand implements Command {
    private String name;

    public SendHeartBeatSignalCommand(String name) {
        this.name = name;
    }

    @Override
    public void execute() {
        JSONObject jsonObject = new JSONObject();
        ApplicationContext applicationContext = ApplicationContext.getInstance();
        DataSender dataSender = applicationContext.getDataSender();
        jsonObject.put("number",applicationContext.getNumber());
        jsonObject.put("type","SIGNAL");
        dataSender.send(jsonObject.toString());

    }

    @Override
    public String getName() {
        return "";
    }
}
