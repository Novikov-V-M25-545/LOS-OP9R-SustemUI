package com.android.systemui.common.ui.view;

import android.view.View;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class SeekBarWithIconButtonsView$$ExternalSyntheticLambda0 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ SeekBarWithIconButtonsView f$0;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = this.$r8$classId;
        SeekBarWithIconButtonsView seekBarWithIconButtonsView = this.f$0;
        switch (i) {
            case 0:
                int progress = seekBarWithIconButtonsView.mSeekbar.getProgress();
                if (progress > 0) {
                    int i2 = progress - seekBarWithIconButtonsView.mSeekBarChangeMagnitude;
                    seekBarWithIconButtonsView.mSetProgressFromButtonFlag = true;
                    seekBarWithIconButtonsView.mSeekbar.setProgress(i2);
                    seekBarWithIconButtonsView.updateIconViewIfNeeded(seekBarWithIconButtonsView.mSeekbar.getProgress());
                }
                break;
            default:
                int progress2 = seekBarWithIconButtonsView.mSeekbar.getProgress();
                if (progress2 < seekBarWithIconButtonsView.mSeekbar.getMax()) {
                    int i3 = progress2 + seekBarWithIconButtonsView.mSeekBarChangeMagnitude;
                    seekBarWithIconButtonsView.mSetProgressFromButtonFlag = true;
                    seekBarWithIconButtonsView.mSeekbar.setProgress(i3);
                    seekBarWithIconButtonsView.updateIconViewIfNeeded(seekBarWithIconButtonsView.mSeekbar.getProgress());
                }
                break;
        }
    }
}
