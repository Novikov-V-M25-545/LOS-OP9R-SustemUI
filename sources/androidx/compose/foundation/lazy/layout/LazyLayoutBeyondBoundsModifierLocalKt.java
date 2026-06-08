package androidx.compose.foundation.lazy.layout;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.ui.Modifier;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class LazyLayoutBeyondBoundsModifierLocalKt {
    public static final Modifier lazyLayoutBeyondBoundsModifier(Modifier.Companion companion, LazyLayoutBeyondBoundsState lazyLayoutBeyondBoundsState, LazyLayoutBeyondBoundsInfo lazyLayoutBeyondBoundsInfo, Orientation orientation) {
        LazyLayoutBeyondBoundsModifierElement lazyLayoutBeyondBoundsModifierElement = new LazyLayoutBeyondBoundsModifierElement();
        lazyLayoutBeyondBoundsModifierElement.state = lazyLayoutBeyondBoundsState;
        lazyLayoutBeyondBoundsModifierElement.beyondBoundsInfo = lazyLayoutBeyondBoundsInfo;
        lazyLayoutBeyondBoundsModifierElement.orientation = orientation;
        VarHandle.storeStoreFence();
        companion.getClass();
        return lazyLayoutBeyondBoundsModifierElement;
    }
}
