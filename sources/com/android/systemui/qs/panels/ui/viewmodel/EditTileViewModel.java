package com.android.systemui.qs.panels.ui.viewmodel;

import androidx.compose.animation.TransitionData$$ExternalSyntheticOutline0;
import androidx.compose.ui.text.AnnotatedString;
import com.android.keyguard.logging.BiometricUnlockLogger$$ExternalSyntheticOutline0;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.qs.pipeline.shared.TileSpec;
import com.android.systemui.qs.shared.model.CategoryAndName;
import com.android.systemui.qs.shared.model.TileCategory;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class EditTileViewModel implements CategoryAndName {
    public Icon appIcon;
    public AnnotatedString appName;
    public Set availableEditActions;
    public TileCategory category;
    public Icon icon;
    public AnnotatedString inlinedLabel;
    public boolean isCurrent;
    public boolean isDualTarget;
    public AnnotatedString label;
    public TileSpec tileSpec;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EditTileViewModel)) {
            return false;
        }
        EditTileViewModel editTileViewModel = (EditTileViewModel) obj;
        return Intrinsics.areEqual(this.tileSpec, editTileViewModel.tileSpec) && Intrinsics.areEqual(this.icon, editTileViewModel.icon) && Intrinsics.areEqual(this.label, editTileViewModel.label) && Intrinsics.areEqual(this.inlinedLabel, editTileViewModel.inlinedLabel) && Intrinsics.areEqual(this.appName, editTileViewModel.appName) && Intrinsics.areEqual(this.appIcon, editTileViewModel.appIcon) && this.isCurrent == editTileViewModel.isCurrent && this.isDualTarget == editTileViewModel.isDualTarget && Intrinsics.areEqual(this.availableEditActions, editTileViewModel.availableEditActions) && this.category == editTileViewModel.category;
    }

    @Override // com.android.systemui.qs.shared.model.CategoryAndName
    public final TileCategory getCategory() {
        return this.category;
    }

    @Override // com.android.systemui.qs.shared.model.CategoryAndName
    public final String getName() {
        return this.label.text;
    }

    public final int hashCode() {
        int iHashCode = (this.label.hashCode() + ((this.icon.hashCode() + (this.tileSpec.hashCode() * 31)) * 31)) * 31;
        AnnotatedString annotatedString = this.inlinedLabel;
        int iHashCode2 = (iHashCode + (annotatedString == null ? 0 : annotatedString.hashCode())) * 31;
        AnnotatedString annotatedString2 = this.appName;
        int iHashCode3 = (iHashCode2 + (annotatedString2 == null ? 0 : annotatedString2.hashCode())) * 31;
        Icon icon = this.appIcon;
        return this.category.hashCode() + ((this.availableEditActions.hashCode() + TransitionData$$ExternalSyntheticOutline0.m(TransitionData$$ExternalSyntheticOutline0.m((iHashCode3 + (icon != null ? icon.hashCode() : 0)) * 31, 31, this.isCurrent), 31, this.isDualTarget)) * 31);
    }

    public final String toString() {
        TileSpec tileSpec = this.tileSpec;
        Icon icon = this.icon;
        AnnotatedString annotatedString = this.label;
        AnnotatedString annotatedString2 = this.inlinedLabel;
        AnnotatedString annotatedString3 = this.appName;
        Icon icon2 = this.appIcon;
        boolean z = this.isCurrent;
        boolean z2 = this.isDualTarget;
        Set set = this.availableEditActions;
        TileCategory tileCategory = this.category;
        StringBuilder sb = new StringBuilder("EditTileViewModel(tileSpec=");
        sb.append(tileSpec);
        sb.append(", icon=");
        sb.append(icon);
        sb.append(", label=");
        sb.append((Object) annotatedString);
        sb.append(", inlinedLabel=");
        sb.append((Object) annotatedString2);
        sb.append(", appName=");
        sb.append((Object) annotatedString3);
        sb.append(", appIcon=");
        sb.append(icon2);
        sb.append(", isCurrent=");
        BiometricUnlockLogger$$ExternalSyntheticOutline0.m(", isDualTarget=", ", availableEditActions=", sb, z, z2);
        sb.append(set);
        sb.append(", category=");
        sb.append(tileCategory);
        sb.append(")");
        return sb.toString();
    }
}
