package com.android.systemui.statusbar.pipeline.mobile.ui.binder;

import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.platform.ComposeView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.RepeatOnLifecycleKt;
import com.android.systemui.kairos.KairosNetwork;
import com.android.systemui.lifecycle.RepeatWhenAttachedKt;
import com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.MobileIconsViewModel;
import com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.StackedMobileIconViewModelImpl;
import com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.StackedMobileIconViewModelKairos;
import com.android.systemui.statusbar.pipeline.shared.ui.view.SingleBindableStatusBarComposeIconView;
import com.android.systemui.statusbar.pipeline.shared.ui.view.SingleBindableStatusBarComposeIconView$Companion$withDefaultBinding$2;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class StackedMobileIconBinder {

    /* JADX INFO: renamed from: com.android.systemui.statusbar.pipeline.mobile.ui.binder.StackedMobileIconBinder$bind$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass2 extends SuspendLambda implements Function4 {
        final /* synthetic */ KairosNetwork $kairosNetwork;
        final /* synthetic */ StackedMobileIconViewModelKairos.Factory $kairosViewModelFactory;
        final /* synthetic */ SingleBindableStatusBarComposeIconView $view;
        final /* synthetic */ StackedMobileIconViewModelImpl.Factory $viewModelFactory;
        /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: com.android.systemui.statusbar.pipeline.mobile.ui.binder.StackedMobileIconBinder$bind$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class AnonymousClass1 extends SuspendLambda implements Function3 {
            final /* synthetic */ KairosNetwork $kairosNetwork;
            final /* synthetic */ StackedMobileIconViewModelKairos.Factory $kairosViewModelFactory;
            final /* synthetic */ StateFlow $tintFlow;
            final /* synthetic */ SingleBindableStatusBarComposeIconView $view;
            final /* synthetic */ StackedMobileIconViewModelImpl.Factory $viewModelFactory;
            private /* synthetic */ Object L$0;
            int label;

            /* JADX INFO: renamed from: com.android.systemui.statusbar.pipeline.mobile.ui.binder.StackedMobileIconBinder$bind$2$1$1, reason: invalid class name and collision with other inner class name */
            /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
            final class C04161 extends SuspendLambda implements Function2 {
                final /* synthetic */ KairosNetwork $kairosNetwork;
                final /* synthetic */ StackedMobileIconViewModelKairos.Factory $kairosViewModelFactory;
                final /* synthetic */ StateFlow $tintFlow;
                final /* synthetic */ SingleBindableStatusBarComposeIconView $view;
                final /* synthetic */ StackedMobileIconViewModelImpl.Factory $viewModelFactory;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C04161(SingleBindableStatusBarComposeIconView singleBindableStatusBarComposeIconView, KairosNetwork kairosNetwork, StackedMobileIconViewModelKairos.Factory factory, StackedMobileIconViewModelImpl.Factory factory2, StateFlow stateFlow, Continuation continuation) {
                    super(2, continuation);
                    this.$view = singleBindableStatusBarComposeIconView;
                    this.$kairosNetwork = kairosNetwork;
                    this.$kairosViewModelFactory = factory;
                    this.$viewModelFactory = factory2;
                    this.$tintFlow = stateFlow;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new C04161(this.$view, this.$kairosNetwork, this.$kairosViewModelFactory, this.$viewModelFactory, this.$tintFlow, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    C04161 c04161 = (C04161) create((CoroutineScope) obj, (Continuation) obj2);
                    Unit unit = Unit.INSTANCE;
                    c04161.invokeSuspend(unit);
                    return unit;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    if (this.label != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    ComposeView composeView = this.$view.composeView;
                    if (composeView == null) {
                        composeView = null;
                    }
                    StackedMobileIconViewModelImpl.Factory factory = this.$viewModelFactory;
                    StateFlow stateFlow = this.$tintFlow;
                    composeView.setViewCompositionStrategy();
                    StackedMobileIconBinder$bind$2$1$1$$ExternalSyntheticLambda0 stackedMobileIconBinder$bind$2$1$1$$ExternalSyntheticLambda0 = new StackedMobileIconBinder$bind$2$1$1$$ExternalSyntheticLambda0();
                    stackedMobileIconBinder$bind$2$1$1$$ExternalSyntheticLambda0.f$2 = factory;
                    stackedMobileIconBinder$bind$2$1$1$$ExternalSyntheticLambda0.f$3 = stateFlow;
                    VarHandle.storeStoreFence();
                    composeView.setContent$1(ComposableLambdaKt.composableLambdaInstance(-1666217568, true, stackedMobileIconBinder$bind$2$1$1$$ExternalSyntheticLambda0));
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(SingleBindableStatusBarComposeIconView singleBindableStatusBarComposeIconView, KairosNetwork kairosNetwork, StackedMobileIconViewModelKairos.Factory factory, StackedMobileIconViewModelImpl.Factory factory2, StateFlow stateFlow, Continuation continuation) {
                super(3, continuation);
                this.$view = singleBindableStatusBarComposeIconView;
                this.$kairosNetwork = kairosNetwork;
                this.$kairosViewModelFactory = factory;
                this.$viewModelFactory = factory2;
                this.$tintFlow = stateFlow;
            }

            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$view, this.$kairosNetwork, this.$kairosViewModelFactory, this.$viewModelFactory, this.$tintFlow, (Continuation) obj3);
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
                    Lifecycle.State state = Lifecycle.State.STARTED;
                    C04161 c04161 = new C04161(this.$view, this.$kairosNetwork, this.$kairosViewModelFactory, this.$viewModelFactory, this.$tintFlow, null);
                    this.L$0 = null;
                    this.label = 1;
                    if (RepeatOnLifecycleKt.repeatOnLifecycle(lifecycleOwner, state, c04161, this) == coroutineSingletons) {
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
        public AnonymousClass2(SingleBindableStatusBarComposeIconView singleBindableStatusBarComposeIconView, KairosNetwork kairosNetwork, StackedMobileIconViewModelKairos.Factory factory, StackedMobileIconViewModelImpl.Factory factory2, Continuation continuation) {
            super(4, continuation);
            this.$view = singleBindableStatusBarComposeIconView;
            this.$kairosNetwork = kairosNetwork;
            this.$kairosViewModelFactory = factory;
            this.$viewModelFactory = factory2;
        }

        @Override // kotlin.jvm.functions.Function4
        public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$view, this.$kairosNetwork, this.$kairosViewModelFactory, this.$viewModelFactory, (Continuation) obj4);
            anonymousClass2.L$0 = (StateFlow) obj3;
            Unit unit = Unit.INSTANCE;
            anonymousClass2.invokeSuspend(unit);
            return unit;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            StateFlow stateFlow = (StateFlow) this.L$0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            SingleBindableStatusBarComposeIconView singleBindableStatusBarComposeIconView = this.$view;
            RepeatWhenAttachedKt.repeatWhenAttached$default(singleBindableStatusBarComposeIconView, null, new AnonymousClass1(singleBindableStatusBarComposeIconView, this.$kairosNetwork, this.$kairosViewModelFactory, this.$viewModelFactory, stateFlow, null), 3);
            return Unit.INSTANCE;
        }
    }

    public static SingleBindableStatusBarComposeIconView$Companion$withDefaultBinding$2 bind(SingleBindableStatusBarComposeIconView singleBindableStatusBarComposeIconView, MobileIconsViewModel mobileIconsViewModel, StackedMobileIconViewModelImpl.Factory factory, StackedMobileIconViewModelKairos.Factory factory2, KairosNetwork kairosNetwork) {
        int i = SingleBindableStatusBarComposeIconView.$r8$clinit;
        StackedMobileIconBinder$$ExternalSyntheticLambda0 stackedMobileIconBinder$$ExternalSyntheticLambda0 = new StackedMobileIconBinder$$ExternalSyntheticLambda0(0);
        stackedMobileIconBinder$$ExternalSyntheticLambda0.f$0 = mobileIconsViewModel;
        VarHandle.storeStoreFence();
        return SingleBindableStatusBarComposeIconView.Companion.withDefaultBinding(singleBindableStatusBarComposeIconView, stackedMobileIconBinder$$ExternalSyntheticLambda0, new AnonymousClass2(singleBindableStatusBarComposeIconView, kairosNetwork, factory2, factory, null));
    }
}
