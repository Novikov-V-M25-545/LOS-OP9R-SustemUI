package com.android.wm.shell.dagger;

import android.content.Context;
import android.content.res.Resources;
import android.os.SystemProperties;
import com.android.wm.shell.R;
import com.android.wm.shell.common.pip.PhonePipKeepClearAlgorithm;
import com.android.wm.shell.common.pip.PipDisplayLayoutState;
import dagger.internal.Provider;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class WMShellBaseModule_ProvidePhonePipKeepClearAlgorithmFactory implements Provider {
    public static PhonePipKeepClearAlgorithm providePhonePipKeepClearAlgorithm(Context context, PipDisplayLayoutState pipDisplayLayoutState) {
        PhonePipKeepClearAlgorithm phonePipKeepClearAlgorithm = new PhonePipKeepClearAlgorithm();
        phonePipKeepClearAlgorithm.mKeepClearAreaGravityEnabled = SystemProperties.getBoolean("persist.wm.debug.enable_pip_keep_clear_algorithm_gravity", false);
        Resources resources = context.getResources();
        phonePipKeepClearAlgorithm.mKeepClearAreasPadding = resources.getDimensionPixelSize(R.dimen.pip_keep_clear_areas_padding);
        phonePipKeepClearAlgorithm.mImeOffset = resources.getDimensionPixelSize(R.dimen.pip_ime_offset);
        pipDisplayLayoutState.addDisplayIdListener(phonePipKeepClearAlgorithm);
        return phonePipKeepClearAlgorithm;
    }
}
