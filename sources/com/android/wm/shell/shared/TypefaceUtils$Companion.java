package com.android.wm.shell.shared;

import android.graphics.Typeface;
import android.widget.TextView;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class TypefaceUtils$Companion {
    public static void setTypeface$default(TextView textView, TypefaceUtils$FontFamily typefaceUtils$FontFamily) {
        if (textView != null) {
            textView.setTypeface(Typeface.create(typefaceUtils$FontFamily.getValue(), 0));
        }
    }
}
