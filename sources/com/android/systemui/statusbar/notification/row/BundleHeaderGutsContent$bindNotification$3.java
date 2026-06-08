package com.android.systemui.statusbar.notification.row;

import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.platform.ComposeView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.RepeatOnLifecycleKt;
import com.android.systemui.statusbar.notification.row.ui.viewmodel.BundleHeaderGutsViewModel;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class BundleHeaderGutsContent$bindNotification$3 extends SuspendLambda implements Function3 {
    final /* synthetic */ BundleHeaderGutsViewModel $viewModel;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ BundleHeaderGutsContent this$0;

    /* JADX INFO: renamed from: com.android.systemui.statusbar.notification.row.BundleHeaderGutsContent$bindNotification$3$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ BundleHeaderGutsViewModel $viewModel;
        int label;
        final /* synthetic */ BundleHeaderGutsContent this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(BundleHeaderGutsViewModel bundleHeaderGutsViewModel, BundleHeaderGutsContent bundleHeaderGutsContent, Continuation continuation) {
            super(2, continuation);
            this.$viewModel = bundleHeaderGutsViewModel;
            this.this$0 = bundleHeaderGutsContent;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(this.$viewModel, this.this$0, continuation);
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
            this.$viewModel.switchState$delegate.setValue(Boolean.TRUE);
            ComposeView composeView = this.this$0.composeView;
            BundleHeaderGutsViewModel bundleHeaderGutsViewModel = this.$viewModel;
            BundleHeaderGutsContent$bindNotification$3$1$$ExternalSyntheticLambda0 bundleHeaderGutsContent$bindNotification$3$1$$ExternalSyntheticLambda0 = new BundleHeaderGutsContent$bindNotification$3$1$$ExternalSyntheticLambda0(0);
            bundleHeaderGutsContent$bindNotification$3$1$$ExternalSyntheticLambda0.f$0 = bundleHeaderGutsViewModel;
            VarHandle.storeStoreFence();
            composeView.setContent$1(ComposableLambdaKt.composableLambdaInstance(1281666594, true, bundleHeaderGutsContent$bindNotification$3$1$$ExternalSyntheticLambda0));
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BundleHeaderGutsContent$bindNotification$3(BundleHeaderGutsViewModel bundleHeaderGutsViewModel, BundleHeaderGutsContent bundleHeaderGutsContent, Continuation continuation) {
        super(3, continuation);
        this.$viewModel = bundleHeaderGutsViewModel;
        this.this$0 = bundleHeaderGutsContent;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        BundleHeaderGutsContent$bindNotification$3 bundleHeaderGutsContent$bindNotification$3 = new BundleHeaderGutsContent$bindNotification$3(this.$viewModel, this.this$0, (Continuation) obj3);
        bundleHeaderGutsContent$bindNotification$3.L$0 = (LifecycleOwner) obj;
        return bundleHeaderGutsContent$bindNotification$3.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        LifecycleOwner lifecycleOwner = (LifecycleOwner) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Lifecycle.State state = Lifecycle.State.CREATED;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$viewModel, this.this$0, null);
            this.L$0 = null;
            this.label = 1;
            if (RepeatOnLifecycleKt.repeatOnLifecycle(lifecycleOwner, state, anonymousClass1, this) == coroutineSingletons) {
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
