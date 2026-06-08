package com.android.systemui.screencapture.record.smallscreen.ui.compose;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import com.android.systemui.screencapture.common.ui.viewmodel.DrawableLoaderViewModel;
import com.android.systemui.screencapture.record.smallscreen.ui.viewmodel.RecordDetailsTargetViewModel;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class RecordDetailsSettingsKt$$ExternalSyntheticLambda3 implements Function3 {
    public /* synthetic */ RecordDetailsTargetViewModel f$0;
    public /* synthetic */ DrawableLoaderViewModel f$1;
    public /* synthetic */ Function0 f$2;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        RecordDetailsTargetViewModel recordDetailsTargetViewModel = this.f$0;
        DrawableLoaderViewModel drawableLoaderViewModel = this.f$1;
        Function0 function0 = this.f$2;
        Composer composer = (Composer) obj2;
        ((Integer) obj3).getClass();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart("com.android.systemui.screencapture.record.smallscreen.ui.compose.RecordDetailsSettings.<anonymous>.<anonymous>.<anonymous> (RecordDetailsSettings.kt:82)");
        }
        Result result = (Result) recordDetailsTargetViewModel.selectedAppName$delegate.getValue();
        String string = null;
        if (result != null) {
            Object objM2650unboximpl = result.m2650unboximpl();
            if (objM2650unboximpl instanceof Result.Failure) {
                objM2650unboximpl = null;
            }
            CharSequence charSequence = (CharSequence) objM2650unboximpl;
            if (charSequence != null) {
                string = charSequence.toString();
            }
        }
        RecordDetailsSettingsKt.AppSelectorButton(string, drawableLoaderViewModel, function0, null, composer, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }
}
