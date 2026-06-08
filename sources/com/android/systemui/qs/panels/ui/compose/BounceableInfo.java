package com.android.systemui.qs.panels.ui.compose;

import com.android.systemui.qs.panels.ui.viewmodel.BounceableTileViewModel;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class BounceableInfo {
    public boolean bounceEnd;
    public BounceableTileViewModel bounceable;
    public BounceableTileViewModel nextTile;
    public BounceableTileViewModel previousTile;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BounceableInfo)) {
            return false;
        }
        BounceableInfo bounceableInfo = (BounceableInfo) obj;
        return Intrinsics.areEqual(this.bounceable, bounceableInfo.bounceable) && Intrinsics.areEqual(this.previousTile, bounceableInfo.previousTile) && Intrinsics.areEqual(this.nextTile, bounceableInfo.nextTile) && this.bounceEnd == bounceableInfo.bounceEnd;
    }

    public final int hashCode() {
        int iHashCode = this.bounceable.hashCode() * 31;
        BounceableTileViewModel bounceableTileViewModel = this.previousTile;
        int iHashCode2 = (iHashCode + (bounceableTileViewModel == null ? 0 : bounceableTileViewModel.hashCode())) * 31;
        BounceableTileViewModel bounceableTileViewModel2 = this.nextTile;
        return Boolean.hashCode(this.bounceEnd) + ((iHashCode2 + (bounceableTileViewModel2 != null ? bounceableTileViewModel2.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "BounceableInfo(bounceable=" + this.bounceable + ", previousTile=" + this.previousTile + ", nextTile=" + this.nextTile + ", bounceEnd=" + this.bounceEnd + ")";
    }
}
