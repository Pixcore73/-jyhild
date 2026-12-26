package com.pixsmod.dimension;

import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.world.World;
import net.minecraft.world.WorldServer;
import net.minecraft.world.storage.MapStorage;
import net.minecraft.world.storage.WorldSavedData;

public class HellState extends WorldSavedData {
    public static final String KEY = "pixsmod_hell_state";
    private boolean connected;
    private long ticksSinceConnection;
    private int villagersKilled;
    public HellState() { super(KEY); }
    public HellState(String name) { super(name); }

    public static HellState get(World world) {
        if (world instanceof WorldServer && world.provider.getDimension() != 0)
            world = ((WorldServer) world).getMinecraftServer().getWorld(0);
        MapStorage storage = world.getPerWorldStorage();
        HellState data = (HellState) storage.getOrLoadData(HellState.class, KEY);
        if (data == null) { data = new HellState(); storage.setData(KEY, data); }
        return data;
    }
    public boolean isConnected() { return connected; }
    public long getTicksSinceConnection() { return ticksSinceConnection; }
    public int getVillagersKilled() { return villagersKilled; }
    public int getInvasionStage() {
        if (!connected) return 0;
        if (ticksSinceConnection >= 108000L) return 4;
        if (ticksSinceConnection >= 72000L) return 3;
        if (ticksSinceConnection >= 48000L) return 2;
        if (ticksSinceConnection >= 24000L) return 1;
        return 0;
    }
    public float getDemonSpawnMultiplier() { return Math.max(0.0F, 1.0F - (villagersKilled / 10) * 0.001F); }
    public void connect() { if (!connected) { connected=true; ticksSinceConnection=0L; markDirty(); } }
    public void advance(long ticks) { if (connected) { ticksSinceConnection+=ticks; markDirty(); } }
    public void villagerKilled() { villagersKilled++; markDirty(); }
    @Override public void readFromNBT(NBTTagCompound nbt) {
        connected=nbt.getBoolean("Connected"); ticksSinceConnection=nbt.getLong("Ticks");
        villagersKilled=Math.max(0,nbt.getInteger("VillagersKilled"));
    }
    @Override public NBTTagCompound writeToNBT(NBTTagCompound nbt) {
        nbt.setBoolean("Connected",connected); nbt.setLong("Ticks",ticksSinceConnection);
        nbt.setInteger("VillagersKilled",villagersKilled); return nbt;
    }
}
