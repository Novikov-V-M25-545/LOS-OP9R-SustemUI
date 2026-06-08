package com.android.systemui.screencapture.record.smallscreen.ui;

import com.android.systemui.statusbar.phone.ComponentSystemUIDialog;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class SmallScreenPostRecordingActivity$confirmDeletion$2$1 implements Function1 {
    public /* synthetic */ ComponentSystemUIDialog $dialog;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        this.$dialog.dismiss();
        return Unit.INSTANCE;
    }
}
