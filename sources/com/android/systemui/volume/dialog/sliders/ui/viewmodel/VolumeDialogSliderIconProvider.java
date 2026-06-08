package com.android.systemui.volume.dialog.sliders.ui.viewmodel;

import android.content.Context;
import com.android.settingslib.volume.domain.interactor.AudioVolumeInteractor;
import com.android.systemui.statusbar.policy.domain.interactor.ZenModeInteractor;
import kotlin.coroutines.CoroutineContext;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class VolumeDialogSliderIconProvider {
    public AudioVolumeInteractor audioVolumeInteractor;
    public Context context;
    public CoroutineContext uiBackgroundContext;
    public ZenModeInteractor zenModeInteractor;
}
