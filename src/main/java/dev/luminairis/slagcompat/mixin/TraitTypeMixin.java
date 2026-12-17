package dev.luminairis.slagcompat.mixin;

import com.tterrag.registrate.providers.RegistrateLangProvider;
import dev.lopyluna.slag.content.traits.TraitType;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.resources.ResourceLocation;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;
import org.spongepowered.asm.mixin.Shadow;

@Mixin(TraitType.class)
public abstract class TraitTypeMixin {
    @Final
    @Shadow
    public ResourceLocation id;

    /**
     * @author Lumina Iris
     * @reason SlagCompat traits are spread across subfolders for organizational purposes, changing name() to reflect that
     */
    @Overwrite
    public MutableComponent name() {
        String[] split = id.getPath().split("/");
        return Component.translatableWithFallback("trait." + id.getNamespace() + "." + id.getPath(),
                RegistrateLangProvider.toEnglishName(split.length > 1 ? split[split.length - 1] : id.getPath()));
    }
}
