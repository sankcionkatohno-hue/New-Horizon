package com.newhorizon.nh.energy;

public class NHEnergyStorage {
    protected int energy;
    protected final int capacity;
    protected final int maxReceive;
    protected final int maxExtract;

    public NHEnergyStorage(int capacity) {
        this(capacity, capacity, capacity, 0);
    }

    public NHEnergyStorage(int capacity, int maxTransfer) {
        this(capacity, maxTransfer, maxTransfer, 0);
    }

    public NHEnergyStorage(int capacity, int maxReceive, int maxExtract, int energy) {
        this.capacity = capacity;
        this.maxReceive = maxReceive;
        this.maxExtract = maxExtract;
        this.energy = Math.max(0, Math.min(capacity, energy));
    }

    public int getEnergyStored() { return this.energy; }
    public int getMaxEnergyStored() { return this.capacity; }

    public int receiveEnergy(int toReceive, boolean simulate) {
        if (toReceive <= 0) return 0;
        int energyReceived = Math.min(this.capacity - this.energy, Math.min(this.maxReceive, toReceive));
        if (!simulate) this.energy += energyReceived;
        return energyReceived;
    }

    public int extractEnergy(int toExtract, boolean simulate) {
        if (toExtract <= 0) return 0;
        int energyExtracted = Math.min(this.energy, Math.min(this.maxExtract, toExtract));
        if (!simulate) this.energy -= energyExtracted;
        return energyExtracted;
    }

    public boolean isFull() { return this.energy >= this.capacity; }
    public void setEnergy(int energy) { this.energy = Math.max(0, Math.min(this.capacity, energy)); }
}
