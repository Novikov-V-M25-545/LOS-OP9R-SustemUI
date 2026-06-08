package com.android.systemui.keyguard.domain.interactor;

import com.android.systemui.bouncer.domain.interactor.AlternateBouncerInteractor;
import com.android.systemui.bouncer.domain.interactor.PrimaryBouncerInteractor;
import com.android.systemui.keyguard.DismissCallbackRegistry;
import com.android.systemui.keyguard.data.repository.KeyguardRepositoryImpl;
import com.android.systemui.keyguard.data.repository.TrustRepositoryImpl;
import com.android.systemui.keyguard.data.repository.TrustRepositoryImpl$special$$inlined$map$4;
import com.android.systemui.power.domain.interactor.PowerInteractor;
import com.android.systemui.user.domain.interactor.SelectedUserInteractor;
import com.android.systemui.util.kotlin.FlowKt;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt__TransformKt$withIndex$$inlined$unsafeFlow$1;
import kotlinx.coroutines.flow.ReadonlySharedFlow;
import kotlinx.coroutines.flow.SafeFlow;
import kotlinx.coroutines.flow.SharedFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class KeyguardDismissInteractor {
    public final AlternateBouncerInteractor alternateBouncerInteractor;
    public final KeyguardDismissInteractor$special$$inlined$map$1 biometricAuthenticatedRequestDismissKeyguard;
    public final DismissCallbackRegistry dismissCallbackRegistry;
    public final SafeFlow dismissKeyguardRequest;
    public final KeyguardDismissInteractor$special$$inlined$map$1 dismissKeyguardRequestWithImmediateDismissAction;
    public final KeyguardDismissInteractor$special$$inlined$map$1 dismissKeyguardRequestWithoutImmediateDismissAction;
    public final ReadonlySharedFlow keyguardDone;
    public final KeyguardRepositoryImpl keyguardRepository;
    public final CoroutineDispatcher mainDispatcher;
    public final KeyguardDismissInteractor$special$$inlined$map$1 onTrustGrantedRequestDismissKeyguard;
    public final KeyguardDismissInteractor$special$$inlined$map$1 primaryAuthenticated;
    public final PrimaryBouncerInteractor primaryBouncerInteractor;
    public final SelectedUserInteractor selectedUserInteractor;
    public final KeyguardDismissInteractor$special$$inlined$map$1 userRequestedBouncerWhenAlreadyAuthenticated;

    public KeyguardDismissInteractor(CoroutineDispatcher coroutineDispatcher, CoroutineScope coroutineScope, KeyguardRepositoryImpl keyguardRepositoryImpl, PrimaryBouncerInteractor primaryBouncerInteractor, SelectedUserInteractor selectedUserInteractor, DismissCallbackRegistry dismissCallbackRegistry, AlternateBouncerInteractor alternateBouncerInteractor, TrustRepositoryImpl trustRepositoryImpl, PowerInteractor powerInteractor) {
        this.mainDispatcher = coroutineDispatcher;
        this.keyguardRepository = keyguardRepositoryImpl;
        this.primaryBouncerInteractor = primaryBouncerInteractor;
        this.selectedUserInteractor = selectedUserInteractor;
        this.dismissCallbackRegistry = dismissCallbackRegistry;
        this.alternateBouncerInteractor = alternateBouncerInteractor;
        FlowKt__TransformKt$withIndex$$inlined$unsafeFlow$1 flowKt__TransformKt$withIndex$$inlined$unsafeFlow$1 = primaryBouncerInteractor.keyguardAuthenticatedBiometrics;
        int i = 0;
        KeyguardDismissInteractor$special$$inlined$map$1 keyguardDismissInteractor$special$$inlined$map$1 = new KeyguardDismissInteractor$special$$inlined$map$1(i);
        keyguardDismissInteractor$special$$inlined$map$1.$this_unsafeTransform$inlined = flowKt__TransformKt$withIndex$$inlined$unsafeFlow$1;
        VarHandle.storeStoreFence();
        this.biometricAuthenticatedRequestDismissKeyguard = keyguardDismissInteractor$special$$inlined$map$1;
        TrustRepositoryImpl$special$$inlined$map$4 trustAgentRequestingToDismissKeyguard = trustRepositoryImpl.getTrustAgentRequestingToDismissKeyguard();
        KeyguardDismissInteractor$special$$inlined$filter$1 keyguardDismissInteractor$special$$inlined$filter$1 = new KeyguardDismissInteractor$special$$inlined$filter$1();
        keyguardDismissInteractor$special$$inlined$filter$1.$this_unsafeTransform$inlined = trustAgentRequestingToDismissKeyguard;
        keyguardDismissInteractor$special$$inlined$filter$1.this$0 = this;
        keyguardDismissInteractor$special$$inlined$filter$1.$powerInteractor$inlined = powerInteractor;
        VarHandle.storeStoreFence();
        int i2 = 1;
        KeyguardDismissInteractor$special$$inlined$map$1 keyguardDismissInteractor$special$$inlined$map$12 = new KeyguardDismissInteractor$special$$inlined$map$1(i2);
        keyguardDismissInteractor$special$$inlined$map$12.$this_unsafeTransform$inlined = keyguardDismissInteractor$special$$inlined$filter$1;
        VarHandle.storeStoreFence();
        this.onTrustGrantedRequestDismissKeyguard = keyguardDismissInteractor$special$$inlined$map$12;
        SharedFlow sharedFlow = primaryBouncerInteractor.keyguardAuthenticatedPrimaryAuth;
        KeyguardDismissInteractor$special$$inlined$filter$2 keyguardDismissInteractor$special$$inlined$filter$2 = new KeyguardDismissInteractor$special$$inlined$filter$2(i);
        keyguardDismissInteractor$special$$inlined$filter$2.$this_unsafeTransform$inlined = sharedFlow;
        keyguardDismissInteractor$special$$inlined$filter$2.this$0 = this;
        VarHandle.storeStoreFence();
        KeyguardDismissInteractor$special$$inlined$map$1 keyguardDismissInteractor$special$$inlined$map$13 = new KeyguardDismissInteractor$special$$inlined$map$1(2);
        keyguardDismissInteractor$special$$inlined$map$13.$this_unsafeTransform$inlined = keyguardDismissInteractor$special$$inlined$filter$2;
        VarHandle.storeStoreFence();
        this.primaryAuthenticated = keyguardDismissInteractor$special$$inlined$map$13;
        FlowKt__TransformKt$withIndex$$inlined$unsafeFlow$1 flowKt__TransformKt$withIndex$$inlined$unsafeFlow$12 = primaryBouncerInteractor.userRequestedBouncerWhenAlreadyAuthenticated;
        KeyguardDismissInteractor$special$$inlined$filter$2 keyguardDismissInteractor$special$$inlined$filter$22 = new KeyguardDismissInteractor$special$$inlined$filter$2(i2);
        keyguardDismissInteractor$special$$inlined$filter$22.$this_unsafeTransform$inlined = flowKt__TransformKt$withIndex$$inlined$unsafeFlow$12;
        keyguardDismissInteractor$special$$inlined$filter$22.this$0 = this;
        VarHandle.storeStoreFence();
        KeyguardDismissInteractor$special$$inlined$map$1 keyguardDismissInteractor$special$$inlined$map$14 = new KeyguardDismissInteractor$special$$inlined$map$1(3);
        keyguardDismissInteractor$special$$inlined$map$14.$this_unsafeTransform$inlined = keyguardDismissInteractor$special$$inlined$filter$22;
        VarHandle.storeStoreFence();
        this.userRequestedBouncerWhenAlreadyAuthenticated = keyguardDismissInteractor$special$$inlined$map$14;
        this.keyguardDone = keyguardRepositoryImpl.keyguardDone;
        SafeFlow safeFlowSample = FlowKt.sample(kotlinx.coroutines.flow.FlowKt.merge(keyguardDismissInteractor$special$$inlined$map$1, keyguardDismissInteractor$special$$inlined$map$12, keyguardDismissInteractor$special$$inlined$map$13, keyguardDismissInteractor$special$$inlined$map$14), keyguardRepositoryImpl.dismissAction);
        this.dismissKeyguardRequest = safeFlowSample;
        KeyguardDismissInteractor$special$$inlined$filter$4 keyguardDismissInteractor$special$$inlined$filter$4 = new KeyguardDismissInteractor$special$$inlined$filter$4(i);
        keyguardDismissInteractor$special$$inlined$filter$4.$this_unsafeTransform$inlined = safeFlowSample;
        VarHandle.storeStoreFence();
        KeyguardDismissInteractor$special$$inlined$map$1 keyguardDismissInteractor$special$$inlined$map$15 = new KeyguardDismissInteractor$special$$inlined$map$1(4);
        keyguardDismissInteractor$special$$inlined$map$15.$this_unsafeTransform$inlined = keyguardDismissInteractor$special$$inlined$filter$4;
        VarHandle.storeStoreFence();
        this.dismissKeyguardRequestWithImmediateDismissAction = keyguardDismissInteractor$special$$inlined$map$15;
        KeyguardDismissInteractor$special$$inlined$filter$4 keyguardDismissInteractor$special$$inlined$filter$42 = new KeyguardDismissInteractor$special$$inlined$filter$4(i2);
        keyguardDismissInteractor$special$$inlined$filter$42.$this_unsafeTransform$inlined = safeFlowSample;
        VarHandle.storeStoreFence();
        KeyguardDismissInteractor$special$$inlined$map$1 keyguardDismissInteractor$special$$inlined$map$16 = new KeyguardDismissInteractor$special$$inlined$map$1(5);
        keyguardDismissInteractor$special$$inlined$map$16.$this_unsafeTransform$inlined = keyguardDismissInteractor$special$$inlined$filter$42;
        VarHandle.storeStoreFence();
        this.dismissKeyguardRequestWithoutImmediateDismissAction = keyguardDismissInteractor$special$$inlined$map$16;
    }
}
