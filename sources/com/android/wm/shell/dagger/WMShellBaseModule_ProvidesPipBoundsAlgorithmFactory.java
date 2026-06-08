package com.android.wm.shell.dagger;

import android.content.Context;
import com.android.wm.shell.common.pip.PhonePipKeepClearAlgorithm;
import com.android.wm.shell.common.pip.PhoneSizeSpecSource;
import com.android.wm.shell.common.pip.PipBoundsAlgorithm;
import com.android.wm.shell.common.pip.PipBoundsState;
import com.android.wm.shell.common.pip.PipDisplayLayoutState;
import com.android.wm.shell.common.pip.PipSnapAlgorithm;
import dagger.internal.Provider;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class WMShellBaseModule_ProvidesPipBoundsAlgorithmFactory implements Provider {
    public static PipBoundsAlgorithm providesPipBoundsAlgorithm(Context context, PipBoundsState pipBoundsState, PipSnapAlgorithm pipSnapAlgorithm, PhonePipKeepClearAlgorithm phonePipKeepClearAlgorithm, PipDisplayLayoutState pipDisplayLayoutState, PhoneSizeSpecSource phoneSizeSpecSource) {
        PipBoundsAlgorithm pipBoundsAlgorithm = new PipBoundsAlgorithm();
        pipBoundsAlgorithm.mPipBoundsState = pipBoundsState;
        pipBoundsAlgorithm.mSnapAlgorithm = pipSnapAlgorithm;
        pipBoundsAlgorithm.mPipKeepClearAlgorithm = phonePipKeepClearAlgorithm;
        pipBoundsAlgorithm.mPipDisplayLayoutState = pipDisplayLayoutState;
        pipDisplayLayoutState.addDisplayIdListener(pipBoundsAlgorithm);
        pipBoundsAlgorithm.mSizeSpecSource = phoneSizeSpecSource;
        pipBoundsAlgorithm.reloadResources$1(context);
        pipBoundsState.setAspectRatio(pipBoundsAlgorithm.mDefaultAspectRatio);
        VarHandle.storeStoreFence();
        return pipBoundsAlgorithm;
    }
}
