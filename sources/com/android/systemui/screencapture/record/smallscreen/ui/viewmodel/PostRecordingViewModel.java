package com.android.systemui.screencapture.record.smallscreen.ui.viewmodel;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.android.systemui.lifecycle.HydratedActivatable;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.screencapture.common.ui.viewmodel.DrawableLoaderViewModel;
import com.android.systemui.screencapture.common.ui.viewmodel.DrawableLoaderViewModelImpl;
import com.android.systemui.screencapture.domain.interactor.ScreenCaptureUiInteractor;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class PostRecordingViewModel extends HydratedActivatable implements DrawableLoaderViewModel {
    public ActivityStarter activityStarter;
    public Context context;
    public DrawableLoaderViewModelImpl drawableLoaderViewModelImpl;
    public ScreenCaptureUiInteractor screenCaptureUiInteractor;
    public Uri videoUri;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public interface Factory {
        PostRecordingViewModel create(Uri uri);
    }

    @Override // com.android.systemui.screencapture.common.ui.viewmodel.DrawableLoaderViewModel
    public final Object loadDrawable(int i, Context context, Continuation continuation) {
        return this.drawableLoaderViewModelImpl.loadDrawable(i, context, continuation);
    }

    public final void startVideoActivity(String str, String str2) {
        this.activityStarter.startActivity(Intent.createChooser(new Intent(str).setDataAndType(this.videoUri, "video/mp4").putExtra("android.intent.extra.STREAM", this.videoUri), str2).setFlags(268435456), true);
    }
}
