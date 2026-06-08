package com.android.systemui.bouncer.domain.interactor;

import com.android.keyguard.KeyguardSecurityModel;
import com.android.systemui.authentication.shared.model.AuthenticationMethodModel;
import com.android.systemui.bouncer.shared.model.BouncerMessageModel;
import com.android.systemui.bouncer.shared.model.BouncerMessageStrings;
import com.android.systemui.bouncer.shared.model.Message;
import com.android.wm.shell.R;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class BouncerMessageInteractorKt {
    public static final BouncerMessageModel defaultMessage(KeyguardSecurityModel.SecurityMode securityMode, String str, boolean z, boolean z2, boolean z3) {
        if (z3 && str != null) {
            return new BouncerMessageModel(new Message(null, Integer.valueOf(R.string.kg_prompt_title_after_secure_lock_device), 13), new Message(str, null, 14));
        }
        BouncerMessageStrings bouncerMessageStrings = BouncerMessageStrings.INSTANCE;
        Message message = toMessage(BouncerMessageStrings.defaultMessage(toAuthModel(securityMode), z, z2, false)).message;
        return new BouncerMessageModel(new Message(null, message != null ? message.messageResId : null, 13), new Message(str, null, 14));
    }

    public static final AuthenticationMethodModel toAuthModel(KeyguardSecurityModel.SecurityMode securityMode) {
        switch (securityMode.ordinal()) {
            case 0:
            case 1:
                return AuthenticationMethodModel.None.INSTANCE;
            case 2:
                return AuthenticationMethodModel.Pattern.INSTANCE;
            case 3:
                return AuthenticationMethodModel.Password.INSTANCE;
            case 4:
                return AuthenticationMethodModel.Pin.INSTANCE;
            case 5:
            case 6:
                return AuthenticationMethodModel.Sim.INSTANCE;
            case 7:
                return AuthenticationMethodModel.Biometric.INSTANCE;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public static final BouncerMessageModel toMessage(Pair pair) {
        return new BouncerMessageModel(new Message(null, (Integer) pair.getFirst(), 13), new Message(null, (Integer) pair.getSecond(), 13));
    }
}
