package http;

import java.util.HashMap;
import java.util.Map;
import error.*;

public class HttpResponse {

    private static final Map<Class<? extends Exception>, Integer> statusMap = new HashMap<>();

    static {
        statusMap.put(BadRequestException.class, 400);
        statusMap.put(NotFoundException.class, 404);
        statusMap.put(ConflictException.class, 409);
        statusMap.put(ServiceException.class, 500);
        statusMap.put(DataAccessException.class, 500);
    }

    public static int getStatusCode(Exception e) {
        return statusMap.getOrDefault(e.getClass(), 500);
    }

    public static Map<String, Object> buildResponse(Object body, int status) {
        Map<String, Object> response = new HashMap<>();
        response.put("status", status);
        response.put("body", body);
        return response;
    }
}
