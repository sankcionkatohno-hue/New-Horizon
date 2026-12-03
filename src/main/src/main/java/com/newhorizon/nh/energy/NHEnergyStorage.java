package com.newhorizon.nh.energy;

/**
 * Базовое хранилище энергии NH.
 * Изолировано от FE (Forge Energy).
 */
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

    /**
     * Получить текущее количество энергии.
     */
    public int getEnergyStored() {
        return this.energy;
    }

    /**
     * Получить максимальную ёмкость.
     */
    public int getMaxEnergyStored() {
        return this.capacity;
    }

    /**
     * Добавить энергию в хранилище.
     * @return сколько энергии реально вместилось.
     */
    public int receiveEnergy(int toReceive, boolean simulate) {
        if (toReceive <= 0) return 0;
        int energyReceived = Math.min(this.capacity - this.energy, Math.min(this.maxReceive, toReceive));
        
        if (!simulate) {
            this.energy += energyReceived;
        }
        return energyReceived;
    }

    /**
     * Забрать энергию из хранилища.
     * @return сколько энергии реально удалось забрать.
     */
    public int extractEnergy(int toExtract, boolean simulate) {
        if (toExtract <= 0) return 0;
        int energyExtracted = Math.min(this.energy, Math.min(this.maxExtract, toExtract));
        
        if (!simulate) {
            this.energy -= energyExtracted;
        }
        return energyExtracted;
    }

    /**
     * Проверка, заполнено ли хранилище полностью (для механики избытка 1.2x).
     */
    public boolean isFull() {
        return this.energy >= this.capacity;
    }

    /**
     * Внутреннее изменение энергии (для машин, которые сами генерируют/тратят энергию).
     */
    public void setEnergy(int energy) {
        this.energy = Math.max(0, Math.min(this.capacity, energy));
    }
}
