package com.android.systemui.media.controls.ui.viewmodel;

import android.media.session.MediaController;
import com.android.systemui.media.controls.ui.controller.MediaControlPanel$$ExternalSyntheticLambda3;
import com.android.systemui.media.controls.ui.viewmodel.SeekBarViewModel;
import com.android.systemui.util.concurrency.RepeatableExecutorImpl;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class SeekBarViewModel$onSeek$1 implements Runnable {
    public /* synthetic */ long $position;
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ SeekBarViewModel this$0;

    public /* synthetic */ SeekBarViewModel$onSeek$1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        MediaController.TransportControls transportControls;
        int i = 0;
        switch (this.$r8$classId) {
            case 0:
                SeekBarViewModel seekBarViewModel = this.this$0;
                if (!seekBarViewModel.isFalseSeek) {
                    MediaControlPanel$$ExternalSyntheticLambda3 mediaControlPanel$$ExternalSyntheticLambda3 = seekBarViewModel.logSeek;
                    if (mediaControlPanel$$ExternalSyntheticLambda3 == null) {
                        mediaControlPanel$$ExternalSyntheticLambda3 = null;
                    }
                    mediaControlPanel$$ExternalSyntheticLambda3.invoke();
                    MediaController mediaController = this.this$0.controller;
                    if (mediaController != null && (transportControls = mediaController.getTransportControls()) != null) {
                        transportControls.seekTo(this.$position);
                    }
                    SeekBarViewModel seekBarViewModel2 = this.this$0;
                    seekBarViewModel2.playbackState = null;
                    SeekBarViewModel.access$setScrubbing(seekBarViewModel2, false);
                } else {
                    SeekBarViewModel.access$setScrubbing(seekBarViewModel, false);
                    this.this$0.checkPlaybackPosition();
                }
                break;
            default:
                SeekBarViewModel seekBarViewModel3 = this.this$0;
                if (!seekBarViewModel3.scrubbing) {
                    long j = this.$position;
                    RepeatableExecutorImpl repeatableExecutorImpl = seekBarViewModel3.bgExecutor;
                    SeekBarViewModel$onSeek$1 seekBarViewModel$onSeek$1 = new SeekBarViewModel$onSeek$1(i);
                    seekBarViewModel$onSeek$1.this$0 = seekBarViewModel3;
                    seekBarViewModel$onSeek$1.$position = j;
                    VarHandle.storeStoreFence();
                    repeatableExecutorImpl.execute(seekBarViewModel$onSeek$1);
                } else {
                    seekBarViewModel3.set_data(SeekBarViewModel.Progress.copy$default(seekBarViewModel3._data, false, false, Integer.valueOf((int) this.$position), 0, false, 111));
                }
                break;
        }
    }
}
