package com.android.systemui.display.ui.viewmodel;

import com.android.systemui.display.domain.interactor.ConnectedDisplayInteractor$PendingDisplay;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class ConnectingDisplayViewModel$enableForMirroring$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ ConnectedDisplayInteractor$PendingDisplay $this_enableForMirroring;
    int label;
    final /* synthetic */ ConnectingDisplayViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ConnectingDisplayViewModel$enableForMirroring$2(ConnectingDisplayViewModel connectingDisplayViewModel, ConnectedDisplayInteractor$PendingDisplay connectedDisplayInteractor$PendingDisplay, Continuation continuation) {
        super(2, continuation);
        this.this$0 = connectingDisplayViewModel;
        this.$this_enableForMirroring = connectedDisplayInteractor$PendingDisplay;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new ConnectingDisplayViewModel$enableForMirroring$2(this.this$0, this.$this_enableForMirroring, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ConnectingDisplayViewModel$enableForMirroring$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            ConnectingDisplayViewModel connectingDisplayViewModel = this.this$0;
            ConnectedDisplayInteractor$PendingDisplay connectedDisplayInteractor$PendingDisplay = this.$this_enableForMirroring;
            this.label = 1;
            if (ConnectingDisplayViewModel.access$applyConnectionChoice(connectingDisplayViewModel, connectedDisplayInteractor$PendingDisplay, true, this) == coroutineSingletons) {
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
