package com.android.systemui.screenrecord;

import android.hardware.display.VirtualDisplay;
import android.view.Surface;
import java.io.Closeable;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ScreenMediaRecorder$$ExternalSyntheticLambda2 implements Closeable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        int i = this.$r8$classId;
        Object obj = this.f$0;
        switch (i) {
            case 0:
                ((Surface) obj).release();
                return;
            case 1:
                ((VirtualDisplay) obj).release();
                return;
            default:
                ScreenMediaRecorder screenMediaRecorder = (ScreenMediaRecorder) obj;
                ScreenRecordingAudioSource screenRecordingAudioSource = screenMediaRecorder.mAudioSource;
                if (screenRecordingAudioSource == ScreenRecordingAudioSource.INTERNAL || screenRecordingAudioSource == ScreenRecordingAudioSource.MIC_AND_INTERNAL) {
                    ScreenInternalAudioRecorder screenInternalAudioRecorder = screenMediaRecorder.mAudio;
                    synchronized (screenInternalAudioRecorder) {
                        try {
                            screenInternalAudioRecorder.mStarted = false;
                            screenInternalAudioRecorder.mAudioRecord.stop();
                            if (screenInternalAudioRecorder.mMic) {
                                screenInternalAudioRecorder.mAudioRecordMic.stop();
                            }
                            screenInternalAudioRecorder.mAudioRecord.release();
                            if (screenInternalAudioRecorder.mMic) {
                                screenInternalAudioRecorder.mAudioRecordMic.release();
                            }
                            try {
                                screenInternalAudioRecorder.mThread.join();
                            } catch (InterruptedException e) {
                                e.printStackTrace();
                            }
                            screenInternalAudioRecorder.mCodec.stop();
                            screenInternalAudioRecorder.mCodec.release();
                            screenInternalAudioRecorder.mMuxer.stop();
                            screenInternalAudioRecorder.mMuxer.release();
                            screenInternalAudioRecorder.mThread = null;
                        } catch (Throwable th) {
                            throw th;
                        }
                        break;
                    }
                    screenMediaRecorder.mAudio = null;
                    return;
                }
                return;
        }
    }
}
