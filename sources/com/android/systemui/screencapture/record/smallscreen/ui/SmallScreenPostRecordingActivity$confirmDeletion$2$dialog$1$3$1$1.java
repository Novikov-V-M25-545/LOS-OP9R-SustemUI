package com.android.systemui.screencapture.record.smallscreen.ui;

import com.android.systemui.statusbar.phone.SystemUIDialog;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.CancellableContinuationImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class SmallScreenPostRecordingActivity$confirmDeletion$2$dialog$1$3$1$1 implements Function0 {
    public /* synthetic */ CancellableContinuationImpl $continuation;
    public /* synthetic */ SystemUIDialog $dialog;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        this.$continuation.resumeWith(Boolean.TRUE);
        this.$dialog.dismiss();
        return Unit.INSTANCE;
    }
}
