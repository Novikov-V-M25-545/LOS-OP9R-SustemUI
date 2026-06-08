package com.android.systemui.media.dialog;

import android.graphics.drawable.Drawable;
import com.android.systemui.media.dialog.MediaOutputAdapter;
import com.android.wm.shell.R;
import com.google.android.material.slider.BaseSlider;
import com.google.android.material.slider.Slider;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MediaOutputAdapter$MediaDeviceViewHolder$initSeekbar$2 implements Slider.OnChangeListener {
    public /* synthetic */ int $currentVolume;
    public /* synthetic */ Drawable $deviceDrawable;
    public /* synthetic */ Drawable $muteDrawable;
    public /* synthetic */ Function1 $volumeChangeCallback;
    public /* synthetic */ MediaOutputAdapter.MediaDeviceViewHolder this$0;

    @Override // com.google.android.material.slider.Slider.OnChangeListener
    public final void onValueChange(BaseSlider baseSlider, float f, boolean z) {
        MediaOutputAdapter.MediaDeviceViewHolder mediaDeviceViewHolder = this.this$0;
        Slider slider = mediaDeviceViewHolder.mSlider;
        slider.setStateDescription(mediaDeviceViewHolder.mContext.getString(R.string.media_output_dialog_volume_percentage, Integer.valueOf((int) ((slider.getValue() * 100) / slider.valueTo))));
        if (z) {
            int i = (int) f;
            Drawable drawable = this.$deviceDrawable;
            Drawable drawable2 = this.$muteDrawable;
            if (i != 0) {
                drawable2 = drawable;
            }
            if (drawable2 != slider.trackIconInactiveEnd) {
                slider.trackIconInactiveEnd = drawable2;
                slider.trackIconInactiveEndMutated = false;
                slider.updateTrackIconInactiveEnd();
                slider.invalidate();
            }
            if (i != ((int) slider.valueTo)) {
                drawable = null;
            }
            if (drawable != slider.trackIconActiveEnd) {
                slider.trackIconActiveEnd = drawable;
                slider.trackIconActiveEndMutated = false;
                slider.updateTrackIconActiveEnd();
                slider.invalidate();
            }
            if (i != this.$currentVolume) {
                mediaDeviceViewHolder.mLatestUpdateVolume = i;
                this.$volumeChangeCallback.invoke(Integer.valueOf(i));
            }
        }
    }
}
