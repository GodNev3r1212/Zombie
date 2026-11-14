package io.GodNev3r.Zombies.zombie;

import io.GodNev3r.Zombies.data.AttributeId;
import io.GodNev3r.Zombies.util.pdc.BlockPositionPersistentDataType;
import io.papermc.paper.math.BlockPosition;
import org.bukkit.persistence.PersistentDataType;

public record BreakWindowData(int time, double maxDistance) {
    public BreakWindowData(final int time) {
        this(time, 1.5);
    }

    public static final AttributeId<Integer> REMAINING_TIME = new AttributeId<>("remaining_time", PersistentDataType.INTEGER);
    public static final AttributeId<BlockPosition> BLOCK = new AttributeId<>("block", BlockPositionPersistentDataType.INSTANCE);
}
