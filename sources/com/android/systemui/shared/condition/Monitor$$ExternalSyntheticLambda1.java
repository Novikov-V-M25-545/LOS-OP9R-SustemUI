package com.android.systemui.shared.condition;

import android.util.ArraySet;
import android.util.Log;
import com.android.systemui.shared.condition.Monitor;
import java.lang.invoke.VarHandle;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.function.Consumer;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.StandaloneCoroutine;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class Monitor$$ExternalSyntheticLambda1 implements Consumer {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Monitor f$0;
    public /* synthetic */ Monitor.Subscription.Token f$1;

    public /* synthetic */ Monitor$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                Monitor monitor = this.f$0;
                Monitor.Subscription.Token token = this.f$1;
                Condition condition = (Condition) obj;
                if (!monitor.mConditions.containsKey(condition)) {
                    monitor.mConditions.put(condition, new ArraySet());
                    Monitor.AnonymousClass1 anonymousClass1 = monitor.mConditionCallback;
                    if (Log.isLoggable(condition.mTag, 3)) {
                        Log.d(condition.mTag, "adding callback");
                    }
                    condition.callbacks.add(new WeakReference(anonymousClass1));
                    int i = 1;
                    if (condition.started) {
                        Executor executor = anonymousClass1.this$0.mExecutor;
                        Monitor$$ExternalSyntheticLambda2 monitor$$ExternalSyntheticLambda2 = new Monitor$$ExternalSyntheticLambda2(i);
                        monitor$$ExternalSyntheticLambda2.f$0 = anonymousClass1;
                        monitor$$ExternalSyntheticLambda2.f$1 = condition;
                        VarHandle.storeStoreFence();
                        executor.execute(monitor$$ExternalSyntheticLambda2);
                    } else {
                        condition.currentJob = BuildersKt.launch$default(condition._scope, null, null, new Condition$addCallback$1(condition, null), 3);
                        condition.started = true;
                    }
                }
                ((ArraySet) monitor.mConditions.get(condition)).add(token);
                break;
            default:
                Monitor monitor2 = this.f$0;
                Monitor.Subscription.Token token2 = this.f$1;
                Condition condition2 = (Condition) obj;
                if (!monitor2.mConditions.containsKey(condition2)) {
                    Log.e("Monitor", "condition not present:" + condition2);
                } else {
                    Set set = (Set) monitor2.mConditions.get(condition2);
                    set.remove(token2);
                    if (set.isEmpty()) {
                        Monitor.AnonymousClass1 anonymousClass12 = monitor2.mConditionCallback;
                        if (Log.isLoggable(condition2.mTag, 3)) {
                            Log.d(condition2.mTag, "removing callback");
                        }
                        Iterator it = condition2.callbacks.iterator();
                        while (it.hasNext()) {
                            Monitor.AnonymousClass1 anonymousClass13 = (Monitor.AnonymousClass1) ((WeakReference) it.next()).get();
                            if (anonymousClass13 == null || anonymousClass13 == anonymousClass12) {
                                it.remove();
                            }
                        }
                        if (condition2.callbacks.isEmpty() && condition2.started) {
                            condition2.stop();
                            StandaloneCoroutine standaloneCoroutine = condition2.currentJob;
                            if (standaloneCoroutine != null) {
                                standaloneCoroutine.cancel(null);
                            }
                            condition2.currentJob = null;
                            condition2.started = false;
                        }
                        monitor2.mConditions.remove(condition2);
                    }
                }
                break;
        }
    }
}
