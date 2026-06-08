package com.android.systemui.screencapture.record.smallscreen.player.ui.compose;

import android.media.MediaPlayer;
import android.net.Uri;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class VideoPlayer$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ VideoPlayer f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ VideoPlayer$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                VideoPlayer videoPlayer = this.f$0;
                return videoPlayer.videoPlayerViewModelFactory.create((Uri) this.f$1);
            default:
                VideoPlayer videoPlayer2 = this.f$0;
                return videoPlayer2.videoPlayerControlsViewModelFactory.create((MediaPlayer) this.f$1);
        }
    }
}
