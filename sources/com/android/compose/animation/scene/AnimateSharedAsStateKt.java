package com.android.compose.animation.scene;

import java.util.Map;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class AnimateSharedAsStateKt {
    public static final void access$maybePruneMaps(SceneTransitionLayoutImpl sceneTransitionLayoutImpl, ElementKey elementKey, ValueKey valueKey, Map map, SharedValue sharedValue, Map map2) {
        if (map2.isEmpty() && map.get(elementKey) == sharedValue) {
            map.remove(elementKey);
            if (map.isEmpty() && sceneTransitionLayoutImpl.getSharedValues$frameworks__base__packages__SystemUI__compose__scene__android_common__PlatformComposeSceneTransitionLayout().get(valueKey) == map) {
                sceneTransitionLayoutImpl.getSharedValues$frameworks__base__packages__SystemUI__compose__scene__android_common__PlatformComposeSceneTransitionLayout().remove(valueKey);
            }
        }
    }
}
