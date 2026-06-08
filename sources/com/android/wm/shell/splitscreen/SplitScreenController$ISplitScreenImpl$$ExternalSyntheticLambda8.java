package com.android.wm.shell.splitscreen;

import android.os.Bundle;
import android.window.RemoteTransition;
import com.android.internal.logging.InstanceId;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class SplitScreenController$ISplitScreenImpl$$ExternalSyntheticLambda8 implements Consumer {
    public /* synthetic */ int f$0;
    public /* synthetic */ Bundle f$1;
    public /* synthetic */ int f$2;
    public /* synthetic */ Bundle f$3;
    public /* synthetic */ int f$4;
    public /* synthetic */ int f$5;
    public /* synthetic */ RemoteTransition f$6;
    public /* synthetic */ InstanceId f$7;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        ((SplitScreenController) obj).mStageCoordinator.startTasks(this.f$0, this.f$1, this.f$2, this.f$3, this.f$4, this.f$5, this.f$6, this.f$7);
    }
}
