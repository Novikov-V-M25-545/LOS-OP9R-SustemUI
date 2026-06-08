package com.android.systemui.screenshot.data.model;

import androidx.compose.animation.TransitionData$$ExternalSyntheticOutline0;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DisplayContentModel {
    public int displayId;
    public List rootTasks;
    public SystemUiState systemUiState;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DisplayContentModel)) {
            return false;
        }
        DisplayContentModel displayContentModel = (DisplayContentModel) obj;
        return this.displayId == displayContentModel.displayId && Intrinsics.areEqual(this.systemUiState, displayContentModel.systemUiState) && Intrinsics.areEqual(this.rootTasks, displayContentModel.rootTasks);
    }

    public final int hashCode() {
        return this.rootTasks.hashCode() + TransitionData$$ExternalSyntheticOutline0.m(Integer.hashCode(this.displayId) * 31, 31, this.systemUiState.shadeExpanded);
    }

    public final String toString() {
        return "DisplayContentModel(displayId=" + this.displayId + ", systemUiState=" + this.systemUiState + ", rootTasks=" + this.rootTasks + ")";
    }
}
