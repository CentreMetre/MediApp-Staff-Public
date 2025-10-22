package com.mediapp.patient.model;

import jakarta.persistence.Embeddable;

/**
 * Used to store a patients home address in a more structured way than a string.
 */
@Embeddable
public class HomeAddress
{
    /**
     * The building number or name. E.g. "10" from 10 Downing Street.
     */
    private String building;

    /**
     * The name of the street. E.g. "Downing Street" from 10 Downing Street.
     */
    private String streetName;

    /**
     * The name of the town (or city).
     */
    private String townName;

    /**
     * The name of the county.
     */
    private String countyName;

    /**
     * The postcode of the address.
     */
    private String postcode;

    public String getBuilding()
    {
        return building;
    }

    public void setBuilding(String building)
    {
        this.building = building;
    }

    public String getStreetName()
    {
        return streetName;
    }

    public void setStreetName(String streetName)
    {
        this.streetName = streetName;
    }

    public String getTownName()
    {
        return townName;
    }

    public void setTownName(String townName)
    {
        this.townName = townName;
    }

    public String getCountyName()
    {
        return countyName;
    }

    public void setCountyName(String countyName)
    {
        this.countyName = countyName;
    }

    public String getPostcode()
    {
        return postcode;
    }

    public void setPostcode(String postcode)
    {
        this.postcode = postcode;
    }
}
