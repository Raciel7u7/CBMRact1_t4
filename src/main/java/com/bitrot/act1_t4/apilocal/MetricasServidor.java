package com.bitrot.act1_t4.apilocal;

public class MetricasServidor {
    private int cpu;
    private int ram;
    private int disk;
    private boolean running;

    public MetricasServidor(int cpu, int ram, int disk, boolean running) {
        this.cpu = cpu;
        this.ram = ram;
        this.disk = disk;
        this.running = running;
    }

    public void setCpu(int cpu) {
        this.cpu = cpu;
    }

    public int getCpu() {
        return cpu;
    }

    public void setRam(int ram) {
        this.ram = ram;
    }

    public int getRam() {
        return ram;
    }

    public void setDisk(int disk) {
        this.disk = disk;
    }

    public int getDisk() {
        return disk;
    }

    public void setRunning(boolean running) {
        this.running = running;
    }

    public boolean isRunning() {
        return running;
    }
}
