package com.ximr.disgusting;

import com.ximr.disgusting.utils.ICockroachInfestation;

public class CockroachInfestation implements ICockroachInfestation {
    private int cockroachNum = 0;
    private final int maxCockroachNum= 3;
    @Override
    public int getCockroachInfestation() {
        return cockroachNum;
    }

    @Override
    public void addCockroachInfestation() {
        if(cockroachNum < maxCockroachNum){
            cockroachNum++;
        }
    }

    @Override
    public void setCockroachInfestation(int n) {
        if(maxCockroachNum<n||n<0){
            return;
        }else{
            cockroachNum=n;
        }
    }

    @Override
    public void reduceCockroachInfestation() {
        if(cockroachNum>0){
            cockroachNum--;
        }
    }

    @Override
    public int getMaxCockroachInfestation() {
        return maxCockroachNum;
    }
}
