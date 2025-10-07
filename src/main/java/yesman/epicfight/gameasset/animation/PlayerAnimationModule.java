package yesman.epicfight.gameasset.animation;

import yesman.epicfight.api.animation.AnimationManager;

@AnimationRegistry.Provider
public class PlayerAnimationModule implements AnimationModule {

    @Override
    public void registerAnimations(AnimationManager.AnimationBuilder builder) {
        // Player-specific animations will be registered here.
    }
}