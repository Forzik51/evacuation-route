package com.evacuation.util;


import com.evacuation.model.GeoJsonRoute;
import com.evacuation.model.Node;
import org.geotools.data.DataStore;
import org.geotools.data.geojson.GeoJSONDataStore;
import org.geotools.data.simple.SimpleFeatureIterator;
import org.geotools.feature.FeatureCollection;
import org.locationtech.jts.geom.Point;
import org.locationtech.jts.geom.Coordinate;
import org.opengis.feature.simple.SimpleFeature;
import org.opengis.feature.simple.SimpleFeatureType;

import java.io.File;
import java.io.IOException;


public class OSMUtil {


    public static GeoJsonRoute loadRoadNetworkFromGeoJson(String geoJsonFilePath) throws IOException {
        File file = new File(geoJsonFilePath);

        DataStore dataStore = new GeoJSONDataStore(file.toURI().toURL());
        FeatureCollection<SimpleFeatureType, SimpleFeature> featureCollection = dataStore.getFeatureSource(dataStore.getTypeNames()[0]).getFeatures();

        GeoJsonRoute geoJsonRoute = new GeoJsonRoute();

        try (SimpleFeatureIterator featureIterator = (SimpleFeatureIterator) featureCollection.features()) {
            while (featureIterator.hasNext()) {
                SimpleFeature feature = featureIterator.next();

                if (feature.getDefaultGeometry() instanceof Point point) {
                    Coordinate coordinate = point.getCoordinate();
                    double longitude = coordinate.x;
                    double latitude = coordinate.y;

                    geoJsonRoute.setCoordinates(new Node(longitude, latitude));
                }
            }
        }

        return geoJsonRoute;
    }
}
