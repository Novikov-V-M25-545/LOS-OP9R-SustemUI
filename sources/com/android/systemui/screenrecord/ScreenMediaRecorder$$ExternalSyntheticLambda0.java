package com.android.systemui.screenrecord;

import android.media.MediaRecorder;
import java.io.Closeable;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ScreenMediaRecorder$$ExternalSyntheticLambda0 implements Closeable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ MediaRecorder f$0;

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        int i = this.$r8$classId;
        MediaRecorder mediaRecorder = this.f$0;
        switch (i) {
            case 0:
                mediaRecorder.stop();
                break;
            default:
                mediaRecorder.release();
                break;
        }
    }
}
