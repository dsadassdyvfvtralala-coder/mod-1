package com.dynamiterod.mod.item;

import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.item.PrimedTnt;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.FishingRodItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public class DynamiteRodItem extends FishingRodItem {

    // Количество колец
    private static final int RING_COUNT = 10;
    // Минимальный радиус первого кольца
    private static final double MIN_RADIUS = 2.0;
    // Шаг радиуса между кольцами
    private static final double RADIUS_STEP = 5.0;
    // Базовое количество TNT в первом кольце
    private static final int BASE_TNT = 8;
    // Высота появления динамита над игроком
    private static final double SPAWN_HEIGHT = 60.0;
    // Задержка взрыва (в тиках, 1 тик = 0.05 сек)
    private static final int FUSE_TICKS = 80;

    public DynamiteRodItem() {
        super(new Properties()
                .stacksTo(1)
                .durability(0)
                .fireResistant());
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, net.minecraft.world.InteractionHand hand) {
        ItemStack itemstack = player.getItemInHand(hand);

        if (!level.isClientSide()) {
            ServerLevel serverLevel = (ServerLevel) level;

            BlockPos playerPos = player.blockPosition();
            double centerX = playerPos.getX() + 0.5;
            double centerZ = playerPos.getZ() + 0.5;
            double spawnY = playerPos.getY() + SPAWN_HEIGHT;

            // TNT в центре
            spawnTnt(serverLevel, player, centerX, spawnY, centerZ);

            // Спавним несколько концентрических колец
            for (int ring = 0; ring < RING_COUNT; ring++) {
                double radius = MIN_RADIUS + ring * RADIUS_STEP;
                // Чем больше радиус — тем больше TNT в кольце
                int tntInRing = BASE_TNT + ring * 6;
                // Каждое кольцо немного повёрнуто для красоты
                double angleOffset = ring * (Math.PI / RING_COUNT);

                for (int i = 0; i < tntInRing; i++) {
                    double angle = angleOffset + (2 * Math.PI / tntInRing) * i;
                    double x = centerX + radius * Math.cos(angle);
                    double z = centerZ + radius * Math.sin(angle);
                    // Небольшой разброс по высоте для эффекта спирали
                    double y = spawnY - ring * 2.0;

                    spawnTnt(serverLevel, player, x, y, z);
                }
            }

            // Звук
            level.playSound(null, player.getX(), player.getY(), player.getZ(),
                    SoundEvents.TNT_PRIMED, SoundSource.PLAYERS, 1.0f, 0.6f);

            player.swing(hand);

            player.sendSystemMessage(Component.literal(
                    "§c☠ §6Апокалипсис начался! §c☠"
            ));
        }

        return InteractionResultHolder.sidedSuccess(itemstack, level.isClientSide());
    }

    private void spawnTnt(ServerLevel level, Player placer, double x, double y, double z) {
        PrimedTnt tnt = new PrimedTnt(level, x, y, z, placer);
        tnt.setFuse(FUSE_TICKS);
        level.addFreshEntity(tnt);
    }

    @Override
    public void appendHoverText(ItemStack stack, @Nullable Level level,
                                List<Component> tooltip, TooltipFlag flag) {
        tooltip.add(Component.literal("§7Правый клик — вызвать дождь динамита"));
        tooltip.add(Component.literal("§c⚠ §4Только через /give или читы"));
    }

    @Override
    public boolean isFoil(ItemStack stack) {
        // Эффект зачарования для крутого вида
        return true;
    }
}
