package androidx.fragment.app.strictmode;

import androidx.fragment.app.Fragment;
import androidx.preference.PreferenceFragmentCompat;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class SetTargetFragmentUsageViolation extends TargetFragmentUsageViolation {
    private final int requestCode;
    private final Fragment targetFragment;

    public SetTargetFragmentUsageViolation(Fragment fragment, PreferenceFragmentCompat preferenceFragmentCompat) {
        super(fragment, "Attempting to set target fragment " + preferenceFragmentCompat + " with request code 0 for fragment " + fragment);
        this.targetFragment = preferenceFragmentCompat;
        this.requestCode = 0;
    }
}
