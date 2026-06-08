package com.android.systemui.media.controls.ui.controller;

import android.content.pm.PackageManager;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import android.graphics.drawable.TransitionDrawable;
import android.os.Trace;
import android.util.Log;
import android.widget.ImageView;
import com.android.systemui.media.controls.shared.model.MediaData;
import com.android.systemui.media.controls.ui.animation.AnimatingColorTransition;
import com.android.systemui.media.controls.ui.animation.ColorSchemeTransition;
import com.android.systemui.media.controls.ui.view.MediaViewHolder;
import com.android.systemui.monet.ColorScheme;
import com.android.systemui.surfaceeffects.loadingeffect.LoadingEffect;
import com.android.systemui.surfaceeffects.ripple.RippleAnimation;
import com.android.systemui.surfaceeffects.turbulencenoise.TurbulenceNoiseController;
import com.android.systemui.surfaceeffects.turbulencenoise.TurbulenceNoiseController$Companion$AnimationState;
import com.android.systemui.surfaceeffects.turbulencenoise.TurbulenceNoiseShader;
import com.android.wm.shell.R;
import java.util.ArrayList;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class MediaControlPanel$$ExternalSyntheticLambda23 implements Runnable {
    public /* synthetic */ MediaControlPanel f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ MediaData f$10;
    public /* synthetic */ String f$2;
    public /* synthetic */ int f$3;
    public /* synthetic */ ColorScheme f$4;
    public /* synthetic */ boolean f$5;
    public /* synthetic */ boolean f$6;
    public /* synthetic */ Drawable f$7;
    public /* synthetic */ int f$8;
    public /* synthetic */ int f$9;

    @Override // java.lang.Runnable
    public final void run() {
        TurbulenceNoiseShader turbulenceNoiseShader;
        boolean z;
        int iIntValue;
        MediaControlPanel mediaControlPanel = this.f$0;
        int i = this.f$1;
        String str = this.f$2;
        int i2 = this.f$3;
        ColorScheme colorScheme = this.f$4;
        boolean z2 = this.f$5;
        boolean z3 = this.f$6;
        Drawable drawable = this.f$7;
        int i3 = this.f$8;
        int i4 = this.f$9;
        MediaData mediaData = this.f$10;
        if (i < mediaControlPanel.mArtworkBoundId) {
            Trace.endAsyncSection(str, i2);
            return;
        }
        mediaControlPanel.mArtworkBoundId = i;
        ColorSchemeTransition colorSchemeTransition = mediaControlPanel.mColorSchemeTransition;
        MediaViewHolder mediaViewHolder = colorSchemeTransition.mediaViewHolder;
        AnimatingColorTransition[] animatingColorTransitionArr = {(AnimatingColorTransition) colorSchemeTransition.backgroundColor$delegate.getValue(), colorSchemeTransition.getPrimaryColor(), (AnimatingColorTransition) colorSchemeTransition.onPrimaryColor$delegate.getValue(), (AnimatingColorTransition) colorSchemeTransition.outlineColor$delegate.getValue()};
        int length = animatingColorTransitionArr.length;
        int i5 = 0;
        boolean z4 = false;
        while (i5 < length) {
            AnimatingColorTransition animatingColorTransition = animatingColorTransitionArr[i5];
            if (colorScheme == null) {
                z = z2;
                iIntValue = animatingColorTransition.defaultColor;
            } else {
                z = z2;
                iIntValue = ((Number) animatingColorTransition.extractColor.invoke(colorScheme)).intValue();
            }
            AnimatingColorTransition[] animatingColorTransitionArr2 = animatingColorTransitionArr;
            if (iIntValue != animatingColorTransition.targetColor) {
                animatingColorTransition.sourceColor = animatingColorTransition.currentColor;
                animatingColorTransition.targetColor = iIntValue;
                animatingColorTransition.valueAnimator.cancel();
                animatingColorTransition.valueAnimator.start();
            } else {
                if (!z4) {
                    z4 = false;
                }
                i5++;
                z2 = z;
                animatingColorTransitionArr = animatingColorTransitionArr2;
            }
            z4 = true;
            i5++;
            z2 = z;
            animatingColorTransitionArr = animatingColorTransitionArr2;
        }
        boolean z5 = z2;
        int i6 = colorSchemeTransition.getPrimaryColor().targetColor;
        ArrayList arrayList = colorSchemeTransition.multiRippleController.multipleRippleView.ripples;
        int size = arrayList.size();
        int i7 = 0;
        while (i7 < size) {
            Object obj = arrayList.get(i7);
            i7++;
            RippleAnimation rippleAnimation = (RippleAnimation) obj;
            rippleAnimation.config.color = i6;
            rippleAnimation.applyConfigToShader();
            arrayList = arrayList;
        }
        TurbulenceNoiseController turbulenceNoiseController = colorSchemeTransition.turbulenceNoiseController;
        if (turbulenceNoiseController.state != TurbulenceNoiseController$Companion$AnimationState.NOT_PLAYING && (turbulenceNoiseShader = turbulenceNoiseController.turbulenceNoiseView.turbulenceNoiseShader) != null) {
            turbulenceNoiseShader.setColorUniform("in_color", i6);
        }
        LoadingEffect loadingEffect = colorSchemeTransition.loadingEffect;
        if (loadingEffect != null) {
            loadingEffect.turbulenceNoiseShader.setColorUniform("in_color", i6);
        }
        mediaViewHolder.gutsViewHolder.setTextColor(colorSchemeTransition.context.getColor(R.color.media_on_background));
        if (colorScheme != null) {
            mediaViewHolder.gutsViewHolder.setColors(colorScheme);
        }
        ImageView imageView = mediaControlPanel.mMediaViewHolder.albumView;
        imageView.setPadding(0, 0, 0, 0);
        if (z5 || z4 || (!mediaControlPanel.mIsArtworkBound && z3)) {
            if (mediaControlPanel.mPrevArtwork == null) {
                imageView.setImageDrawable(drawable);
            } else {
                TransitionDrawable transitionDrawable = new TransitionDrawable(new Drawable[]{mediaControlPanel.mPrevArtwork, drawable});
                MediaControlPanel.scaleTransitionDrawableLayer(transitionDrawable, 0, i3, i4);
                MediaControlPanel.scaleTransitionDrawableLayer(transitionDrawable, 1, i3, i4);
                transitionDrawable.setLayerGravity(0, 17);
                transitionDrawable.setLayerGravity(1, 17);
                transitionDrawable.setCrossFadeEnabled(true);
                imageView.setImageDrawable(transitionDrawable);
                transitionDrawable.startTransition(z3 ? 333 : 80);
            }
            mediaControlPanel.mPrevArtwork = drawable;
            mediaControlPanel.mIsArtworkBound = z3;
        }
        ImageView imageView2 = mediaControlPanel.mMediaViewHolder.appIcon;
        imageView2.clearColorFilter();
        Icon icon = mediaData.appIcon;
        String str2 = mediaData.packageName;
        if (icon == null || mediaData.resumption) {
            ColorMatrix colorMatrix = new ColorMatrix();
            colorMatrix.setSaturation(0.0f);
            imageView2.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
            try {
                imageView2.setImageDrawable(mediaControlPanel.mContext.getPackageManager().getApplicationIcon(str2));
            } catch (PackageManager.NameNotFoundException e) {
                Log.w("MediaControlPanel", "Cannot find icon for package " + str2, e);
                imageView2.setImageResource(R.drawable.ic_music_note);
            }
        } else {
            imageView2.setImageIcon(icon);
            imageView2.setColorFilter(mediaControlPanel.mColorSchemeTransition.getPrimaryColor().targetColor);
        }
        Trace.endAsyncSection(str, i2);
    }
}
