package com.android.systemui.keyguard.domain.interactor;

import com.android.settingslib.bluetooth.BluetoothUtils$$ExternalSyntheticOutline0;
import com.android.systemui.keyguard.data.repository.KeyguardTransitionRepositoryImpl;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class KeyguardDismissTransitionInteractor {
    public static final String TAG = Reflection.getOrCreateKotlinClass(KeyguardDismissTransitionInteractor.class).getSimpleName();
    public final FromAlternateBouncerTransitionInteractor fromAlternateBouncerTransitionInteractor;
    public final FromAodTransitionInteractor fromAodTransitionInteractor;
    public final FromDozingTransitionInteractor fromDozingTransitionInteractor;
    public final FromLockscreenTransitionInteractor fromLockscreenTransitionInteractor;
    public final FromOccludedTransitionInteractor fromOccludedTransitionInteractor;
    public final FromPrimaryBouncerTransitionInteractor fromPrimaryBouncerTransitionInteractor;
    public final KeyguardTransitionRepositoryImpl repository;
    public final CoroutineScope scope;

    public KeyguardDismissTransitionInteractor(CoroutineScope coroutineScope, KeyguardTransitionRepositoryImpl keyguardTransitionRepositoryImpl, FromLockscreenTransitionInteractor fromLockscreenTransitionInteractor, FromPrimaryBouncerTransitionInteractor fromPrimaryBouncerTransitionInteractor, FromAodTransitionInteractor fromAodTransitionInteractor, FromAlternateBouncerTransitionInteractor fromAlternateBouncerTransitionInteractor, FromDozingTransitionInteractor fromDozingTransitionInteractor, FromOccludedTransitionInteractor fromOccludedTransitionInteractor) {
        this.scope = coroutineScope;
        this.repository = keyguardTransitionRepositoryImpl;
        this.fromLockscreenTransitionInteractor = fromLockscreenTransitionInteractor;
        this.fromPrimaryBouncerTransitionInteractor = fromPrimaryBouncerTransitionInteractor;
        this.fromAodTransitionInteractor = fromAodTransitionInteractor;
        this.fromAlternateBouncerTransitionInteractor = fromAlternateBouncerTransitionInteractor;
        this.fromDozingTransitionInteractor = fromDozingTransitionInteractor;
        this.fromOccludedTransitionInteractor = fromOccludedTransitionInteractor;
    }

    public static void startDismissKeyguardTransition$default(KeyguardDismissTransitionInteractor keyguardDismissTransitionInteractor, String str) {
        keyguardDismissTransitionInteractor.getClass();
        BluetoothUtils$$ExternalSyntheticOutline0.m("#startDismissKeyguardTransition(reason=", str, ")", TAG);
        BuildersKt.launch$default(keyguardDismissTransitionInteractor.scope, null, null, new KeyguardDismissTransitionInteractor$startDismissKeyguardTransition$1(keyguardDismissTransitionInteractor, str, null, null), 3);
    }
}
