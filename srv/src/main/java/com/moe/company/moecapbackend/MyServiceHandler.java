package com.moe.company.moecapbackend;

import java.util.HashMap;
import java.util.Map;

import com.sap.cds.services.cds.CdsCreateEventContext;
import com.sap.cds.services.cds.CdsReadEventContext;
import com.sap.cds.services.cds.CqnService;
import com.sap.cds.services.handler.EventHandler;
import com.sap.cds.services.handler.annotations.On;
import com.sap.cds.services.handler.annotations.ServiceName;
import com.sap.cds.services.request.UserInfo;
import cds.gen.my_srv.MoeSet;

@ServiceName("My_SRV")
public class MyServiceHandler implements EventHandler {

  @On(event = CqnService.EVENT_CREATE, entity = "My_SRV.MoeSet")
  public void onCreate(CdsCreateEventContext context) {

    MoeSet datamodel = com.sap.cds.Struct.create(MoeSet.class);

    // set outputData
    Map<String, Object> recordIns = context.getCqn().entries().get(0);
    String inputData = recordIns.get(MoeSet.INPUT_DATA).toString();
    datamodel.put(MoeSet.OUTPUT_DATA, inputData.toUpperCase());

    Map<Object, Map<String, Object>> result = new HashMap<>();
    String key = "test1";
    result.put(key, datamodel);

    context.setResult(result.values());

  }

  @On(event = CqnService.EVENT_READ, entity = "My_SRV.MoeSet")
  public void onRead(CdsReadEventContext context) {

    MoeSet datamodel = com.sap.cds.Struct.create(MoeSet.class);
    UserInfo user = context.getUserInfo();

    // set memo
    datamodel.put(MoeSet.MEMO, user.getName());
    Map<Object, Map<String, Object>> result = new HashMap<>();
    String keyTemp = "111";
    result.put(keyTemp, datamodel);
    context.setResult(result.values());

  }
}
