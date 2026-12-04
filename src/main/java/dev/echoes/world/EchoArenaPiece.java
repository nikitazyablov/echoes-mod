package dev.echoes.world;

import com.mojang.brigadier.exceptions.CommandSyntaxException;
import dev.echoes.EchoesMod;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.zip.GZIPInputStream;
import net.minecraft.commands.arguments.blocks.BlockStateParser;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.StructureManager;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.levelgen.structure.BoundingBox;
import net.minecraft.world.level.levelgen.structure.StructurePiece;
import net.minecraft.world.level.levelgen.structure.pieces.StructurePieceSerializationContext;

/** Ставит блоки арены из data/echoes/arena/echo_arena.bin (делается tools/gen_arena.py). */
public class EchoArenaPiece extends StructurePiece {
    private final BlockPos center;

    public EchoArenaPiece(BlockPos center) {
        super(EchoesMod.ARENA_PIECE, 0, new BoundingBox(center.getX() - 40, center.getY() - 34, center.getZ() - 40,
                center.getX() + 40, center.getY() + 28, center.getZ() + 40));
        this.center = center;
    }

    public EchoArenaPiece(CompoundTag tag) {
        super(EchoesMod.ARENA_PIECE, tag);
        center = new BlockPos(tag.getInt("CX"), tag.getInt("CY"), tag.getInt("CZ"));
    }

    @Override
    protected void addAdditionalSaveData(StructurePieceSerializationContext context, CompoundTag tag) {
        tag.putInt("CX", center.getX());
        tag.putInt("CY", center.getY());
        tag.putInt("CZ", center.getZ());
    }

    @Override
    public void postProcess(WorldGenLevel level, StructureManager structures, ChunkGenerator generator,
                            RandomSource random, BoundingBox box, ChunkPos chunk, BlockPos pivot) {
        Blueprint blueprint = Blueprint.INSTANCE;
        BlockPos.MutableBlockPos pos = new BlockPos.MutableBlockPos();
        byte[] data = blueprint.blocks;
        for (int i = 0; i < data.length; i += 4) {
            pos.set(center.getX() + data[i], center.getY() + data[i + 1], center.getZ() + data[i + 2]);
            if (box.isInside(pos)) level.setBlock(pos, blueprint.palette[data[i + 3]], Block.UPDATE_CLIENTS);
        }
    }

    // читается один раз при первой генерации
    private static final class Blueprint {
        static final Blueprint INSTANCE = new Blueprint();
        final BlockState[] palette;
        final byte[] blocks;

        private Blueprint() {
            try (InputStream raw = EchoArenaPiece.class.getResourceAsStream("/data/echoes/arena/echo_arena.bin");
                 DataInputStream in = new DataInputStream(new GZIPInputStream(raw))) {
                palette = new BlockState[in.readInt()];
                for (int i = 0; i < palette.length; i++) {
                    palette[i] = BlockStateParser
                            .parseForBlock(BuiltInRegistries.BLOCK.asLookup(), in.readUTF(), false).blockState();
                }
                blocks = new byte[in.readInt() * 4];
                in.readFully(blocks);
            } catch (IOException | CommandSyntaxException e) {
                throw new IllegalStateException("Не читается чертёж арены", e);
            }
        }
    }
}
