package com.android.systemui.display.ui.viewmodel;

import com.android.systemui.display.domain.interactor.ConnectedDisplayInteractor$PendingDisplay;
import com.android.systemui.display.domain.interactor.ConnectedDisplayInteractorImpl$toInteractorPendingDisplay$1;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class ConnectingDisplayViewModel$showNewDialog$delegate$4$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ ConnectedDisplayInteractor$PendingDisplay $this_showNewDialog;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ConnectingDisplayViewModel$showNewDialog$delegate$4$1(ConnectedDisplayInteractor$PendingDisplay connectedDisplayInteractor$PendingDisplay, Continuation continuation) {
        super(2, continuation);
        this.$this_showNewDialog = connectedDisplayInteractor$PendingDisplay;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new ConnectingDisplayViewModel$showNewDialog$delegate$4$1(this.$this_showNewDialog, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ConnectingDisplayViewModel$showNewDialog$delegate$4$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        Unit unit = Unit.INSTANCE;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            ConnectedDisplayInteractor$PendingDisplay connectedDisplayInteractor$PendingDisplay = this.$this_showNewDialog;
            this.label = 1;
            ((ConnectedDisplayInteractorImpl$toInteractorPendingDisplay$1) connectedDisplayInteractor$PendingDisplay).$this_toInteractorPendingDisplay.ignore();
            if (unit == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return unit;
    }
}
