package com.android.systemui.scene;

import com.android.compose.animation.scene.OverlayKey;
import com.android.compose.animation.scene.SceneKey;
import com.android.systemui.scene.shared.model.Overlays;
import com.android.systemui.scene.shared.model.SceneContainerConfig;
import com.android.systemui.scene.shared.model.Scenes;
import com.android.systemui.scene.ui.composable.SceneContainerTransitions;
import dagger.internal.Provider;
import kotlin.Pair;
import kotlin.collections.ArraysKt;
import kotlin.collections.MapsKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class SceneContainerFrameworkModule_Companion_ContainerConfigFactory implements Provider {
    public static SceneContainerConfig containerConfig() {
        SceneKey sceneKey = Scenes.Gone;
        SceneKey sceneKey2 = Scenes.Communal;
        SceneKey sceneKey3 = Scenes.Dream;
        SceneKey sceneKey4 = Scenes.Occluded;
        SceneKey sceneKey5 = Scenes.Lockscreen;
        SceneKey sceneKey6 = Scenes.QuickSettings;
        SceneKey sceneKey7 = Scenes.Shade;
        return new SceneContainerConfig(ArraysKt.filterNotNull(new SceneKey[]{sceneKey, sceneKey2, sceneKey3, sceneKey4, sceneKey5, sceneKey6, sceneKey7}), sceneKey5, ArraysKt.filterNotNull(new OverlayKey[]{Overlays.NotificationsShade, Overlays.QuickSettingsShade, Overlays.Bouncer}), MapsKt.mapOf(new Pair(sceneKey, 0), new Pair(sceneKey5, 0), new Pair(sceneKey4, 0), new Pair(sceneKey2, 1), new Pair(sceneKey3, 2), new Pair(sceneKey7, 3), new Pair(sceneKey6, 4)), new SceneContainerTransitions());
    }
}
