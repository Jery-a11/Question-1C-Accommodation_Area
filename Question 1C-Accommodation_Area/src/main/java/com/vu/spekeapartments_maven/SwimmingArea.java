/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.vu.spekeapartments_maven;

/**
 *
 * @author ADIMIIN
 */
public class SwimmingArea {
    private String areaName;
    private int occupants;
    private boolean[] lights;
    
    public SwimmingArea() {
        this.areaName = "Swimming Area";
        this.occupants = 0;
        this.lights = new boolean[3];
    }
    
    public String getAreaName() { return areaName; }
    public int getOccupants() { return occupants; }
    
    public void addOccupants(int n) {
        if (n > 0) {
            this.occupants += n;
            System.out.println(n + " occupants added to Swimming Pool.");
        }
    }
    
    public void removeOccupants(int n) {
        if (n > 0) {
            int previousOccupants = this.occupants;
            this.occupants = Math.max(0, this.occupants - n);
            int actualRemoved = previousOccupants - this.occupants;
            System.out.println(actualRemoved + " occupants removed from Swimming Pool.");
        }
    }
    
    public void switchLight(int lightNumber, boolean on) {
        if (lightNumber >= 1 && lightNumber <= 3) {
            lights[lightNumber - 1] = on;
            String status = on ? "ON" : "OFF";
            System.out.println("Swimming Pool Light " + lightNumber + " switched " + status);
        }
    }
    
    public boolean isLightOn(int lightNumber) {
        return (lightNumber >= 1 && lightNumber <= 3) ? lights[lightNumber - 1] : false;
    }
    
    public String getStatus() {
        return String.format("Area: %s | Occupants: %d | Lights: [1:%s, 2:%s, 3:%s]",
                areaName, occupants, 
                isLightOn(1) ? "ON" : "OFF",
                isLightOn(2) ? "ON" : "OFF", 
                isLightOn(3) ? "ON" : "OFF");
    }
}

