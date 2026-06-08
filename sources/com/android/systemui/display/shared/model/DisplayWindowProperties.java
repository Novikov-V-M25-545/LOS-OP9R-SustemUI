package com.android.systemui.display.shared.model;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.WindowManager;
import androidx.collection.MutableObjectList$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DisplayWindowProperties {
    public final Context context;
    public final int displayId;
    public final LayoutInflater layoutInflater;
    public final WindowManager windowManager;
    public final int windowType;

    public DisplayWindowProperties(int i, int i2, Context context, WindowManager windowManager, LayoutInflater layoutInflater) {
        this.displayId = i;
        this.windowType = i2;
        this.context = context;
        this.windowManager = windowManager;
        this.layoutInflater = layoutInflater;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DisplayWindowProperties)) {
            return false;
        }
        DisplayWindowProperties displayWindowProperties = (DisplayWindowProperties) obj;
        return this.displayId == displayWindowProperties.displayId && this.windowType == displayWindowProperties.windowType && Intrinsics.areEqual(this.context, displayWindowProperties.context) && Intrinsics.areEqual(this.windowManager, displayWindowProperties.windowManager) && Intrinsics.areEqual(this.layoutInflater, displayWindowProperties.layoutInflater);
    }

    public final int hashCode() {
        return this.layoutInflater.hashCode() + ((this.windowManager.hashCode() + ((this.context.hashCode() + KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.windowType, Integer.hashCode(this.displayId) * 31, 31)) * 31)) * 31);
    }

    public final String toString() {
        Context context = this.context;
        WindowManager windowManager = this.windowManager;
        LayoutInflater layoutInflater = this.layoutInflater;
        StringBuilder sbM = MutableObjectList$$ExternalSyntheticOutline0.m(this.displayId, this.windowType, "DisplayWindowProperties(displayId=", ", windowType=", ", context=");
        sbM.append(context);
        sbM.append(", windowManager=");
        sbM.append(windowManager);
        sbM.append(", layoutInflater=");
        sbM.append(layoutInflater);
        sbM.append(")");
        return sbM.toString();
    }
}
