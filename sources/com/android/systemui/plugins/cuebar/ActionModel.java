package com.android.systemui.plugins.cuebar;

import android.support.v4.media.session.MediaSessionCompat$QueueItem$$ExternalSyntheticOutline0;
import androidx.compose.animation.TransitionData$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0;
import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import com.android.systemui.plugins.annotations.ProvidesInterface;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import lineageos.hardware.LineageHardwareManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
@ProvidesInterface(version = 1)
public final class ActionModel {
    public static final int VERSION = 1;
    private final String actionType;
    private final String attribution;
    private final IconModel icon;
    private final String label;
    private final Function0 onPerformAction;
    private final Function0 onPerformLongClick;
    private final long oneTapDelayMs;
    private final boolean oneTapEnabled;
    private final int taskId;
    public static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public ActionModel(IconModel iconModel, String str, String str2, Function0 function0, Function0 function02, int i, String str3, boolean z, long j) {
        this.icon = iconModel;
        this.label = str;
        this.attribution = str2;
        this.onPerformAction = function0;
        this.onPerformLongClick = function02;
        this.taskId = i;
        this.actionType = str3;
        this.oneTapEnabled = z;
        this.oneTapDelayMs = j;
    }

    public static /* synthetic */ ActionModel copy$default(ActionModel actionModel, IconModel iconModel, String str, String str2, Function0 function0, Function0 function02, int i, String str3, boolean z, long j, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            iconModel = actionModel.icon;
        }
        if ((i2 & 2) != 0) {
            str = actionModel.label;
        }
        if ((i2 & 4) != 0) {
            str2 = actionModel.attribution;
        }
        if ((i2 & 8) != 0) {
            function0 = actionModel.onPerformAction;
        }
        if ((i2 & 16) != 0) {
            function02 = actionModel.onPerformLongClick;
        }
        if ((i2 & 32) != 0) {
            i = actionModel.taskId;
        }
        if ((i2 & 64) != 0) {
            str3 = actionModel.actionType;
        }
        if ((i2 & 128) != 0) {
            z = actionModel.oneTapEnabled;
        }
        if ((i2 & LineageHardwareManager.FEATURE_SUNLIGHT_ENHANCEMENT) != 0) {
            j = actionModel.oneTapDelayMs;
        }
        long j2 = j;
        String str4 = str3;
        boolean z2 = z;
        Function0 function03 = function02;
        int i3 = i;
        return actionModel.copy(iconModel, str, str2, function0, function03, i3, str4, z2, j2);
    }

    public final IconModel component1() {
        return this.icon;
    }

    public final String component2() {
        return this.label;
    }

    public final String component3() {
        return this.attribution;
    }

    public final Function0 component4() {
        return this.onPerformAction;
    }

    public final Function0 component5() {
        return this.onPerformLongClick;
    }

    public final int component6() {
        return this.taskId;
    }

    public final String component7() {
        return this.actionType;
    }

    public final boolean component8() {
        return this.oneTapEnabled;
    }

    public final long component9() {
        return this.oneTapDelayMs;
    }

    public final ActionModel copy(IconModel iconModel, String str, String str2, Function0 function0, Function0 function02, int i, String str3, boolean z, long j) {
        return new ActionModel(iconModel, str, str2, function0, function02, i, str3, z, j);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ActionModel)) {
            return false;
        }
        ActionModel actionModel = (ActionModel) obj;
        return Intrinsics.areEqual(this.icon, actionModel.icon) && Intrinsics.areEqual(this.label, actionModel.label) && Intrinsics.areEqual(this.attribution, actionModel.attribution) && Intrinsics.areEqual(this.onPerformAction, actionModel.onPerformAction) && Intrinsics.areEqual(this.onPerformLongClick, actionModel.onPerformLongClick) && this.taskId == actionModel.taskId && Intrinsics.areEqual(this.actionType, actionModel.actionType) && this.oneTapEnabled == actionModel.oneTapEnabled && this.oneTapDelayMs == actionModel.oneTapDelayMs;
    }

    public final String getActionType() {
        return this.actionType;
    }

    public final String getAttribution() {
        return this.attribution;
    }

    public final IconModel getIcon() {
        return this.icon;
    }

    public final String getLabel() {
        return this.label;
    }

    public final Function0 getOnPerformAction() {
        return this.onPerformAction;
    }

    public final Function0 getOnPerformLongClick() {
        return this.onPerformLongClick;
    }

    public final long getOneTapDelayMs() {
        return this.oneTapDelayMs;
    }

    public final boolean getOneTapEnabled() {
        return this.oneTapEnabled;
    }

    public final int getTaskId() {
        return this.taskId;
    }

    public int hashCode() {
        int iM = PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(this.icon.hashCode() * 31, this.label, 31);
        String str = this.attribution;
        int iM2 = KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.taskId, (this.onPerformLongClick.hashCode() + ((this.onPerformAction.hashCode() + ((iM + (str == null ? 0 : str.hashCode())) * 31)) * 31)) * 31, 31);
        String str2 = this.actionType;
        return Long.hashCode(this.oneTapDelayMs) + TransitionData$$ExternalSyntheticOutline0.m((iM2 + (str2 != null ? str2.hashCode() : 0)) * 31, 31, this.oneTapEnabled);
    }

    public String toString() {
        IconModel iconModel = this.icon;
        String str = this.label;
        String str2 = this.attribution;
        Function0 function0 = this.onPerformAction;
        Function0 function02 = this.onPerformLongClick;
        int i = this.taskId;
        String str3 = this.actionType;
        boolean z = this.oneTapEnabled;
        long j = this.oneTapDelayMs;
        StringBuilder sb = new StringBuilder("ActionModel(icon=");
        sb.append(iconModel);
        sb.append(", label=");
        sb.append(str);
        sb.append(", attribution=");
        sb.append(str2);
        sb.append(", onPerformAction=");
        sb.append(function0);
        sb.append(", onPerformLongClick=");
        sb.append(function02);
        sb.append(", taskId=");
        sb.append(i);
        sb.append(", actionType=");
        sb.append(str3);
        sb.append(", oneTapEnabled=");
        sb.append(z);
        sb.append(", oneTapDelayMs=");
        return MediaSessionCompat$QueueItem$$ExternalSyntheticOutline0.m(j, ")", sb);
    }

    public /* synthetic */ ActionModel(IconModel iconModel, String str, String str2, Function0 function0, Function0 function02, int i, String str3, boolean z, long j, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(iconModel, str, str2, function0, function02, (i2 & 32) != 0 ? -1 : i, (i2 & 64) != 0 ? null : str3, (i2 & 128) != 0 ? false : z, (i2 & LineageHardwareManager.FEATURE_SUNLIGHT_ENHANCEMENT) != 0 ? 0L : j);
    }
}
