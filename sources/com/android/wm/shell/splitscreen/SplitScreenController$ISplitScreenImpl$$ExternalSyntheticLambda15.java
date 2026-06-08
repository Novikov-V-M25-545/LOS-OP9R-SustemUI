package com.android.wm.shell.splitscreen;

import android.os.Bundle;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class SplitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda15 implements Consumer {
    public /* synthetic */ int f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ Bundle f$2;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        ((SplitScreenController) obj).startTask(this.f$0, this.f$1, this.f$2, null);
    }
}
