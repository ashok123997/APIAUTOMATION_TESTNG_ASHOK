package com.qa.api.utils;

import java.util.List;
import java.util.Map;

import io.restassured.path.xml.XmlPath;
import io.restassured.response.Response;

public class XmlPathUtils {
    private static XmlPath xmlPath;

    private static void readContext(Response response) {
        String xmlResponse = response.getBody().asString();
        xmlPath = new XmlPath(xmlResponse);
    }

    public static <T> T read(Response response, String xmlPathExpr) {
        readContext(response);
        return xmlPath.get(xmlPathExpr);
    }

    public static <T> List<T> readAsList(Response response, String xmlPathExpr) {
        readContext(response);
        return xmlPath.getList(xmlPathExpr);
    }

    public static <T> List<Map<String, T>> readAsMap(Response response, String xmlPathExpr) {
        readContext(response);
        return xmlPath.getList(xmlPathExpr);
    }
}
