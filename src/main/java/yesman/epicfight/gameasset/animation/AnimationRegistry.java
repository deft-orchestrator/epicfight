package yesman.epicfight.gameasset.animation;

import net.minecraftforge.fml.ModList;
import net.minecraftforge.forgespi.language.ModFileScanData;
import org.objectweb.asm.Type;
import yesman.epicfight.api.animation.AnimationManager;
import yesman.epicfight.main.EpicFightMod;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.ArrayList;
import java.util.List;

/**
 * A class responsible for discovering and registering animation modules.
 */
public class AnimationRegistry {
    /**
     * An annotation to mark animation modules that should be automatically discovered and registered.
     */
    @Retention(RetentionPolicy.RUNTIME)
    @Target(ElementType.TYPE)
    public @interface Provider {
    }

    private static final Type PROVIDER_ANNOTATION_TYPE = Type.getType(Provider.class);
    private final List<AnimationModule> modules = new ArrayList<>();

    public void discoverAnimationModules() {
        EpicFightMod.LOGGER.info("Discovering animation modules...");
        ModList.get().getAllScanData().stream()
                .flatMap(scanData -> scanData.getAnnotations().stream())
                .filter(annotationData -> PROVIDER_ANNOTATION_TYPE.equals(annotationData.annotationType()))
                .forEach(this::createModule);
        EpicFightMod.LOGGER.info("Discovered {} animation modules.", modules.size());
    }

    private void createModule(ModFileScanData.AnnotationData annotationData) {
        try {
            Class<?> annotatedClass = Class.forName(annotationData.memberName());
            if (AnimationModule.class.isAssignableFrom(annotatedClass)) {
                modules.add((AnimationModule) annotatedClass.getDeclaredConstructor().newInstance());
            }
        } catch (ReflectiveOperationException e) {
            EpicFightMod.LOGGER.error("Failed to instantiate animation module: " + annotationData.memberName(), e);
        }
    }

    public void registerAnimations(AnimationManager.AnimationBuilder builder) {
        modules.forEach(module -> module.registerAnimations(builder));
    }
}