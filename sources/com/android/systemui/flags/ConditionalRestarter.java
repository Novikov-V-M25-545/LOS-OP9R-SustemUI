package com.android.systemui.flags;

import android.util.Log;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import java.util.Set;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ConditionalRestarter {
    public CoroutineScope applicationScope;
    public CoroutineContext backgroundDispatcher;
    public Set conditions;
    public String pendingReason;
    public SystemExitRestarter systemExitRestarter;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public interface Condition {
        Flow getCanRestartNow();
    }

    public final void restartSystemUI(String str) {
        Log.d("SysUIFlags", "SystemUI Restart requested. Restarting when idle.");
        if (str.length() == 0) {
            str = this.pendingReason;
        }
        this.pendingReason = str;
        CoroutineTracingKt.launchTraced$default(this.applicationScope, null, this.backgroundDispatcher, null, new ConditionalRestarter$scheduleRestart$1(this, null), 5);
    }
}
