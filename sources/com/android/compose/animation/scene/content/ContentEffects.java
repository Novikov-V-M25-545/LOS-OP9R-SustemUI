package com.android.compose.animation.scene.content;

import androidx.compose.foundation.OverscrollEffect;
import androidx.compose.foundation.OverscrollFactory;
import com.android.compose.animation.scene.effect.GestureEffect;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ContentEffects {
    public final GestureEffect gestureEffect;
    public final OverscrollEffect overscrollEffect;

    public ContentEffects(OverscrollFactory overscrollFactory) {
        OverscrollEffect overscrollEffectCreateOverscrollEffect = overscrollFactory.createOverscrollEffect();
        this.overscrollEffect = overscrollEffectCreateOverscrollEffect;
        GestureEffect gestureEffect = new GestureEffect();
        gestureEffect.delegate = overscrollEffectCreateOverscrollEffect;
        VarHandle.storeStoreFence();
        this.gestureEffect = gestureEffect;
    }
}
