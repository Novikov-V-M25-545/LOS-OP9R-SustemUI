package com.android.compose.animation.scene.content;

import com.android.compose.animation.scene.ContentKey;
import com.android.compose.animation.scene.SceneKey;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class Scene extends Content {
    public SceneKey key;

    @Override // com.android.compose.animation.scene.content.Content
    public final ContentKey getKey() {
        return this.key;
    }

    public final String toString() {
        return "Scene(key=" + this.key + ")";
    }
}
