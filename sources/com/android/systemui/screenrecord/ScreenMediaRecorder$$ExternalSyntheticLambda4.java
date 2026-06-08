package com.android.systemui.screenrecord;

import java.io.Closeable;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ScreenMediaRecorder$$ExternalSyntheticLambda4 implements Closeable {
    public /* synthetic */ ScreenMediaRecorder f$0;
    public /* synthetic */ int f$1;

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        ScreenMediaRecorder screenMediaRecorder = this.f$0;
        int i = this.f$1;
        if (i == 0) {
            screenMediaRecorder.mMediaProjection.stop();
        } else {
            screenMediaRecorder.mMediaProjection.stop(i);
        }
    }
}
