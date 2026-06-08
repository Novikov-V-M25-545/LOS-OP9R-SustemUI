package com.android.systemui.qs.tiles.impl.cell.domain.model;

import androidx.compose.runtime.ParcelableSnapshotMutableState$Companion$CREATOR$1$$ExternalSyntheticOutline0;
import com.android.systemui.common.shared.model.Icon;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public interface MobileDataTileIcon {

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class ResourceIcon implements MobileDataTileIcon {
        public final Icon.Resource resourceIcon;

        public ResourceIcon(Icon.Resource resource) {
            this.resourceIcon = resource;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof ResourceIcon) && Intrinsics.areEqual(this.resourceIcon, ((ResourceIcon) obj).resourceIcon);
        }

        public final int hashCode() {
            return this.resourceIcon.hashCode();
        }

        public final String toString() {
            return "ResourceIcon(resourceIcon=" + this.resourceIcon + ")";
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class SignalIcon implements MobileDataTileIcon {
        public int level;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof SignalIcon) && this.level == ((SignalIcon) obj).level;
        }

        public final int hashCode() {
            return Integer.hashCode(this.level);
        }

        public final String toString() {
            return ParcelableSnapshotMutableState$Companion$CREATOR$1$$ExternalSyntheticOutline0.m(this.level, "SignalIcon(level=", ")");
        }
    }
}
