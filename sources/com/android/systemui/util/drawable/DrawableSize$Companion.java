package com.android.systemui.util.drawable;

import android.graphics.drawable.Animatable;
import android.graphics.drawable.Animatable2;
import android.graphics.drawable.AnimatedImageDrawable;
import android.graphics.drawable.AnimatedRotateDrawable;
import android.graphics.drawable.AnimatedStateListDrawable;
import android.graphics.drawable.AnimatedVectorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class DrawableSize$Companion {
    public static boolean isComplicatedBitmap(Drawable drawable) {
        if (!drawable.isStateful() && !(drawable instanceof Animatable) && !(drawable instanceof Animatable2) && !(drawable instanceof AnimatedImageDrawable) && !(drawable instanceof AnimatedRotateDrawable) && !(drawable instanceof AnimatedStateListDrawable) && !(drawable instanceof AnimatedVectorDrawable)) {
            if (drawable instanceof LayerDrawable) {
                LayerDrawable layerDrawable = (LayerDrawable) drawable;
                if (layerDrawable.getNumberOfLayers() != 1) {
                    Class<?> cls = layerDrawable.getDrawable(0).getClass();
                    int numberOfLayers = layerDrawable.getNumberOfLayers();
                    for (int i = 1; i < numberOfLayers; i++) {
                        Drawable drawable2 = layerDrawable.getDrawable(i);
                        if (drawable2.getClass().equals(cls) && !isComplicatedBitmap(drawable2)) {
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }
}
