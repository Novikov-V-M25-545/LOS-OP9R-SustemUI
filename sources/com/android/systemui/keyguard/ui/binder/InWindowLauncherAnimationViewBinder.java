package com.android.systemui.keyguard.ui.binder;

import android.graphics.Rect;
import android.util.Log;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.keyguard.ui.view.InWindowLauncherUnlockAnimationManager;
import com.android.systemui.keyguard.ui.view.InWindowLauncherUnlockAnimationManagerKt;
import com.android.systemui.keyguard.ui.viewmodel.InWindowLauncherAnimationViewModel;
import com.android.systemui.shared.system.smartspace.ILauncherUnlockAnimationController$Stub$Proxy;
import java.lang.invoke.VarHandle;
import kotlin.KotlinNothingValueException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.StateFlowImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class InWindowLauncherAnimationViewBinder {

    /* JADX INFO: renamed from: com.android.systemui.keyguard.ui.binder.InWindowLauncherAnimationViewBinder$bind$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ InWindowLauncherUnlockAnimationManager $inWindowLauncherUnlockAnimationManager;
        final /* synthetic */ InWindowLauncherAnimationViewModel $viewModel;
        int label;

        /* JADX INFO: renamed from: com.android.systemui.keyguard.ui.binder.InWindowLauncherAnimationViewBinder$bind$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class C01801 implements FlowCollector {
            public /* synthetic */ InWindowLauncherUnlockAnimationManager $inWindowLauncherUnlockAnimationManager;
            public final /* synthetic */ int $r8$classId;

            public /* synthetic */ C01801(int i) {
                this.$r8$classId = i;
            }

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                int i = this.$r8$classId;
                Unit unit = Unit.INSTANCE;
                boolean z = false;
                switch (i) {
                    case 0:
                        boolean zBooleanValue = ((Boolean) obj).booleanValue();
                        InWindowLauncherUnlockAnimationManager inWindowLauncherUnlockAnimationManager = this.$inWindowLauncherUnlockAnimationManager;
                        if (!zBooleanValue) {
                            boolean z2 = inWindowLauncherUnlockAnimationManager.preparedForUnlock && !((Boolean) inWindowLauncherUnlockAnimationManager.interactor.startedUnlockAnimation.$$delegate_0.getValue()).booleanValue();
                            Float f = inWindowLauncherUnlockAnimationManager.manualUnlockAmount;
                            if (f != null && !Intrinsics.areEqual(f, 1.0f)) {
                                z = true;
                            }
                            if (z2) {
                                Log.e(InWindowLauncherUnlockAnimationManagerKt.TAG, "Called prepareForUnlock(), but not playUnlockAnimation(). Failing-safe by calling setUnlockAmount(1f)");
                                inWindowLauncherUnlockAnimationManager.setUnlockAmount();
                            } else if (z) {
                                Log.e(InWindowLauncherUnlockAnimationManagerKt.TAG, "Unlock has ended, but manual unlock amount != 1f. Failing-safe by calling setUnlockAmount(1f)");
                                inWindowLauncherUnlockAnimationManager.setUnlockAmount();
                            }
                            inWindowLauncherUnlockAnimationManager.manualUnlockAmount = null;
                        } else {
                            ILauncherUnlockAnimationController$Stub$Proxy iLauncherUnlockAnimationController$Stub$Proxy = inWindowLauncherUnlockAnimationManager.launcherAnimationController;
                            if (iLauncherUnlockAnimationController$Stub$Proxy != null && !inWindowLauncherUnlockAnimationManager.preparedForUnlock) {
                                inWindowLauncherUnlockAnimationManager.preparedForUnlock = true;
                                inWindowLauncherUnlockAnimationManager.manualUnlockAmount = null;
                                iLauncherUnlockAnimationController$Stub$Proxy.prepareForUnlock(new Rect(), false, 0);
                            }
                        }
                        break;
                    default:
                        boolean zBooleanValue2 = ((Boolean) obj).booleanValue();
                        InWindowLauncherUnlockAnimationManager inWindowLauncherUnlockAnimationManager2 = this.$inWindowLauncherUnlockAnimationManager;
                        if (!zBooleanValue2) {
                            StateFlowImpl stateFlowImpl = inWindowLauncherUnlockAnimationManager2.interactor.repository.startedUnlockAnimation;
                            Boolean bool = Boolean.FALSE;
                            stateFlowImpl.getClass();
                            stateFlowImpl.updateState(null, bool);
                        } else {
                            int i2 = InWindowLauncherUnlockAnimationManager.$r8$clinit;
                            if (inWindowLauncherUnlockAnimationManager2.preparedForUnlock) {
                                ILauncherUnlockAnimationController$Stub$Proxy iLauncherUnlockAnimationController$Stub$Proxy2 = inWindowLauncherUnlockAnimationManager2.launcherAnimationController;
                                if (iLauncherUnlockAnimationController$Stub$Proxy2 != null) {
                                    iLauncherUnlockAnimationController$Stub$Proxy2.playUnlockAnimation(633L, 100L);
                                    StateFlowImpl stateFlowImpl2 = inWindowLauncherUnlockAnimationManager2.interactor.repository.startedUnlockAnimation;
                                    Boolean bool2 = Boolean.TRUE;
                                    stateFlowImpl2.getClass();
                                    stateFlowImpl2.updateState(null, bool2);
                                }
                            } else {
                                Log.e(InWindowLauncherUnlockAnimationManagerKt.TAG, "Attempted to call playUnlockAnimation() before prepareToUnlock().");
                            }
                            inWindowLauncherUnlockAnimationManager2.preparedForUnlock = false;
                        }
                        break;
                }
                return unit;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(InWindowLauncherAnimationViewModel inWindowLauncherAnimationViewModel, InWindowLauncherUnlockAnimationManager inWindowLauncherUnlockAnimationManager, Continuation continuation) {
            super(2, continuation);
            this.$viewModel = inWindowLauncherAnimationViewModel;
            this.$inWindowLauncherUnlockAnimationManager = inWindowLauncherUnlockAnimationManager;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(this.$viewModel, this.$inWindowLauncherUnlockAnimationManager, continuation);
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
                ReadonlyStateFlow readonlyStateFlow = this.$viewModel.shouldPrepareForInWindowAnimation;
                InWindowLauncherUnlockAnimationManager inWindowLauncherUnlockAnimationManager = this.$inWindowLauncherUnlockAnimationManager;
                C01801 c01801 = new C01801(0);
                c01801.$inWindowLauncherUnlockAnimationManager = inWindowLauncherUnlockAnimationManager;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (readonlyStateFlow.$$delegate_0.collect(c01801, this) == coroutineSingletons) {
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

    /* JADX INFO: renamed from: com.android.systemui.keyguard.ui.binder.InWindowLauncherAnimationViewBinder$bind$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ InWindowLauncherUnlockAnimationManager $inWindowLauncherUnlockAnimationManager;
        final /* synthetic */ InWindowLauncherAnimationViewModel $viewModel;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(InWindowLauncherAnimationViewModel inWindowLauncherAnimationViewModel, InWindowLauncherUnlockAnimationManager inWindowLauncherUnlockAnimationManager, Continuation continuation) {
            super(2, continuation);
            this.$viewModel = inWindowLauncherAnimationViewModel;
            this.$inWindowLauncherUnlockAnimationManager = inWindowLauncherUnlockAnimationManager;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass2(this.$viewModel, this.$inWindowLauncherUnlockAnimationManager, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            return CoroutineSingletons.COROUTINE_SUSPENDED;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            int i2 = 1;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ReadonlyStateFlow readonlyStateFlow = this.$viewModel.shouldStartInWindowAnimation;
                InWindowLauncherUnlockAnimationManager inWindowLauncherUnlockAnimationManager = this.$inWindowLauncherUnlockAnimationManager;
                AnonymousClass1.C01801 c01801 = new AnonymousClass1.C01801(i2);
                c01801.$inWindowLauncherUnlockAnimationManager = inWindowLauncherUnlockAnimationManager;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (readonlyStateFlow.$$delegate_0.collect(c01801, this) == coroutineSingletons) {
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

    public static final void bind(InWindowLauncherAnimationViewModel inWindowLauncherAnimationViewModel, InWindowLauncherUnlockAnimationManager inWindowLauncherUnlockAnimationManager, CoroutineScope coroutineScope) {
        CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass1(inWindowLauncherAnimationViewModel, inWindowLauncherUnlockAnimationManager, null), 7);
        CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass2(inWindowLauncherAnimationViewModel, inWindowLauncherUnlockAnimationManager, null), 7);
    }
}
