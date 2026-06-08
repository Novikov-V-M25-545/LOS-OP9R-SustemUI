package com.android.systemui.media.controls.ui.viewmodel;

import com.android.systemui.media.controls.ui.viewmodel.SeekBarViewModel;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class SeekBarViewModel$onDestroy$1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ SeekBarViewModel this$0;

    public /* synthetic */ SeekBarViewModel$onDestroy$1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                this.this$0.setController(null);
                SeekBarViewModel seekBarViewModel = this.this$0;
                seekBarViewModel.playbackState = null;
                SeekBarViewModel.AnonymousClass1 anonymousClass1 = seekBarViewModel.cancel;
                if (anonymousClass1 != null) {
                    anonymousClass1.run();
                }
                SeekBarViewModel seekBarViewModel2 = this.this$0;
                seekBarViewModel2.cancel = null;
                seekBarViewModel2.scrubbingChangeListener = null;
                seekBarViewModel2.enabledChangeListener = null;
                break;
            case 1:
                this.this$0.checkPlaybackPosition();
                break;
            case 2:
                this.this$0.setController(null);
                SeekBarViewModel seekBarViewModel3 = this.this$0;
                seekBarViewModel3.playbackState = null;
                SeekBarViewModel.AnonymousClass1 anonymousClass12 = seekBarViewModel3.cancel;
                if (anonymousClass12 != null) {
                    anonymousClass12.run();
                }
                SeekBarViewModel seekBarViewModel4 = this.this$0;
                seekBarViewModel4.cancel = null;
                seekBarViewModel4.set_data(SeekBarViewModel.Progress.copy$default(seekBarViewModel4._data, false, false, null, 0, false, 126));
                break;
            case 3:
                SeekBarViewModel seekBarViewModel5 = this.this$0;
                if (seekBarViewModel5.scrubbing) {
                    seekBarViewModel5.isFalseSeek = true;
                }
                break;
            default:
                SeekBarViewModel.access$setScrubbing(this.this$0, true);
                this.this$0.isFalseSeek = false;
                break;
        }
    }
}
