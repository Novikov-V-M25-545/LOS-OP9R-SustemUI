package com.android.systemui.screencapture.sharescreen.largescreen.ui.viewmodel;

import android.content.Context;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import com.android.systemui.lifecycle.HydratedActivatable;
import com.android.systemui.screencapture.common.ui.viewmodel.DrawableLoaderViewModel;
import com.android.systemui.screencapture.common.ui.viewmodel.DrawableLoaderViewModelImpl;
import com.android.systemui.screencapture.domain.interactor.ScreenCaptureUiInteractor;
import com.android.systemui.statusbar.featurepods.sharescreen.domain.interactor.ShareScreenPrivacyIndicatorInteractor;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class PreShareToolbarViewModel extends HydratedActivatable implements DrawableLoaderViewModel {
    public DrawableLoaderViewModelImpl drawableLoaderViewModelImpl;
    public ScreenCaptureUiInteractor screenCaptureUiInteractor;
    public ParcelableSnapshotMutableState selectedScreenCaptureTarget$delegate;
    public ShareScreenPrivacyIndicatorInteractor shareScreenPrivacyIndicatorInteractor;

    @Override // com.android.systemui.screencapture.common.ui.viewmodel.DrawableLoaderViewModel
    public final Object loadDrawable(int i, Context context, Continuation continuation) {
        return this.drawableLoaderViewModelImpl.loadDrawable(i, context, continuation);
    }
}
