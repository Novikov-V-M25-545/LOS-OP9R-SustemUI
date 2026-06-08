package com.android.systemui.qs.panels.ui.viewmodel;

import androidx.compose.animation.TransitionData$$ExternalSyntheticOutline0;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.common.shared.model.Text;
import com.android.systemui.qs.pipeline.shared.TileSpec;
import com.android.systemui.qs.shared.model.TileCategory;
import kotlin.collections.builders.SetBuilder;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class UnloadedEditTileViewModel {
    public Icon appIcon;
    public Text appName;
    public SetBuilder availableEditActions;
    public TileCategory category;
    public Icon icon;
    public boolean isCurrent;
    public boolean isDualTarget;
    public Text label;
    public TileSpec tileSpec;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UnloadedEditTileViewModel)) {
            return false;
        }
        UnloadedEditTileViewModel unloadedEditTileViewModel = (UnloadedEditTileViewModel) obj;
        return this.tileSpec.equals(unloadedEditTileViewModel.tileSpec) && this.icon.equals(unloadedEditTileViewModel.icon) && this.label.equals(unloadedEditTileViewModel.label) && Intrinsics.areEqual(this.appName, unloadedEditTileViewModel.appName) && Intrinsics.areEqual(this.appIcon, unloadedEditTileViewModel.appIcon) && this.isCurrent == unloadedEditTileViewModel.isCurrent && this.isDualTarget == unloadedEditTileViewModel.isDualTarget && Intrinsics.areEqual(this.availableEditActions, unloadedEditTileViewModel.availableEditActions) && this.category == unloadedEditTileViewModel.category;
    }

    public final int hashCode() {
        int iHashCode = (this.label.hashCode() + ((this.icon.hashCode() + (this.tileSpec.hashCode() * 31)) * 31)) * 31;
        Text text = this.appName;
        int iHashCode2 = (iHashCode + (text == null ? 0 : text.hashCode())) * 31;
        Icon icon = this.appIcon;
        return this.category.hashCode() + ((this.availableEditActions.hashCode() + TransitionData$$ExternalSyntheticOutline0.m(TransitionData$$ExternalSyntheticOutline0.m((iHashCode2 + (icon != null ? icon.hashCode() : 0)) * 31, 31, this.isCurrent), 31, this.isDualTarget)) * 31);
    }

    public final String toString() {
        return "UnloadedEditTileViewModel(tileSpec=" + this.tileSpec + ", icon=" + this.icon + ", label=" + this.label + ", appName=" + this.appName + ", appIcon=" + this.appIcon + ", isCurrent=" + this.isCurrent + ", isDualTarget=" + this.isDualTarget + ", availableEditActions=" + this.availableEditActions + ", category=" + this.category + ")";
    }
}
