package com.android.systemui.screenrecord;

import android.app.Dialog;
import com.android.systemui.statusbar.policy.CallbackController;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public interface ScreenRecordUxController extends CallbackController {
    void cancelCountdown$1();

    Dialog createScreenRecordDialog(Runnable runnable);

    int getStopReason();

    boolean isRecording();

    boolean isStarting();

    void startCountdown(long j, long j2, Runnable runnable, Runnable runnable2);

    void stopRecording(int i);

    void updateState(boolean z);

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public interface StateChangeCallback {
        default void onCountdownEnd() {
        }

        default void onRecordingEnd() {
        }

        default void onRecordingStart() {
        }

        default void onCountdown(long j) {
        }
    }
}
