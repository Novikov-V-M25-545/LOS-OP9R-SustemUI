package com.android.systemui.notetask;

import android.os.UserHandle;
import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0;
import androidx.constraintlayout.widget.ConstraintSet$WriteJsonEngine$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class NoteTaskInfo {
    public NoteTaskEntryPoint entryPoint;
    public boolean isKeyguardLocked;
    public NoteTaskLaunchMode launchMode;
    public String packageName;
    public int uid;
    public UserHandle user;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NoteTaskInfo)) {
            return false;
        }
        NoteTaskInfo noteTaskInfo = (NoteTaskInfo) obj;
        return Intrinsics.areEqual(this.packageName, noteTaskInfo.packageName) && this.uid == noteTaskInfo.uid && Intrinsics.areEqual(this.user, noteTaskInfo.user) && this.entryPoint == noteTaskInfo.entryPoint && this.isKeyguardLocked == noteTaskInfo.isKeyguardLocked;
    }

    public final int hashCode() {
        int iHashCode = (this.user.hashCode() + KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.uid, this.packageName.hashCode() * 31, 31)) * 31;
        NoteTaskEntryPoint noteTaskEntryPoint = this.entryPoint;
        return Boolean.hashCode(this.isKeyguardLocked) + ((iHashCode + (noteTaskEntryPoint == null ? 0 : noteTaskEntryPoint.hashCode())) * 31);
    }

    public final String toString() {
        String str = this.packageName;
        int i = this.uid;
        UserHandle userHandle = this.user;
        NoteTaskEntryPoint noteTaskEntryPoint = this.entryPoint;
        boolean z = this.isKeyguardLocked;
        StringBuilder sbM791m = ConstraintSet$WriteJsonEngine$$ExternalSyntheticOutline0.m791m(i, "NoteTaskInfo(packageName=", str, ", uid=", ", user=");
        sbM791m.append(userHandle);
        sbM791m.append(", entryPoint=");
        sbM791m.append(noteTaskEntryPoint);
        sbM791m.append(", isKeyguardLocked=");
        return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(sbM791m, z, ")");
    }
}
