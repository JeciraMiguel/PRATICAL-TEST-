package org.example;

public abstract class Cricket {
    String batsmenname;
    String stadiumname;
    int totalRunSCored;

    public Cricket(String batsmenname, String stadiumname, int totalRunSCored) {
        this.batsmenname = batsmenname;
        this.totalRunSCored = totalRunSCored;

    }

    public String getBatsmenname() {
        return batsmenname;
    }

    public String getStadiumname() {
        return stadiumname;
    }



    public int getTotalRunSCored() {
        return totalRunSCored;
    }




    }

