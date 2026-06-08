package com.android.compose.animation.scene;

import androidx.compose.foundation.gestures.ContentInViewNode$Request$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class SceneKey extends ContentKey {
    public final ElementKey rootElementKey;
    public final String testTag;

    public SceneKey(String str) {
        Object obj = new Object();
        super(obj, str);
        this.testTag = "scene:".concat(str);
        this.rootElementKey = new ElementKey(str, obj, null, false, 12, null);
    }

    @Override // com.android.compose.animation.scene.ContentKey
    public final String getTestTag() {
        return this.testTag;
    }

    @Override // com.android.compose.animation.scene.Key
    public final String toString() {
        return ContentInViewNode$Request$$ExternalSyntheticOutline0.m("SceneKey(debugName=", this.debugName, ")");
    }
}
