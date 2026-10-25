package io.vbtm.sctintfix.mixin;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockAndTintGetter;
import net.minecraft.world.level.block.entity.BlockEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

/**
 * SecurityCraft's block colour lambdas (reinforced tint, disguisable blocks) dereference the {@code BlockAndTintGetter}
 * they are handed. Vanilla passes {@code null} when colouring a block preview outside a world (Tempad's New Location
 * screen does this through BlockColors.getColor), so the client crashes near reinforced blocks. Redirect every
 * {@code getBlockEntity} call in those lambdas through a null-safe helper. Lambda names are stable for 1.10.2.1,
 * which the pack pins; {@code require = 0} keeps a future SecurityCraft from refusing to load if they change.
 */
@Mixin(targets = "net.geforcemods.securitycraft.ClientHandler", remap = false)
public abstract class ClientHandlerMixin {
    @Redirect(method = {"lambda$onRegisterColorHandlersBlock$10", "lambda$onRegisterColorHandlersBlock$14",
                        "lambda$onRegisterColorHandlersBlock$15", "lambda$onRegisterColorHandlersBlock$16"},
            at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/BlockAndTintGetter;getBlockEntity(Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/entity/BlockEntity;", remap = true),
            require = 0, expect = 5)
    private static BlockEntity vbtm_sctintfix$safeGetBlockEntity(BlockAndTintGetter level, BlockPos pos) {
        return level == null ? null : level.getBlockEntity(pos);
    }
}
