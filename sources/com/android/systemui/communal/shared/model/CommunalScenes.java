package com.android.systemui.communal.shared.model;

import com.android.compose.animation.scene.SceneKey;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class CommunalScenes {
    public static final SceneKey Blank;
    public static final SceneKey Communal;
    public static final SceneKey Default;

    static {
        SceneKey sceneKey = new SceneKey("blank");
        Blank = sceneKey;
        Communal = new SceneKey("communal");
        Default = sceneKey;
    }
}
