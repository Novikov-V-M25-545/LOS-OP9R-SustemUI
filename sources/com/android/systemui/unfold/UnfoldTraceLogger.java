package com.android.systemui.unfold;

import android.content.Context;
import android.hardware.devicestate.DeviceStateManager;
import android.os.Trace;
import com.android.app.tracing.TraceStateLogger;
import com.android.app.tracing.TrackGroupUtils;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.CoreStartable;
import com.android.systemui.unfold.data.repository.FoldStateRepository$FoldUpdate;
import com.android.systemui.unfold.data.repository.FoldStateRepositoryImpl;
import com.android.systemui.unfold.system.DeviceStateRepositoryImpl;
import com.android.systemui.util.Utils;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.internal.ContextScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class UnfoldTraceLogger implements CoreStartable {
    public final ContextScope bgScope;
    public final DeviceStateRepositoryImpl deviceStateRepository;
    public final FoldStateRepositoryImpl foldStateRepository;
    public final boolean isFoldable;

    /* JADX INFO: renamed from: com.android.systemui.unfold.UnfoldTraceLogger$start$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        Object L$0;
        int label;

        /* JADX INFO: renamed from: com.android.systemui.unfold.UnfoldTraceLogger$start$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class C04641 implements FlowCollector {
            public /* synthetic */ TraceStateLogger $foldUpdateLogger;
            public final /* synthetic */ int $r8$classId;

            public /* synthetic */ C04641(int i) {
                this.$r8$classId = i;
            }

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                switch (this.$r8$classId) {
                    case 0:
                        this.$foldUpdateLogger.log(((FoldStateRepository$FoldUpdate) obj).name());
                        break;
                    default:
                        this.$foldUpdateLogger.log(((Boolean) obj).booleanValue() ? "folded" : "unfolded");
                        break;
                }
                return Unit.INSTANCE;
            }
        }

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return UnfoldTraceLogger.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                TraceStateLogger traceStateLogger = new TraceStateLogger(14, "FoldUpdate", false);
                Flow foldUpdate = UnfoldTraceLogger.this.foldStateRepository.getFoldUpdate();
                C04641 c04641 = new C04641(0);
                c04641.$foldUpdateLogger = traceStateLogger;
                VarHandle.storeStoreFence();
                this.L$0 = null;
                this.label = 1;
                if (foldUpdate.collect(c04641, this) == coroutineSingletons) {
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

    /* JADX INFO: renamed from: com.android.systemui.unfold.UnfoldTraceLogger$start$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        int label;

        /* JADX INFO: renamed from: com.android.systemui.unfold.UnfoldTraceLogger$start$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class AnonymousClass1 implements FlowCollector {
            public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                Trace.traceCounter(4096L, TrackGroupUtils.trackGroup("unfold", "hingeAngle"), (int) ((Number) obj).floatValue());
                return Unit.INSTANCE;
            }
        }

        public AnonymousClass2(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return UnfoldTraceLogger.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Flow hingeAngle = UnfoldTraceLogger.this.foldStateRepository.getHingeAngle();
                this.label = 1;
                if (hingeAngle.collect(AnonymousClass1.INSTANCE, this) == coroutineSingletons) {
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

    /* JADX INFO: renamed from: com.android.systemui.unfold.UnfoldTraceLogger$start$3, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass3 extends SuspendLambda implements Function2 {
        Object L$0;
        int label;

        public AnonymousClass3(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return UnfoldTraceLogger.this.new AnonymousClass3(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass3) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            int i2 = 1;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                TraceStateLogger traceStateLogger = new TraceStateLogger(14, "FoldedState", false);
                Flow flowIsFolded = UnfoldTraceLogger.this.deviceStateRepository.isFolded();
                AnonymousClass1.C04641 c04641 = new AnonymousClass1.C04641(i2);
                c04641.$foldUpdateLogger = traceStateLogger;
                VarHandle.storeStoreFence();
                this.L$0 = null;
                this.label = 1;
                if (flowIsFolded.collect(c04641, this) == coroutineSingletons) {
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

    public UnfoldTraceLogger(Context context, FoldStateRepositoryImpl foldStateRepositoryImpl, CoroutineScope coroutineScope, CoroutineContext coroutineContext, DeviceStateRepositoryImpl deviceStateRepositoryImpl, DeviceStateManager deviceStateManager) {
        this.foldStateRepository = foldStateRepositoryImpl;
        this.deviceStateRepository = deviceStateRepositoryImpl;
        context.getResources();
        this.isFoldable = Utils.isDeviceFoldable(deviceStateManager);
        this.bgScope = CoroutineScopeKt.plus(coroutineScope, coroutineContext);
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        if (this.isFoldable) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(null);
            ContextScope contextScope = this.bgScope;
            CoroutineTracingKt.launchTraced$default(contextScope, null, null, null, anonymousClass1, 7);
            CoroutineTracingKt.launchTraced$default(contextScope, null, null, null, new AnonymousClass2(null), 7);
            CoroutineTracingKt.launchTraced$default(contextScope, null, null, null, new AnonymousClass3(null), 7);
        }
    }
}
