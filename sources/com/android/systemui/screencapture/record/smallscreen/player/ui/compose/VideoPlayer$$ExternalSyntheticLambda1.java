package com.android.systemui.screencapture.record.smallscreen.player.ui.compose;

import android.media.MediaPlayer;
import androidx.compose.foundation.BaseAndroidExternalSurfaceState;
import com.android.systemui.screencapture.record.smallscreen.player.ui.viewmodel.VideoPlayerViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class VideoPlayer$$ExternalSyntheticLambda1 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ VideoPlayerViewModel f$0;

    public /* synthetic */ VideoPlayer$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        VideoPlayerViewModel videoPlayerViewModel = this.f$0;
        switch (i) {
            case 0:
                ((BaseAndroidExternalSurfaceState) obj).onSurface = new VideoPlayer$Content$1$1$1$1$1(videoPlayerViewModel, null);
                break;
            default:
                MediaPlayer mediaPlayer = (MediaPlayer) videoPlayerViewModel.player$delegate.getValue();
                if (mediaPlayer != null) {
                    videoPlayerViewModel.player$delegate.setValue(null);
                    mediaPlayer.release();
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
