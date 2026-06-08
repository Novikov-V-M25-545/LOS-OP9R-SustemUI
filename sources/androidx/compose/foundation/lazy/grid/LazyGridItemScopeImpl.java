package androidx.compose.foundation.lazy.grid;

import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.SpringSpec;
import androidx.compose.foundation.lazy.layout.LazyLayoutAnimateItemElement;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.unit.IntOffset;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class LazyGridItemScopeImpl {
    public static final LazyGridItemScopeImpl INSTANCE = new LazyGridItemScopeImpl();

    public static Modifier animateItem$default(LazyGridItemScopeImpl lazyGridItemScopeImpl, Modifier modifier, SpringSpec springSpec, int i) {
        SpringSpec springSpecSpring$default = AnimationSpecKt.spring$default(0.0f, 400.0f, null, 5);
        if ((i & 2) != 0) {
            long j = 1;
            springSpec = AnimationSpecKt.spring$default(0.0f, 400.0f, IntOffset.m748boximpl((j & 4294967295L) | (j << 32)), 1);
        }
        SpringSpec springSpecSpring$default2 = (i & 4) != 0 ? AnimationSpecKt.spring$default(0.0f, 400.0f, null, 5) : null;
        lazyGridItemScopeImpl.getClass();
        LazyLayoutAnimateItemElement lazyLayoutAnimateItemElement = new LazyLayoutAnimateItemElement();
        lazyLayoutAnimateItemElement.fadeInSpec = springSpecSpring$default;
        lazyLayoutAnimateItemElement.placementSpec = springSpec;
        lazyLayoutAnimateItemElement.fadeOutSpec = springSpecSpring$default2;
        VarHandle.storeStoreFence();
        return modifier.then(lazyLayoutAnimateItemElement);
    }
}
