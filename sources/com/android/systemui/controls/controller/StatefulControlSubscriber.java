package com.android.systemui.controls.controller;

import android.os.IBinder;
import android.service.controls.Control;
import android.service.controls.IControlsSubscriber;
import android.service.controls.IControlsSubscription;
import com.android.systemui.util.concurrency.DelayableExecutor;
import com.android.systemui.util.concurrency.ExecutorImpl;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class StatefulControlSubscriber extends IControlsSubscriber.Stub {
    public DelayableExecutor bgExecutor;
    public ControlsController controller;
    public ControlsProviderLifecycleManager provider;
    public long requestLimit;
    public IControlsSubscription subscription;
    public boolean subscriptionOpen;

    /* JADX INFO: renamed from: com.android.systemui.controls.controller.StatefulControlSubscriber$run$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ Object $f;
        public final /* synthetic */ int $r8$classId;

        public /* synthetic */ AnonymousClass1(int i) {
            this.$r8$classId = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            switch (this.$r8$classId) {
                case 0:
                    ((Function0) this.$f).invoke();
                    break;
                default:
                    StatefulControlSubscriber statefulControlSubscriber = (StatefulControlSubscriber) this.$f;
                    if (statefulControlSubscriber.subscriptionOpen) {
                        statefulControlSubscriber.subscriptionOpen = false;
                        IControlsSubscription iControlsSubscription = statefulControlSubscriber.subscription;
                        if (iControlsSubscription != null) {
                            statefulControlSubscriber.provider.cancelSubscription(iControlsSubscription);
                        }
                        ((StatefulControlSubscriber) this.$f).subscription = null;
                    }
                    break;
            }
        }
    }

    public final void onComplete(IBinder iBinder) {
        StatefulControlSubscriber$$ExternalSyntheticLambda1 statefulControlSubscriber$$ExternalSyntheticLambda1 = new StatefulControlSubscriber$$ExternalSyntheticLambda1();
        statefulControlSubscriber$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        run(iBinder, statefulControlSubscriber$$ExternalSyntheticLambda1);
    }

    public final void onError(IBinder iBinder, String str) {
        StatefulControlSubscriber$$ExternalSyntheticLambda2 statefulControlSubscriber$$ExternalSyntheticLambda2 = new StatefulControlSubscriber$$ExternalSyntheticLambda2(0);
        statefulControlSubscriber$$ExternalSyntheticLambda2.f$0 = this;
        statefulControlSubscriber$$ExternalSyntheticLambda2.f$1 = str;
        VarHandle.storeStoreFence();
        run(iBinder, statefulControlSubscriber$$ExternalSyntheticLambda2);
    }

    public final void onNext(IBinder iBinder, Control control) {
        StatefulControlSubscriber$$ExternalSyntheticLambda0 statefulControlSubscriber$$ExternalSyntheticLambda0 = new StatefulControlSubscriber$$ExternalSyntheticLambda0();
        statefulControlSubscriber$$ExternalSyntheticLambda0.f$0 = this;
        statefulControlSubscriber$$ExternalSyntheticLambda0.f$1 = iBinder;
        statefulControlSubscriber$$ExternalSyntheticLambda0.f$2 = control;
        VarHandle.storeStoreFence();
        run(iBinder, statefulControlSubscriber$$ExternalSyntheticLambda0);
    }

    public final void onSubscribe(IBinder iBinder, IControlsSubscription iControlsSubscription) {
        StatefulControlSubscriber$$ExternalSyntheticLambda2 statefulControlSubscriber$$ExternalSyntheticLambda2 = new StatefulControlSubscriber$$ExternalSyntheticLambda2(1);
        statefulControlSubscriber$$ExternalSyntheticLambda2.f$0 = this;
        statefulControlSubscriber$$ExternalSyntheticLambda2.f$1 = iControlsSubscription;
        VarHandle.storeStoreFence();
        run(iBinder, statefulControlSubscriber$$ExternalSyntheticLambda2);
    }

    public final void run(IBinder iBinder, Function0 function0) {
        if (Intrinsics.areEqual(this.provider.token, iBinder)) {
            DelayableExecutor delayableExecutor = this.bgExecutor;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(0);
            anonymousClass1.$f = function0;
            VarHandle.storeStoreFence();
            ((ExecutorImpl) delayableExecutor).execute(anonymousClass1);
        }
    }
}
