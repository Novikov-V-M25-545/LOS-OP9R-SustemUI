package com.android.systemui.dagger;

import com.android.systemui.log.table.TableLogBuffer;
import com.android.systemui.process.condition.SystemProcessCondition;
import com.android.systemui.shared.condition.Monitor;
import dagger.internal.Provider;
import java.lang.invoke.VarHandle;
import java.util.Collections;
import java.util.HashMap;
import java.util.Set;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class SystemUIModule_ProvideSystemUserMonitorFactory implements Provider {
    public static Monitor provideSystemUserMonitor(Executor executor, SystemProcessCondition systemProcessCondition, TableLogBuffer tableLogBuffer) {
        Set setSingleton = Collections.singleton(systemProcessCondition);
        Monitor monitor = new Monitor();
        monitor.mConditions = new HashMap();
        monitor.mSubscriptions = new HashMap();
        Monitor.AnonymousClass1 anonymousClass1 = new Monitor.AnonymousClass1();
        anonymousClass1.this$0 = monitor;
        VarHandle.storeStoreFence();
        monitor.mConditionCallback = anonymousClass1;
        monitor.mExecutor = executor;
        monitor.mPreconditions = setSingleton;
        monitor.mLogBuffer = tableLogBuffer;
        VarHandle.storeStoreFence();
        return monitor;
    }
}
