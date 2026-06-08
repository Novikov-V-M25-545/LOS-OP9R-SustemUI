package com.android.systemui.keyguard.ui.viewmodel;

import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.common.shared.model.Text;
import com.android.systemui.keyguard.domain.interactor.KeyguardTouchHandlingInteractor;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class KeyguardSettingsMenuViewModel {
    public Icon.Resource icon;
    public KeyguardTouchHandlingInteractor interactor;
    public ReadonlyStateFlow isVisible;
    public ReadonlyStateFlow shouldOpenSettings;
    public Text.Resource text;
    public ChannelFlowTransformLatest textSize;
}
