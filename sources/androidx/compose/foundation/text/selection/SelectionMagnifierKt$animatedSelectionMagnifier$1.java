package androidx.compose.foundation.text.selection;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class SelectionMagnifierKt$animatedSelectionMagnifier$1 implements Function3 {
    public /* synthetic */ Function0 $magnifierCenter;
    public /* synthetic */ Function1 $platformMagnifier;

    /* JADX WARN: Removed duplicated region for block: B:26:0x009f  */
    @Override // kotlin.jvm.functions.Function3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invoke(java.lang.Object r9, java.lang.Object r10, java.lang.Object r11) {
        /*
            r8 = this;
            androidx.compose.ui.Modifier r9 = (androidx.compose.ui.Modifier) r9
            androidx.compose.runtime.Composer r10 = (androidx.compose.runtime.Composer) r10
            java.lang.Number r11 = (java.lang.Number) r11
            r9 = 759876635(0x2d4acc1b, float:1.1527691E-11)
            boolean r9 = androidx.compose.animation.AnimatedVisibilityScope$animateEnterExit$2$$ExternalSyntheticOutline0.m(r11, r10, r9)
            if (r9 == 0) goto L14
            java.lang.String r9 = "androidx.compose.foundation.text.selection.animatedSelectionMagnifier.<anonymous> (SelectionMagnifier.kt:64)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r9)
        L14:
            kotlin.jvm.functions.Function0 r9 = r8.$magnifierCenter
            boolean r11 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r11 == 0) goto L21
            java.lang.String r11 = "androidx.compose.foundation.text.selection.rememberAnimatedMagnifierPosition (SelectionMagnifier.kt:73)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r11)
        L21:
            java.lang.Object r11 = r10.rememberedValue()
            androidx.compose.runtime.Composer$Companion r0 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r1 = r0.getEmpty()
            if (r11 != r1) goto L34
            androidx.compose.runtime.DerivedSnapshotState r11 = androidx.compose.runtime.SnapshotStateKt.derivedStateOf(r9)
            r10.updateRememberedValue(r11)
        L34:
            androidx.compose.runtime.State r11 = (androidx.compose.runtime.State) r11
            java.lang.Object r9 = r10.rememberedValue()
            java.lang.Object r1 = r0.getEmpty()
            if (r9 != r1) goto L60
            androidx.compose.animation.core.Animatable r2 = new androidx.compose.animation.core.Animatable
            java.lang.Object r9 = r11.getValue()
            androidx.compose.ui.geometry.Offset r9 = (androidx.compose.ui.geometry.Offset) r9
            long r3 = r9.packedValue
            androidx.compose.ui.geometry.Offset r3 = androidx.compose.ui.geometry.Offset.m379boximpl(r3)
            androidx.compose.animation.core.TwoWayConverterImpl r4 = androidx.compose.foundation.text.selection.SelectionMagnifierKt.UnspecifiedSafeOffsetVectorConverter
            long r5 = androidx.compose.foundation.text.selection.SelectionMagnifierKt.OffsetDisplacementThreshold
            androidx.compose.ui.geometry.Offset r5 = androidx.compose.ui.geometry.Offset.m379boximpl(r5)
            r6 = 0
            r7 = 8
            r2.<init>(r3, r4, r5, r6, r7)
            r10.updateRememberedValue(r2)
            r9 = r2
        L60:
            androidx.compose.animation.core.Animatable r9 = (androidx.compose.animation.core.Animatable) r9
            boolean r1 = r10.changedInstance(r9)
            java.lang.Object r2 = r10.rememberedValue()
            if (r1 != 0) goto L72
            java.lang.Object r1 = r0.getEmpty()
            if (r2 != r1) goto L7b
        L72:
            androidx.compose.foundation.text.selection.SelectionMagnifierKt$rememberAnimatedMagnifierPosition$1$1 r2 = new androidx.compose.foundation.text.selection.SelectionMagnifierKt$rememberAnimatedMagnifierPosition$1$1
            r1 = 0
            r2.<init>(r11, r9, r1)
            r10.updateRememberedValue(r2)
        L7b:
            kotlin.jvm.functions.Function2 r2 = (kotlin.jvm.functions.Function2) r2
            kotlin.Unit r11 = kotlin.Unit.INSTANCE
            androidx.compose.runtime.EffectsKt.LaunchedEffect(r10, r11, r2)
            androidx.compose.animation.core.AnimationState r9 = r9.internalState
            boolean r11 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r11 == 0) goto L8d
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L8d:
            kotlin.jvm.functions.Function1 r8 = r8.$platformMagnifier
            boolean r11 = r10.changed(r9)
            java.lang.Object r1 = r10.rememberedValue()
            if (r11 != 0) goto L9f
            java.lang.Object r11 = r0.getEmpty()
            if (r1 != r11) goto Lad
        L9f:
            androidx.compose.foundation.text.selection.SelectionMagnifierKt$animatedSelectionMagnifier$1$$ExternalSyntheticLambda0 r1 = new androidx.compose.foundation.text.selection.SelectionMagnifierKt$animatedSelectionMagnifier$1$$ExternalSyntheticLambda0
            r11 = 0
            r1.<init>(r11)
            r1.f$0 = r9
            java.lang.invoke.VarHandle.storeStoreFence()
            r10.updateRememberedValue(r1)
        Lad:
            kotlin.jvm.functions.Function0 r1 = (kotlin.jvm.functions.Function0) r1
            java.lang.Object r8 = r8.invoke(r1)
            androidx.compose.ui.Modifier r8 = (androidx.compose.ui.Modifier) r8
            boolean r9 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r9 == 0) goto Lbe
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        Lbe:
            r10.endReplaceGroup()
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.selection.SelectionMagnifierKt$animatedSelectionMagnifier$1.invoke(java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
    }
}
