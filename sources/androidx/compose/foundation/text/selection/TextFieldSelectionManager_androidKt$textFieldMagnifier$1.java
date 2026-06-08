package androidx.compose.foundation.text.selection;

import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class TextFieldSelectionManager_androidKt$textFieldMagnifier$1 implements Function3 {
    public /* synthetic */ TextFieldSelectionManager $manager;

    /* JADX WARN: Removed duplicated region for block: B:12:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0073  */
    @Override // kotlin.jvm.functions.Function3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invoke(java.lang.Object r6, java.lang.Object r7, java.lang.Object r8) {
        /*
            r5 = this;
            androidx.compose.ui.Modifier r6 = (androidx.compose.ui.Modifier) r6
            androidx.compose.runtime.Composer r7 = (androidx.compose.runtime.Composer) r7
            java.lang.Number r8 = (java.lang.Number) r8
            r8.intValue()
            androidx.compose.foundation.text.selection.TextFieldSelectionManager r5 = r5.$manager
            r8 = 1980580247(0x760d4197, float:7.162541E32)
            r7.startReplaceGroup(r8)
            boolean r8 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r8 == 0) goto L1c
            java.lang.String r8 = "androidx.compose.foundation.text.selection.textFieldMagnifier.<anonymous> (TextFieldSelectionManager.android.kt:57)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r8)
        L1c:
            androidx.compose.runtime.ProvidableCompositionLocal r8 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalDensity()
            java.lang.Object r8 = r7.consume(r8)
            androidx.compose.ui.unit.Density r8 = (androidx.compose.ui.unit.Density) r8
            java.lang.Object r0 = r7.rememberedValue()
            androidx.compose.runtime.Composer$Companion r1 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r2 = r1.getEmpty()
            if (r0 != r2) goto L3f
            r2 = 0
            androidx.compose.ui.unit.IntSize r0 = androidx.compose.ui.unit.IntSize.m760boximpl(r2)
            androidx.compose.runtime.ParcelableSnapshotMutableState r0 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r0)
            r7.updateRememberedValue(r0)
        L3f:
            androidx.compose.runtime.MutableState r0 = (androidx.compose.runtime.MutableState) r0
            boolean r2 = r7.changedInstance(r5)
            java.lang.Object r3 = r7.rememberedValue()
            r4 = 1
            if (r2 != 0) goto L52
            java.lang.Object r2 = r1.getEmpty()
            if (r3 != r2) goto L61
        L52:
            androidx.compose.foundation.text.selection.TextFieldSelectionManager_androidKt$$ExternalSyntheticLambda5 r3 = new androidx.compose.foundation.text.selection.TextFieldSelectionManager_androidKt$$ExternalSyntheticLambda5
            r3.<init>(r4)
            r3.f$0 = r5
            r3.f$1 = r0
            java.lang.invoke.VarHandle.storeStoreFence()
            r7.updateRememberedValue(r3)
        L61:
            kotlin.jvm.functions.Function0 r3 = (kotlin.jvm.functions.Function0) r3
            boolean r5 = r7.changed(r8)
            java.lang.Object r2 = r7.rememberedValue()
            if (r5 != 0) goto L73
            java.lang.Object r5 = r1.getEmpty()
            if (r2 != r5) goto L82
        L73:
            androidx.compose.foundation.text.selection.TextFieldSelectionManager_androidKt$$ExternalSyntheticLambda6 r2 = new androidx.compose.foundation.text.selection.TextFieldSelectionManager_androidKt$$ExternalSyntheticLambda6
            r2.<init>(r4)
            r2.f$0 = r8
            r2.f$1 = r0
            java.lang.invoke.VarHandle.storeStoreFence()
            r7.updateRememberedValue(r2)
        L82:
            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2
            androidx.compose.animation.core.AnimationVector2D r5 = androidx.compose.foundation.text.selection.SelectionMagnifierKt.UnspecifiedAnimationVector2D
            androidx.compose.foundation.text.selection.SelectionMagnifierKt$animatedSelectionMagnifier$1 r5 = new androidx.compose.foundation.text.selection.SelectionMagnifierKt$animatedSelectionMagnifier$1
            r5.<init>()
            r5.$magnifierCenter = r3
            r5.$platformMagnifier = r2
            java.lang.invoke.VarHandle.storeStoreFence()
            kotlin.jvm.functions.Function1 r8 = androidx.compose.ui.platform.InspectableValueKt.NoInspectorInfo
            androidx.compose.ui.Modifier r5 = androidx.compose.ui.ComposedModifierKt.composed(r6, r5)
            boolean r6 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r6 == 0) goto La1
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        La1:
            r7.endReplaceGroup()
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.selection.TextFieldSelectionManager_androidKt$textFieldMagnifier$1.invoke(java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
    }
}
