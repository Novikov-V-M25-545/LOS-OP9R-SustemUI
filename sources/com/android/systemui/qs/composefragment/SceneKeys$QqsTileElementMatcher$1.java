package com.android.systemui.qs.composefragment;

import com.android.compose.animation.scene.ContentKey;
import com.android.compose.animation.scene.ElementKey;
import com.android.compose.animation.scene.ElementMatcher;
import com.android.systemui.qs.shared.ui.QuickSettings$Elements;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class SceneKeys$QqsTileElementMatcher$1 implements ElementMatcher {
    @Override // com.android.compose.animation.scene.ElementMatcher
    public final boolean matches(ElementKey elementKey, ContentKey contentKey) {
        return Intrinsics.areEqual(contentKey, SceneKeys.QuickQuickSettings) && QuickSettings$Elements.TileElementMatcher.matches(elementKey, contentKey);
    }
}
