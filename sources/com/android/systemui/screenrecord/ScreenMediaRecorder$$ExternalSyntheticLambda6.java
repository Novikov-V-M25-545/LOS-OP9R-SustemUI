package com.android.systemui.screenrecord;

import android.media.MediaRecorder;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ScreenMediaRecorder$$ExternalSyntheticLambda6 implements MediaRecorder.OnInfoListener {
    public /* synthetic */ ScreenMediaRecorder f$0;

    @Override // android.media.MediaRecorder.OnInfoListener
    public final void onInfo(MediaRecorder mediaRecorder, int i, int i2) {
        this.f$0.mListener.onInfo(i);
    }
}
