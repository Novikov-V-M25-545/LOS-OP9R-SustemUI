package com.android.systemui.shade;

import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.platform.ComposeView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.RepeatOnLifecycleKt;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.InitOnBackPressedDispatcherOwnerKt;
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
final class GlanceableHubContainerController$initView$1$1 extends SuspendLambda implements Function3 {
    final /* synthetic */ ComposeView $this_apply;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ GlanceableHubContainerController this$0;

    /* JADX INFO: renamed from: com.android.systemui.shade.GlanceableHubContainerController$initView$1$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ LifecycleOwner $$this$repeatWhenAttached;
        final /* synthetic */ ComposeView $this_apply;
        int label;
        final /* synthetic */ GlanceableHubContainerController this$0;

        /* JADX INFO: renamed from: com.android.systemui.shade.GlanceableHubContainerController$initView$1$1$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class C03241 extends SuspendLambda implements Function2 {
            final /* synthetic */ LifecycleOwner $$this$repeatWhenAttached;
            final /* synthetic */ ComposeView $this_apply;
            int label;
            final /* synthetic */ GlanceableHubContainerController this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C03241(ComposeView composeView, LifecycleOwner lifecycleOwner, GlanceableHubContainerController glanceableHubContainerController, Continuation continuation) {
                super(2, continuation);
                this.$this_apply = composeView;
                this.$$this$repeatWhenAttached = lifecycleOwner;
                this.this$0 = glanceableHubContainerController;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C03241(this.$this_apply, this.$$this$repeatWhenAttached, this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                C03241 c03241 = (C03241) create((CoroutineScope) obj, (Continuation) obj2);
                Unit unit = Unit.INSTANCE;
                c03241.invokeSuspend(unit);
                return unit;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                InitOnBackPressedDispatcherOwnerKt.initOnBackPressedDispatcherOwner(this.$this_apply, this.$$this$repeatWhenAttached.getLifecycle());
                ComposeView composeView = this.$this_apply;
                GlanceableHubContainerController glanceableHubContainerController = this.this$0;
                GlanceableHubContainerController$initView$1$1$1$1$$ExternalSyntheticLambda0 glanceableHubContainerController$initView$1$1$1$1$$ExternalSyntheticLambda0 = new GlanceableHubContainerController$initView$1$1$1$1$$ExternalSyntheticLambda0(0);
                glanceableHubContainerController$initView$1$1$1$1$$ExternalSyntheticLambda0.f$0 = glanceableHubContainerController;
                VarHandle.storeStoreFence();
                composeView.setContent$1(ComposableLambdaKt.composableLambdaInstance(-124188694, true, glanceableHubContainerController$initView$1$1$1$1$$ExternalSyntheticLambda0));
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(ComposeView composeView, LifecycleOwner lifecycleOwner, GlanceableHubContainerController glanceableHubContainerController, Continuation continuation) {
            super(2, continuation);
            this.$$this$repeatWhenAttached = lifecycleOwner;
            this.$this_apply = composeView;
            this.this$0 = glanceableHubContainerController;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(this.$this_apply, this.$$this$repeatWhenAttached, this.this$0, continuation);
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
                LifecycleOwner lifecycleOwner = this.$$this$repeatWhenAttached;
                Lifecycle.State state = Lifecycle.State.CREATED;
                C03241 c03241 = new C03241(this.$this_apply, lifecycleOwner, this.this$0, null);
                this.label = 1;
                if (RepeatOnLifecycleKt.repeatOnLifecycle(lifecycleOwner, state, c03241, this) == coroutineSingletons) {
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
    public GlanceableHubContainerController$initView$1$1(ComposeView composeView, GlanceableHubContainerController glanceableHubContainerController, Continuation continuation) {
        super(3, continuation);
        this.$this_apply = composeView;
        this.this$0 = glanceableHubContainerController;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        GlanceableHubContainerController$initView$1$1 glanceableHubContainerController$initView$1$1 = new GlanceableHubContainerController$initView$1$1(this.$this_apply, this.this$0, (Continuation) obj3);
        glanceableHubContainerController$initView$1$1.L$0 = (LifecycleOwner) obj;
        Unit unit = Unit.INSTANCE;
        glanceableHubContainerController$initView$1$1.invokeSuspend(unit);
        return unit;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        LifecycleOwner lifecycleOwner = (LifecycleOwner) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        CoroutineTracingKt.launchTraced$default(LifecycleOwnerKt.getLifecycleScope(lifecycleOwner), null, null, null, new AnonymousClass1(this.$this_apply, lifecycleOwner, this.this$0, null), 7);
        return Unit.INSTANCE;
    }
}
