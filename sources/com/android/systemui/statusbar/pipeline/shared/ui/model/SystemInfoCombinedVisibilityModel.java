package com.android.systemui.statusbar.pipeline.shared.ui.model;

import com.android.systemui.log.table.Diffable;
import com.android.systemui.log.table.TableRowLogger;
import com.android.systemui.statusbar.events.shared.model.SystemEventAnimationState;
import com.android.systemui.util.DumpUtilsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class SystemInfoCombinedVisibilityModel implements Diffable {
    public final SystemEventAnimationState animationState;
    public final VisibilityModel baseVisibility;

    public SystemInfoCombinedVisibilityModel(VisibilityModel visibilityModel, SystemEventAnimationState systemEventAnimationState) {
        this.baseVisibility = visibilityModel;
        this.animationState = systemEventAnimationState;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SystemInfoCombinedVisibilityModel)) {
            return false;
        }
        SystemInfoCombinedVisibilityModel systemInfoCombinedVisibilityModel = (SystemInfoCombinedVisibilityModel) obj;
        return Intrinsics.areEqual(this.baseVisibility, systemInfoCombinedVisibilityModel.baseVisibility) && this.animationState == systemInfoCombinedVisibilityModel.animationState;
    }

    public final int hashCode() {
        return this.animationState.hashCode() + (this.baseVisibility.hashCode() * 31);
    }

    @Override // com.android.systemui.log.table.Diffable
    public final void logDiffs(Diffable diffable, TableRowLogger tableRowLogger) {
        SystemInfoCombinedVisibilityModel systemInfoCombinedVisibilityModel = (SystemInfoCombinedVisibilityModel) diffable;
        SystemEventAnimationState systemEventAnimationState = systemInfoCombinedVisibilityModel.animationState;
        SystemEventAnimationState systemEventAnimationState2 = this.animationState;
        if (systemEventAnimationState2 != systemEventAnimationState) {
            tableRowLogger.logChange("animState", systemEventAnimationState2.name());
        }
        VisibilityModel visibilityModel = systemInfoCombinedVisibilityModel.baseVisibility;
        VisibilityModel visibilityModel2 = this.baseVisibility;
        int i = visibilityModel2.visibility;
        if (i != visibilityModel.visibility) {
            tableRowLogger.logChange("vis", DumpUtilsKt.visibilityString(i));
        }
        boolean z = visibilityModel2.shouldAnimateChange;
        if (z != visibilityModel.shouldAnimateChange) {
            tableRowLogger.logChange("animate", z);
        }
    }

    @Override // com.android.systemui.log.table.Diffable
    public final void logFull(TableRowLogger tableRowLogger) {
        tableRowLogger.logChange("animState", this.animationState.name());
        this.baseVisibility.logFull(tableRowLogger);
    }

    public final String toString() {
        return "SystemInfoCombinedVisibilityModel(baseVisibility=" + this.baseVisibility + ", animationState=" + this.animationState + ")";
    }
}
