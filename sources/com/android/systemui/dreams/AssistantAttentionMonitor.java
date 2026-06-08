package com.android.systemui.dreams;

import android.util.ArraySet;
import android.util.Log;
import com.android.systemui.CoreStartable;
import com.android.systemui.dreams.callbacks.AssistantAttentionCallback;
import com.android.systemui.dreams.conditions.AssistantAttentionCondition;
import com.android.systemui.shared.condition.Monitor;
import java.lang.invoke.VarHandle;
import java.util.Collections;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class AssistantAttentionMonitor implements CoreStartable {
    public final AssistantAttentionCondition mAssistantAttentionCondition;
    public final AssistantAttentionCallback mCallback;
    public final Monitor mConditionMonitor;

    public AssistantAttentionMonitor(Monitor monitor, AssistantAttentionCondition assistantAttentionCondition, AssistantAttentionCallback assistantAttentionCallback) {
        this.mConditionMonitor = monitor;
        this.mAssistantAttentionCondition = assistantAttentionCondition;
        this.mCallback = assistantAttentionCallback;
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        if (Log.isLoggable("AssistAttentionMonitor", 3)) {
            Log.d("AssistAttentionMonitor", "started");
        }
        ArraySet arraySet = new ArraySet();
        arraySet.add(this.mAssistantAttentionCondition);
        Monitor.Subscription subscription = new Monitor.Subscription();
        subscription.mConditions = Collections.unmodifiableSet(arraySet);
        subscription.mCallback = this.mCallback;
        subscription.mNestedSubscription = null;
        VarHandle.storeStoreFence();
        Monitor monitor = this.mConditionMonitor;
        monitor.addSubscription(subscription, monitor.mPreconditions);
    }
}
