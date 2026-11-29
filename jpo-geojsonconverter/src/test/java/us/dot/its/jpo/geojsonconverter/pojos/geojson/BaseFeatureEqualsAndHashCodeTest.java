package us.dot.its.jpo.geojsonconverter.pojos.geojson;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotEquals;

import org.junit.Test;

import us.dot.its.jpo.geojsonconverter.pojos.geojson.connectinglanes.ConnectingLanesFeature;
import us.dot.its.jpo.geojsonconverter.pojos.geojson.connectinglanes.ConnectingLanesProperties;

/**
 * Value equality of {@link BaseFeature}: two features of the same type are equal only when id,
 * geometry and properties all match, and null fields (id is optional) compare correctly.
 */
public class BaseFeatureEqualsAndHashCodeTest {

    private static final String ID = "1-2";
    private static final String OTHER_ID = "1-3";

    @Test
    public void testEquals_sameFieldValues_equalWithSameHashCode() {
        ConnectingLanesFeature<Point> feature = feature(ID, point(1.0, 2.0), properties(1, 2, 5));
        ConnectingLanesFeature<Point> copy = feature(ID, point(1.0, 2.0), properties(1, 2, 5));

        assertEquals(feature, copy);
        assertEquals(feature.hashCode(), copy.hashCode());
    }

    @Test
    public void testEquals_allFieldsNull_equalWithSameHashCode() {
        ConnectingLanesFeature<Point> feature = feature(null, null, null);
        ConnectingLanesFeature<Point> copy = feature(null, null, null);

        assertEquals(feature, copy);
        assertEquals(feature.hashCode(), copy.hashCode());
    }

    @Test
    public void testEquals_differentId_notEqual() {
        assertNotEqualEitherWay(
                feature(ID, point(1.0, 2.0), properties(1, 2, 5)),
                feature(OTHER_ID, point(1.0, 2.0), properties(1, 2, 5)));
    }

    @Test
    public void testEquals_nullVersusNonNullId_notEqual() {
        assertNotEqualEitherWay(
                feature(null, point(1.0, 2.0), properties(1, 2, 5)),
                feature(ID, point(1.0, 2.0), properties(1, 2, 5)));
    }

    @Test
    public void testEquals_differentGeometry_notEqual() {
        assertNotEqualEitherWay(
                feature(ID, point(1.0, 2.0), properties(1, 2, 5)),
                feature(ID, point(1.0, 2.5), properties(1, 2, 5)));
    }

    @Test
    public void testEquals_nullVersusNonNullGeometry_notEqual() {
        assertNotEqualEitherWay(
                feature(ID, null, properties(1, 2, 5)),
                feature(ID, point(1.0, 2.0), properties(1, 2, 5)));
    }

    @Test
    public void testEquals_differentProperties_notEqual() {
        assertNotEqualEitherWay(
                feature(ID, point(1.0, 2.0), properties(1, 2, 5)),
                feature(ID, point(1.0, 2.0), properties(1, 2, 6)));
    }

    @Test
    public void testEquals_nullVersusNonNullProperties_notEqual() {
        assertNotEqualEitherWay(
                feature(ID, point(1.0, 2.0), null),
                feature(ID, point(1.0, 2.0), properties(1, 2, 5)));
    }

    private static void assertNotEqualEitherWay(Object a, Object b) {
        assertNotEquals(a, b);
        assertNotEquals(b, a);
    }

    private static ConnectingLanesFeature<Point> feature(String id, Point geometry,
            ConnectingLanesProperties properties) {
        return new ConnectingLanesFeature<>(id, geometry, properties);
    }

    private static Point point(double longitude, double latitude) {
        return new Point(new double[] {longitude, latitude});
    }

    private static ConnectingLanesProperties properties(int ingressLaneId, int egressLaneId, int signalGroupId) {
        ConnectingLanesProperties properties = new ConnectingLanesProperties();
        properties.setIngressLaneId(ingressLaneId);
        properties.setEgressLaneId(egressLaneId);
        properties.setSignalGroupId(signalGroupId);
        return properties;
    }
}
