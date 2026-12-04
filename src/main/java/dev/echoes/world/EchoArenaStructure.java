package dev.echoes.world;

import com.mojang.serialization.MapCodec;
import dev.echoes.EchoesMod;
import java.util.Optional;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.levelgen.structure.Structure;
import net.minecraft.world.level.levelgen.structure.StructureType;

/** Парящая арена на внешних островах Энда. */
public class EchoArenaStructure extends Structure {
    public static final MapCodec<EchoArenaStructure> CODEC = simpleCodec(EchoArenaStructure::new);
    private static final int FLOOR_Y = 75;

    public EchoArenaStructure(Structure.StructureSettings settings) {
        super(settings);
    }

    @Override
    public Optional<Structure.GenerationStub> findGenerationPoint(Structure.GenerationContext context) {
        ChunkPos chunk = context.chunkPos();
        BlockPos center = new BlockPos(chunk.getMiddleBlockX(), FLOOR_Y, chunk.getMiddleBlockZ());
        return Optional.of(new Structure.GenerationStub(center,
                builder -> builder.addPiece(new EchoArenaPiece(center))));
    }

    @Override
    public StructureType<?> type() {
        return EchoesMod.ARENA_TYPE;
    }
}
