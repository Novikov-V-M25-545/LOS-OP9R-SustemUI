package com.android.systemui.media.remedia.ui.viewmodel;

import androidx.compose.animation.TransitionData$$ExternalSyntheticOutline0;
import com.android.systemui.common.shared.model.Icon;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MediaDeviceChipViewModel {
    public final Icon icon;
    public final boolean isConnecting;
    public final Function1 onClick;
    public final String text;

    public MediaDeviceChipViewModel(Icon icon, String str, Function1 function1, boolean z) {
        this.icon = icon;
        this.text = str;
        this.isConnecting = z;
        this.onClick = function1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MediaDeviceChipViewModel)) {
            return false;
        }
        MediaDeviceChipViewModel mediaDeviceChipViewModel = (MediaDeviceChipViewModel) obj;
        return Intrinsics.areEqual(this.icon, mediaDeviceChipViewModel.icon) && Intrinsics.areEqual(this.text, mediaDeviceChipViewModel.text) && this.isConnecting == mediaDeviceChipViewModel.isConnecting && Intrinsics.areEqual(this.onClick, mediaDeviceChipViewModel.onClick);
    }

    public final int hashCode() {
        int iHashCode = this.icon.hashCode() * 31;
        String str = this.text;
        return this.onClick.hashCode() + TransitionData$$ExternalSyntheticOutline0.m((iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31, this.isConnecting);
    }

    public final String toString() {
        return "MediaDeviceChipViewModel(icon=" + this.icon + ", text=" + this.text + ", isConnecting=" + this.isConnecting + ", onClick=" + this.onClick + ")";
    }
}
