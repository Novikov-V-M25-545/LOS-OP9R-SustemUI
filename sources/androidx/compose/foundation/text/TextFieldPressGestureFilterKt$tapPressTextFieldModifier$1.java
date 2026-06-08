package androidx.compose.foundation.text;

import androidx.compose.foundation.interaction.MutableInteractionSource;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class TextFieldPressGestureFilterKt$tapPressTextFieldModifier$1 implements Function3 {
    public /* synthetic */ MutableInteractionSource $interactionSource;
    public /* synthetic */ Function1 $onTap;

    /* JADX WARN: Removed duplicated region for block: B:15:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x008d  */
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
            androidx.compose.foundation.interaction.MutableInteractionSource r6 = r5.$interactionSource
            r8 = -102778667(0xfffffffff9dfb8d5, float:-1.4520388E35)
            r7.startReplaceGroup(r8)
            boolean r8 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r8 == 0) goto L1c
            java.lang.String r8 = "androidx.compose.foundation.text.tapPressTextFieldModifier.<anonymous> (TextFieldPressGestureFilter.kt:40)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r8)
        L1c:
            java.lang.Object r8 = r7.rememberedValue()
            androidx.compose.runtime.Composer$Companion r0 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r1 = r0.getEmpty()
            if (r8 != r1) goto L31
            kotlin.coroutines.EmptyCoroutineContext r8 = kotlin.coroutines.EmptyCoroutineContext.INSTANCE
            kotlinx.coroutines.CoroutineScope r8 = androidx.compose.runtime.EffectsKt.createCompositionCoroutineScope(r8, r7)
            r7.updateRememberedValue(r8)
        L31:
            kotlinx.coroutines.CoroutineScope r8 = (kotlinx.coroutines.CoroutineScope) r8
            java.lang.Object r1 = r7.rememberedValue()
            java.lang.Object r2 = r0.getEmpty()
            if (r1 != r2) goto L45
            r1 = 0
            androidx.compose.runtime.ParcelableSnapshotMutableState r1 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r1)
            r7.updateRememberedValue(r1)
        L45:
            androidx.compose.runtime.MutableState r1 = (androidx.compose.runtime.MutableState) r1
            kotlin.jvm.functions.Function1 r5 = r5.$onTap
            androidx.compose.runtime.MutableState r5 = androidx.compose.runtime.SnapshotStateKt.rememberUpdatedState(r5, r7)
            boolean r2 = r7.changed(r6)
            java.lang.Object r3 = r7.rememberedValue()
            if (r2 != 0) goto L5d
            java.lang.Object r2 = r0.getEmpty()
            if (r3 != r2) goto L6c
        L5d:
            androidx.compose.foundation.text.TextFieldPressGestureFilterKt$tapPressTextFieldModifier$1$$ExternalSyntheticLambda0 r3 = new androidx.compose.foundation.text.TextFieldPressGestureFilterKt$tapPressTextFieldModifier$1$$ExternalSyntheticLambda0
            r3.<init>()
            r3.f$0 = r1
            r3.f$1 = r6
            java.lang.invoke.VarHandle.storeStoreFence()
            r7.updateRememberedValue(r3)
        L6c:
            kotlin.jvm.functions.Function1 r3 = (kotlin.jvm.functions.Function1) r3
            androidx.compose.runtime.EffectsKt.DisposableEffect(r6, r3, r7)
            androidx.compose.ui.Modifier$Companion r2 = androidx.compose.ui.Modifier.Companion
            boolean r3 = r7.changedInstance(r8)
            boolean r4 = r7.changed(r6)
            r3 = r3 | r4
            boolean r4 = r7.changed(r5)
            r3 = r3 | r4
            java.lang.Object r4 = r7.rememberedValue()
            if (r3 != 0) goto L8d
            java.lang.Object r0 = r0.getEmpty()
            if (r4 != r0) goto La0
        L8d:
            androidx.compose.foundation.text.TextFieldPressGestureFilterKt$tapPressTextFieldModifier$1$2$1 r4 = new androidx.compose.foundation.text.TextFieldPressGestureFilterKt$tapPressTextFieldModifier$1$2$1
            r4.<init>()
            r4.$scope = r8
            r4.$pressedInteraction = r1
            r4.$interactionSource = r6
            r4.$onTapState = r5
            java.lang.invoke.VarHandle.storeStoreFence()
            r7.updateRememberedValue(r4)
        La0:
            androidx.compose.ui.input.pointer.PointerInputEventHandler r4 = (androidx.compose.ui.input.pointer.PointerInputEventHandler) r4
            androidx.compose.ui.Modifier r5 = androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt.pointerInput(r2, r6, r4)
            boolean r6 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r6 == 0) goto Laf
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        Laf:
            r7.endReplaceGroup()
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.TextFieldPressGestureFilterKt$tapPressTextFieldModifier$1.invoke(java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
    }
}
