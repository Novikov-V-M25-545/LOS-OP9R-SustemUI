package com.android.systemui.media.controls.ui.animation;

import android.R;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.RippleDrawable;
import com.android.systemui.media.controls.ui.view.MediaViewHolder;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ColorSchemeTransition$$ExternalSyntheticLambda4 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ColorSchemeTransition f$0;

    public /* synthetic */ ColorSchemeTransition$$ExternalSyntheticLambda4(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        ColorSchemeTransition colorSchemeTransition = this.f$0;
        int iIntValue = ((Integer) obj).intValue();
        switch (i) {
            case 0:
                ColorStateList colorStateListValueOf = ColorStateList.valueOf(iIntValue);
                colorSchemeTransition.mediaViewHolder.actionPlayPause.setBackgroundTintList(colorStateListValueOf);
                MediaViewHolder mediaViewHolder = colorSchemeTransition.mediaViewHolder;
                mediaViewHolder.seamlessButton.setBackgroundTintList(colorStateListValueOf);
                Drawable background = mediaViewHolder.seamlessButton.getBackground();
                RippleDrawable rippleDrawable = background instanceof RippleDrawable ? (RippleDrawable) background : null;
                if (rippleDrawable != null) {
                    rippleDrawable.setColor(colorStateListValueOf);
                    rippleDrawable.setEffectColor(colorStateListValueOf);
                }
                mediaViewHolder.seekBar.setProgressBackgroundTintList(colorStateListValueOf);
                break;
            case 1:
                ColorStateList colorStateListValueOf2 = ColorStateList.valueOf(iIntValue);
                colorSchemeTransition.mediaViewHolder.actionPlayPause.setImageTintList(colorStateListValueOf2);
                MediaViewHolder mediaViewHolder2 = colorSchemeTransition.mediaViewHolder;
                mediaViewHolder2.seamlessText.setTextColor(iIntValue);
                mediaViewHolder2.seamlessIcon.setImageTintList(colorStateListValueOf2);
                break;
            case 2:
                Drawable background2 = colorSchemeTransition.mediaViewHolder.deviceSuggestionButton.getBackground();
                RippleDrawable rippleDrawable2 = background2 instanceof RippleDrawable ? (RippleDrawable) background2 : null;
                if (rippleDrawable2 != null) {
                    Drawable drawableFindDrawableByLayerId = rippleDrawable2.findDrawableByLayerId(R.id.background);
                    if (drawableFindDrawableByLayerId instanceof GradientDrawable) {
                        ((GradientDrawable) drawableFindDrawableByLayerId).setStroke(colorSchemeTransition.buttonStrokeWidth, iIntValue);
                    }
                }
                return Unit.INSTANCE;
            default:
                colorSchemeTransition.mediaViewHolder.albumView.setBackgroundTintList(ColorStateList.valueOf(iIntValue));
                break;
        }
        return Unit.INSTANCE;
    }
}
