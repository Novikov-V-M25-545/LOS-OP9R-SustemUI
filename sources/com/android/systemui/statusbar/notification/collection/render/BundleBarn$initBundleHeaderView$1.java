package com.android.systemui.statusbar.notification.collection.render;

import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.platform.ComposeView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.RepeatOnLifecycleKt;
import com.android.systemui.InitOnBackPressedDispatcherOwnerKt;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.notification.row.ui.viewmodel.BundleHeaderViewModel;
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
final class BundleBarn$initBundleHeaderView$1 extends SuspendLambda implements Function3 {
    final /* synthetic */ ComposeView $headerComposeView;
    final /* synthetic */ ExpandableNotificationRow $row;
    final /* synthetic */ BundleHeaderViewModel.Factory $viewModelFactory;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX INFO: renamed from: com.android.systemui.statusbar.notification.collection.render.BundleBarn$initBundleHeaderView$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ LifecycleOwner $$this$repeatWhenAttached;
        final /* synthetic */ ComposeView $headerComposeView;
        final /* synthetic */ ExpandableNotificationRow $row;
        final /* synthetic */ BundleHeaderViewModel.Factory $viewModelFactory;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(ComposeView composeView, LifecycleOwner lifecycleOwner, ExpandableNotificationRow expandableNotificationRow, BundleHeaderViewModel.Factory factory, Continuation continuation) {
            super(2, continuation);
            this.$headerComposeView = composeView;
            this.$$this$repeatWhenAttached = lifecycleOwner;
            this.$row = expandableNotificationRow;
            this.$viewModelFactory = factory;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(this.$headerComposeView, this.$$this$repeatWhenAttached, this.$row, this.$viewModelFactory, continuation);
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
            InitOnBackPressedDispatcherOwnerKt.initOnBackPressedDispatcherOwner(this.$headerComposeView, this.$$this$repeatWhenAttached.getLifecycle());
            ComposeView composeView = this.$headerComposeView;
            ExpandableNotificationRow expandableNotificationRow = this.$row;
            BundleHeaderViewModel.Factory factory = this.$viewModelFactory;
            BundleBarn$initBundleHeaderView$1$1$$ExternalSyntheticLambda0 bundleBarn$initBundleHeaderView$1$1$$ExternalSyntheticLambda0 = new BundleBarn$initBundleHeaderView$1$1$$ExternalSyntheticLambda0();
            bundleBarn$initBundleHeaderView$1$1$$ExternalSyntheticLambda0.f$0 = expandableNotificationRow;
            bundleBarn$initBundleHeaderView$1$1$$ExternalSyntheticLambda0.f$1 = factory;
            VarHandle.storeStoreFence();
            composeView.setContent$1(ComposableLambdaKt.composableLambdaInstance(-870488072, true, bundleBarn$initBundleHeaderView$1$1$$ExternalSyntheticLambda0));
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BundleBarn$initBundleHeaderView$1(ComposeView composeView, ExpandableNotificationRow expandableNotificationRow, BundleHeaderViewModel.Factory factory, Continuation continuation) {
        super(3, continuation);
        this.$headerComposeView = composeView;
        this.$row = expandableNotificationRow;
        this.$viewModelFactory = factory;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        BundleBarn$initBundleHeaderView$1 bundleBarn$initBundleHeaderView$1 = new BundleBarn$initBundleHeaderView$1(this.$headerComposeView, this.$row, this.$viewModelFactory, (Continuation) obj3);
        bundleBarn$initBundleHeaderView$1.L$0 = (LifecycleOwner) obj;
        return bundleBarn$initBundleHeaderView$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        LifecycleOwner lifecycleOwner = (LifecycleOwner) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Lifecycle.State state = Lifecycle.State.CREATED;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$headerComposeView, lifecycleOwner, this.$row, this.$viewModelFactory, null);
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
