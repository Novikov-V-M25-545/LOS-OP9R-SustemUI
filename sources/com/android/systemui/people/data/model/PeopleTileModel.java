package com.android.systemui.people.data.model;

import android.graphics.drawable.Icon;
import androidx.compose.animation.TransitionData$$ExternalSyntheticOutline0;
import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import com.android.settingslib.media.DynamicRouteAttributes$$ExternalSyntheticOutline0;
import com.android.systemui.people.widget.PeopleTileKey;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class PeopleTileModel {
    public boolean hasNewStory;
    public boolean isDndBlocking;
    public boolean isImportant;
    public PeopleTileKey key;
    public Icon userIcon;
    public String username;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PeopleTileModel)) {
            return false;
        }
        PeopleTileModel peopleTileModel = (PeopleTileModel) obj;
        return Intrinsics.areEqual(this.key, peopleTileModel.key) && Intrinsics.areEqual(this.username, peopleTileModel.username) && Intrinsics.areEqual(this.userIcon, peopleTileModel.userIcon) && this.hasNewStory == peopleTileModel.hasNewStory && this.isImportant == peopleTileModel.isImportant && this.isDndBlocking == peopleTileModel.isDndBlocking;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.isDndBlocking) + TransitionData$$ExternalSyntheticOutline0.m(TransitionData$$ExternalSyntheticOutline0.m((this.userIcon.hashCode() + PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(this.key.hashCode() * 31, this.username, 31)) * 31, 31, this.hasNewStory), 31, this.isImportant);
    }

    public final String toString() {
        PeopleTileKey peopleTileKey = this.key;
        String str = this.username;
        Icon icon = this.userIcon;
        boolean z = this.hasNewStory;
        boolean z2 = this.isImportant;
        boolean z3 = this.isDndBlocking;
        StringBuilder sb = new StringBuilder("PeopleTileModel(key=");
        sb.append(peopleTileKey);
        sb.append(", username=");
        sb.append(str);
        sb.append(", userIcon=");
        sb.append(icon);
        sb.append(", hasNewStory=");
        sb.append(z);
        sb.append(", isImportant=");
        return DynamicRouteAttributes$$ExternalSyntheticOutline0.m(", isDndBlocking=", ")", sb, z2, z3);
    }
}
