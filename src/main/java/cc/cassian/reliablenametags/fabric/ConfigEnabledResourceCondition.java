//? fabric {
package cc.cassian.reliablenametags.fabric;

import java.util.List;

import cc.cassian.reliablenametags.ReliableNameTags;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.HolderLookup;
import net.minecraft.util.ExtraCodecs;

import net.fabricmc.fabric.api.resource.conditions.v1.ResourceCondition;
import net.fabricmc.fabric.api.resource.conditions.v1.ResourceConditionType;
import org.jspecify.annotations.Nullable;

public record ConfigEnabledResourceCondition(List<String> options) implements ResourceCondition {
	public static final MapCodec<ConfigEnabledResourceCondition> CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group(
		ExtraCodecs.NON_EMPTY_STRING.listOf().fieldOf("options").forGetter(ConfigEnabledResourceCondition::options)
	).apply(instance, ConfigEnabledResourceCondition::new));

  	public ConfigEnabledResourceCondition(String... configOptions) {
    this(List.of(configOptions));
  }

  	@Override
  	public ResourceConditionType<?> getType() {
    return FabricEntrypoint.CONFIG_ENABLED;
  }

	public boolean test(HolderGetter.@Nullable Provider provider) {
		return ReliableNameTags.test(options);
	}

	//? if <26.4 {
	/*public boolean test(net.minecraft.resources.RegistryOps.RegistryInfoLookup registryInfo) {
		return ReliableNameTags.test(options);
	}
	*///?}

	public boolean test(HolderLookup.Provider registryLookup) {
		return ReliableNameTags.test(options);
	}

}
//?}