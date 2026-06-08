package com.android.systemui.bouncer.shared.model;

import com.android.systemui.authentication.shared.model.AuthenticationMethodModel;
import com.android.wm.shell.R;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class BouncerMessageStrings {
    public static final Pair EmptyMessage = new Pair(0, 0);
    public static final BouncerMessageStrings INSTANCE = null;

    public static Pair authRequiredForSecureLockDevicePrimaryAuth(AuthenticationMethodModel authenticationMethodModel) {
        Integer numValueOf = Integer.valueOf(R.string.kg_prompt_title_after_secure_lock_device);
        return Intrinsics.areEqual(authenticationMethodModel, AuthenticationMethodModel.Pattern.INSTANCE) ? new Pair(numValueOf, Integer.valueOf(R.string.keyguard_enter_pattern)) : Intrinsics.areEqual(authenticationMethodModel, AuthenticationMethodModel.Password.INSTANCE) ? new Pair(numValueOf, Integer.valueOf(R.string.keyguard_enter_password)) : Intrinsics.areEqual(authenticationMethodModel, AuthenticationMethodModel.Pin.INSTANCE) ? new Pair(numValueOf, Integer.valueOf(R.string.keyguard_enter_pin)) : EmptyMessage;
    }

    public static Pair authRequiredForSecureLockDeviceStrongBiometricAuth(boolean z, boolean z2) {
        Integer numValueOf = Integer.valueOf(R.string.kg_prompt_title_after_secure_lock_device);
        return (z && z2) ? new Pair(numValueOf, Integer.valueOf(R.string.kg_prompt_subtitle_for_secure_lock_device_biometric_auth_coex)) : z ? new Pair(numValueOf, Integer.valueOf(R.string.kg_prompt_subtitle_for_secure_lock_device_biometric_auth_fingerprint)) : z2 ? new Pair(numValueOf, Integer.valueOf(R.string.kg_prompt_subtitle_for_secure_lock_device_biometric_auth_face)) : EmptyMessage;
    }

    public static Pair class3AuthLockedOut(AuthenticationMethodModel authenticationMethodModel, boolean z) {
        Integer numValueOf = Integer.valueOf(R.string.kg_bio_too_many_attempts_pin);
        Integer numValueOf2 = Integer.valueOf(R.string.kg_bio_too_many_attempts_password);
        Integer numValueOf3 = Integer.valueOf(R.string.kg_bio_too_many_attempts_pattern);
        AuthenticationMethodModel.Pin pin = AuthenticationMethodModel.Pin.INSTANCE;
        AuthenticationMethodModel.Password password = AuthenticationMethodModel.Password.INSTANCE;
        AuthenticationMethodModel.Pattern pattern = AuthenticationMethodModel.Pattern.INSTANCE;
        if (z) {
            if (Intrinsics.areEqual(authenticationMethodModel, pattern)) {
                return new Pair(Integer.valueOf(R.string.kg_prompt_title_after_secure_lock_device), numValueOf3);
            }
            if (Intrinsics.areEqual(authenticationMethodModel, password)) {
                return new Pair(Integer.valueOf(R.string.kg_prompt_title_after_secure_lock_device), numValueOf2);
            }
            if (Intrinsics.areEqual(authenticationMethodModel, pin)) {
                return new Pair(Integer.valueOf(R.string.kg_prompt_title_after_secure_lock_device), numValueOf);
            }
        } else {
            if (Intrinsics.areEqual(authenticationMethodModel, pattern)) {
                return new Pair(Integer.valueOf(R.string.keyguard_enter_pattern), numValueOf3);
            }
            if (Intrinsics.areEqual(authenticationMethodModel, password)) {
                return new Pair(Integer.valueOf(R.string.keyguard_enter_password), numValueOf2);
            }
            if (Intrinsics.areEqual(authenticationMethodModel, pin)) {
                return new Pair(Integer.valueOf(R.string.keyguard_enter_pin), numValueOf);
            }
        }
        return EmptyMessage;
    }

    public static Pair defaultMessage(AuthenticationMethodModel authenticationMethodModel, boolean z, boolean z2, boolean z3) {
        if (z3) {
            return Intrinsics.areEqual(authenticationMethodModel, AuthenticationMethodModel.Biometric.INSTANCE) ? authRequiredForSecureLockDeviceStrongBiometricAuth(z, z2) : authRequiredForSecureLockDevicePrimaryAuth(authenticationMethodModel);
        }
        if (Intrinsics.areEqual(authenticationMethodModel, AuthenticationMethodModel.Pattern.INSTANCE)) {
            return new Pair(Integer.valueOf(z ? R.string.kg_unlock_with_pattern_or_fp : R.string.keyguard_enter_pattern), 0);
        }
        if (Intrinsics.areEqual(authenticationMethodModel, AuthenticationMethodModel.Password.INSTANCE)) {
            return new Pair(Integer.valueOf(z ? R.string.kg_unlock_with_password_or_fp : R.string.keyguard_enter_password), 0);
        }
        if (Intrinsics.areEqual(authenticationMethodModel, AuthenticationMethodModel.Pin.INSTANCE)) {
            return new Pair(Integer.valueOf(z ? R.string.kg_unlock_with_pin_or_fp : R.string.keyguard_enter_pin), 0);
        }
        return EmptyMessage;
    }

    public static Pair incorrectFaceInput(AuthenticationMethodModel authenticationMethodModel, boolean z) {
        Integer numValueOf = Integer.valueOf(R.string.kg_prompt_title_after_secure_lock_device);
        Integer numValueOf2 = Integer.valueOf(R.string.bouncer_face_not_recognized);
        AuthenticationMethodModel.Pin pin = AuthenticationMethodModel.Pin.INSTANCE;
        AuthenticationMethodModel.Password password = AuthenticationMethodModel.Password.INSTANCE;
        AuthenticationMethodModel.Pattern pattern = AuthenticationMethodModel.Pattern.INSTANCE;
        AuthenticationMethodModel.Biometric biometric = AuthenticationMethodModel.Biometric.INSTANCE;
        if (z) {
            if (Intrinsics.areEqual(authenticationMethodModel, biometric)) {
                return new Pair(numValueOf, numValueOf2);
            }
            if (Intrinsics.areEqual(authenticationMethodModel, pattern)) {
                return new Pair(Integer.valueOf(R.string.kg_unlock_with_pattern_or_fp), numValueOf2);
            }
            if (Intrinsics.areEqual(authenticationMethodModel, password)) {
                return new Pair(Integer.valueOf(R.string.kg_unlock_with_password_or_fp), numValueOf2);
            }
            if (Intrinsics.areEqual(authenticationMethodModel, pin)) {
                return new Pair(Integer.valueOf(R.string.kg_unlock_with_pin_or_fp), numValueOf2);
            }
        } else {
            if (Intrinsics.areEqual(authenticationMethodModel, biometric)) {
                return new Pair(numValueOf, numValueOf2);
            }
            if (Intrinsics.areEqual(authenticationMethodModel, pattern)) {
                return new Pair(numValueOf2, Integer.valueOf(R.string.kg_bio_try_again_or_pattern));
            }
            if (Intrinsics.areEqual(authenticationMethodModel, password)) {
                return new Pair(numValueOf2, Integer.valueOf(R.string.kg_bio_try_again_or_password));
            }
            if (Intrinsics.areEqual(authenticationMethodModel, pin)) {
                return new Pair(numValueOf2, Integer.valueOf(R.string.kg_bio_try_again_or_pin));
            }
        }
        return EmptyMessage;
    }

    public static Pair trustAgentDisabled(AuthenticationMethodModel authenticationMethodModel, boolean z) {
        Integer numValueOf = Integer.valueOf(R.string.kg_trust_agent_disabled);
        if (Intrinsics.areEqual(authenticationMethodModel, AuthenticationMethodModel.Pattern.INSTANCE)) {
            return new Pair(Integer.valueOf(z ? R.string.kg_unlock_with_pattern_or_fp : R.string.keyguard_enter_pattern), numValueOf);
        }
        if (Intrinsics.areEqual(authenticationMethodModel, AuthenticationMethodModel.Password.INSTANCE)) {
            return new Pair(Integer.valueOf(z ? R.string.kg_unlock_with_password_or_fp : R.string.keyguard_enter_password), numValueOf);
        }
        if (Intrinsics.areEqual(authenticationMethodModel, AuthenticationMethodModel.Pin.INSTANCE)) {
            return new Pair(Integer.valueOf(z ? R.string.kg_unlock_with_pin_or_fp : R.string.keyguard_enter_pin), numValueOf);
        }
        return EmptyMessage;
    }
}
