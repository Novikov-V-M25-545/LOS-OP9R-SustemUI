package com.android.systemui.screencapture.record.smallscreen.player.ui.compose;

import android.media.MediaPlayer;
import androidx.compose.ui.graphics.LinearGradient;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import com.android.systemui.screencapture.record.smallscreen.player.ui.viewmodel.VideoPlayerControlsViewModel;
import com.android.systemui.screencapture.record.smallscreen.player.ui.viewmodel.VideoPlayerControlsViewModel$$ExternalSyntheticLambda0;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.math.MathKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class DefaultVideoPlayerControlsKt$$ExternalSyntheticLambda1 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ DefaultVideoPlayerControlsKt$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        Object obj2 = this.f$0;
        switch (i) {
            case 0:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                MediaPlayer mediaPlayer = ((VideoPlayerControlsViewModel) obj2).mediaPlayer;
                try {
                    if (zBooleanValue) {
                        mediaPlayer.start();
                    } else {
                        mediaPlayer.pause();
                    }
                } catch (IllegalStateException unused) {
                }
                break;
            case 1:
                VideoPlayerControlsViewModel videoPlayerControlsViewModel = (VideoPlayerControlsViewModel) obj2;
                Boolean bool = (Boolean) obj;
                boolean zBooleanValue2 = bool.booleanValue();
                MediaPlayer mediaPlayer2 = videoPlayerControlsViewModel.mediaPlayer;
                try {
                    if (zBooleanValue2) {
                        mediaPlayer2.setVolume(0.0f);
                    } else {
                        mediaPlayer2.setVolume(1.0f);
                    }
                    videoPlayerControlsViewModel.muted$delegate.setValue(bool);
                } catch (IllegalStateException unused2) {
                }
                break;
            case 2:
                VideoPlayerControlsViewModel videoPlayerControlsViewModel2 = (VideoPlayerControlsViewModel) obj2;
                int iRoundToInt = MathKt.roundToInt(((Float) obj).floatValue());
                MediaPlayer mediaPlayer3 = videoPlayerControlsViewModel2.mediaPlayer;
                VideoPlayerControlsViewModel$$ExternalSyntheticLambda0 videoPlayerControlsViewModel$$ExternalSyntheticLambda0 = new VideoPlayerControlsViewModel$$ExternalSyntheticLambda0();
                videoPlayerControlsViewModel$$ExternalSyntheticLambda0.f$0 = videoPlayerControlsViewModel2;
                videoPlayerControlsViewModel$$ExternalSyntheticLambda0.f$1 = iRoundToInt;
                VarHandle.storeStoreFence();
                try {
                    videoPlayerControlsViewModel$$ExternalSyntheticLambda0.invoke(mediaPlayer3);
                } catch (IllegalStateException unused3) {
                }
                break;
            default:
                DrawScope.m497drawRectAsUm42w$default((DrawScope) obj, (LinearGradient) obj2, 0L, 0L, 0.0f, null, 126);
                break;
        }
        return unit;
        return unit;
        return unit;
        return unit;
    }
}
