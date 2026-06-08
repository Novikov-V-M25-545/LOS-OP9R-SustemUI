package com.android.systemui.statusbar.notification.emptyshade.ui.viewbinder;

import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.statusbar.notification.emptyshade.ui.view.EmptyShadeView;
import com.android.systemui.statusbar.notification.emptyshade.ui.viewbinder.EmptyShadeViewBinder;
import com.android.systemui.statusbar.notification.emptyshade.ui.viewmodel.EmptyShadeViewModel;
import com.android.systemui.statusbar.notification.footer.ui.viewmodel.FooterMessageViewModel;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class EmptyShadeViewBinder$bindFooter$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ EmptyShadeView $view;
    final /* synthetic */ EmptyShadeViewModel $viewModel;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX INFO: renamed from: com.android.systemui.statusbar.notification.emptyshade.ui.viewbinder.EmptyShadeViewBinder$bindFooter$2$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ EmptyShadeView $view;
        final /* synthetic */ EmptyShadeViewModel $viewModel;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(EmptyShadeView emptyShadeView, EmptyShadeViewModel emptyShadeViewModel, Continuation continuation) {
            super(2, continuation);
            this.$viewModel = emptyShadeViewModel;
            this.$view = emptyShadeView;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(this.$view, this.$viewModel, continuation);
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
                Flow flow = ((FooterMessageViewModel) this.$viewModel.footer$delegate.getValue()).isVisible;
                EmptyShadeView emptyShadeView = this.$view;
                EmptyShadeViewBinder.AnonymousClass2.C03572.AnonymousClass1 anonymousClass1 = new EmptyShadeViewBinder.AnonymousClass2.C03572.AnonymousClass1(1);
                anonymousClass1.$view = emptyShadeView;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (flow.collect(anonymousClass1, this) == coroutineSingletons) {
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
    public EmptyShadeViewBinder$bindFooter$2(EmptyShadeView emptyShadeView, EmptyShadeViewModel emptyShadeViewModel, Continuation continuation) {
        super(2, continuation);
        this.$view = emptyShadeView;
        this.$viewModel = emptyShadeViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        EmptyShadeViewBinder$bindFooter$2 emptyShadeViewBinder$bindFooter$2 = new EmptyShadeViewBinder$bindFooter$2(this.$view, this.$viewModel, continuation);
        emptyShadeViewBinder$bindFooter$2.L$0 = obj;
        return emptyShadeViewBinder$bindFooter$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((EmptyShadeViewBinder$bindFooter$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        EmptyShadeView emptyShadeView = this.$view;
        ((FooterMessageViewModel) this.$viewModel.footer$delegate.getValue()).getClass();
        if (emptyShadeView.mFooterText != R.string.unlock_to_see_notif_text) {
            emptyShadeView.mFooterText = R.string.unlock_to_see_notif_text;
            emptyShadeView.mEmptyFooterText.setText(R.string.unlock_to_see_notif_text);
        }
        EmptyShadeView emptyShadeView2 = this.$view;
        ((FooterMessageViewModel) this.$viewModel.footer$delegate.getValue()).getClass();
        emptyShadeView2.setFooterIcon(R.drawable.ic_friction_lock_closed);
        return CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass1(this.$view, this.$viewModel, null), 7);
    }
}
