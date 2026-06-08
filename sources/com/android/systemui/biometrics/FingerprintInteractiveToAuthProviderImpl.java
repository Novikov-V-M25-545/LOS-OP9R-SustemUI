package com.android.systemui.biometrics;

import android.content.Context;
import android.provider.Settings;
import com.android.systemui.util.settings.SecureSettings;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class FingerprintInteractiveToAuthProviderImpl implements FingerprintInteractiveToAuthProvider {
    public Context context;
    public int defaultValue;
    public Flow enabledForCurrentUser;
    public SecureSettings secureSettings;

    public final boolean isEnabled(int i) {
        int intForUser = Settings.Secure.getIntForUser(this.context.getContentResolver(), "sfps_performant_auth_enabled_v2", -1, i);
        if (intForUser == -1) {
            intForUser = this.defaultValue;
            Settings.Secure.putIntForUser(this.context.getContentResolver(), "sfps_performant_auth_enabled_v2", intForUser, i);
        }
        return intForUser == 0;
    }
}
