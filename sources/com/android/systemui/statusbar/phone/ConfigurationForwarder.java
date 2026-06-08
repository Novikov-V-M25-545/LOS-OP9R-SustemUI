package com.android.systemui.statusbar.phone;

import android.content.res.Configuration;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public interface ConfigurationForwarder {
    void dispatchOnMovedToDisplay(int i, Configuration configuration);

    void onConfigurationChanged(Configuration configuration);
}
