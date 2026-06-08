package com.android.systemui.people.ui.viewmodel;

import android.graphics.Bitmap;
import androidx.compose.foundation.content.MediaType$$ExternalSyntheticOutline0;
import com.android.systemui.people.widget.PeopleTileKey;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class PeopleTileViewModel {
    public Bitmap icon;
    public PeopleTileKey key;
    public String username;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PeopleTileViewModel)) {
            return false;
        }
        PeopleTileViewModel peopleTileViewModel = (PeopleTileViewModel) obj;
        return Intrinsics.areEqual(this.key, peopleTileViewModel.key) && Intrinsics.areEqual(this.icon, peopleTileViewModel.icon) && Intrinsics.areEqual(this.username, peopleTileViewModel.username);
    }

    public final int hashCode() {
        int iHashCode = (this.icon.hashCode() + (this.key.hashCode() * 31)) * 31;
        String str = this.username;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        PeopleTileKey peopleTileKey = this.key;
        Bitmap bitmap = this.icon;
        String str = this.username;
        StringBuilder sb = new StringBuilder("PeopleTileViewModel(key=");
        sb.append(peopleTileKey);
        sb.append(", icon=");
        sb.append(bitmap);
        sb.append(", username=");
        return MediaType$$ExternalSyntheticOutline0.m(sb, str, ")");
    }
}
