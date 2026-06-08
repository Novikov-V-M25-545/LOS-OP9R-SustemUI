package com.android.systemui.media.dialog;

import android.os.Handler;
import java.lang.invoke.VarHandle;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class MediaSwitchingController$$ExternalSyntheticLambda0 implements Consumer {
    public /* synthetic */ MediaSwitchingController f$0;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        MediaSwitchingController mediaSwitchingController = this.f$0;
        mediaSwitchingController.getClass();
        mediaSwitchingController.mInAudioSharing = ((Boolean) obj).booleanValue();
        MediaOutputBaseDialog mediaOutputBaseDialog = (MediaOutputBaseDialog) mediaSwitchingController.mCallback;
        Handler handler = mediaOutputBaseDialog.mMainThreadHandler;
        MediaOutputBaseDialog$$ExternalSyntheticLambda0 mediaOutputBaseDialog$$ExternalSyntheticLambda0 = new MediaOutputBaseDialog$$ExternalSyntheticLambda0(1);
        mediaOutputBaseDialog$$ExternalSyntheticLambda0.f$0 = mediaOutputBaseDialog;
        VarHandle.storeStoreFence();
        handler.post(mediaOutputBaseDialog$$ExternalSyntheticLambda0);
    }
}
