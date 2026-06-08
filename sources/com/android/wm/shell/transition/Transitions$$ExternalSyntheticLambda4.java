package com.android.wm.shell.transition;

import android.os.IBinder;
import com.android.wm.shell.transition.Transitions;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class Transitions$$ExternalSyntheticLambda4 implements Runnable {
    public /* synthetic */ Transitions f$0;
    public /* synthetic */ IBinder f$1;
    public /* synthetic */ int f$2;
    public /* synthetic */ Transitions.ActiveTransition f$3;

    @Override // java.lang.Runnable
    public final void run() {
        this.f$0.finishForSync(this.f$1, this.f$2, this.f$3);
    }
}
