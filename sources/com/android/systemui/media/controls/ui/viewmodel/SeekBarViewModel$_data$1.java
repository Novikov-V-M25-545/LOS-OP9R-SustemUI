package com.android.systemui.media.controls.ui.viewmodel;

import com.android.systemui.media.controls.ui.controller.MediaControlPanel;
import com.android.systemui.media.controls.ui.controller.MediaControlPanel$$ExternalSyntheticLambda0;
import com.android.systemui.media.controls.ui.controller.MediaControlPanel$$ExternalSyntheticLambda4;
import com.android.systemui.media.controls.ui.viewmodel.SeekBarViewModel;
import com.android.systemui.util.concurrency.DelayableExecutor;
import com.android.systemui.util.concurrency.ExecutorImpl;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class SeekBarViewModel$_data$1 implements Runnable {
    public /* synthetic */ SeekBarViewModel.Progress $value;
    public /* synthetic */ SeekBarViewModel this$0;

    @Override // java.lang.Runnable
    public final void run() {
        CharSequence charSequenceAccess$formatTimeContentDescription;
        CharSequence charSequenceAccess$formatTimeContentDescription2 = SeekBarViewModel.access$formatTimeContentDescription(this.this$0, this.$value.duration);
        Integer num = this.$value.elapsedTime;
        if (num == null || (charSequenceAccess$formatTimeContentDescription = SeekBarViewModel.access$formatTimeContentDescription(this.this$0, num.intValue())) == null) {
            charSequenceAccess$formatTimeContentDescription = "";
        }
        MediaControlPanel$$ExternalSyntheticLambda0 mediaControlPanel$$ExternalSyntheticLambda0 = this.this$0.contentDescriptionListener;
        if (mediaControlPanel$$ExternalSyntheticLambda0 != null) {
            MediaControlPanel mediaControlPanel = mediaControlPanel$$ExternalSyntheticLambda0.f$0;
            DelayableExecutor delayableExecutor = mediaControlPanel.mMainExecutor;
            MediaControlPanel$$ExternalSyntheticLambda4 mediaControlPanel$$ExternalSyntheticLambda4 = new MediaControlPanel$$ExternalSyntheticLambda4();
            mediaControlPanel$$ExternalSyntheticLambda4.f$0 = mediaControlPanel;
            mediaControlPanel$$ExternalSyntheticLambda4.f$1 = charSequenceAccess$formatTimeContentDescription;
            mediaControlPanel$$ExternalSyntheticLambda4.f$2 = charSequenceAccess$formatTimeContentDescription2;
            VarHandle.storeStoreFence();
            ((ExecutorImpl) delayableExecutor).execute(mediaControlPanel$$ExternalSyntheticLambda4);
        }
    }
}
