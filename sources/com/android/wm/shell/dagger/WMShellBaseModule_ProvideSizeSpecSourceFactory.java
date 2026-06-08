package com.android.wm.shell.dagger;

import android.content.Context;
import com.android.wm.shell.common.pip.PhoneSizeSpecSource;
import com.android.wm.shell.common.pip.PipDisplayLayoutState;
import dagger.internal.Provider;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class WMShellBaseModule_ProvideSizeSpecSourceFactory implements Provider {
    public static PhoneSizeSpecSource provideSizeSpecSource(Context context, PipDisplayLayoutState pipDisplayLayoutState) {
        PhoneSizeSpecSource phoneSizeSpecSource = new PhoneSizeSpecSource();
        phoneSizeSpecSource.context = context;
        phoneSizeSpecSource.pipDisplayLayoutState = pipDisplayLayoutState;
        phoneSizeSpecSource.mSystemPreferredDefaultSizePercent = 0.6f;
        phoneSizeSpecSource.mSystemPreferredMinimumSizePercent = 0.5f;
        phoneSizeSpecSource.mSquareDisplayThresholdForSystemPreferredSize = 0.95f;
        phoneSizeSpecSource.mSystemPreferredDefaultSizePercentForSquareDisplay = 0.5f;
        phoneSizeSpecSource.mSystemPreferredMinimumSizePercentForSquareDisplay = 0.4f;
        pipDisplayLayoutState.addDisplayIdListener(phoneSizeSpecSource);
        phoneSizeSpecSource.reloadResources();
        VarHandle.storeStoreFence();
        return phoneSizeSpecSource;
    }
}
