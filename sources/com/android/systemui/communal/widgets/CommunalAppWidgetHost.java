package com.android.systemui.communal.widgets;

import android.appwidget.AppWidgetHost;
import android.os.DeadObjectException;
import android.os.TransactionTooLargeException;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.log.core.Logger;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.ReadonlySharedFlow;
import kotlinx.coroutines.flow.SharedFlowImpl;
import kotlinx.coroutines.flow.StateFlowImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class CommunalAppWidgetHost extends AppWidgetHost {
    public SharedFlowImpl _appWidgetIdToRemove;
    public ReadonlySharedFlow appWidgetIdToRemove;
    public CoroutineScope backgroundScope;
    public Logger logger;
    public Set observers;

    /* JADX INFO: renamed from: com.android.systemui.communal.widgets.CommunalAppWidgetHost$deleteAppWidgetId$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ int $appWidgetId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(int i, Continuation continuation) {
            super(2, continuation);
            this.$appWidgetId = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return CommunalAppWidgetHost.this.new AnonymousClass1(this.$appWidgetId, continuation);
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
            CommunalAppWidgetHost communalAppWidgetHost = CommunalAppWidgetHost.this;
            Set set = communalAppWidgetHost.observers;
            int i = this.$appWidgetId;
            synchronized (set) {
                for (CommunalWidgetHost communalWidgetHost : communalAppWidgetHost.observers) {
                    communalWidgetHost.appWidgetHost.removeListener(i);
                    StateFlowImpl stateFlowImpl = communalWidgetHost._appWidgetProviders;
                    LinkedHashMap linkedHashMap = new LinkedHashMap((Map) stateFlowImpl.getValue());
                    linkedHashMap.remove(Integer.valueOf(i));
                    stateFlowImpl.getClass();
                    stateFlowImpl.updateState(null, linkedHashMap);
                }
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.communal.widgets.CommunalAppWidgetHost$onAppWidgetRemoved$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C06331 extends SuspendLambda implements Function2 {
        final /* synthetic */ int $appWidgetId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C06331(int i, Continuation continuation) {
            super(2, continuation);
            this.$appWidgetId = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return CommunalAppWidgetHost.this.new C06331(this.$appWidgetId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C06331) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Logger logger = CommunalAppWidgetHost.this.logger;
                CommunalAppWidgetHost$onAppWidgetRemoved$1$$ExternalSyntheticLambda0 communalAppWidgetHost$onAppWidgetRemoved$1$$ExternalSyntheticLambda0 = new CommunalAppWidgetHost$onAppWidgetRemoved$1$$ExternalSyntheticLambda0();
                int i2 = this.$appWidgetId;
                LogMessage logMessageObtain = logger.getBuffer().obtain(logger.getTag(), LogLevel.INFO, communalAppWidgetHost$onAppWidgetRemoved$1$$ExternalSyntheticLambda0, null);
                logMessageObtain.setInt1(i2);
                logger.getBuffer().commit(logMessageObtain);
                SharedFlowImpl sharedFlowImpl = CommunalAppWidgetHost.this._appWidgetIdToRemove;
                Integer num = new Integer(this.$appWidgetId);
                this.label = 1;
                if (sharedFlowImpl.emit(num, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.communal.widgets.CommunalAppWidgetHost$startListening$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C06341 extends SuspendLambda implements Function2 {
        int label;

        public C06341(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return CommunalAppWidgetHost.this.new C06341(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            C06341 c06341 = (C06341) create((CoroutineScope) obj, (Continuation) obj2);
            Unit unit = Unit.INSTANCE;
            c06341.invokeSuspend(unit);
            return unit;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            CommunalAppWidgetHost communalAppWidgetHost = CommunalAppWidgetHost.this;
            synchronized (communalAppWidgetHost.observers) {
                Iterator it = communalAppWidgetHost.observers.iterator();
                while (it.hasNext()) {
                    ((CommunalWidgetHost) it.next()).refreshProviders();
                }
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.communal.widgets.CommunalAppWidgetHost$stopListening$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C06351 extends SuspendLambda implements Function2 {
        int label;

        public C06351(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return CommunalAppWidgetHost.this.new C06351(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            C06351 c06351 = (C06351) create((CoroutineScope) obj, (Continuation) obj2);
            Unit unit = Unit.INSTANCE;
            c06351.invokeSuspend(unit);
            return unit;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            CommunalAppWidgetHost.super.stopListening();
            CommunalAppWidgetHost communalAppWidgetHost = CommunalAppWidgetHost.this;
            synchronized (communalAppWidgetHost.observers) {
                for (CommunalWidgetHost communalWidgetHost : communalAppWidgetHost.observers) {
                    CoroutineTracingKt.launchTraced$default(communalWidgetHost.bgScope, null, null, null, new CommunalWidgetHost$onHostStopListening$1(communalWidgetHost, null), 7);
                }
            }
            return Unit.INSTANCE;
        }
    }

    @Override // android.appwidget.AppWidgetHost
    public final int allocateAppWidgetId() {
        int iAllocateAppWidgetId = super.allocateAppWidgetId();
        CoroutineTracingKt.launchTraced$default(this.backgroundScope, null, null, null, new CommunalAppWidgetHost$allocateAppWidgetId$1$1(this, iAllocateAppWidgetId, null), 7);
        return iAllocateAppWidgetId;
    }

    @Override // android.appwidget.AppWidgetHost
    public final void deleteAppWidgetId(int i) {
        super.deleteAppWidgetId(i);
        CoroutineTracingKt.launchTraced$default(this.backgroundScope, null, null, null, new AnonymousClass1(i, null), 7);
    }

    @Override // android.appwidget.AppWidgetHost
    public final void onAppWidgetRemoved(int i) {
        CoroutineTracingKt.launchTraced$default(this.backgroundScope, null, null, null, new C06331(i, null), 7);
    }

    @Override // android.appwidget.AppWidgetHost
    public final void startListening() {
        try {
            super.startListening();
        } catch (Exception e) {
            if (!(e.getCause() instanceof TransactionTooLargeException) && !(e.getCause() instanceof DeadObjectException)) {
                throw new RuntimeException(e);
            }
        }
        CoroutineTracingKt.launchTraced$default(this.backgroundScope, null, null, null, new C06341(null), 7);
    }

    @Override // android.appwidget.AppWidgetHost
    public final void stopListening() {
        CoroutineTracingKt.launchTraced$default(this.backgroundScope, null, null, null, new C06351(null), 7);
    }
}
