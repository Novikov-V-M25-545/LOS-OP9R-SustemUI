package com.android.systemui.communal.ui.compose;

import androidx.compose.foundation.gestures.Orientation;
import com.android.compose.animation.scene.ContentKey;
import com.android.compose.animation.scene.UserActionDistance;
import com.android.compose.animation.scene.UserActionDistanceScopeImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class CommunalContainerKt$sceneTransitionsV2$1$4$1 implements UserActionDistance {
    public static final CommunalContainerKt$sceneTransitionsV2$1$4$1 INSTANCE = new CommunalContainerKt$sceneTransitionsV2$1$4$1();

    @Override // com.android.compose.animation.scene.UserActionDistance
    public final float absoluteDistance(UserActionDistanceScopeImpl userActionDistanceScopeImpl, ContentKey contentKey, ContentKey contentKey2, Orientation orientation) {
        if (userActionDistanceScopeImpl.$$delegate_0.m833targetSizeGG5KONw(contentKey) != null) {
            return ((int) (r0.packedValue >> 32)) * 0.5f;
        }
        return 0.0f;
    }
}
