package com.android.systemui.statusbar.chips.mediaprojection.domain.model;

import android.content.DialogInterface;
import com.android.systemui.statusbar.chips.mediaprojection.domain.model.MediaProjectionStopDialogModel;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MediaProjectionStopDialogModel$Shown$createAndShowDialog$2 implements DialogInterface.OnDismissListener {
    public /* synthetic */ MediaProjectionStopDialogModel.Shown this$0;

    /* JADX WARN: Type inference failed for: r0v2, types: [kotlin.jvm.functions.Function0, kotlin.jvm.internal.FunctionReferenceImpl] */
    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        this.this$0.onDismissAction.invoke();
    }
}
