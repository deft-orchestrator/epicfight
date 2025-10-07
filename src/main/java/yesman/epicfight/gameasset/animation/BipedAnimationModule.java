package yesman.epicfight.gameasset.animation;

import yesman.epicfight.api.animation.AnimationManager;
import yesman.epicfight.gameasset.Armatures;
import yesman.epicfight.gameasset.Animations;
import yesman.epicfight.api.animation.types.StaticAnimation;
import yesman.epicfight.api.animation.types.MovementAnimation;
import yesman.epicfight.api.animation.types.SelectiveAnimation;
import yesman.epicfight.api.animation.types.DirectStaticAnimation;
import yesman.epicfight.main.EpicFightSharedConstants;
import net.minecraft.resources.ResourceLocation;
import yesman.epicfight.main.EpicFightMod;
import net.minecraft.world.phys.Vec3;


@AnimationRegistry.Provider
public class BipedAnimationModule implements AnimationModule {

    @Override
    public void registerAnimations(AnimationManager.AnimationBuilder builder) {
        Animations.BIPED_IDLE = builder.nextAccessor("biped/living/idle", (accessor) -> new StaticAnimation(true, accessor, Armatures.BIPED));
        Animations.BIPED_WALK = builder.nextAccessor("biped/living/walk", (accessor) -> new MovementAnimation(true, accessor, Armatures.BIPED));
        Animations.BIPED_FLYING = builder.nextAccessor("biped/living/fly", (accessor) -> new StaticAnimation(true, accessor, Armatures.BIPED));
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