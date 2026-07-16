package com.crimsonlogic.listexamples.userdefinedobjectscollectins;

import java.util.Objects;

public class CargoShip {
    private int cargoShipId;
    private String cargoShipName;
    private float cargoShipCapacity;

    public int getCargoShipId() {
        return cargoShipId;
    }

    public void setCargoShipId(int cargoShipId) {
        this.cargoShipId = cargoShipId;
    }

    public String getCargoShipName() {
        return cargoShipName;
    }

    public void setCargoShipName(String cargoShipName) {
        this.cargoShipName = cargoShipName;
    }

    public float getCargoShipCapacity() {
        return cargoShipCapacity;
    }

    public void setCargoShipCapacity(float cargoShipCapacity) {
        this.cargoShipCapacity = cargoShipCapacity;
    }

    @Override
    public String toString() {
        return "CargoShip{" +
                "cargoShipId=" + cargoShipId +
                ", cargoShipName='" + cargoShipName + '\'' +
                ", cargoShipCapacity=" + cargoShipCapacity +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        CargoShip cargoShip = (CargoShip) o;
        return cargoShipId == cargoShip.cargoShipId && Float.compare(cargoShipCapacity, cargoShip.cargoShipCapacity) == 0 && Objects.equals(cargoShipName, cargoShip.cargoShipName);
    }

    @Override
    public int hashCode() {
        return Objects.hash(cargoShipId, cargoShipName, cargoShipCapacity);
    }
}
