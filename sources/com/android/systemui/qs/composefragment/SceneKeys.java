package com.android.systemui.qs.composefragment;

import androidx.constraintlayout.motion.widget.MotionLayout$$ExternalSyntheticOutline0;
import com.android.compose.animation.scene.SceneKey;
import com.android.compose.animation.scene.content.state.TransitionState;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class SceneKeys {
    public static final SceneKey QuickQuickSettings = new SceneKey("QuickQuickSettingsScene");
    public static final SceneKey QuickSettings = new SceneKey("QuickSettingsScene");
    public static final SceneKey EditMode = new SceneKey("EditModeScene");
    public static final SceneKeys$QqsTileElementMatcher$1 QqsTileElementMatcher = new SceneKeys$QqsTileElementMatcher$1();

    public static String getDebugName(TransitionState.Transition transition) {
        return MotionLayout$$ExternalSyntheticOutline0.m("[from=", transition.fromContent.debugName, ", to=", transition.toContent.debugName, "]");
    }
}
