package com.android.systemui.shade;

import android.content.Context;
import android.view.LayoutInflater;
import dagger.internal.Provider;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ShadeDisplayAwareModule_ProvidesDisplayAwareLayoutInflaterFactory implements Provider {
    public static LayoutInflater providesDisplayAwareLayoutInflater(Context context) {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        layoutInflaterFrom.getClass();
        return layoutInflaterFrom;
    }
}
