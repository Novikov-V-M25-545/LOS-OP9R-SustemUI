package com.android.systemui.keyguard.data.repository;

import android.util.Log;
import com.android.internal.widget.LockPatternUtils;
import com.android.systemui.keyguard.shared.model.AuthenticationFlags;
import com.android.systemui.user.data.repository.UserRepositoryImpl;
import kotlin.Pair;
import kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$unsafeFlow$1;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class StrongAuthTracker extends LockPatternUtils.StrongAuthTracker {
    public StateFlowImpl _authFlags;
    public StateFlowImpl _nonStrongBiometricAllowed;
    public ChannelFlowTransformLatest currentUserAuthFlags;
    public FlowKt__ZipKt$combine$$inlined$unsafeFlow$1 isNonStrongBiometricAllowed;
    public StrongAuthTracker$special$$inlined$map$2 isStrongBiometricAllowed;
    public UserRepositoryImpl userRepository;

    public final void onIsNonStrongBiometricAllowedChanged(int i) {
        boolean zIsNonStrongBiometricAllowedAfterIdleTimeout = isNonStrongBiometricAllowedAfterIdleTimeout(i);
        StateFlowImpl stateFlowImpl = this._nonStrongBiometricAllowed;
        Pair pair = new Pair(Integer.valueOf(i), Boolean.valueOf(zIsNonStrongBiometricAllowedAfterIdleTimeout));
        stateFlowImpl.getClass();
        stateFlowImpl.updateState(null, pair);
        Log.d("BiometricsRepositoryImpl", "onIsNonStrongBiometricAllowedChanged for userId: " + i + ", " + zIsNonStrongBiometricAllowedAfterIdleTimeout);
    }

    public final void onStrongAuthRequiredChanged(int i) {
        int strongAuthForUser = getStrongAuthForUser(i);
        StateFlowImpl stateFlowImpl = this._authFlags;
        AuthenticationFlags authenticationFlags = new AuthenticationFlags(i, strongAuthForUser);
        stateFlowImpl.getClass();
        stateFlowImpl.updateState(null, authenticationFlags);
        Log.d("BiometricsRepositoryImpl", "onStrongAuthRequiredChanged for userId: " + i + ", flag value: " + strongAuthForUser);
    }
}
