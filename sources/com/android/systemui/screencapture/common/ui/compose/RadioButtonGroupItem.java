package com.android.systemui.screencapture.common.ui.compose;

import androidx.compose.foundation.content.MediaType$$ExternalSyntheticOutline0;
import com.android.systemui.common.shared.model.Icon;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class RadioButtonGroupItem {
    public final String contentDescription;
    public final Icon icon;
    public final boolean isSelected;
    public final String label;
    public final Function0 onClick;

    public /* synthetic */ RadioButtonGroupItem(boolean z, Function0 function0, Icon icon, String str, int i) {
        this(z, function0, icon, (String) null, (i & 16) != 0 ? null : str);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RadioButtonGroupItem)) {
            return false;
        }
        RadioButtonGroupItem radioButtonGroupItem = (RadioButtonGroupItem) obj;
        return this.isSelected == radioButtonGroupItem.isSelected && Intrinsics.areEqual(this.onClick, radioButtonGroupItem.onClick) && Intrinsics.areEqual(this.icon, radioButtonGroupItem.icon) && Intrinsics.areEqual(this.label, radioButtonGroupItem.label) && Intrinsics.areEqual(this.contentDescription, radioButtonGroupItem.contentDescription);
    }

    public final int hashCode() {
        int iHashCode = (this.onClick.hashCode() + (Boolean.hashCode(this.isSelected) * 31)) * 31;
        Icon icon = this.icon;
        int iHashCode2 = (iHashCode + (icon == null ? 0 : icon.hashCode())) * 31;
        String str = this.label;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.contentDescription;
        return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RadioButtonGroupItem(isSelected=");
        sb.append(this.isSelected);
        sb.append(", onClick=");
        sb.append(this.onClick);
        sb.append(", icon=");
        sb.append(this.icon);
        sb.append(", label=");
        sb.append(this.label);
        sb.append(", contentDescription=");
        return MediaType$$ExternalSyntheticOutline0.m(sb, this.contentDescription, ")");
    }

    public RadioButtonGroupItem(boolean z, Function0 function0, Icon icon, String str, String str2) {
        this.isSelected = z;
        this.onClick = function0;
        this.icon = icon;
        this.label = str;
        this.contentDescription = str2;
    }
}
