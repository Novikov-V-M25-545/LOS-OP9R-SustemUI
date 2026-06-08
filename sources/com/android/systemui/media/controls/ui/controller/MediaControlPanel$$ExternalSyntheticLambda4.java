package com.android.systemui.media.controls.ui.controller;

import android.widget.SeekBar;
import com.android.wm.shell.R;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class MediaControlPanel$$ExternalSyntheticLambda4 implements Runnable {
    public /* synthetic */ MediaControlPanel f$0;
    public /* synthetic */ CharSequence f$1;
    public /* synthetic */ CharSequence f$2;

    @Override // java.lang.Runnable
    public final void run() {
        MediaControlPanel mediaControlPanel = this.f$0;
        CharSequence charSequence = this.f$1;
        CharSequence charSequence2 = this.f$2;
        SeekBar seekBar = mediaControlPanel.mSeekBarObserver.holder.seekBar;
        seekBar.setContentDescription(seekBar.getContext().getString(R.string.controls_media_seekbar_description, charSequence, charSequence2));
    }
}
