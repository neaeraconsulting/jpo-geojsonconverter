package us.dot.its.jpo.geojsonconverter.validator;

import static us.dot.its.jpo.geojsonconverter.validator.LaneType.*;

/**
 * Descriptive info for a lane for use by {@link CTI4501Validator}.  A lane can be both
 * ingress and egress (two-way), or neither (no travel).
 * @param laneId
 * @param laneType
 * @param isIngress directionalUse ingressPath bit is set
 * @param isEgress directionalUse egressPath bit is set
 */
public record LaneDescription(
        Long laneId,
        LaneType laneType,
        boolean isIngress,
        boolean isEgress
){
    public String ingressOrEgress() {
        if (isIngress && isEgress) {
            return "ingress and egress";
        } else if (isIngress) {
            return "ingress";
        } else if (isEgress) {
            return "egress";
        } else {
            return "no-travel";
        }
    }
    public boolean isBikeLane(){
        return laneType == BIKE_LANE;
    }
    public boolean isVehicleLane(){
        return laneType == VEHICLE_LANE;
    }
    public boolean isTrackedVehicleLane(){
        return laneType == TRACKED_VEHICLE_LANE;
    }
    public boolean isCrosswalk(){
        return laneType == CROSSWALK;
    }
    public boolean isSidewalk(){
        return laneType == SIDEWALK;
    }
    public boolean isParking(){
        return laneType == PARKING;
    }
    public boolean isStriping(){
        return laneType == STRIPING;
    }
    public boolean isMedian(){
        return laneType == MEDIAN;
    }
}
