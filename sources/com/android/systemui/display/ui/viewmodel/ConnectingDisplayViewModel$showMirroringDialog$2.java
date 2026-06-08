package com.android.systemui.display.ui.viewmodel;

import android.view.View;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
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
public final class ConnectingDisplayViewModel$showMirroringDialog$2 implements View.OnClickListener {
    public /* synthetic */ ConnectedDisplayInteractor$PendingDisplay $pendingDisplay;
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ConnectingDisplayViewModel this$0;

    /* JADX INFO: renamed from: com.android.systemui.display.ui.viewmodel.ConnectingDisplayViewModel$showMirroringDialog$2$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ ConnectedDisplayInteractor$PendingDisplay $pendingDisplay;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(ConnectedDisplayInteractor$PendingDisplay connectedDisplayInteractor$PendingDisplay, Continuation continuation) {
            super(2, continuation);
            this.$pendingDisplay = connectedDisplayInteractor$PendingDisplay;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(this.$pendingDisplay, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            Unit unit = Unit.INSTANCE;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ConnectedDisplayInteractor$PendingDisplay connectedDisplayInteractor$PendingDisplay = this.$pendingDisplay;
                this.label = 1;
                ((ConnectedDisplayInteractorImpl$toInteractorPendingDisplay$1) connectedDisplayInteractor$PendingDisplay).enable(this);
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

    public /* synthetic */ ConnectingDisplayViewModel$showMirroringDialog$2(int i) {
        this.$r8$classId = i;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.$r8$classId) {
            case 0:
                ConnectingDisplayViewModel connectingDisplayViewModel = this.this$0;
                CoroutineTracingKt.launchTraced$default(connectingDisplayViewModel.scope, null, connectingDisplayViewModel.bgDispatcher, null, new AnonymousClass1(this.$pendingDisplay, null), 5);
                this.this$0.dismissDialog$1();
                break;
            case 1:
                ConnectingDisplayViewModel connectingDisplayViewModel2 = this.this$0;
                CoroutineTracingKt.launchTraced$default(connectingDisplayViewModel2.scope, null, connectingDisplayViewModel2.bgDispatcher, null, new ConnectingDisplayViewModel$showMirroringDialog$3$1(this.$pendingDisplay, null), 5);
                this.this$0.dismissDialog$1();
                break;
            default:
                ConnectingDisplayViewModel connectingDisplayViewModel3 = this.this$0;
                CoroutineTracingKt.launchTraced$default(connectingDisplayViewModel3.scope, null, connectingDisplayViewModel3.bgDispatcher, null, new ConnectingDisplayViewModel$showNewDialog$delegate$4$1(this.$pendingDisplay, null), 5);
                this.this$0.dismissDialog$1();
                break;
        }
    }
}
