package com.android.systemui.statusbar.policy.ui.dialog.viewmodel;

import androidx.compose.animation.TransitionData$$ExternalSyntheticOutline0;
import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import androidx.room.TriggerBasedInvalidationTracker$$ExternalSyntheticOutline0;
import com.android.systemui.common.shared.model.Icon;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ModeTileViewModel {
    public boolean enabled;
    public Icon icon;
    public String id;
    public ModesDialogViewModel$tiles$1$1$1 onClick;
    public ModesDialogViewModel$tiles$1$1$1 onLongClick;
    public String onLongClickLabel;
    public String stateDescription;
    public String subtext;
    public String subtextDescription;
    public String text;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ModeTileViewModel)) {
            return false;
        }
        ModeTileViewModel modeTileViewModel = (ModeTileViewModel) obj;
        return Intrinsics.areEqual(this.id, modeTileViewModel.id) && Intrinsics.areEqual(this.icon, modeTileViewModel.icon) && this.text.equals(modeTileViewModel.text) && Intrinsics.areEqual(this.subtext, modeTileViewModel.subtext) && this.subtextDescription.equals(modeTileViewModel.subtextDescription) && this.enabled == modeTileViewModel.enabled && Intrinsics.areEqual(this.stateDescription, modeTileViewModel.stateDescription) && this.onClick.equals(modeTileViewModel.onClick) && this.onLongClick.equals(modeTileViewModel.onLongClick) && Intrinsics.areEqual(this.onLongClickLabel, modeTileViewModel.onLongClickLabel);
    }

    public final int hashCode() {
        return this.onLongClickLabel.hashCode() + ((this.onLongClick.hashCode() + ((this.onClick.hashCode() + PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(TransitionData$$ExternalSyntheticOutline0.m(PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(PropertyValuesHolder2D$$ExternalSyntheticOutline0.m((this.icon.hashCode() + (this.id.hashCode() * 31)) * 31, this.text, 31), this.subtext, 31), this.subtextDescription, 31), 31, this.enabled), this.stateDescription, 31)) * 31)) * 31);
    }

    public final String toString() {
        String str = this.id;
        Icon icon = this.icon;
        String str2 = this.text;
        String str3 = this.subtext;
        String str4 = this.subtextDescription;
        boolean z = this.enabled;
        String str5 = this.stateDescription;
        ModesDialogViewModel$tiles$1$1$1 modesDialogViewModel$tiles$1$1$1 = this.onClick;
        ModesDialogViewModel$tiles$1$1$1 modesDialogViewModel$tiles$1$1$12 = this.onLongClick;
        String str6 = this.onLongClickLabel;
        StringBuilder sb = new StringBuilder("ModeTileViewModel(id=");
        sb.append(str);
        sb.append(", icon=");
        sb.append(icon);
        sb.append(", text=");
        TriggerBasedInvalidationTracker$$ExternalSyntheticOutline0.m(sb, str2, ", subtext=", str3, ", subtextDescription=");
        sb.append(str4);
        sb.append(", enabled=");
        sb.append(z);
        sb.append(", stateDescription=");
        sb.append(str5);
        sb.append(", onClick=");
        sb.append(modesDialogViewModel$tiles$1$1$1);
        sb.append(", onLongClick=");
        sb.append(modesDialogViewModel$tiles$1$1$12);
        sb.append(", onLongClickLabel=");
        sb.append(str6);
        sb.append(")");
        return sb.toString();
    }
}
