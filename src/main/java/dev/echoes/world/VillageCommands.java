package dev.echoes.world;

import com.mojang.brigadier.CommandDispatcher;
import dev.echoes.EchoesMod;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.mojang.brigadier.arguments.StringArgumentType;
import net.minecraft.world.level.block.Blocks;
import java.io.BufferedReader;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructurePlaceSettings;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.RegisterCommandsEvent;

/**
 * /echovillage place        поставить живую деревню (угол структуры в позиции игрока, земля на уровне ног)
 * /echovillage burnt        поставить сожжённую деревню
 * Перед установкой область (110x110, 40 блоков вверх) очищается.
 */
public final class VillageCommands {
    private static final org.slf4j.Logger LOG = com.mojang.logging.LogUtils.getLogger();
    private VillageCommands() {}

    public static void init() {
        NeoForge.EVENT_BUS.addListener((RegisterCommandsEvent e) -> register(e.getDispatcher()));
    }

    private static void register(CommandDispatcher<CommandSourceStack> d) {
        d.register(Commands.literal("echovillage").requires(s -> s.hasPermission(2))
                .then(Commands.literal("place").executes(c -> place(c.getSource(), "village")))
                .then(Commands.literal("burnt").executes(c -> place(c.getSource(), "village_burnt")))
                .then(Commands.literal("poi")
                        .then(Commands.literal("list").executes(c -> listPois(c.getSource())))
                        .then(Commands.literal("set").then(Commands.argument("name", StringArgumentType.word())
                                .executes(c -> {
                                    String n = StringArgumentType.getString(c, "name");
                                    BlockPos p = BlockPos.containing(c.getSource().getPosition());
                                    VillagePois.get(c.getSource().getLevel()).set(n, p);
                                    c.getSource().sendSuccess(() -> Component.literal("Точка " + n + " = " + p.toShortString()), true);
                                    return 1;
                                })))));
    }

    /** Точки из data/echoes/village/pois.json (координаты внутри структуры) переносятся в мир. */
    private static void registerPois(ServerLevel level, BlockPos origin) {
        var res = level.getServer().getResourceManager().getResource(EchoesMod.id("village/pois.json"));
        if (res.isEmpty()) return;
        try (BufferedReader r = res.get().openAsReader()) {
            JsonObject o = JsonParser.parseReader(r).getAsJsonObject();
            VillagePois pois = VillagePois.get(level);
            for (var e : o.entrySet()) {
                var a = e.getValue().getAsJsonArray();
                pois.set(e.getKey(), origin.offset(a.get(0).getAsInt(), a.get(1).getAsInt(), a.get(2).getAsInt()));
            }
        } catch (Exception ex) {
            LOG.warn("Не удалось прочитать точки деревни", ex);
        }
    }

    private static int listPois(CommandSourceStack src) {
        var all = VillagePois.get(src.getLevel()).all();
        src.sendSuccess(() -> Component.literal("Точек: " + all.size() + " " + String.join(", ", new java.util.TreeSet<>(all.keySet()))), false);
        return all.size();
    }

    private static int place(CommandSourceStack src, String name) {
        ServerLevel level = src.getLevel();
        var tmpl = level.getServer().getStructureManager().get(EchoesMod.id(name));
        if (tmpl.isEmpty()) {
            src.sendFailure(Component.literal("Структура echoes:" + name + " не найдена"));
            return 0;
        }
        var t = tmpl.get();
        // в структуре земля лежит на y=2, ставим так, чтобы она совпала с блоком под ногами игрока
        BlockPos origin = BlockPos.containing(src.getPosition()).offset(0, -3, 0);
        var size = t.getSize();
        BlockPos.MutableBlockPos p = new BlockPos.MutableBlockPos();
        for (int x = 0; x < size.getX(); x++)
            for (int z = 0; z < size.getZ(); z++)
                for (int y = -4; y < 40; y++) {
                    p.set(origin.getX() + x, origin.getY() + y, origin.getZ() + z);
                    level.setBlock(p, y < 0 ? Blocks.DIRT.defaultBlockState() : Blocks.AIR.defaultBlockState(), 2);
                }
        t.placeInWorld(level, origin, origin, new StructurePlaceSettings(), level.getRandom(), 2);
        registerPois(level, origin);
        src.sendSuccess(() -> Component.literal("Деревня поставлена (угол в " + origin.toShortString() + ")"), true);
        return 1;
    }
}
