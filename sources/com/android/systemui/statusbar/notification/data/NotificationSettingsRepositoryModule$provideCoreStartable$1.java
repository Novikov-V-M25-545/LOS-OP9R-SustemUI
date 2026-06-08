package com.android.systemui.statusbar.notification.data;

import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.CoreStartable;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.shared.notifications.data.repository.NotificationSettingsRepository;
import com.android.systemui.statusbar.notification.interruption.VisualInterruptionDecisionLogger;
import com.android.systemui.statusbar.notification.interruption.VisualInterruptionDecisionLogger$$ExternalSyntheticLambda0;
import java.lang.invoke.VarHandle;
import kotlin.KotlinNothingValueException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.ReadonlyStateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class NotificationSettingsRepositoryModule$provideCoreStartable$1 implements CoreStartable {
    public /* synthetic */ CoroutineScope $applicationScope;
    public /* synthetic */ VisualInterruptionDecisionLogger $logger;
    public /* synthetic */ NotificationSettingsRepository $repository;

    /* JADX INFO: renamed from: com.android.systemui.statusbar.notification.data.NotificationSettingsRepositoryModule$provideCoreStartable$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ VisualInterruptionDecisionLogger $logger;
        final /* synthetic */ NotificationSettingsRepository $repository;
        int label;

        /* JADX INFO: renamed from: com.android.systemui.statusbar.notification.data.NotificationSettingsRepositoryModule$provideCoreStartable$1$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class C03561 implements FlowCollector {
            public /* synthetic */ VisualInterruptionDecisionLogger $logger;

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                LogBuffer logBuffer = this.$logger.buffer;
                LogMessage logMessageObtain = logBuffer.obtain("VisualInterruptionDecisionProvider", LogLevel.INFO, new VisualInterruptionDecisionLogger$$ExternalSyntheticLambda0(1), null);
                ((LogMessageImpl) logMessageObtain).bool1 = zBooleanValue;
                logBuffer.commit(logMessageObtain);
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(NotificationSettingsRepository notificationSettingsRepository, VisualInterruptionDecisionLogger visualInterruptionDecisionLogger, Continuation continuation) {
            super(2, continuation);
            this.$repository = notificationSettingsRepository;
            this.$logger = visualInterruptionDecisionLogger;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(this.$repository, this.$logger, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            return CoroutineSingletons.COROUTINE_SUSPENDED;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ReadonlyStateFlow readonlyStateFlow = this.$repository.isCooldownEnabled;
                VisualInterruptionDecisionLogger visualInterruptionDecisionLogger = this.$logger;
                C03561 c03561 = new C03561();
                c03561.$logger = visualInterruptionDecisionLogger;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (readonlyStateFlow.$$delegate_0.collect(c03561, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            throw new KotlinNothingValueException();
        }
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        CoroutineTracingKt.launchTraced$default(this.$applicationScope, null, null, null, new AnonymousClass1(this.$repository, this.$logger, null), 7);
    }
}
