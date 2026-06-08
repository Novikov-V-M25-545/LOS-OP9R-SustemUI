package com.android.systemui.communal.widgets;

import android.os.RemoteException;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.keyguard.KeyguardUpdateMonitor;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class WidgetInteractionHandler$startActivityIntent$1 implements Runnable {
    public /* synthetic */ WidgetInteractionHandler this$0;

    /* JADX INFO: renamed from: com.android.systemui.communal.widgets.WidgetInteractionHandler$startActivityIntent$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;
        final /* synthetic */ WidgetInteractionHandler this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(WidgetInteractionHandler widgetInteractionHandler, Continuation continuation) {
            super(2, continuation);
            this.this$0 = widgetInteractionHandler;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            AnonymousClass1 anonymousClass1 = (AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2);
            Unit unit = Unit.INSTANCE;
            anonymousClass1.invokeSuspend(unit);
            return unit;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            KeyguardUpdateMonitor keyguardUpdateMonitor = this.this$0.keyguardUpdateMonitor;
            if (keyguardUpdateMonitor.mIsDreaming) {
                try {
                    keyguardUpdateMonitor.mDreamManager.awaken();
                } catch (RemoteException e) {
                    keyguardUpdateMonitor.mLogger.logException(e, "Unable to awaken from dream");
                }
            }
            return Unit.INSTANCE;
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        WidgetInteractionHandler widgetInteractionHandler = this.this$0;
        CoroutineTracingKt.launchTraced$default(widgetInteractionHandler.applicationScope, "WidgetInteractionHandler#awakenFromDream", widgetInteractionHandler.uiBackgroundContext, null, new AnonymousClass1(widgetInteractionHandler, null), 4);
    }
}
