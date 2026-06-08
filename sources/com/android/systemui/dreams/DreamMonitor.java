package com.android.systemui.dreams;

import android.util.ArraySet;
import android.util.Log;
import com.android.systemui.dreams.callbacks.DreamStatusBarStateCallback;
import com.android.systemui.dreams.conditions.DreamCondition;
import com.android.systemui.flags.RestartDozeListener;
import com.android.systemui.flags.RestartDozeListener$maybeRestartSleep$1;
import com.android.systemui.shared.condition.Monitor;
import com.android.systemui.util.concurrency.DelayableExecutor;
import com.android.systemui.util.condition.ConditionalCoreStartable;
import java.lang.invoke.VarHandle;
import java.util.Collections;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DreamMonitor extends ConditionalCoreStartable {
    public final DreamStatusBarStateCallback mCallback;
    public final Monitor mConditionMonitor;
    public final DreamCondition mDreamCondition;
    public final RestartDozeListener mRestartDozeListener;

    public DreamMonitor(Monitor monitor, DreamCondition dreamCondition, DreamStatusBarStateCallback dreamStatusBarStateCallback, RestartDozeListener restartDozeListener) {
        super(monitor);
        this.mConditionMonitor = monitor;
        this.mDreamCondition = dreamCondition;
        this.mCallback = dreamStatusBarStateCallback;
        this.mRestartDozeListener = restartDozeListener;
    }

    @Override // com.android.systemui.util.condition.ConditionalCoreStartable
    public final void onStart() {
        if (Log.isLoggable("DreamMonitor", 3)) {
            Log.d("DreamMonitor", "started");
        }
        ArraySet arraySet = new ArraySet();
        arraySet.add(this.mDreamCondition);
        Monitor.Subscription subscription = new Monitor.Subscription();
        subscription.mConditions = Collections.unmodifiableSet(arraySet);
        subscription.mCallback = this.mCallback;
        subscription.mNestedSubscription = null;
        VarHandle.storeStoreFence();
        Monitor monitor = this.mConditionMonitor;
        monitor.addSubscription(subscription, monitor.mPreconditions);
        RestartDozeListener restartDozeListener = this.mRestartDozeListener;
        if (!restartDozeListener.inited) {
            restartDozeListener.inited = true;
            restartDozeListener.statusBarStateController.addCallback(restartDozeListener.listener);
        }
        DelayableExecutor delayableExecutor = restartDozeListener.bgExecutor;
        RestartDozeListener$maybeRestartSleep$1 restartDozeListener$maybeRestartSleep$1 = new RestartDozeListener$maybeRestartSleep$1();
        restartDozeListener$maybeRestartSleep$1.this$0 = restartDozeListener;
        VarHandle.storeStoreFence();
        delayableExecutor.executeDelayed(restartDozeListener$maybeRestartSleep$1, 1000L);
    }
}
