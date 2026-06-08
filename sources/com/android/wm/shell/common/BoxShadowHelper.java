package com.android.wm.shell.common;

import android.content.Context;
import android.content.res.TypedArray;
import android.gui.BorderSettings;
import android.gui.BoxShadowSettings;
import com.android.wm.shell.R;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class BoxShadowHelper {
    public static BorderSettings getBorderSettings(int i, Context context) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i, R.styleable.BorderSettings);
        BorderSettings borderSettings = new BorderSettings();
        borderSettings.strokeWidth = typedArrayObtainStyledAttributes.getDimension(1, 0.0f);
        borderSettings.color = typedArrayObtainStyledAttributes.getColor(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        return borderSettings;
    }

    public static BoxShadowSettings getBoxShadowSettings(Context context, int[] iArr) {
        BoxShadowSettings boxShadowSettings = new BoxShadowSettings();
        boxShadowSettings.boxShadows = new BoxShadowSettings.BoxShadowParams[iArr.length];
        for (int i = 0; i < iArr.length; i++) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(iArr[i], R.styleable.BoxShadowSettings);
            BoxShadowSettings.BoxShadowParams boxShadowParams = new BoxShadowSettings.BoxShadowParams();
            boxShadowParams.blurRadius = typedArrayObtainStyledAttributes.getDimension(0, 0.0f);
            boxShadowParams.spreadRadius = typedArrayObtainStyledAttributes.getDimension(4, 0.0f);
            boxShadowParams.offsetX = typedArrayObtainStyledAttributes.getDimension(2, 0.0f);
            boxShadowParams.offsetY = typedArrayObtainStyledAttributes.getDimension(3, 0.0f);
            boxShadowParams.color = typedArrayObtainStyledAttributes.getColor(1, 0);
            boxShadowSettings.boxShadows[i] = boxShadowParams;
            typedArrayObtainStyledAttributes.recycle();
        }
        return boxShadowSettings;
    }
}
