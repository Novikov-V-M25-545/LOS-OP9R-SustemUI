package com.android.systemui.media.remedia.domain.model;

import androidx.compose.animation.TransitionData$$ExternalSyntheticOutline0;
import com.android.systemui.common.shared.model.Icon;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MediaOutputDeviceModel {
    public final Icon icon;
    public final boolean isInProgress;
    public final String name;
    public final Function1 onClick;

    public MediaOutputDeviceModel(Icon icon, String str, Function1 function1, boolean z) {
        this.name = str;
        this.icon = icon;
        this.isInProgress = z;
        this.onClick = function1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MediaOutputDeviceModel)) {
            return false;
        }
        MediaOutputDeviceModel mediaOutputDeviceModel = (MediaOutputDeviceModel) obj;
        return Intrinsics.areEqual(this.name, mediaOutputDeviceModel.name) && Intrinsics.areEqual(this.icon, mediaOutputDeviceModel.icon) && this.isInProgress == mediaOutputDeviceModel.isInProgress && Intrinsics.areEqual(this.onClick, mediaOutputDeviceModel.onClick);
    }

    public final int hashCode() {
        return this.onClick.hashCode() + TransitionData$$ExternalSyntheticOutline0.m((this.icon.hashCode() + (this.name.hashCode() * 31)) * 31, 31, this.isInProgress);
    }

    public final String toString() {
        return "MediaOutputDeviceModel(name=" + this.name + ", icon=" + this.icon + ", isInProgress=" + this.isInProgress + ", onClick=" + this.onClick + ")";
    }
}
