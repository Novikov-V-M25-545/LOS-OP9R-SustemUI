package com.android.settingslib.dream;

import android.content.Context;
import android.provider.Settings;
import java.util.Set;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DreamBackend {
    public static DreamBackend sInstance;
    public Context mContext;
    public boolean mDreamsActivatedOnDockByDefault;
    public boolean mDreamsActivatedOnPosturedByDefault;
    public boolean mDreamsActivatedOnSleepByDefault;
    public Set mSupportedComplications;

    private int getWhenToDreamSetting(boolean z) {
        boolean z2 = this.mDreamsActivatedOnPosturedByDefault;
        boolean z3 = this.mDreamsActivatedOnSleepByDefault;
        boolean z4 = this.mDreamsActivatedOnDockByDefault;
        if (!z) {
            z4 = Settings.Secure.getInt(this.mContext.getContentResolver(), "screensaver_activate_on_dock", z4 ? 1 : 0) == 1;
        }
        if (!z) {
            z3 = Settings.Secure.getInt(this.mContext.getContentResolver(), "screensaver_activate_on_sleep", z3 ? 1 : 0) == 1;
        }
        if (!z) {
            z2 = Settings.Secure.getInt(this.mContext.getContentResolver(), "screensaver_activate_on_postured", z2 ? 1 : 0) == 1;
        }
        if (z4 && z3) {
            return 3;
        }
        if (z3) {
            return 0;
        }
        if (z4) {
            return 1;
        }
        return z2 ? 2 : 4;
    }

    public void setSupportedComplications(Set set) {
        this.mSupportedComplications = set;
    }
}
