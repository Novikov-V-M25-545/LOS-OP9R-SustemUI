package com.android.systemui.communal.util;

import android.view.MotionEvent;
import com.android.systemui.power.domain.interactor.PowerInteractor;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class UserTouchActivityNotifier {
    public Long lastNotification;
    public PowerInteractor powerInteractor;
    public CoroutineScope scope;

    /* JADX INFO: renamed from: com.android.systemui.communal.util.UserTouchActivityNotifier$notifyActivity$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        int label;

        public AnonymousClass2(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return UserTouchActivityNotifier.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            AnonymousClass2 anonymousClass2 = (AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2);
            Unit unit = Unit.INSTANCE;
            anonymousClass2.invokeSuspend(unit);
            return unit;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            PowerInteractor.onUserTouch$default(UserTouchActivityNotifier.this.powerInteractor);
            return Unit.INSTANCE;
        }
    }

    public final void notifyActivity(MotionEvent motionEvent) {
        Long l;
        int action = motionEvent.getAction();
        if (action != 0 && action != 1 && action != 3 && (l = this.lastNotification) != null) {
            if (motionEvent.getEventTime() - l.longValue() < 100) {
                return;
            }
        }
        this.lastNotification = Long.valueOf(motionEvent.getEventTime());
        BuildersKt.launch$default(this.scope, null, null, new AnonymousClass2(null), 3);
    }
}
