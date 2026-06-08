package com.android.systemui.statusbar.pipeline.battery.ui.binder;

import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.platform.ComposeView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.RepeatOnLifecycleKt;
import com.android.systemui.lifecycle.RepeatWhenAttachedKt;
import com.android.systemui.statusbar.pipeline.battery.ui.viewmodel.BatteryViewModel;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class UnifiedBatteryViewBinder {

    /* JADX INFO: renamed from: com.android.systemui.statusbar.pipeline.battery.ui.binder.UnifiedBatteryViewBinder$bind$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function3 {
        final /* synthetic */ Flow $isAreaDark;
        final /* synthetic */ ComposeView $view;
        final /* synthetic */ BatteryViewModel.Factory $viewModelFactory;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: com.android.systemui.statusbar.pipeline.battery.ui.binder.UnifiedBatteryViewBinder$bind$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class C03951 extends SuspendLambda implements Function2 {
            final /* synthetic */ Flow $isAreaDark;
            final /* synthetic */ ComposeView $view;
            final /* synthetic */ BatteryViewModel.Factory $viewModelFactory;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C03951(ComposeView composeView, BatteryViewModel.Factory factory, Flow flow, Continuation continuation) {
                super(2, continuation);
                this.$view = composeView;
                this.$viewModelFactory = factory;
                this.$isAreaDark = flow;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C03951(this.$view, this.$viewModelFactory, this.$isAreaDark, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                C03951 c03951 = (C03951) create((CoroutineScope) obj, (Continuation) obj2);
                Unit unit = Unit.INSTANCE;
                c03951.invokeSuspend(unit);
                return unit;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                ComposeView composeView = this.$view;
                BatteryViewModel.Factory factory = this.$viewModelFactory;
                Flow flow = this.$isAreaDark;
                composeView.setVisibility(0);
                composeView.setViewCompositionStrategy();
                UnifiedBatteryViewBinder$bind$1$1$$ExternalSyntheticLambda0 unifiedBatteryViewBinder$bind$1$1$$ExternalSyntheticLambda0 = new UnifiedBatteryViewBinder$bind$1$1$$ExternalSyntheticLambda0(0);
                unifiedBatteryViewBinder$bind$1$1$$ExternalSyntheticLambda0.f$0 = factory;
                unifiedBatteryViewBinder$bind$1$1$$ExternalSyntheticLambda0.f$1 = flow;
                VarHandle.storeStoreFence();
                composeView.setContent$1(ComposableLambdaKt.composableLambdaInstance(-959695573, true, unifiedBatteryViewBinder$bind$1$1$$ExternalSyntheticLambda0));
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(ComposeView composeView, BatteryViewModel.Factory factory, Flow flow, Continuation continuation) {
            super(3, continuation);
            this.$view = composeView;
            this.$viewModelFactory = factory;
            this.$isAreaDark = flow;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$view, this.$viewModelFactory, this.$isAreaDark, (Continuation) obj3);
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
                C03951 c03951 = new C03951(this.$view, this.$viewModelFactory, this.$isAreaDark, null);
                this.L$0 = null;
                this.label = 1;
                if (RepeatOnLifecycleKt.repeatOnLifecycle(lifecycleOwner, state, c03951, this) == coroutineSingletons) {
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

    public static final void bind(ComposeView composeView, BatteryViewModel.Factory factory, Flow flow) {
        RepeatWhenAttachedKt.repeatWhenAttached$default(composeView, null, new AnonymousClass1(composeView, factory, flow, null), 3);
    }
}
