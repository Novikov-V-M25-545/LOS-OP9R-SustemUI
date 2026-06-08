package com.android.systemui.screencapture.record.smallscreen.player.ui.viewmodel;

import android.media.MediaPlayer;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class VideoPlayerViewModel$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ VideoPlayerViewModel f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        if (((MediaPlayer) this.f$0.player$delegate.getValue()) == null) {
            return null;
        }
        float videoWidth = r2.getVideoWidth() / r2.getVideoHeight();
        Float fValueOf = Float.valueOf(videoWidth);
        if (videoWidth > 0.0f) {
            return fValueOf;
        }
        return null;
    }
}
