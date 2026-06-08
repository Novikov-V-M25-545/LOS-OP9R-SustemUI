package com.android.systemui.display.ui.viewmodel;

import com.android.app.displaylib.ExternalDisplayConnectionType;
import com.android.systemui.display.domain.interactor.ConnectedDisplayInteractor$PendingDisplay;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class ConnectingDisplayViewModel$enableFor$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ ExternalDisplayConnectionType $connectionType;
    final /* synthetic */ boolean $saveChoice;
    final /* synthetic */ ConnectedDisplayInteractor$PendingDisplay $this_enableFor;
    int label;
    final /* synthetic */ ConnectingDisplayViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ConnectingDisplayViewModel$enableFor$1(boolean z, ConnectedDisplayInteractor$PendingDisplay connectedDisplayInteractor$PendingDisplay, ExternalDisplayConnectionType externalDisplayConnectionType, ConnectingDisplayViewModel connectingDisplayViewModel, Continuation continuation) {
        super(2, continuation);
        this.$saveChoice = z;
        this.$this_enableFor = connectedDisplayInteractor$PendingDisplay;
        this.$connectionType = externalDisplayConnectionType;
        this.this$0 = connectingDisplayViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new ConnectingDisplayViewModel$enableFor$1(this.$saveChoice, this.$this_enableFor, this.$connectionType, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ConnectingDisplayViewModel$enableFor$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0084 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0085 A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r7.label
            kotlin.Unit r2 = kotlin.Unit.INSTANCE
            r3 = 3
            r4 = 2
            r5 = 1
            if (r1 == 0) goto L25
            if (r1 == r5) goto L21
            if (r1 == r4) goto L1d
            if (r1 != r3) goto L15
            kotlin.ResultKt.throwOnFailure(r8)
            return r2
        L15:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L1d:
            kotlin.ResultKt.throwOnFailure(r8)
            return r2
        L21:
            kotlin.ResultKt.throwOnFailure(r8)
            goto L46
        L25:
            kotlin.ResultKt.throwOnFailure(r8)
            boolean r8 = r7.$saveChoice
            if (r8 == 0) goto L46
            com.android.systemui.display.domain.interactor.ConnectedDisplayInteractor$PendingDisplay r8 = r7.$this_enableFor
            com.android.app.displaylib.ExternalDisplayConnectionType r1 = r7.$connectionType
            r7.label = r5
            com.android.systemui.display.domain.interactor.ConnectedDisplayInteractorImpl$toInteractorPendingDisplay$1 r8 = (com.android.systemui.display.domain.interactor.ConnectedDisplayInteractorImpl$toInteractorPendingDisplay$1) r8
            com.android.app.displaylib.DisplayRepositoryImpl$pendingDisplay$1$1 r8 = r8.$this_toInteractorPendingDisplay
            com.android.app.displaylib.DisplayRepositoryImpl r6 = r8.this$0
            android.hardware.display.DisplayManager r6 = r6.displayManager
            java.lang.String r8 = r8.$uniqueId
            int r1 = r1.getPreference()
            r6.setExternalDisplayConnectionPreference(r8, r1)
            if (r2 != r0) goto L46
            goto L84
        L46:
            com.android.app.displaylib.ExternalDisplayConnectionType r8 = r7.$connectionType
            int r8 = r8.ordinal()
            if (r8 == r5) goto L77
            if (r8 == r4) goto L6a
            com.android.app.displaylib.ExternalDisplayConnectionType r7 = r7.$connectionType
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r0 = "Tried to enable display for unknown mode: "
            r8.<init>(r0)
            r8.append(r7)
            java.lang.String r7 = r8.toString()
            java.lang.String r8 = "ConnectingDisplayViewModel"
            int r7 = android.util.Log.wtf(r8, r7)
            kotlin.coroutines.jvm.internal.Boxing.boxInt(r7)
            return r2
        L6a:
            com.android.systemui.display.ui.viewmodel.ConnectingDisplayViewModel r8 = r7.this$0
            com.android.systemui.display.domain.interactor.ConnectedDisplayInteractor$PendingDisplay r1 = r7.$this_enableFor
            r7.label = r3
            java.lang.Object r7 = com.android.systemui.display.ui.viewmodel.ConnectingDisplayViewModel.access$applyConnectionChoice(r8, r1, r5, r7)
            if (r7 != r0) goto L85
            goto L84
        L77:
            com.android.systemui.display.ui.viewmodel.ConnectingDisplayViewModel r8 = r7.this$0
            com.android.systemui.display.domain.interactor.ConnectedDisplayInteractor$PendingDisplay r1 = r7.$this_enableFor
            r7.label = r4
            r3 = 0
            java.lang.Object r7 = com.android.systemui.display.ui.viewmodel.ConnectingDisplayViewModel.access$applyConnectionChoice(r8, r1, r3, r7)
            if (r7 != r0) goto L85
        L84:
            return r0
        L85:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.display.ui.viewmodel.ConnectingDisplayViewModel$enableFor$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
