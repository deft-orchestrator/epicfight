package yesman.epicfight.gameasset.animation;

import yesman.epicfight.api.animation.AnimationManager;

/**
 * An interface for animation modules that can be automatically discovered and registered.
 */
@FunctionalInterface
public interface AnimationModule {
    /**
     * Registers animations using the provided animation builder.
     *
     * @param builder the animation builder
     */
    void registerAnimations(AnimationManager.AnimationBuilder builder);
}