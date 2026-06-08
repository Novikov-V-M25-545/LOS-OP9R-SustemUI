package com.android.systemui.qs.panels.shared.model;

import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.common.shared.model.Text;
import com.android.systemui.qs.pipeline.shared.TileSpec;
import com.android.systemui.qs.shared.model.TileCategory;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class EditTileData {
    public final Icon appIcon;
    public final Text appName;
    public final TileCategory category;
    public final Icon icon;
    public final Text label;
    public final TileSpec tileSpec;

    public EditTileData(TileSpec tileSpec, Icon icon, Text text, Text.Loaded loaded, Icon.Loaded loaded2, TileCategory tileCategory) {
        this.tileSpec = tileSpec;
        this.icon = icon;
        this.label = text;
        this.appName = loaded;
        this.appIcon = loaded2;
        this.category = tileCategory;
        if ((tileSpec instanceof TileSpec.PlatformTileSpec) && loaded == null) {
            return;
        }
        if (!(tileSpec instanceof TileSpec.CustomTileSpec) || loaded == null) {
            throw new IllegalStateException(("tileSpec: " + tileSpec + " - appName: " + loaded + ". appName must be non-null for custom tiles and only for custom tiles.").toString());
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EditTileData)) {
            return false;
        }
        EditTileData editTileData = (EditTileData) obj;
        return Intrinsics.areEqual(this.tileSpec, editTileData.tileSpec) && Intrinsics.areEqual(this.icon, editTileData.icon) && Intrinsics.areEqual(this.label, editTileData.label) && Intrinsics.areEqual(this.appName, editTileData.appName) && Intrinsics.areEqual(this.appIcon, editTileData.appIcon) && this.category == editTileData.category;
    }

    public final int hashCode() {
        int iHashCode = (this.label.hashCode() + ((this.icon.hashCode() + (this.tileSpec.hashCode() * 31)) * 31)) * 31;
        Text text = this.appName;
        int iHashCode2 = (iHashCode + (text == null ? 0 : text.hashCode())) * 31;
        Icon icon = this.appIcon;
        return this.category.hashCode() + ((iHashCode2 + (icon != null ? icon.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "EditTileData(tileSpec=" + this.tileSpec + ", icon=" + this.icon + ", label=" + this.label + ", appName=" + this.appName + ", appIcon=" + this.appIcon + ", category=" + this.category + ")";
    }
}
