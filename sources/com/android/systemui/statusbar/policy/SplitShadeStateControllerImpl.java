package com.android.systemui.statusbar.policy;

import android.content.res.Resources;
import com.android.systemui.flags.FeatureFlags;
import com.android.systemui.flags.FeatureFlagsClassicDebug;
import com.android.systemui.flags.Flags;
import com.android.wm.shell.R;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class SplitShadeStateControllerImpl {
    public final FeatureFlags featureFlags;

    public SplitShadeStateControllerImpl(FeatureFlags featureFlags) {
        this.featureFlags = featureFlags;
    }

    public final boolean shouldUseSplitNotificationShade(Resources resources) {
        if (resources.getBoolean(R.bool.config_use_split_notification_shade)) {
            return true;
        }
        return ((FeatureFlagsClassicDebug) this.featureFlags).isEnabledInternal(Flags.LOCKSCREEN_ENABLE_LANDSCAPE) && resources.getBoolean(R.bool.force_config_use_split_notification_shade);
    }
}
