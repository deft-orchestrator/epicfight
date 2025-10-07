package yesman.epicfight.gameasset.animation;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.phys.Vec3;
import yesman.epicfight.api.animation.AnimationManager;
import yesman.epicfight.api.animation.types.DirectStaticAnimation;
import yesman.epicfight.api.animation.types.SelectiveAnimation;
import yesman.epicfight.api.animation.types.StaticAnimation;
import yesman.epicfight.gameasset.Animations;
import yesman.epicfight.gameasset.Armatures;
import yesman.epicfight.main.EpicFightMod;
import yesman.epicfight.main.EpicFightSharedConstants;

@AnimationRegistry.Provider
public class CreativeAnimationModule implements AnimationModule {

    @Override
    public void registerAnimations(AnimationManager.AnimationBuilder builder) {
        Animations.BIPED_CREATIVE_IDLE = builder.nextAccessor("biped/living/creative_idle", (accessor) -> new StaticAnimation(true, accessor, Armatures.BIPED));
        Animations.BIPED_CREATIVE_FLYING = builder.nextAccessor("biped/living/creative_fly", (accessor) ->
                new SelectiveAnimation((entitypatch) -> {
                    Vec3 view = entitypatch.getOriginal().getViewVector(1.0F);
                    Vec3 move = entitypatch.getOriginal().getDeltaMovement();
                    double dot = view.dot(move);
                    return dot < 0.0D ? 1 : 0;
                },
                accessor,
                new DirectStaticAnimation(EpicFightSharedConstants.GENERAL_ANIMATION_TRANSITION_TIME, true, ResourceLocation.fromNamespaceAndPath(EpicFightMod.MODID, "biped/living/creative_fly_forward"), Armatures.BIPED)
                        .addProperty(yesman.epicfight.api.animation.property.AnimationProperty.StaticAnimationProperty.POSE_MODIFIER, Animations.ReusableSources.FLYING_CORRECTION),
                new DirectStaticAnimation(EpicFightSharedConstants.GENERAL_ANIMATION_TRANSITION_TIME, true, ResourceLocation.fromNamespaceAndPath(EpicFightMod.MODID, "biped/living/creative_fly_backward"), Armatures.BIPED)
                        .addProperty(yesman.epicfight.api.animation.property.AnimationProperty.StaticAnimationProperty.POSE_MODIFIER, Animations.ReusableSources.FLYING_CORRECTION2)
            )
        );
    }
}