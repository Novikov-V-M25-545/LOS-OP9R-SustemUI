package com.android.settingslib.applications;

import android.content.res.Configuration;
import android.content.res.Resources;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class InterestingConfigChanges {
    public final int mFlags;
    public final Configuration mLastConfiguration = new Configuration();

    public InterestingConfigChanges(int i) {
        this.mFlags = i;
    }

    public final boolean applyNewConfig(Resources resources) {
        Configuration configuration = resources.getConfiguration();
        Configuration configuration2 = this.mLastConfiguration;
        return (this.mFlags & configuration2.updateFrom(Configuration.generateDelta(configuration2, configuration))) != 0;
    }
}
