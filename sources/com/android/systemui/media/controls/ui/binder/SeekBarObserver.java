package com.android.systemui.media.controls.ui.binder;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.graphics.drawable.Drawable;
import android.text.format.DateUtils;
import android.widget.SeekBar;
import androidx.lifecycle.Observer;
import com.android.app.animation.Interpolators;
import com.android.app.tracing.TraceStateLogger;
import com.android.systemui.media.controls.ui.drawable.SquigglyProgress;
import com.android.systemui.media.controls.ui.view.MediaViewHolder;
import com.android.systemui.media.controls.ui.viewmodel.SeekBarViewModel;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class SeekBarObserver implements Observer {
    public boolean animationEnabled;
    public MediaViewHolder holder;
    public TraceStateLogger listeningStateLogger;
    public TraceStateLogger playingStateLogger;
    public int seekBarDisabledHeight;
    public int seekBarDisabledVerticalPadding;
    public int seekBarEnabledMaxHeight;
    public int seekBarEnabledVerticalPadding;
    public Animator seekBarResetAnimator;

    public Animator buildResetAnimator(int i) {
        SeekBar seekBar = this.holder.seekBar;
        ObjectAnimator objectAnimatorOfInt = ObjectAnimator.ofInt(seekBar, "progress", seekBar.getProgress(), i + 750);
        objectAnimatorOfInt.setAutoCancel(true);
        objectAnimatorOfInt.setDuration(750);
        objectAnimatorOfInt.setInterpolator(Interpolators.EMPHASIZED);
        return objectAnimatorOfInt;
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        SeekBarViewModel.Progress progress = (SeekBarViewModel.Progress) obj;
        MediaViewHolder mediaViewHolder = this.holder;
        Drawable progressDrawable = mediaViewHolder.seekBar.getProgressDrawable();
        SquigglyProgress squigglyProgress = progressDrawable instanceof SquigglyProgress ? (SquigglyProgress) progressDrawable : null;
        boolean z = progress.enabled;
        int i = progress.duration;
        boolean z2 = progress.listening;
        boolean z3 = progress.playing;
        boolean z4 = progress.seekAvailable;
        boolean z5 = progress.scrubbing;
        if (!z) {
            int maxHeight = mediaViewHolder.seekBar.getMaxHeight();
            int i2 = this.seekBarDisabledHeight;
            if (maxHeight != i2) {
                mediaViewHolder.seekBar.setMaxHeight(i2);
                mediaViewHolder.seekBar.setPadding(mediaViewHolder.seekBar.getPaddingLeft(), this.seekBarDisabledVerticalPadding, mediaViewHolder.seekBar.getPaddingRight(), mediaViewHolder.seekBar.getPaddingBottom());
            }
            mediaViewHolder.seekBar.setEnabled(false);
            if (squigglyProgress != null) {
                squigglyProgress.setAnimate(false);
            }
            mediaViewHolder.seekBar.getThumb().setAlpha(0);
            mediaViewHolder.seekBar.setProgress(0);
            mediaViewHolder.seekBar.setContentDescription("");
            mediaViewHolder.scrubbingElapsedTimeView.setText("");
            mediaViewHolder.scrubbingTotalTimeView.setText("");
            return;
        }
        this.playingStateLogger.log(String.valueOf(z3));
        this.listeningStateLogger.log(String.valueOf(z2));
        mediaViewHolder.seekBar.getThumb().setAlpha(z4 ? 255 : 0);
        mediaViewHolder.seekBar.setEnabled(z4);
        if (squigglyProgress != null) {
            squigglyProgress.setAnimate(z3 && !z5 && this.animationEnabled && z2);
        }
        if (squigglyProgress != null) {
            squigglyProgress.transitionEnabled = true ^ z4;
            squigglyProgress.invalidateSelf();
        }
        int maxHeight2 = mediaViewHolder.seekBar.getMaxHeight();
        int i3 = this.seekBarEnabledMaxHeight;
        if (maxHeight2 != i3) {
            mediaViewHolder.seekBar.setMaxHeight(i3);
            mediaViewHolder.seekBar.setPadding(mediaViewHolder.seekBar.getPaddingLeft(), this.seekBarEnabledVerticalPadding, mediaViewHolder.seekBar.getPaddingRight(), mediaViewHolder.seekBar.getPaddingBottom());
        }
        mediaViewHolder.seekBar.setMax(i);
        if (z5) {
            mediaViewHolder.scrubbingTotalTimeView.setText(DateUtils.formatElapsedTime(((long) i) / 1000));
        }
        Integer num = progress.elapsedTime;
        if (num != null) {
            int iIntValue = num.intValue();
            if (!z5) {
                Animator animator = this.seekBarResetAnimator;
                if (!(animator != null ? animator.isRunning() : false)) {
                    if (iIntValue > 250 || mediaViewHolder.seekBar.getProgress() <= 250) {
                        mediaViewHolder.seekBar.setProgress(iIntValue);
                    } else {
                        Animator animatorBuildResetAnimator = buildResetAnimator(iIntValue);
                        animatorBuildResetAnimator.start();
                        this.seekBarResetAnimator = animatorBuildResetAnimator;
                    }
                }
            }
            if (z5) {
                mediaViewHolder.scrubbingElapsedTimeView.setText(DateUtils.formatElapsedTime(((long) iIntValue) / 1000));
            }
        }
    }
}
