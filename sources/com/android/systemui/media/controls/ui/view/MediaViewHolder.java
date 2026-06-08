package com.android.systemui.media.controls.ui.view;

import android.graphics.Typeface;
import android.os.Handler;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.SeekBar;
import android.widget.TextView;
import com.android.internal.widget.CachingIconView;
import com.android.systemui.surfaceeffects.loadingeffect.LoadingEffectView;
import com.android.systemui.surfaceeffects.ripple.MultiRippleView;
import com.android.systemui.surfaceeffects.turbulencenoise.TurbulenceNoiseView;
import com.android.systemui.util.animation.TransitionLayout;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import java.util.Set;
import kotlin.collections.ArraysKt;
import kotlin.collections.SetsKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MediaViewHolder {
    public static final Set backgroundIds;
    public static final Typeface bodyMediumTF;
    public static final Set controlsIds;
    public static final Set detailIds;
    public static final Set expandedBottomActionIds;
    public static final Set genericButtonIds;
    public static final Typeface headlineSmallTF;
    public static final Typeface labelMediumTF;
    public static final Typeface titleMediumEmphasizedTF;
    public static final Typeface titleMediumTF;
    public ImageButton action0;
    public ImageButton action1;
    public ImageButton action2;
    public ImageButton action3;
    public ImageButton action4;
    public ImageButton actionNext;
    public ImageButton actionPlayPause;
    public ImageButton actionPrev;
    public ImageView albumView;
    public ImageView appIcon;
    public TextView artistText;
    public View deviceSuggestionButton;
    public ProgressBar deviceSuggestionConnectingIcon;
    public ViewGroup deviceSuggestionContainer;
    public ImageView deviceSuggestionIcon;
    public TextView deviceSuggestionText;
    public CachingIconView explicitIndicator;
    public GutsViewHolder gutsViewHolder;
    public LoadingEffectView loadingEffectView;
    public MultiRippleView multiRippleView;
    public ImageButton pageLeft;
    public ImageButton pageRight;
    public TransitionLayout player;
    public TextView scrubbingElapsedTimeView;
    public TextView scrubbingTotalTimeView;
    public ViewGroup seamless;
    public View seamlessButton;
    public ImageView seamlessIcon;
    public TextView seamlessText;
    public SeekBar seekBar;
    public TextView titleText;
    public TurbulenceNoiseView turbulenceNoiseView;

    static {
        Integer numValueOf = Integer.valueOf(R.id.icon);
        Integer numValueOf2 = Integer.valueOf(R.id.app_name);
        Integer numValueOf3 = Integer.valueOf(R.id.header_title);
        Integer numValueOf4 = Integer.valueOf(R.id.header_artist);
        Integer numValueOf5 = Integer.valueOf(R.id.media_explicit_indicator);
        Integer numValueOf6 = Integer.valueOf(R.id.media_seamless);
        Integer numValueOf7 = Integer.valueOf(R.id.media_progress_bar);
        Integer numValueOf8 = Integer.valueOf(R.id.actionPlayPause);
        Integer numValueOf9 = Integer.valueOf(R.id.actionNext);
        Integer numValueOf10 = Integer.valueOf(R.id.actionPrev);
        Integer numValueOf11 = Integer.valueOf(R.id.action0);
        Integer numValueOf12 = Integer.valueOf(R.id.action1);
        Integer numValueOf13 = Integer.valueOf(R.id.action2);
        Integer numValueOf14 = Integer.valueOf(R.id.action3);
        Integer numValueOf15 = Integer.valueOf(R.id.action4);
        Integer numValueOf16 = Integer.valueOf(R.id.media_scrubbing_elapsed_time);
        Integer numValueOf17 = Integer.valueOf(R.id.media_scrubbing_total_time);
        Integer numValueOf18 = Integer.valueOf(R.id.page_left);
        Integer numValueOf19 = Integer.valueOf(R.id.page_right);
        Set setMutableSetOf = SetsKt.mutableSetOf(numValueOf, numValueOf2, numValueOf3, numValueOf4, numValueOf5, numValueOf6, numValueOf7, numValueOf8, numValueOf9, numValueOf10, numValueOf11, numValueOf12, numValueOf13, numValueOf14, numValueOf15, numValueOf, numValueOf16, numValueOf17, numValueOf18, numValueOf19);
        setMutableSetOf.add(Integer.valueOf(R.id.device_suggestion_container));
        controlsIds = setMutableSetOf;
        genericButtonIds = ArraysKt.toSet(new Integer[]{numValueOf11, numValueOf12, numValueOf13, numValueOf14, numValueOf15});
        expandedBottomActionIds = ArraysKt.toSet(new Integer[]{numValueOf7, numValueOf10, numValueOf9, numValueOf11, numValueOf12, numValueOf13, numValueOf14, numValueOf15, numValueOf16, numValueOf17});
        detailIds = ArraysKt.toSet(new Integer[]{numValueOf3, numValueOf4, numValueOf5, numValueOf8, numValueOf18, numValueOf19});
        backgroundIds = ArraysKt.toSet(new Integer[]{Integer.valueOf(R.id.album_art), Integer.valueOf(R.id.turbulence_noise_view), Integer.valueOf(R.id.loading_effect_view), Integer.valueOf(R.id.touch_ripple_view)});
        headlineSmallTF = Typeface.create("variable-headline-small", 0);
        titleMediumEmphasizedTF = Typeface.create("variable-title-medium-emphasized", 0);
        titleMediumTF = Typeface.create("variable-title-medium", 0);
        labelMediumTF = Typeface.create("variable-label-medium", 0);
        bodyMediumTF = Typeface.create("variable-body-medium", 0);
    }

    public final ImageButton getAction(int i) {
        if (i == R.id.actionPlayPause) {
            return this.actionPlayPause;
        }
        if (i == R.id.actionNext) {
            return this.actionNext;
        }
        if (i == R.id.actionPrev) {
            return this.actionPrev;
        }
        if (i == R.id.action0) {
            return this.action0;
        }
        if (i == R.id.action1) {
            return this.action1;
        }
        if (i == R.id.action2) {
            return this.action2;
        }
        if (i == R.id.action3) {
            return this.action3;
        }
        if (i == R.id.action4) {
            return this.action4;
        }
        throw new IllegalArgumentException();
    }

    public final void marquee(boolean z) {
        GutsViewHolder gutsViewHolder = this.gutsViewHolder;
        Handler handler = gutsViewHolder.gutsText.getHandler();
        if (handler == null) {
            Log.d("MediaViewHolder", "marquee while longPressText.getHandler() is null", new Exception());
            return;
        }
        GutsViewHolder$marquee$1 gutsViewHolder$marquee$1 = new GutsViewHolder$marquee$1();
        gutsViewHolder$marquee$1.this$0 = gutsViewHolder;
        gutsViewHolder$marquee$1.$start = z;
        VarHandle.storeStoreFence();
        handler.postDelayed(gutsViewHolder$marquee$1, 234L);
    }
}
