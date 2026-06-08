package com.android.systemui.settings;

import android.os.Trace;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.settings.UserTrackerImpl$handleUserSwitchingCoroutines$2;
import java.lang.invoke.VarHandle;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class UserTrackerImpl$handleUserSwitchComplete$$inlined$notifySubscribers$1 implements Runnable {
    public /* synthetic */ UserTracker.Callback $callback;
    public /* synthetic */ int $newUserId$inlined;
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object this$0;

    public /* synthetic */ UserTrackerImpl$handleUserSwitchComplete$$inlined$notifySubscribers$1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        String str = null;
        int i = 1;
        switch (this.$r8$classId) {
            case 0:
                UserTracker.Callback callback = this.$callback;
                if (Trace.isTagEnabled(4096L)) {
                    str = "UserTrackerImpl::" + callback;
                }
                z = str != null;
                if (z) {
                    str.getClass();
                    Trace.traceBegin(4096L, str);
                }
                try {
                    callback.onUserChanged(this.$newUserId$inlined, ((UserTrackerImpl) this.this$0).getUserContext());
                    callback.onProfilesChanged(((UserTrackerImpl) this.this$0).getUserProfiles());
                    if (z) {
                        Trace.traceEnd(4096L);
                        return;
                    }
                    return;
                } finally {
                    if (z) {
                        Trace.traceEnd(4096L);
                    }
                }
            default:
                UserTracker.Callback callback2 = this.$callback;
                CountDownLatch countDownLatch = (CountDownLatch) this.this$0;
                if (Trace.isTagEnabled(4096L)) {
                    str = "UserTrackerImpl::" + callback2;
                }
                z = str != null;
                if (z) {
                    str.getClass();
                    Trace.traceBegin(4096L, str);
                }
                try {
                    UserTrackerImpl$handleUserSwitchingCoroutines$2.AnonymousClass2.AnonymousClass1 anonymousClass1 = new UserTrackerImpl$handleUserSwitchingCoroutines$2.AnonymousClass2.AnonymousClass1(i);
                    anonymousClass1.$mutex = countDownLatch;
                    VarHandle.storeStoreFence();
                    callback2.onBeforeUserSwitching(this.$newUserId$inlined, anonymousClass1);
                    if (z) {
                        return;
                    } else {
                        return;
                    }
                } finally {
                    if (z) {
                        Trace.traceEnd(4096L);
                    }
                }
        }
    }
}
