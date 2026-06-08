package com.android.compose.animation.scene;

import androidx.compose.ui.unit.LayoutDirection;
import com.android.compose.animation.scene.UserAction;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class Back extends UserAction {
    public static final Back INSTANCE = new Back();

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Resolved extends UserAction.Resolved {
        public static final Resolved INSTANCE = new Resolved();
    }

    public final boolean equals(Object obj) {
        return this == obj || (obj instanceof Back);
    }

    public final int hashCode() {
        return -1278983141;
    }

    @Override // com.android.compose.animation.scene.UserAction
    public final /* bridge */ /* synthetic */ UserAction.Resolved resolve$frameworks__base__packages__SystemUI__compose__scene__android_common__PlatformComposeSceneTransitionLayout(LayoutDirection layoutDirection) {
        return Resolved.INSTANCE;
    }

    public final String toString() {
        return "Back";
    }
}
