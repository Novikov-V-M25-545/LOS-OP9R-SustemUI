package com.android.systemui.statusbar.policy;

import com.android.systemui.statusbar.policy.Clock;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class Clock$2$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        Object obj = this.f$0;
        switch (i) {
            case 0:
                ((Clock.AnonymousClass2) obj).this$0.updateClock(true);
                break;
            default:
                ((Clock.AnonymousClass3) obj).this$0.updateClock(false);
                break;
        }
    }
}
