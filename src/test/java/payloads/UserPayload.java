package payloads;

import java.util.HashMap;
import java.util.Map;

public class UserPayload {


    public static String createuserpayload(){

        return "{\"name\":\"lavith\",\"job\":\"doctor\"}";

    }

    public static String UpdateUserpayload(){

        return "{\"name\":\"sughu\",\"job\":\"Engin\"}";
    }

    public static String partialUpdatePayload(){

        return "{\"name\":\"sughu\",\"job\":\"dancer\"}";
    }

}
