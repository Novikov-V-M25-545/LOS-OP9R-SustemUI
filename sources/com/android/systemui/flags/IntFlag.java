package com.android.systemui.flags;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.compose.animation.TransitionData$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0;
import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.FixedIntInsets$$ExternalSyntheticOutline0;
import androidx.media3.common.TrackGroup$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class IntFlag implements ParcelableFlag {
    public static final Parcelable.Creator CREATOR = new IntFlag$Companion$CREATOR$1();

    /* JADX INFO: renamed from: default, reason: not valid java name */
    public int f24default;
    public String name;
    public String namespace;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof IntFlag)) {
            return false;
        }
        IntFlag intFlag = (IntFlag) obj;
        return this.name.equals(intFlag.name) && this.namespace.equals(intFlag.namespace) && this.f24default == intFlag.f24default;
    }

    @Override // com.android.systemui.flags.Flag
    public final String getName() {
        return this.name;
    }

    @Override // com.android.systemui.flags.Flag
    public final String getNamespace() {
        return this.namespace;
    }

    @Override // com.android.systemui.flags.Flag
    public final boolean getTeamfood() {
        return false;
    }

    public final int hashCode() {
        return Boolean.hashCode(false) + TransitionData$$ExternalSyntheticOutline0.m(KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.f24default, PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(this.name.hashCode() * 31, this.namespace, 31), 31), 31, false);
    }

    public final String toString() {
        String str = this.name;
        String str2 = this.namespace;
        return FixedIntInsets$$ExternalSyntheticOutline0.m(TrackGroup$$ExternalSyntheticOutline0.m("IntFlag(name=", str, ", namespace=", str2, ", default="), this.f24default, ", teamfood=false, overridden=false)");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(0);
        parcel.writeString(this.name);
        parcel.writeString(this.namespace);
        parcel.writeInt(this.f24default);
    }
}
