package androidx.compose.foundation;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.ComputedProvidableCompositionLocal;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class OverscrollKt {
    public static final ComputedProvidableCompositionLocal LocalOverscrollFactory = CompositionLocalKt.compositionLocalWithComputedDefaultOf(new OverscrollKt$$ExternalSyntheticLambda0());

    /* JADX WARN: Removed duplicated region for block: B:5:0x0008  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final androidx.compose.ui.Modifier overscroll(androidx.compose.ui.Modifier r2, androidx.compose.foundation.OverscrollEffect r3) {
        /*
            if (r3 == 0) goto L8
            androidx.compose.ui.Modifier r0 = r3.getEffectModifier()
            if (r0 != 0) goto La
        L8:
            androidx.compose.ui.Modifier$Companion r0 = androidx.compose.ui.Modifier.Companion
        La:
            androidx.compose.ui.Modifier$Companion r1 = androidx.compose.ui.Modifier.Companion
            if (r0 == r1) goto Lf
            goto L19
        Lf:
            androidx.compose.foundation.OverscrollModifierElement r0 = new androidx.compose.foundation.OverscrollModifierElement
            r0.<init>()
            r0.overscrollEffect = r3
            java.lang.invoke.VarHandle.storeStoreFence()
        L19:
            androidx.compose.ui.Modifier r2 = r2.then(r0)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.OverscrollKt.overscroll(androidx.compose.ui.Modifier, androidx.compose.foundation.OverscrollEffect):androidx.compose.ui.Modifier");
    }

    public static final OverscrollEffect rememberOverscrollEffect(Composer composer) {
        composer.startReplaceGroup(282942128);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart("androidx.compose.foundation.rememberOverscrollEffect (Overscroll.kt:343)");
        }
        OverscrollFactory overscrollFactory = (OverscrollFactory) composer.consume(LocalOverscrollFactory);
        if (overscrollFactory == null) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            composer.endReplaceGroup();
            return null;
        }
        boolean zChanged = composer.changed(overscrollFactory);
        Object objRememberedValue = composer.rememberedValue();
        if (zChanged || objRememberedValue == Composer.Companion.getEmpty()) {
            objRememberedValue = overscrollFactory.createOverscrollEffect();
            composer.updateRememberedValue(objRememberedValue);
        }
        OverscrollEffect overscrollEffect = (OverscrollEffect) objRememberedValue;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceGroup();
        return overscrollEffect;
    }
}
