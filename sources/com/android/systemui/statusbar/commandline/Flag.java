package com.android.systemui.statusbar.commandline;

import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import androidx.compose.foundation.content.MediaType$$ExternalSyntheticOutline0;
import androidx.media3.common.TrackGroup$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class Flag implements Describable {
    public String description;
    public boolean inner;
    public String longName;
    public String shortName;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Flag)) {
            return false;
        }
        Flag flag = (Flag) obj;
        return Intrinsics.areEqual(this.shortName, flag.shortName) && Intrinsics.areEqual(this.longName, flag.longName) && Intrinsics.areEqual(this.description, flag.description);
    }

    @Override // com.android.systemui.statusbar.commandline.Describable
    public final String getDescription() {
        return this.description;
    }

    @Override // com.android.systemui.statusbar.commandline.Describable
    public final String getLongName() {
        return this.longName;
    }

    @Override // com.android.systemui.statusbar.commandline.Describable
    public final String getShortName() {
        return this.shortName;
    }

    public final int hashCode() {
        String str = this.shortName;
        int iM = PropertyValuesHolder2D$$ExternalSyntheticOutline0.m((str == null ? 0 : str.hashCode()) * 31, this.longName, 31);
        String str2 = this.description;
        return iM + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        String str = this.shortName;
        String str2 = this.longName;
        return MediaType$$ExternalSyntheticOutline0.m(TrackGroup$$ExternalSyntheticOutline0.m("Flag(shortName=", str, ", longName=", str2, ", description="), this.description, ")");
    }
}
