package com.android.systemui.shared.condition;

import android.util.ArraySet;
import android.util.Log;
import com.android.systemui.log.table.TableLogBuffer;
import com.android.systemui.log.table.TableLogBufferImpl;
import com.android.systemui.shared.condition.Monitor;
import java.lang.invoke.VarHandle;
import java.util.Set;
import java.util.stream.Stream;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class Monitor$$ExternalSyntheticLambda2 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ Monitor$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                Monitor monitor = (Monitor) this.f$0;
                Monitor.Subscription.Token token = (Monitor.Subscription.Token) this.f$1;
                if (Log.isLoggable("Monitor", 3)) {
                    Log.d("Monitor", "removing subscription");
                }
                if (!monitor.mSubscriptions.containsKey(token)) {
                    Log.e("Monitor", "subscription not present:" + token);
                    break;
                } else {
                    Monitor.SubscriptionState subscriptionState = (Monitor.SubscriptionState) monitor.mSubscriptions.remove(token);
                    Set set = subscriptionState.mSubscription.mConditions;
                    Monitor$$ExternalSyntheticLambda1 monitor$$ExternalSyntheticLambda1 = new Monitor$$ExternalSyntheticLambda1(1);
                    monitor$$ExternalSyntheticLambda1.f$0 = monitor;
                    monitor$$ExternalSyntheticLambda1.f$1 = token;
                    VarHandle.storeStoreFence();
                    set.forEach(monitor$$ExternalSyntheticLambda1);
                    if (subscriptionState.mActive) {
                        subscriptionState.mActive = false;
                        Monitor.Callback callback = subscriptionState.mSubscription.mCallback;
                    }
                    Monitor.Subscription.Token token2 = subscriptionState.mNestedSubscriptionToken;
                    if (token2 != null) {
                        monitor.removeSubscription(token2);
                        subscriptionState.mNestedSubscriptionToken = null;
                        break;
                    }
                }
                break;
            default:
                Monitor.AnonymousClass1 anonymousClass1 = (Monitor.AnonymousClass1) this.f$0;
                Condition condition = (Condition) this.f$1;
                Monitor monitor2 = anonymousClass1.this$0;
                TableLogBuffer tableLogBuffer = monitor2.mLogBuffer;
                if (tableLogBuffer != null) {
                    ((TableLogBufferImpl) tableLogBuffer).logChange("", condition.mTag, Boolean.TRUE.equals(condition._isConditionMet) ? "True" : "False", false);
                }
                ArraySet arraySet = (ArraySet) monitor2.mConditions.get(condition);
                if (arraySet != null) {
                    Stream stream = arraySet.stream();
                    Monitor$$ExternalSyntheticLambda3 monitor$$ExternalSyntheticLambda3 = new Monitor$$ExternalSyntheticLambda3();
                    monitor$$ExternalSyntheticLambda3.f$0 = monitor2;
                    VarHandle.storeStoreFence();
                    stream.forEach(monitor$$ExternalSyntheticLambda3);
                    break;
                }
                break;
        }
    }
}
