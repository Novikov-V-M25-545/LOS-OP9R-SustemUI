package com.android.systemui.qs.panels.shared.model;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class SizedTileImpl implements SizedTile {
    public final Object tile;
    public final int width;

    public SizedTileImpl(int i, Object obj) {
        this.tile = obj;
        this.width = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SizedTileImpl)) {
            return false;
        }
        SizedTileImpl sizedTileImpl = (SizedTileImpl) obj;
        return Intrinsics.areEqual(this.tile, sizedTileImpl.tile) && this.width == sizedTileImpl.width;
    }

    @Override // com.android.systemui.qs.panels.shared.model.SizedTile
    public final Object getTile() {
        return this.tile;
    }

    @Override // com.android.systemui.qs.panels.shared.model.SizedTile
    public final int getWidth() {
        return this.width;
    }

    public final int hashCode() {
        Object obj = this.tile;
        return Integer.hashCode(this.width) + ((obj == null ? 0 : obj.hashCode()) * 31);
    }

    public final String toString() {
        return "SizedTileImpl(tile=" + this.tile + ", width=" + this.width + ")";
    }
}
