package fibbware.coderot;

import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.MinecraftServer;
import net.minecraft.world.level.saveddata.SavedData;

public class SavedWorldData extends SavedData {

    public String corruptorMode = "none";

    // timer mode
    public double timer_min = 0.9995;
    public double timer_max = 1.0005;
    public long timer_period = 30000L;

    // distance mode
    public double distance_scale = 1;

    public SavedWorldData() {
    }

    public SavedWorldData(String corruptorMode,

                          // timer mode
                          double timer_min,
                          double timer_max,
                          long timer_period,

                          // distance mode
                          double distance_scale

    ) {
        this.corruptorMode = corruptorMode;
        this.timer_min = timer_min;
        this.timer_max = timer_max;
        this.timer_period = timer_period;
        this.distance_scale = distance_scale;
    }

    public static final SavedData.Factory<SavedWorldData> TYPE =
            new SavedData.Factory<>(SavedWorldData::new, SavedWorldData::load, null);

    private static SavedWorldData load(CompoundTag tag, HolderLookup.Provider registries) {
        SavedWorldData data = new SavedWorldData();
        if (tag.contains("corruptor_mode")) data.corruptorMode = tag.getString("corruptor_mode");
        if (tag.contains("timer_min")) data.timer_min = tag.getDouble("timer_min");
        if (tag.contains("timer_max")) data.timer_max = tag.getDouble("timer_max");
        if (tag.contains("timer_period")) data.timer_period = tag.getLong("timer_period");
        if (tag.contains("distance_scale")) data.distance_scale = tag.getDouble("distance_scale");
        return data;
    }

    @Override
    public CompoundTag save(CompoundTag tag, HolderLookup.Provider registries) {
        tag.putString("corruptor_mode", corruptorMode);
        tag.putDouble("timer_min", timer_min);
        tag.putDouble("timer_max", timer_max);
        tag.putLong("timer_period", timer_period);
        tag.putDouble("distance_scale", distance_scale);
        return tag;
    }

    public static SavedWorldData GetSavedWorldData(MinecraftServer server) {
        return server.overworld().getDataStorage().computeIfAbsent(TYPE, "coderot_data");
    }
}
