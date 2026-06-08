package com.android.systemui.smartspace.ui.binder;

import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.RepeatOnLifecycleKt;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.lifecycle.RepeatWhenAttachedKt;
import com.android.systemui.plugins.BcSmartspaceDataPlugin;
import com.android.systemui.smartspace.ui.viewmodel.SmartspaceViewModel;
import com.android.systemui.smartspace.ui.viewmodel.SmartspaceViewModel$special$$inlined$filter$1;
import com.android.systemui.statusbar.lockscreen.LockscreenSmartspaceController$$ExternalSyntheticLambda0;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class SmartspaceViewBinder {

    /* JADX INFO: renamed from: com.android.systemui.smartspace.ui.binder.SmartspaceViewBinder$bind$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function3 {
        final /* synthetic */ Function0 $refreshInvoker;
        final /* synthetic */ BcSmartspaceDataPlugin.SmartspaceView $smartspaceView;
        final /* synthetic */ SmartspaceViewModel $viewModel;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: com.android.systemui.smartspace.ui.binder.SmartspaceViewBinder$bind$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class C03421 extends SuspendLambda implements Function2 {
            final /* synthetic */ Function0 $refreshInvoker;
            final /* synthetic */ BcSmartspaceDataPlugin.SmartspaceView $smartspaceView;
            final /* synthetic */ SmartspaceViewModel $viewModel;
            private /* synthetic */ Object L$0;
            int label;

            /* JADX INFO: renamed from: com.android.systemui.smartspace.ui.binder.SmartspaceViewBinder$bind$1$1$1, reason: invalid class name and collision with other inner class name */
            /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
            final class C03431 extends SuspendLambda implements Function2 {
                final /* synthetic */ BcSmartspaceDataPlugin.SmartspaceView $smartspaceView;
                final /* synthetic */ SmartspaceViewModel $viewModel;
                int label;

                /* JADX INFO: renamed from: com.android.systemui.smartspace.ui.binder.SmartspaceViewBinder$bind$1$1$1$1, reason: invalid class name and collision with other inner class name */
                /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
                public final class C03441 implements FlowCollector {
                    public final /* synthetic */ int $r8$classId;
                    public /* synthetic */ Object $smartspaceView;

                    public /* synthetic */ C03441(int i) {
                        this.$r8$classId = i;
                    }

                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj, Continuation continuation) {
                        switch (this.$r8$classId) {
                            case 0:
                                ((BcSmartspaceDataPlugin.SmartspaceView) this.$smartspaceView).setScreenOn(((Boolean) obj).booleanValue());
                                break;
                            default:
                                ((Number) obj).longValue();
                                ((Function0) this.$smartspaceView).invoke();
                                break;
                        }
                        return Unit.INSTANCE;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C03431(SmartspaceViewModel smartspaceViewModel, BcSmartspaceDataPlugin.SmartspaceView smartspaceView, Continuation continuation) {
                    super(2, continuation);
                    this.$viewModel = smartspaceViewModel;
                    this.$smartspaceView = smartspaceView;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new C03431(this.$viewModel, this.$smartspaceView, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((C03431) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        SmartspaceViewModel$special$$inlined$filter$1 smartspaceViewModel$special$$inlined$filter$1 = this.$viewModel.isAwake;
                        BcSmartspaceDataPlugin.SmartspaceView smartspaceView = this.$smartspaceView;
                        C03441 c03441 = new C03441(0);
                        c03441.$smartspaceView = smartspaceView;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (smartspaceViewModel$special$$inlined$filter$1.collect(c03441, this) == coroutineSingletons) {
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

            /* JADX INFO: renamed from: com.android.systemui.smartspace.ui.binder.SmartspaceViewBinder$bind$1$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
            final class AnonymousClass2 extends SuspendLambda implements Function2 {
                final /* synthetic */ Function0 $refreshInvoker;
                final /* synthetic */ SmartspaceViewModel $viewModel;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass2(SmartspaceViewModel smartspaceViewModel, Function0 function0, Continuation continuation) {
                    super(2, continuation);
                    this.$viewModel = smartspaceViewModel;
                    this.$refreshInvoker = function0;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass2(this.$viewModel, this.$refreshInvoker, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    int i = this.label;
                    int i2 = 1;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        SmartspaceViewModel$special$$inlined$filter$1 smartspaceViewModel$special$$inlined$filter$1 = this.$viewModel.aodTimeTick;
                        Function0 function0 = this.$refreshInvoker;
                        C03431.C03441 c03441 = new C03431.C03441(i2);
                        c03441.$smartspaceView = function0;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (smartspaceViewModel$special$$inlined$filter$1.collect(c03441, this) == coroutineSingletons) {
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

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C03421(SmartspaceViewModel smartspaceViewModel, BcSmartspaceDataPlugin.SmartspaceView smartspaceView, Function0 function0, Continuation continuation) {
                super(2, continuation);
                this.$viewModel = smartspaceViewModel;
                this.$smartspaceView = smartspaceView;
                this.$refreshInvoker = function0;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                C03421 c03421 = new C03421(this.$viewModel, this.$smartspaceView, this.$refreshInvoker, continuation);
                c03421.L$0 = obj;
                return c03421;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                C03421 c03421 = (C03421) create((CoroutineScope) obj, (Continuation) obj2);
                Unit unit = Unit.INSTANCE;
                c03421.invokeSuspend(unit);
                return unit;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new C03431(this.$viewModel, this.$smartspaceView, null), 7);
                CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass2(this.$viewModel, this.$refreshInvoker, null), 7);
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(SmartspaceViewModel smartspaceViewModel, BcSmartspaceDataPlugin.SmartspaceView smartspaceView, Function0 function0, Continuation continuation) {
            super(3, continuation);
            this.$viewModel = smartspaceViewModel;
            this.$smartspaceView = smartspaceView;
            this.$refreshInvoker = function0;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$viewModel, this.$smartspaceView, this.$refreshInvoker, (Continuation) obj3);
            anonymousClass1.L$0 = (LifecycleOwner) obj;
            return anonymousClass1.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            LifecycleOwner lifecycleOwner = (LifecycleOwner) this.L$0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Lifecycle.State state = Lifecycle.State.CREATED;
                C03421 c03421 = new C03421(this.$viewModel, this.$smartspaceView, this.$refreshInvoker, null);
                this.L$0 = null;
                this.label = 1;
                if (RepeatOnLifecycleKt.repeatOnLifecycle(lifecycleOwner, state, c03421, this) == coroutineSingletons) {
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

    /* JADX WARN: Multi-variable type inference failed */
    public static void bind(BcSmartspaceDataPlugin.SmartspaceView smartspaceView, LockscreenSmartspaceController$$ExternalSyntheticLambda0 lockscreenSmartspaceController$$ExternalSyntheticLambda0, SmartspaceViewModel smartspaceViewModel) {
        RepeatWhenAttachedKt.repeatWhenAttached$default((View) smartspaceView, null, new AnonymousClass1(smartspaceViewModel, smartspaceView, lockscreenSmartspaceController$$ExternalSyntheticLambda0, null), 3);
    }
}
