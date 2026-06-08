package com.android.systemui.biometrics;

import com.android.wm.shell.R;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class BiometricAuthIconAssets {
    public static final List sfpsFpToErrorAssets = Arrays.asList(Integer.valueOf(R.raw.biometricprompt_sfps_fingerprint_to_error), Integer.valueOf(R.raw.biometricprompt_sfps_fingerprint_to_error_90), Integer.valueOf(R.raw.biometricprompt_sfps_fingerprint_to_error_180), Integer.valueOf(R.raw.biometricprompt_sfps_fingerprint_to_error_270), Integer.valueOf(R.raw.biometricprompt_sfps_rear_display_fingerprint_to_error), Integer.valueOf(R.raw.biometricprompt_sfps_rear_display_fingerprint_to_error_90), Integer.valueOf(R.raw.biometricprompt_sfps_rear_display_fingerprint_to_error_180), Integer.valueOf(R.raw.biometricprompt_sfps_rear_display_fingerprint_to_error_270));
    public static final List sfpsFpToUnlockAssets = Arrays.asList(Integer.valueOf(R.raw.biometricprompt_sfps_fingerprint_to_unlock), Integer.valueOf(R.raw.biometricprompt_sfps_fingerprint_to_unlock_90), Integer.valueOf(R.raw.biometricprompt_sfps_fingerprint_to_unlock_180), Integer.valueOf(R.raw.biometricprompt_sfps_fingerprint_to_unlock_270), Integer.valueOf(R.raw.biometricprompt_sfps_rear_display_fingerprint_to_unlock), Integer.valueOf(R.raw.biometricprompt_sfps_rear_display_fingerprint_to_unlock_90), Integer.valueOf(R.raw.biometricprompt_sfps_rear_display_fingerprint_to_unlock_180), Integer.valueOf(R.raw.biometricprompt_sfps_rear_display_fingerprint_to_unlock_270));
    public static final List sfpsFpToSuccessAssets = Arrays.asList(Integer.valueOf(R.raw.biometricprompt_sfps_fingerprint_to_success), Integer.valueOf(R.raw.biometricprompt_sfps_fingerprint_to_success_90), Integer.valueOf(R.raw.biometricprompt_sfps_fingerprint_to_success_180), Integer.valueOf(R.raw.biometricprompt_sfps_fingerprint_to_success_270), Integer.valueOf(R.raw.biometricprompt_sfps_rear_display_fingerprint_to_success), Integer.valueOf(R.raw.biometricprompt_sfps_rear_display_fingerprint_to_success_90), Integer.valueOf(R.raw.biometricprompt_sfps_rear_display_fingerprint_to_success_180), Integer.valueOf(R.raw.biometricprompt_sfps_rear_display_fingerprint_to_success_270));

    public static boolean animatingFromSfpsAuthenticating(int i) {
        return sfpsFpToErrorAssets.contains(Integer.valueOf(i)) || sfpsFpToUnlockAssets.contains(Integer.valueOf(i)) || sfpsFpToSuccessAssets.contains(Integer.valueOf(i));
    }
}
