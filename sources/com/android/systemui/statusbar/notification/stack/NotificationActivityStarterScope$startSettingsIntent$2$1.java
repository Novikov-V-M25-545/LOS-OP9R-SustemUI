package com.android.systemui.statusbar.notification.stack;

import kotlin.Unit;
import kotlinx.coroutines.CancellableContinuationImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class NotificationActivityStarterScope$startSettingsIntent$2$1 implements Runnable {
    public /* synthetic */ CancellableContinuationImpl $k;

    @Override // java.lang.Runnable
    public final void run() {
        this.$k.resumeWith(Unit.INSTANCE);
    }
}
