package com.evacuation.util;

import com.evacuation.model.Node;
import org.geotools.geojson.geom.GeometryJSON;
import org.locationtech.jts.geom.Polygon;
import org.locationtech.jts.geom.*;
import org.springframework.stereotype.Component;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.ObjectMapper;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

@Component
public class FloodZoneUtil {
    private static final String SENTINEL_API_URL = "https://api.floodzone.com/v2/";
    private static final String API_KEY = "apiKey";
    private static final ObjectMapper mapper = new ObjectMapper();

    public static JsonNode getFloodZones(double startLat, double startLon, double endLat, double endLon) throws IOException {
        String urlString = String.format("%s?bbox=%f,%f,%f,%f&api_key=%s", SENTINEL_API_URL, startLat, startLon, endLat, endLon, API_KEY);
        URL url = new URL(urlString);

        HttpURLConnection connection = (HttpURLConnection) url.openConnection();
        connection.setRequestMethod("GET");

        try(BufferedReader in = new BufferedReader(new InputStreamReader(connection.getInputStream()))){
            String inputLine;
            StringBuilder response = new StringBuilder();

            while ((inputLine = in.readLine()) != null) {
                response.append(inputLine);
            }
            return mapper.readTree(response.toString());
        }catch (IOException e){
            throw new IOException("error while fetching flood zones data ",e);
        }
    }

    public static boolean isInFloodZone(Node node, JsonNode floodZones) {
        try {
            GeometryJSON reader = new GeometryJSON ();

            GeometryFactory geometryFactory = new GeometryFactory();
            Point point = geometryFactory.createPoint(new Coordinate(node.getLon(), node.getLat()));

            for (JsonNode zone : floodZones) {
                if(zone.get("geometry").get("type").asText().equals("Polygon")) {
                    String geoJson = zone.get("geometry").toString();
                    Geometry geometry = reader.read(geoJson);

                    if (geometry instanceof Polygon)
                    {
                        if(geometry.contains(point)){
                            return true;
                        }
                    }
                }
            }
        } catch (Exception e){
            e.printStackTrace();
        }

        return false;
    }

}
