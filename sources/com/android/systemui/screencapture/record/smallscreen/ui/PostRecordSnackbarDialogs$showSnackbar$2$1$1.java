package com.android.systemui.screencapture.record.smallscreen.ui;

import androidx.compose.material3.SnackbarHostState;
import androidx.compose.material3.SnackbarResult;
import com.android.systemui.screencapture.record.smallscreen.ui.compose.SnackbarVisualsWithIcon;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class PostRecordSnackbarDialogs$showSnackbar$2$1$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ ActionHandler $actionHandler;
    final /* synthetic */ SystemUIDialog $dialog;
    final /* synthetic */ SnackbarHostState $snackbarHostState;
    final /* synthetic */ SnackbarVisualsWithIcon $visuals;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PostRecordSnackbarDialogs$showSnackbar$2$1$1(SnackbarHostState snackbarHostState, SnackbarVisualsWithIcon snackbarVisualsWithIcon, ActionHandler actionHandler, SystemUIDialog systemUIDialog, Continuation continuation) {
        super(2, continuation);
        this.$snackbarHostState = snackbarHostState;
        this.$visuals = snackbarVisualsWithIcon;
        this.$actionHandler = actionHandler;
        this.$dialog = systemUIDialog;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new PostRecordSnackbarDialogs$showSnackbar$2$1$1(this.$snackbarHostState, this.$visuals, this.$actionHandler, this.$dialog, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((PostRecordSnackbarDialogs$showSnackbar$2$1$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Function0 function0;
        Function0 function02;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            SnackbarHostState snackbarHostState = this.$snackbarHostState;
            SnackbarVisualsWithIcon snackbarVisualsWithIcon = this.$visuals;
            this.label = 1;
            obj = snackbarHostState.showSnackbar(snackbarVisualsWithIcon, this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        int iOrdinal = ((SnackbarResult) obj).ordinal();
        if (iOrdinal == 0) {
            ActionHandler actionHandler = this.$actionHandler;
            if (actionHandler.notified.compareAndSet(false, true) && (function0 = actionHandler.onDismissed) != null) {
                function0.invoke();
            }
        } else {
            if (iOrdinal != 1) {
                throw new NoWhenBranchMatchedException();
            }
            ActionHandler actionHandler2 = this.$actionHandler;
            if (actionHandler2.notified.compareAndSet(false, true) && (function02 = actionHandler2.onActionPerformed) != null) {
                function02.invoke();
            }
        }
        SystemUIDialog systemUIDialog = this.$dialog;
        systemUIDialog.mDialogTransitionAnimator.disableAllCurrentDialogsExitAnimations();
        systemUIDialog.dismiss();
        return Unit.INSTANCE;
    }
}
