package com.android.systemui.volume.dialog.ringer.ui.binder;

import android.animation.ArgbEvaluator;
import android.content.res.ColorStateList;
import android.widget.ImageButton;
import com.android.systemui.volume.dialog.ringer.ui.viewmodel.RingerButtonUiModel;
import java.util.NoSuchElementException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class VolumeDialogRingerViewBinder$animateTo$3$1$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ VolumeDialogRingerViewBinder f$0;
    public /* synthetic */ ImageButton f$1;
    public /* synthetic */ RingerButtonUiModel f$2;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Integer numValueOf;
        int[] colors;
        int[] colors2;
        VolumeDialogRingerViewBinder volumeDialogRingerViewBinder = this.f$0;
        ImageButton imageButton = this.f$1;
        RingerButtonUiModel ringerButtonUiModel = this.f$2;
        float fFloatValue = ((Float) obj).floatValue();
        ArgbEvaluator argbEvaluator = volumeDialogRingerViewBinder.rgbEvaluator;
        float fCoerceIn = RangesKt.coerceIn(fFloatValue, 0.0f, 1.0f);
        ColorStateList imageTintList = imageButton.getImageTintList();
        Integer numValueOf2 = null;
        if (imageTintList == null || (colors2 = imageTintList.getColors()) == null) {
            numValueOf = null;
        } else {
            if (colors2.length == 0) {
                throw new NoSuchElementException("Array is empty.");
            }
            numValueOf = Integer.valueOf(colors2[0]);
        }
        int iIntValue = ((Integer) argbEvaluator.evaluate(fCoerceIn, numValueOf, Integer.valueOf(ringerButtonUiModel.tintColor))).intValue();
        ArgbEvaluator argbEvaluator2 = volumeDialogRingerViewBinder.rgbEvaluator;
        float fCoerceIn2 = RangesKt.coerceIn(fFloatValue, 0.0f, 1.0f);
        ColorStateList color = VolumeDialogRingerViewBinderKt.access$backgroundShape(imageButton).getColor();
        if (color != null && (colors = color.getColors()) != null) {
            numValueOf2 = Integer.valueOf(colors[0]);
        }
        VolumeDialogRingerViewBinderKt.access$backgroundShape(imageButton).setColor(((Integer) argbEvaluator2.evaluate(fCoerceIn2, numValueOf2, Integer.valueOf(ringerButtonUiModel.backgroundColor))).intValue());
        imageButton.getBackground().invalidateSelf();
        imageButton.setColorFilter(iIntValue);
        return Unit.INSTANCE;
    }
}
