package com.android.wm.shell.pip2.phone;

import android.os.Bundle;
import com.android.wm.shell.pip2.phone.PipTransitionState;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class PipTransitionState$$ExternalSyntheticLambda0 implements Consumer {
    public /* synthetic */ int f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ Bundle f$2;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        ((PipTransitionState.PipTransitionStateChangedListener) obj).onPipTransitionStateChanged(this.f$0, this.f$1, this.f$2);
    }
}
