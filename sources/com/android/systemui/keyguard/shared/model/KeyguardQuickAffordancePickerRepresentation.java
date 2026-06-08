package com.android.systemui.keyguard.shared.model;

import android.content.Intent;
import androidx.compose.animation.TransitionData$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0;
import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import androidx.media3.common.TrackGroup$$ExternalSyntheticOutline0;
import androidx.room.TriggerBasedInvalidationTracker$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class KeyguardQuickAffordancePickerRepresentation {
    public Intent actionIntent;
    public String actionText;
    public Intent configureIntent;
    public String explanation;
    public int iconResourceId;
    public String id;
    public boolean isEnabled;
    public String name;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof KeyguardQuickAffordancePickerRepresentation)) {
            return false;
        }
        KeyguardQuickAffordancePickerRepresentation keyguardQuickAffordancePickerRepresentation = (KeyguardQuickAffordancePickerRepresentation) obj;
        return Intrinsics.areEqual(this.id, keyguardQuickAffordancePickerRepresentation.id) && Intrinsics.areEqual(this.name, keyguardQuickAffordancePickerRepresentation.name) && this.iconResourceId == keyguardQuickAffordancePickerRepresentation.iconResourceId && this.isEnabled == keyguardQuickAffordancePickerRepresentation.isEnabled && Intrinsics.areEqual(this.explanation, keyguardQuickAffordancePickerRepresentation.explanation) && Intrinsics.areEqual(this.actionText, keyguardQuickAffordancePickerRepresentation.actionText) && Intrinsics.areEqual(this.actionIntent, keyguardQuickAffordancePickerRepresentation.actionIntent) && Intrinsics.areEqual(this.configureIntent, keyguardQuickAffordancePickerRepresentation.configureIntent);
    }

    public final int hashCode() {
        int iM = TransitionData$$ExternalSyntheticOutline0.m(KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.iconResourceId, PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(this.id.hashCode() * 31, this.name, 31), 31), 31, this.isEnabled);
        String str = this.explanation;
        int iHashCode = (iM + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.actionText;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Intent intent = this.actionIntent;
        int iHashCode3 = (iHashCode2 + (intent == null ? 0 : intent.hashCode())) * 31;
        Intent intent2 = this.configureIntent;
        return iHashCode3 + (intent2 != null ? intent2.hashCode() : 0);
    }

    public final String toString() {
        String str = this.id;
        String str2 = this.name;
        int i = this.iconResourceId;
        boolean z = this.isEnabled;
        String str3 = this.explanation;
        String str4 = this.actionText;
        Intent intent = this.actionIntent;
        Intent intent2 = this.configureIntent;
        StringBuilder sbM = TrackGroup$$ExternalSyntheticOutline0.m("KeyguardQuickAffordancePickerRepresentation(id=", str, ", name=", str2, ", iconResourceId=");
        sbM.append(i);
        sbM.append(", isEnabled=");
        sbM.append(z);
        sbM.append(", explanation=");
        TriggerBasedInvalidationTracker$$ExternalSyntheticOutline0.m(sbM, str3, ", actionText=", str4, ", actionIntent=");
        sbM.append(intent);
        sbM.append(", configureIntent=");
        sbM.append(intent2);
        sbM.append(")");
        return sbM.toString();
    }
}
