package com.android.systemui.shared.condition;

import android.util.Log;
import com.android.settingslib.mobile.MobileStatusTracker$MobileTelephonyCallback$$ExternalSyntheticOutline0;
import com.android.systemui.shared.condition.Monitor;
import java.lang.invoke.VarHandle;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.StandaloneCoroutine;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class Condition {
    public Boolean _isConditionMet;
    public final CoroutineScope _scope;
    public final List callbacks;
    public StandaloneCoroutine currentJob;
    public final String mTag;
    public boolean started;

    public Condition(CoroutineScope coroutineScope) {
        Boolean bool = Boolean.FALSE;
        this._scope = coroutineScope;
        this._isConditionMet = bool;
        this.mTag = getClass().getSimpleName();
        this.callbacks = new ArrayList();
    }

    public abstract void start();

    public abstract void stop();

    public final void updateCondition(boolean z) {
        if (this._isConditionMet.equals(Boolean.valueOf(z))) {
            return;
        }
        String str = this.mTag;
        if (Log.isLoggable(str, 3)) {
            MobileStatusTracker$MobileTelephonyCallback$$ExternalSyntheticOutline0.m("updating condition to ", str, z);
        }
        this._isConditionMet = Boolean.valueOf(z);
        Iterator it = this.callbacks.iterator();
        while (it.hasNext()) {
            Monitor.AnonymousClass1 anonymousClass1 = (Monitor.AnonymousClass1) ((WeakReference) it.next()).get();
            if (anonymousClass1 == null) {
                it.remove();
            } else {
                Executor executor = anonymousClass1.this$0.mExecutor;
                Monitor$$ExternalSyntheticLambda2 monitor$$ExternalSyntheticLambda2 = new Monitor$$ExternalSyntheticLambda2(1);
                monitor$$ExternalSyntheticLambda2.f$0 = anonymousClass1;
                monitor$$ExternalSyntheticLambda2.f$1 = this;
                VarHandle.storeStoreFence();
                executor.execute(monitor$$ExternalSyntheticLambda2);
            }
        }
    }
}
