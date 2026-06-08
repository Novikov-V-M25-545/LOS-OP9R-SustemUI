package com.android.systemui.keyguard.ui.binder;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.RepeatOnLifecycleKt;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.keyguard.KeyguardSliceView;
import com.android.keyguard.KeyguardSliceViewController;
import com.android.systemui.keyguard.domain.interactor.KeyguardInteractor;
import com.android.systemui.keyguard.shared.model.BurnInModel;
import com.android.systemui.keyguard.ui.viewmodel.AodBurnInViewModel;
import com.android.systemui.lifecycle.RepeatWhenAttachedKt;
import com.android.systemui.lifecycle.RepeatWhenAttachedKt$repeatWhenAttached$1;
import java.lang.invoke.VarHandle;
import kotlin.KotlinNothingValueException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.ReadonlyStateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class KeyguardSliceViewBinder {

    /* JADX INFO: renamed from: com.android.systemui.keyguard.ui.binder.KeyguardSliceViewBinder$bind$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function3 {
        final /* synthetic */ AodBurnInViewModel $aodBurnInViewModel;
        final /* synthetic */ KeyguardInteractor $keyguardInteractor;
        final /* synthetic */ KeyguardSliceViewController $keyguardSliceViewController;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: com.android.systemui.keyguard.ui.binder.KeyguardSliceViewBinder$bind$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class C02241 extends SuspendLambda implements Function2 {
            final /* synthetic */ AodBurnInViewModel $aodBurnInViewModel;
            final /* synthetic */ KeyguardInteractor $keyguardInteractor;
            final /* synthetic */ KeyguardSliceViewController $keyguardSliceViewController;
            private /* synthetic */ Object L$0;
            int label;

            /* JADX INFO: renamed from: com.android.systemui.keyguard.ui.binder.KeyguardSliceViewBinder$bind$1$1$1, reason: invalid class name and collision with other inner class name */
            /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
            final class C02251 extends SuspendLambda implements Function2 {
                final /* synthetic */ KeyguardInteractor $keyguardInteractor;
                final /* synthetic */ KeyguardSliceViewController $keyguardSliceViewController;
                int label;

                /* JADX INFO: renamed from: com.android.systemui.keyguard.ui.binder.KeyguardSliceViewBinder$bind$1$1$1$1, reason: invalid class name and collision with other inner class name */
                /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
                public final class C02261 implements FlowCollector {
                    public /* synthetic */ KeyguardSliceViewController $keyguardSliceViewController;
                    public final /* synthetic */ int $r8$classId;

                    public /* synthetic */ C02261(int i) {
                        this.$r8$classId = i;
                    }

                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj, Continuation continuation) {
                        switch (this.$r8$classId) {
                            case 0:
                                ((Number) obj).longValue();
                                this.$keyguardSliceViewController.refresh();
                                break;
                            default:
                                BurnInModel burnInModel = (BurnInModel) obj;
                                KeyguardSliceViewController keyguardSliceViewController = this.$keyguardSliceViewController;
                                int i = burnInModel.translationX;
                                int i2 = burnInModel.translationY;
                                ((KeyguardSliceView) keyguardSliceViewController.mView).setTranslationX(i);
                                ((KeyguardSliceView) keyguardSliceViewController.mView).setTranslationY(i2);
                                break;
                        }
                        return Unit.INSTANCE;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C02251(KeyguardInteractor keyguardInteractor, KeyguardSliceViewController keyguardSliceViewController, Continuation continuation) {
                    super(2, continuation);
                    this.$keyguardInteractor = keyguardInteractor;
                    this.$keyguardSliceViewController = keyguardSliceViewController;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new C02251(this.$keyguardInteractor, this.$keyguardSliceViewController, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((C02251) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        ReadonlyStateFlow readonlyStateFlow = this.$keyguardInteractor.dozeTimeTick;
                        KeyguardSliceViewController keyguardSliceViewController = this.$keyguardSliceViewController;
                        C02261 c02261 = new C02261(0);
                        c02261.$keyguardSliceViewController = keyguardSliceViewController;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (readonlyStateFlow.$$delegate_0.collect(c02261, this) == coroutineSingletons) {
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

            /* JADX INFO: renamed from: com.android.systemui.keyguard.ui.binder.KeyguardSliceViewBinder$bind$1$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
            final class AnonymousClass2 extends SuspendLambda implements Function2 {
                final /* synthetic */ AodBurnInViewModel $aodBurnInViewModel;
                final /* synthetic */ KeyguardSliceViewController $keyguardSliceViewController;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass2(AodBurnInViewModel aodBurnInViewModel, KeyguardSliceViewController keyguardSliceViewController, Continuation continuation) {
                    super(2, continuation);
                    this.$aodBurnInViewModel = aodBurnInViewModel;
                    this.$keyguardSliceViewController = keyguardSliceViewController;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass2(this.$aodBurnInViewModel, this.$keyguardSliceViewController, continuation);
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
                        ReadonlyStateFlow readonlyStateFlow = this.$aodBurnInViewModel.movement;
                        KeyguardSliceViewController keyguardSliceViewController = this.$keyguardSliceViewController;
                        C02251.C02261 c02261 = new C02251.C02261(i2);
                        c02261.$keyguardSliceViewController = keyguardSliceViewController;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (readonlyStateFlow.$$delegate_0.collect(c02261, this) == coroutineSingletons) {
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

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C02241(KeyguardInteractor keyguardInteractor, KeyguardSliceViewController keyguardSliceViewController, AodBurnInViewModel aodBurnInViewModel, Continuation continuation) {
                super(2, continuation);
                this.$keyguardInteractor = keyguardInteractor;
                this.$keyguardSliceViewController = keyguardSliceViewController;
                this.$aodBurnInViewModel = aodBurnInViewModel;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                C02241 c02241 = new C02241(this.$keyguardInteractor, this.$keyguardSliceViewController, this.$aodBurnInViewModel, continuation);
                c02241.L$0 = obj;
                return c02241;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                C02241 c02241 = (C02241) create((CoroutineScope) obj, (Continuation) obj2);
                Unit unit = Unit.INSTANCE;
                c02241.invokeSuspend(unit);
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
                CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new C02251(this.$keyguardInteractor, this.$keyguardSliceViewController, null), 7);
                CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass2(this.$aodBurnInViewModel, this.$keyguardSliceViewController, null), 7);
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(KeyguardInteractor keyguardInteractor, KeyguardSliceViewController keyguardSliceViewController, AodBurnInViewModel aodBurnInViewModel, Continuation continuation) {
            super(3, continuation);
            this.$keyguardInteractor = keyguardInteractor;
            this.$keyguardSliceViewController = keyguardSliceViewController;
            this.$aodBurnInViewModel = aodBurnInViewModel;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$keyguardInteractor, this.$keyguardSliceViewController, this.$aodBurnInViewModel, (Continuation) obj3);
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
                C02241 c02241 = new C02241(this.$keyguardInteractor, this.$keyguardSliceViewController, this.$aodBurnInViewModel, null);
                this.L$0 = null;
                this.label = 1;
                if (RepeatOnLifecycleKt.repeatOnLifecycle(lifecycleOwner, state, c02241, this) == coroutineSingletons) {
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

    public static final RepeatWhenAttachedKt$repeatWhenAttached$1 bind(KeyguardSliceView keyguardSliceView, KeyguardInteractor keyguardInteractor, KeyguardSliceViewController keyguardSliceViewController, AodBurnInViewModel aodBurnInViewModel) {
        return RepeatWhenAttachedKt.repeatWhenAttached$default(keyguardSliceView, null, new AnonymousClass1(keyguardInteractor, keyguardSliceViewController, aodBurnInViewModel, null), 3);
    }
}
