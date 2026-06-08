package com.android.systemui.scene.shared.model;

import com.android.compose.animation.scene.SceneKey;
import com.android.systemui.plugins.BcSmartspaceDataPlugin;
import com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenSceneKeys;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class Scenes {
    public static final SceneKey Communal = new SceneKey("communal");
    public static final SceneKey Dream = new SceneKey(BcSmartspaceDataPlugin.UI_SURFACE_DREAM);
    public static final SceneKey Gone = new SceneKey("gone");
    public static final SceneKey Lockscreen = LockscreenSceneKeys.INSTANCE.getLockscreen();
    public static final SceneKey Occluded = new SceneKey("occluded");
    public static final SceneKey QuickSettings = new SceneKey("quick_settings");
    public static final SceneKey Shade = new SceneKey("shade");
}
