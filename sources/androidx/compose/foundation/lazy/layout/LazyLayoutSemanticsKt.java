package androidx.compose.foundation.lazy.layout;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.Modifier;
import java.lang.invoke.VarHandle;
import kotlin.reflect.KProperty0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class LazyLayoutSemanticsKt {
    public static final Modifier lazyLayoutSemantics(Modifier modifier, KProperty0 kProperty0, LazyLayoutSemanticState lazyLayoutSemanticState, Orientation orientation, boolean z) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart("androidx.compose.foundation.lazy.layout.lazyLayoutSemantics (LazyLayoutSemantics.kt:48)");
        }
        LazyLayoutSemanticsModifier lazyLayoutSemanticsModifier = new LazyLayoutSemanticsModifier();
        lazyLayoutSemanticsModifier.itemProviderLambda = kProperty0;
        lazyLayoutSemanticsModifier.state = lazyLayoutSemanticState;
        lazyLayoutSemanticsModifier.orientation = orientation;
        lazyLayoutSemanticsModifier.userScrollEnabled = z;
        VarHandle.storeStoreFence();
        Modifier modifierThen = modifier.then(lazyLayoutSemanticsModifier);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return modifierThen;
    }
}
