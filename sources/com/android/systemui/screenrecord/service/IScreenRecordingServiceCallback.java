package com.android.systemui.screenrecord.service;

import android.graphics.drawable.Icon;
import android.net.Uri;
import android.os.IInterface;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public interface IScreenRecordingServiceCallback extends IInterface {
    void onRecordingInterrupted(int i, int i2);

    void onRecordingSaved(Uri uri, Icon icon);

    void onRecordingStarted();
}
