package com.android.systemui.qs.pipeline.domain.interactor;

import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DataWithUserChange {
    public Set installedComponents;
    public List tiles;
    public boolean userChange;
    public int userId;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DataWithUserChange)) {
            return false;
        }
        DataWithUserChange dataWithUserChange = (DataWithUserChange) obj;
        return this.userId == dataWithUserChange.userId && Intrinsics.areEqual(this.tiles, dataWithUserChange.tiles) && Intrinsics.areEqual(this.installedComponents, dataWithUserChange.installedComponents) && this.userChange == dataWithUserChange.userChange;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.userChange) + ((this.installedComponents.hashCode() + PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(this.tiles, Integer.hashCode(this.userId) * 31, 31)) * 31);
    }

    public final String toString() {
        return "DataWithUserChange(userId=" + this.userId + ", tiles=" + this.tiles + ", installedComponents=" + this.installedComponents + ", userChange=" + this.userChange + ")";
    }
}
