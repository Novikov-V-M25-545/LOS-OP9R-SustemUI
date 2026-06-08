package com.android.systemui.media.controls.shared.model;

import android.graphics.drawable.Drawable;
import androidx.compose.animation.core.KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0;
import androidx.constraintlayout.widget.ConstraintSet$WriteJsonEngine$$ExternalSyntheticOutline0;
import com.android.systemui.media.controls.domain.pipeline.MediaDeviceManager$Entry$$ExternalSyntheticLambda0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class SuggestedMediaDeviceData {
    public MediaDeviceManager$Entry$$ExternalSyntheticLambda0 connect;
    public int connectionState;
    public Drawable icon;
    public String name;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SuggestedMediaDeviceData)) {
            return false;
        }
        SuggestedMediaDeviceData suggestedMediaDeviceData = (SuggestedMediaDeviceData) obj;
        return Intrinsics.areEqual(this.name, suggestedMediaDeviceData.name) && this.connectionState == suggestedMediaDeviceData.connectionState && this.icon.equals(suggestedMediaDeviceData.icon) && this.connect.equals(suggestedMediaDeviceData.connect);
    }

    public final int hashCode() {
        return this.connect.hashCode() + ((this.icon.hashCode() + KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.connectionState, this.name.hashCode() * 31, 31)) * 31);
    }

    public final String toString() {
        String str = this.name;
        int i = this.connectionState;
        Drawable drawable = this.icon;
        MediaDeviceManager$Entry$$ExternalSyntheticLambda0 mediaDeviceManager$Entry$$ExternalSyntheticLambda0 = this.connect;
        StringBuilder sbM791m = ConstraintSet$WriteJsonEngine$$ExternalSyntheticOutline0.m791m(i, "SuggestedMediaDeviceData(name=", str, ", connectionState=", ", icon=");
        sbM791m.append(drawable);
        sbM791m.append(", connect=");
        sbM791m.append(mediaDeviceManager$Entry$$ExternalSyntheticLambda0);
        sbM791m.append(")");
        return sbM791m.toString();
    }
}
