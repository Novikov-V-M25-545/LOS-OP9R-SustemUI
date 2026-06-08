package com.android.systemui.shared.condition;

import android.util.Log;
import com.android.systemui.shared.condition.Monitor;
import java.lang.invoke.VarHandle;
import java.util.Set;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class Monitor$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ Monitor f$0;
    public /* synthetic */ Monitor.Subscription.Token f$1;
    public /* synthetic */ Monitor.SubscriptionState f$2;
    public /* synthetic */ Monitor.Subscription f$3;

    @Override // java.lang.Runnable
    public final void run() {
        Monitor monitor = this.f$0;
        Monitor.Subscription.Token token = this.f$1;
        Monitor.SubscriptionState subscriptionState = this.f$2;
        Monitor.Subscription subscription = this.f$3;
        if (Log.isLoggable("Monitor", 3)) {
            Log.d("Monitor", "adding subscription");
        }
        monitor.mSubscriptions.put(token, subscriptionState);
        Set set = subscription.mConditions;
        Monitor$$ExternalSyntheticLambda1 monitor$$ExternalSyntheticLambda1 = new Monitor$$ExternalSyntheticLambda1(0);
        monitor$$ExternalSyntheticLambda1.f$0 = monitor;
        monitor$$ExternalSyntheticLambda1.f$1 = token;
        VarHandle.storeStoreFence();
        set.forEach(monitor$$ExternalSyntheticLambda1);
        if (!subscriptionState.mActive) {
            subscriptionState.mActive = true;
            Monitor.Callback callback = subscriptionState.mSubscription.mCallback;
        }
        subscriptionState.update(monitor);
    }
}
