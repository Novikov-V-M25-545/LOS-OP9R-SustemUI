package com.android.systemui.screencapture.ui;

import android.window.OnBackInvokedCallback;
import com.android.internal.policy.PhoneWindow;
import com.android.systemui.screencapture.ui.viewmodel.ScreenCaptureUiViewModel;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class ScreenCaptureUi$onAttach$2$1$2$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ ScreenCaptureUiViewModel $viewModel;
    int label;
    final /* synthetic */ ScreenCaptureUi this$0;

    /* JADX INFO: renamed from: com.android.systemui.screencapture.ui.ScreenCaptureUi$onAttach$2$1$2$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements OnBackInvokedCallback {
        public /* synthetic */ ScreenCaptureUiViewModel $viewModel;

        @Override // android.window.OnBackInvokedCallback
        public final void onBackInvoked() {
            ScreenCaptureUiViewModel screenCaptureUiViewModel = this.$viewModel;
            screenCaptureUiViewModel.interactor.hide(screenCaptureUiViewModel.type);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScreenCaptureUi$onAttach$2$1$2$1(ScreenCaptureUi screenCaptureUi, ScreenCaptureUiViewModel screenCaptureUiViewModel, Continuation continuation) {
        super(2, continuation);
        this.this$0 = screenCaptureUi;
        this.$viewModel = screenCaptureUiViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new ScreenCaptureUi$onAttach$2$1$2$1(this.this$0, this.$viewModel, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ScreenCaptureUi$onAttach$2$1$2$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            PhoneWindow phoneWindow = this.this$0.window;
            ScreenCaptureUiViewModel screenCaptureUiViewModel = this.$viewModel;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            anonymousClass1.$viewModel = screenCaptureUiViewModel;
            VarHandle.storeStoreFence();
            this.label = 1;
            if (ScreenCaptureUiKt.access$observeBack(phoneWindow, anonymousClass1, this) == coroutineSingletons) {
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
