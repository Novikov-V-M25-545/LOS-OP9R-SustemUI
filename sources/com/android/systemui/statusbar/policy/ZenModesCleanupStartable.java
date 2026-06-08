package com.android.systemui.statusbar.policy;

import android.app.NotificationManager;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.CoreStartable;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ZenModesCleanupStartable implements CoreStartable {
    public final CoroutineScope applicationCoroutineScope;
    public final CoroutineContext bgContext;
    public final NotificationManager notificationManager;

    /* JADX INFO: renamed from: com.android.systemui.statusbar.policy.ZenModesCleanupStartable$start$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return ZenModesCleanupStartable.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            Unit unit = Unit.INSTANCE;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ZenModesCleanupStartable zenModesCleanupStartable = ZenModesCleanupStartable.this;
                this.label = 1;
                Object objWithContext = BuildersKt.withContext(zenModesCleanupStartable.bgContext, new ZenModesCleanupStartable$deleteObsoleteGamingModes$2(zenModesCleanupStartable, null), this);
                if (objWithContext != coroutineSingletons) {
                    objWithContext = unit;
                }
                if (objWithContext == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return unit;
        }
    }

    public ZenModesCleanupStartable(CoroutineScope coroutineScope, CoroutineContext coroutineContext, NotificationManager notificationManager) {
        this.applicationCoroutineScope = coroutineScope;
        this.bgContext = coroutineContext;
        this.notificationManager = notificationManager;
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        CoroutineTracingKt.launchTraced$default(this.applicationCoroutineScope, null, null, null, new AnonymousClass1(null), 7);
    }
}
