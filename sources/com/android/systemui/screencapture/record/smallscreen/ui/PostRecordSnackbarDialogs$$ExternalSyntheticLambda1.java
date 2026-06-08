package com.android.systemui.screencapture.record.smallscreen.ui;

import android.net.Uri;
import java.io.File;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class PostRecordSnackbarDialogs$$ExternalSyntheticLambda1 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Function0 function0;
        int i = this.$r8$classId;
        Object obj = this.f$0;
        switch (i) {
            case 0:
                String path = ((Uri) obj).getPath();
                File file = path != null ? new File(path) : null;
                if (file != null && file.exists()) {
                    file.delete();
                }
                break;
            default:
                ActionHandler actionHandler = (ActionHandler) obj;
                if (actionHandler.notified.compareAndSet(false, true) && (function0 = actionHandler.onDismissed) != null) {
                    function0.invoke();
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
