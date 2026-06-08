package com.android.systemui.biometrics.domain.interactor;

import android.hardware.biometrics.IBiometricContextListener;
import android.os.IBinder;
import android.os.RemoteException;
import android.util.Log;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.display.data.repository.DeviceStateRepositoryImpl;
import com.android.systemui.keyguard.domain.interactor.KeyguardTransitionInteractor;
import java.lang.invoke.VarHandle;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.ReadonlySharedFlow;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SharingStarted;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class LogContextInteractorImpl {
    public final CoroutineScope applicationScope;
    public final Lazy displayState$delegate;
    public final ReadonlySharedFlow foldState;
    public final LogContextInteractorImpl$special$$inlined$map$1 isHardwareIgnoringTouches;

    /* JADX INFO: renamed from: com.android.systemui.biometrics.domain.interactor.LogContextInteractorImpl$addBiometricContextListener$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ IBiometricContextListener $listener;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: com.android.systemui.biometrics.domain.interactor.LogContextInteractorImpl$addBiometricContextListener$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class C00471 extends SuspendLambda implements Function2 {
            final /* synthetic */ IBiometricContextListener $listener;
            /* synthetic */ int I$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C00471(IBiometricContextListener iBiometricContextListener, Continuation continuation) {
                super(2, continuation);
                this.$listener = iBiometricContextListener;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                C00471 c00471 = new C00471(this.$listener, continuation);
                c00471.I$0 = ((Number) obj).intValue();
                return c00471;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                C00471 c00471 = (C00471) create(Integer.valueOf(((Number) obj).intValue()), (Continuation) obj2);
                Unit unit = Unit.INSTANCE;
                c00471.invokeSuspend(unit);
                return unit;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                int i = this.I$0;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                this.$listener.onFoldChanged(i);
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: com.android.systemui.biometrics.domain.interactor.LogContextInteractorImpl$addBiometricContextListener$1$2, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class AnonymousClass2 extends SuspendLambda implements Function3 {
            /* synthetic */ Object L$0;
            int label;

            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(3, (Continuation) obj3);
                anonymousClass2.L$0 = (Throwable) obj2;
                Unit unit = Unit.INSTANCE;
                anonymousClass2.invokeSuspend(unit);
                return unit;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Throwable th = (Throwable) this.L$0;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                Log.w("ContextRepositoryImpl", "failed to notify new fold state", th);
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: com.android.systemui.biometrics.domain.interactor.LogContextInteractorImpl$addBiometricContextListener$1$3, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class AnonymousClass3 extends SuspendLambda implements Function2 {
            final /* synthetic */ IBiometricContextListener $listener;
            /* synthetic */ int I$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass3(IBiometricContextListener iBiometricContextListener, Continuation continuation) {
                super(2, continuation);
                this.$listener = iBiometricContextListener;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                AnonymousClass3 anonymousClass3 = new AnonymousClass3(this.$listener, continuation);
                anonymousClass3.I$0 = ((Number) obj).intValue();
                return anonymousClass3;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                AnonymousClass3 anonymousClass3 = (AnonymousClass3) create(Integer.valueOf(((Number) obj).intValue()), (Continuation) obj2);
                Unit unit = Unit.INSTANCE;
                anonymousClass3.invokeSuspend(unit);
                return unit;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                int i = this.I$0;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                this.$listener.onDisplayStateChanged(i);
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: com.android.systemui.biometrics.domain.interactor.LogContextInteractorImpl$addBiometricContextListener$1$4, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class AnonymousClass4 extends SuspendLambda implements Function3 {
            /* synthetic */ Object L$0;
            int label;

            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                AnonymousClass4 anonymousClass4 = new AnonymousClass4(3, (Continuation) obj3);
                anonymousClass4.L$0 = (Throwable) obj2;
                Unit unit = Unit.INSTANCE;
                anonymousClass4.invokeSuspend(unit);
                return unit;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Throwable th = (Throwable) this.L$0;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                Log.w("ContextRepositoryImpl", "failed to notify new display state", th);
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: com.android.systemui.biometrics.domain.interactor.LogContextInteractorImpl$addBiometricContextListener$1$5, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class AnonymousClass5 extends SuspendLambda implements Function2 {
            final /* synthetic */ IBiometricContextListener $listener;
            /* synthetic */ boolean Z$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass5(IBiometricContextListener iBiometricContextListener, Continuation continuation) {
                super(2, continuation);
                this.$listener = iBiometricContextListener;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                AnonymousClass5 anonymousClass5 = new AnonymousClass5(this.$listener, continuation);
                anonymousClass5.Z$0 = ((Boolean) obj).booleanValue();
                return anonymousClass5;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                AnonymousClass5 anonymousClass5 = (AnonymousClass5) create(bool, (Continuation) obj2);
                Unit unit = Unit.INSTANCE;
                anonymousClass5.invokeSuspend(unit);
                return unit;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                boolean z = this.Z$0;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                this.$listener.onHardwareIgnoreTouchesChanged(z);
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: com.android.systemui.biometrics.domain.interactor.LogContextInteractorImpl$addBiometricContextListener$1$6, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class AnonymousClass6 extends SuspendLambda implements Function3 {
            /* synthetic */ Object L$0;
            int label;

            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                AnonymousClass6 anonymousClass6 = new AnonymousClass6(3, (Continuation) obj3);
                anonymousClass6.L$0 = (Throwable) obj2;
                Unit unit = Unit.INSTANCE;
                anonymousClass6.invokeSuspend(unit);
                return unit;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Throwable th = (Throwable) this.L$0;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                Log.w("ContextRepositoryImpl", "failed to notify new set ignore state", th);
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: com.android.systemui.biometrics.domain.interactor.LogContextInteractorImpl$addBiometricContextListener$1$7, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class AnonymousClass7 implements IBinder.DeathRecipient {
            public /* synthetic */ CoroutineScope $$this$launch;

            @Override // android.os.IBinder.DeathRecipient
            public final void binderDied() {
                CoroutineScopeKt.cancel(this.$$this$launch, null);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(IBiometricContextListener iBiometricContextListener, Continuation continuation) {
            super(2, continuation);
            this.$listener = iBiometricContextListener;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = LogContextInteractorImpl.this.new AnonymousClass1(this.$listener, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) throws RemoteException {
            AnonymousClass1 anonymousClass1 = (AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2);
            Unit unit = Unit.INSTANCE;
            anonymousClass1.invokeSuspend(unit);
            return unit;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws RemoteException {
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            FlowKt.launchIn(FlowKt.m2681catch(FlowKt.onEach(LogContextInteractorImpl.this.foldState, new C00471(this.$listener, null)), new AnonymousClass2(3, null)), coroutineScope);
            FlowKt.launchIn(FlowKt.m2681catch(FlowKt.onEach(FlowKt.distinctUntilChanged((Flow) LogContextInteractorImpl.this.displayState$delegate.getValue()), new AnonymousClass3(this.$listener, null)), new AnonymousClass4(3, null)), coroutineScope);
            FlowKt.launchIn(FlowKt.m2681catch(FlowKt.onEach(FlowKt.distinctUntilChanged(LogContextInteractorImpl.this.isHardwareIgnoringTouches), new AnonymousClass5(this.$listener, null)), new AnonymousClass6(3, null)), coroutineScope);
            IBinder iBinderAsBinder = this.$listener.asBinder();
            AnonymousClass7 anonymousClass7 = new AnonymousClass7();
            anonymousClass7.$$this$launch = coroutineScope;
            VarHandle.storeStoreFence();
            iBinderAsBinder.linkToDeath(anonymousClass7, 0);
            return Unit.INSTANCE;
        }
    }

    public LogContextInteractorImpl(CoroutineScope coroutineScope, DeviceStateRepositoryImpl deviceStateRepositoryImpl, KeyguardTransitionInteractor keyguardTransitionInteractor, UdfpsOverlayInteractor udfpsOverlayInteractor, dagger.Lazy lazy) {
        this.applicationScope = coroutineScope;
        LogContextInteractorImpl$$ExternalSyntheticLambda0 logContextInteractorImpl$$ExternalSyntheticLambda0 = new LogContextInteractorImpl$$ExternalSyntheticLambda0();
        logContextInteractorImpl$$ExternalSyntheticLambda0.f$1 = keyguardTransitionInteractor;
        logContextInteractorImpl$$ExternalSyntheticLambda0.f$2 = this;
        VarHandle.storeStoreFence();
        Lazy lazy2 = LazyKt__LazyJVMKt.lazy(logContextInteractorImpl$$ExternalSyntheticLambda0);
        this.displayState$delegate = lazy2;
        ReadonlyStateFlow readonlyStateFlow = udfpsOverlayInteractor.shouldHandleTouches;
        int i = 0;
        LogContextInteractorImpl$special$$inlined$map$1 logContextInteractorImpl$special$$inlined$map$1 = new LogContextInteractorImpl$special$$inlined$map$1(i);
        logContextInteractorImpl$special$$inlined$map$1.$this_unsafeTransform$inlined = readonlyStateFlow;
        VarHandle.storeStoreFence();
        this.isHardwareIgnoringTouches = logContextInteractorImpl$special$$inlined$map$1;
        Flow flow = (Flow) lazy2.getValue();
        LogContextInteractorImpl$special$$inlined$map$2 logContextInteractorImpl$special$$inlined$map$2 = new LogContextInteractorImpl$special$$inlined$map$2(i);
        logContextInteractorImpl$special$$inlined$map$2.$this_unsafeTransform$inlined = flow;
        VarHandle.storeStoreFence();
        FlowKt.distinctUntilChanged(logContextInteractorImpl$special$$inlined$map$2);
        Flow flow2 = (Flow) lazy2.getValue();
        int i2 = 1;
        LogContextInteractorImpl$special$$inlined$map$2 logContextInteractorImpl$special$$inlined$map$22 = new LogContextInteractorImpl$special$$inlined$map$2(i2);
        logContextInteractorImpl$special$$inlined$map$22.$this_unsafeTransform$inlined = flow2;
        VarHandle.storeStoreFence();
        FlowKt.distinctUntilChanged(logContextInteractorImpl$special$$inlined$map$22);
        ReadonlyStateFlow readonlyStateFlow2 = deviceStateRepositoryImpl.state;
        LogContextInteractorImpl$special$$inlined$map$1 logContextInteractorImpl$special$$inlined$map$12 = new LogContextInteractorImpl$special$$inlined$map$1(i2);
        logContextInteractorImpl$special$$inlined$map$12.$this_unsafeTransform$inlined = readonlyStateFlow2;
        VarHandle.storeStoreFence();
        this.foldState = FlowKt.shareIn(FlowKt.distinctUntilChanged(logContextInteractorImpl$special$$inlined$map$12), coroutineScope, SharingStarted.Companion.Eagerly, 1);
    }

    public final Job addBiometricContextListener(IBiometricContextListener iBiometricContextListener) {
        return CoroutineTracingKt.launchTraced$default(this.applicationScope, null, null, null, new AnonymousClass1(iBiometricContextListener, null), 7);
    }
}
