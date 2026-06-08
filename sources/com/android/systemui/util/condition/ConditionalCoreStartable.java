package com.android.systemui.util.condition;

import android.util.ArraySet;
import com.android.systemui.CoreStartable;
import com.android.systemui.shared.condition.Monitor;
import java.lang.invoke.VarHandle;
import java.util.Collections;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ConditionalCoreStartable implements CoreStartable {
    public Monitor.Subscription.Token mBootCompletedToken;
    public final Monitor mMonitor;
    public Monitor.Subscription.Token mStartToken;

    public ConditionalCoreStartable(Monitor monitor) {
        this.mMonitor = monitor;
    }

    @Override // com.android.systemui.CoreStartable
    public final void onBootCompleted() {
        ConditionalCoreStartable$$ExternalSyntheticLambda0 conditionalCoreStartable$$ExternalSyntheticLambda0 = new ConditionalCoreStartable$$ExternalSyntheticLambda0(0);
        conditionalCoreStartable$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        ArraySet arraySet = new ArraySet();
        Monitor.Subscription subscription = new Monitor.Subscription();
        subscription.mConditions = Collections.unmodifiableSet(arraySet);
        subscription.mCallback = conditionalCoreStartable$$ExternalSyntheticLambda0;
        subscription.mNestedSubscription = null;
        VarHandle.storeStoreFence();
        Monitor monitor = this.mMonitor;
        this.mBootCompletedToken = monitor.addSubscription(subscription, monitor.mPreconditions);
    }

    public abstract void onStart();

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        ConditionalCoreStartable$$ExternalSyntheticLambda0 conditionalCoreStartable$$ExternalSyntheticLambda0 = new ConditionalCoreStartable$$ExternalSyntheticLambda0(1);
        conditionalCoreStartable$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        ArraySet arraySet = new ArraySet();
        Monitor.Subscription subscription = new Monitor.Subscription();
        subscription.mConditions = Collections.unmodifiableSet(arraySet);
        subscription.mCallback = conditionalCoreStartable$$ExternalSyntheticLambda0;
        subscription.mNestedSubscription = null;
        VarHandle.storeStoreFence();
        Monitor monitor = this.mMonitor;
        this.mStartToken = monitor.addSubscription(subscription, monitor.mPreconditions);
    }
}
