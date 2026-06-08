package com.android.systemui.screencapture.ui.viewmodel;

import androidx.compose.runtime.ParcelableSnapshotMutableState;
import com.android.systemui.lifecycle.HydratedActivatable;
import com.android.systemui.screencapture.common.shared.model.ScreenCaptureType;
import com.android.systemui.screencapture.domain.interactor.ScreenCaptureUiInteractor;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ScreenCaptureUiViewModel extends HydratedActivatable {
    public ScreenCaptureUiInteractor interactor;
    public ParcelableSnapshotMutableState state$delegate;
    public ScreenCaptureType type;
}
