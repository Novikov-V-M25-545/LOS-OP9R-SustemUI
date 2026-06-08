package com.android.systemui.bouncer.ui.viewmodel;

import com.android.systemui.authentication.shared.model.AuthenticationMethodModel;
import com.android.systemui.bouncer.domain.interactor.BouncerInteractor;
import com.android.systemui.bouncer.ui.helper.BouncerHapticPlayer;
import com.android.systemui.lifecycle.ExclusiveActivatable;
import java.util.List;
import kotlinx.coroutines.channels.BufferedChannel;
import kotlinx.coroutines.channels.ChannelKt;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class AuthMethodBouncerViewModel extends ExclusiveActivatable {
    public final StateFlowImpl _animateFailure;
    public final ReadonlyStateFlow animateFailure;
    public final BufferedChannel authenticationRequests;
    public final BouncerHapticPlayer bouncerHapticPlayer;
    public final BouncerInteractor interactor;
    public final StateFlow isInputEnabled;
    public final String traceName;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public abstract class AuthenticationRequest {
        public final List input;
    }

    public AuthMethodBouncerViewModel(BouncerInteractor bouncerInteractor, StateFlow stateFlow, String str, BouncerHapticPlayer bouncerHapticPlayer) {
        this.interactor = bouncerInteractor;
        this.isInputEnabled = stateFlow;
        this.traceName = str;
        this.bouncerHapticPlayer = bouncerHapticPlayer;
        StateFlowImpl stateFlowImplMutableStateFlow = StateFlowKt.MutableStateFlow(Boolean.FALSE);
        this._animateFailure = stateFlowImplMutableStateFlow;
        this.animateFailure = new ReadonlyStateFlow(stateFlowImplMutableStateFlow);
        this.authenticationRequests = ChannelKt.Channel$default(-2, 6, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void onActivated$suspendImpl(com.android.systemui.bouncer.ui.viewmodel.AuthMethodBouncerViewModel r6, kotlin.coroutines.jvm.internal.ContinuationImpl r7) {
        /*
            boolean r0 = r7 instanceof com.android.systemui.bouncer.ui.viewmodel.AuthMethodBouncerViewModel$onActivated$1
            if (r0 == 0) goto L13
            r0 = r7
            com.android.systemui.bouncer.ui.viewmodel.AuthMethodBouncerViewModel$onActivated$1 r0 = (com.android.systemui.bouncer.ui.viewmodel.AuthMethodBouncerViewModel$onActivated$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.bouncer.ui.viewmodel.AuthMethodBouncerViewModel$onActivated$1 r0 = new com.android.systemui.bouncer.ui.viewmodel.AuthMethodBouncerViewModel$onActivated$1
            r0.<init>(r6, r7)
        L18:
            java.lang.Object r7 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L40
            if (r2 == r4) goto L38
            if (r2 == r3) goto L2f
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L2f:
            java.lang.Object r6 = r0.L$0
            com.android.systemui.bouncer.ui.viewmodel.AuthMethodBouncerViewModel r6 = (com.android.systemui.bouncer.ui.viewmodel.AuthMethodBouncerViewModel) r6
            kotlin.KotlinNothingValueException r6 = androidx.compose.foundation.text.input.internal.AndroidLegacyPlatformTextInputServiceAdapter$startInput$2$1$1$$ExternalSyntheticOutline0.m(r7)
            throw r6
        L38:
            java.lang.Object r6 = r0.L$0
            com.android.systemui.bouncer.ui.viewmodel.AuthMethodBouncerViewModel r6 = (com.android.systemui.bouncer.ui.viewmodel.AuthMethodBouncerViewModel) r6
            kotlin.ResultKt.throwOnFailure(r7)
            goto L59
        L40:
            kotlin.ResultKt.throwOnFailure(r7)
            kotlinx.coroutines.channels.BufferedChannel r7 = r6.authenticationRequests
            kotlinx.coroutines.flow.ChannelAsFlow r7 = kotlinx.coroutines.flow.FlowKt.receiveAsFlow(r7)
            com.android.systemui.bouncer.ui.viewmodel.AuthMethodBouncerViewModel$onActivated$2 r2 = new com.android.systemui.bouncer.ui.viewmodel.AuthMethodBouncerViewModel$onActivated$2
            r2.<init>(r6, r5)
            r0.L$0 = r5
            r0.label = r4
            java.lang.Object r6 = kotlinx.coroutines.flow.FlowKt.collectLatest(r7, r2, r0)
            if (r6 != r1) goto L59
            return
        L59:
            r0.L$0 = r5
            r0.label = r3
            kotlinx.coroutines.DelayKt.awaitCancellation(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.bouncer.ui.viewmodel.AuthMethodBouncerViewModel.onActivated$suspendImpl(com.android.systemui.bouncer.ui.viewmodel.AuthMethodBouncerViewModel, kotlin.coroutines.jvm.internal.ContinuationImpl):void");
    }

    public abstract void clearInput();

    public abstract AuthenticationMethodModel getAuthenticationMethod();

    public void onSuccessfulAuthentication() {
    }
}
