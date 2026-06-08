package com.android.wm.shell.pip2.phone;

import android.graphics.Rect;
import com.android.wm.shell.ShellTaskOrganizer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class PipTaskListener$$ExternalSyntheticLambda1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ PipTaskListener f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ PipTaskListener$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                PipTaskListener pipTaskListener = this.f$0;
                ShellTaskOrganizer shellTaskOrganizer = (ShellTaskOrganizer) this.f$1;
                pipTaskListener.getClass();
                shellTaskOrganizer.addListenerForType(pipTaskListener, -4);
                break;
            default:
                PipTaskListener pipTaskListener2 = this.f$0;
                pipTaskListener2.mPipScheduler.scheduleFinishPipBoundsChange((Rect) this.f$1);
                break;
        }
    }
}
