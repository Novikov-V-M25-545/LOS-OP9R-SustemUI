package com.android.systemui.shared.condition;

import android.util.ArraySet;
import com.android.systemui.log.table.TableLogBuffer;
import java.lang.invoke.VarHandle;
import java.util.Collections;
import java.util.HashMap;
import java.util.Set;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class Monitor {
    public AnonymousClass1 mConditionCallback;
    public HashMap mConditions;
    public Executor mExecutor;
    public TableLogBuffer mLogBuffer;
    public Set mPreconditions;
    public HashMap mSubscriptions;

    /* JADX INFO: renamed from: com.android.systemui.shared.condition.Monitor$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 {
        public /* synthetic */ Monitor this$0;
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public interface Callback {
        void onConditionsChanged(boolean z);
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Subscription {
        public Callback mCallback;
        public Set mConditions;
        public Subscription mNestedSubscription;

        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class Token {
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class SubscriptionState {
        public boolean mActive;
        public Boolean mAllConditionsMet;
        public Subscription.Token mNestedSubscriptionToken;
        public Subscription mSubscription;

        /* JADX WARN: Removed duplicated region for block: B:4:0x000d  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final void update(com.android.systemui.shared.condition.Monitor r11) {
            /*
                Method dump skipped, instruction units count: 208
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.shared.condition.Monitor.SubscriptionState.update(com.android.systemui.shared.condition.Monitor):void");
        }
    }

    public final Subscription.Token addSubscription(Subscription subscription, Set set) {
        if (set != null) {
            ArraySet arraySet = new ArraySet();
            arraySet.addAll(set);
            Subscription subscription2 = new Subscription();
            subscription2.mConditions = Collections.unmodifiableSet(arraySet);
            subscription2.mCallback = null;
            subscription2.mNestedSubscription = subscription;
            VarHandle.storeStoreFence();
            subscription = subscription2;
        }
        Subscription.Token token = new Subscription.Token();
        SubscriptionState subscriptionState = new SubscriptionState();
        subscriptionState.mSubscription = subscription;
        VarHandle.storeStoreFence();
        Executor executor = this.mExecutor;
        Monitor$$ExternalSyntheticLambda0 monitor$$ExternalSyntheticLambda0 = new Monitor$$ExternalSyntheticLambda0();
        monitor$$ExternalSyntheticLambda0.f$0 = this;
        monitor$$ExternalSyntheticLambda0.f$1 = token;
        monitor$$ExternalSyntheticLambda0.f$2 = subscriptionState;
        monitor$$ExternalSyntheticLambda0.f$3 = subscription;
        VarHandle.storeStoreFence();
        executor.execute(monitor$$ExternalSyntheticLambda0);
        return token;
    }

    public final void removeSubscription(Subscription.Token token) {
        Executor executor = this.mExecutor;
        Monitor$$ExternalSyntheticLambda2 monitor$$ExternalSyntheticLambda2 = new Monitor$$ExternalSyntheticLambda2(0);
        monitor$$ExternalSyntheticLambda2.f$0 = this;
        monitor$$ExternalSyntheticLambda2.f$1 = token;
        VarHandle.storeStoreFence();
        executor.execute(monitor$$ExternalSyntheticLambda2);
    }
}
