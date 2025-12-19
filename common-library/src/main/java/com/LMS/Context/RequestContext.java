package com.LMS.Context;

import java.util.UUID;

public class RequestContext {

    private static  final ThreadLocal<RequestContextData> contextHolder = new ThreadLocal<>();

    public static void setContext(RequestContextData context) {
        contextHolder.set(context);
    }

    public static RequestContextData getContext() {
        return contextHolder.get();
    }

    public static void clear() {
        contextHolder.remove();
    }

    public static UUID getCurrentUserId() {
        RequestContextData contextData = getContext();
        return contextData.getUserId();
    }

}
