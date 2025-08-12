package model;

public class VehicleFareEstimate {

    private final VehicleType vehicletype ;

    private final double estimatePrice ;

    public VehicleFareEstimate(VehicleType vehicletype, double estimatePrice) {

        this.vehicletype = vehicletype ;

        this.estimatePrice = estimatePrice ;
    }

    public VehicleType getVehicleType() {

        return this.vehicletype ;
    }

    public double getEstimatePrice() {
        return this.estimatePrice;
    }

    @Override
    public String toString() {

        return this.vehicletype + " -$" + this.estimatePrice;
    }
}
