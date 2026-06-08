package com.android.systemui.shared.customization.data.content;

import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import androidx.compose.foundation.content.MediaType$$ExternalSyntheticOutline0;
import androidx.media3.common.TrackGroup$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public interface CustomizationProviderClient {

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Selection {
        public String affordanceId;
        public String affordanceName;
        public String slotId;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Selection)) {
                return false;
            }
            Selection selection = (Selection) obj;
            return Intrinsics.areEqual(this.slotId, selection.slotId) && Intrinsics.areEqual(this.affordanceId, selection.affordanceId) && Intrinsics.areEqual(this.affordanceName, selection.affordanceName);
        }

        public final int hashCode() {
            return this.affordanceName.hashCode() + PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(this.slotId.hashCode() * 31, this.affordanceId, 31);
        }

        public final String toString() {
            String str = this.slotId;
            String str2 = this.affordanceId;
            return MediaType$$ExternalSyntheticOutline0.m(TrackGroup$$ExternalSyntheticOutline0.m("Selection(slotId=", str, ", affordanceId=", str2, ", affordanceName="), this.affordanceName, ")");
        }
    }
}
