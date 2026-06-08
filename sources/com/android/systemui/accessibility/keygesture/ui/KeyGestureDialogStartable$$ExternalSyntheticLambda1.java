package com.android.systemui.accessibility.keygesture.ui;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import com.android.systemui.accessibility.keygesture.shared.model.KeyGestureConfirmInfo;
import com.android.systemui.accessibility.keygesture.ui.KeyGestureDialogStartable;
import com.android.systemui.dialog.ui.composable.AlertDialogContentKt;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class KeyGestureDialogStartable$$ExternalSyntheticLambda1 implements Function2 {
    public /* synthetic */ KeyGestureConfirmInfo f$0;
    public /* synthetic */ KeyGestureDialogStartable f$1;
    public /* synthetic */ KeyGestureDialogStartable.BaseDialogDelegate f$2;
    public /* synthetic */ SystemUIDialog f$3;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        KeyGestureConfirmInfo keyGestureConfirmInfo = this.f$0;
        KeyGestureDialogStartable keyGestureDialogStartable = this.f$1;
        KeyGestureDialogStartable.BaseDialogDelegate baseDialogDelegate = this.f$2;
        SystemUIDialog systemUIDialog = this.f$3;
        Composer composer = (Composer) obj;
        int iIntValue = ((Integer) obj2).intValue();
        if (composer.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.accessibility.keygesture.ui.KeyGestureDialogStartable.createDialog.<anonymous>.<anonymous> (KeyGestureDialogStartable.kt:227)");
            }
            KeyGestureDialogStartable$$ExternalSyntheticLambda2 keyGestureDialogStartable$$ExternalSyntheticLambda2 = new KeyGestureDialogStartable$$ExternalSyntheticLambda2();
            keyGestureDialogStartable$$ExternalSyntheticLambda2.f$0 = keyGestureConfirmInfo;
            VarHandle.storeStoreFence();
            ComposableLambda composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-1010088716, true, keyGestureDialogStartable$$ExternalSyntheticLambda2, composer, 54);
            KeyGestureDialogStartable$$ExternalSyntheticLambda3 keyGestureDialogStartable$$ExternalSyntheticLambda3 = new KeyGestureDialogStartable$$ExternalSyntheticLambda3(0);
            keyGestureDialogStartable$$ExternalSyntheticLambda3.f$0 = keyGestureDialogStartable;
            keyGestureDialogStartable$$ExternalSyntheticLambda3.f$1 = keyGestureConfirmInfo;
            VarHandle.storeStoreFence();
            ComposableLambda composableLambdaRememberComposableLambda2 = ComposableLambdaKt.rememberComposableLambda(561146067, true, keyGestureDialogStartable$$ExternalSyntheticLambda3, composer, 54);
            KeyGestureDialogStartable$$ExternalSyntheticLambda4 keyGestureDialogStartable$$ExternalSyntheticLambda4 = new KeyGestureDialogStartable$$ExternalSyntheticLambda4();
            keyGestureDialogStartable$$ExternalSyntheticLambda4.f$0 = baseDialogDelegate;
            keyGestureDialogStartable$$ExternalSyntheticLambda4.f$1 = keyGestureConfirmInfo;
            keyGestureDialogStartable$$ExternalSyntheticLambda4.f$2 = systemUIDialog;
            VarHandle.storeStoreFence();
            ComposableLambda composableLambdaRememberComposableLambda3 = ComposableLambdaKt.rememberComposableLambda(979883120, true, keyGestureDialogStartable$$ExternalSyntheticLambda4, composer, 54);
            KeyGestureDialogStartable$$ExternalSyntheticLambda3 keyGestureDialogStartable$$ExternalSyntheticLambda32 = new KeyGestureDialogStartable$$ExternalSyntheticLambda3(1);
            keyGestureDialogStartable$$ExternalSyntheticLambda32.f$0 = systemUIDialog;
            keyGestureDialogStartable$$ExternalSyntheticLambda32.f$1 = baseDialogDelegate;
            VarHandle.storeStoreFence();
            AlertDialogContentKt.m2287AlertDialogContentegy_3UM(composableLambdaRememberComposableLambda, composableLambdaRememberComposableLambda2, null, null, composableLambdaRememberComposableLambda3, ComposableLambdaKt.rememberComposableLambda(-1743849393, true, keyGestureDialogStartable$$ExternalSyntheticLambda32, composer, 54), null, 0.0f, composer, 221238, 204);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
