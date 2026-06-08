package com.android.systemui.screencapture.record.smallscreen.ui;

import androidx.compose.material3.SnackbarData;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import com.android.systemui.screencapture.record.smallscreen.ui.compose.PostRecordSnackbarKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class PostRecordSnackbarDialogs$$ExternalSyntheticLambda4 implements Function3 {
    public /* synthetic */ PostRecordSnackbarDialogs f$0;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        PostRecordSnackbarDialogs postRecordSnackbarDialogs = this.f$0;
        SnackbarData snackbarData = (SnackbarData) obj;
        Composer composer = (Composer) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        if ((iIntValue & 6) == 0) {
            iIntValue |= composer.changed(snackbarData) ? 4 : 2;
        }
        if (composer.shouldExecute((iIntValue & 19) != 18, iIntValue & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.screencapture.record.smallscreen.ui.PostRecordSnackbarDialogs.showSnackbar.<anonymous>.<anonymous>.<anonymous> (PostRecordSnackbarDialogs.kt:109)");
            }
            PostRecordSnackbarKt.PostRecordSnackbar(postRecordSnackbarDialogs.drawableViewModel, snackbarData, null, composer, (iIntValue << 3) & 112);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
