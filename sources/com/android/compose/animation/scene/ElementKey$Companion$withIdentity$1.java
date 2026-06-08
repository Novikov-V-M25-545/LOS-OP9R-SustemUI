package com.android.compose.animation.scene;

import com.android.systemui.qs.shared.ui.QuickSettings$Elements$$ExternalSyntheticLambda0;
import com.android.systemui.qs.shared.ui.TileIdentity;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ElementKey$Companion$withIdentity$1 implements ElementMatcher {
    public /* synthetic */ QuickSettings$Elements$$ExternalSyntheticLambda0 $predicate;

    @Override // com.android.compose.animation.scene.ElementMatcher
    public final boolean matches(ElementKey elementKey, ContentKey contentKey) {
        return Boolean.valueOf(elementKey.identity instanceof TileIdentity).booleanValue();
    }
}
