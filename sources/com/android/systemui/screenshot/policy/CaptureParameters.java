package com.android.systemui.screenshot.policy;

import android.os.UserHandle;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class CaptureParameters {
    public final TaskReference contentTask;
    public final UserHandle owner;
    public final CaptureType type;

    public CaptureParameters(CaptureType captureType, UserHandle userHandle, TaskReference taskReference) {
        this.type = captureType;
        this.owner = userHandle;
        this.contentTask = taskReference;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CaptureParameters)) {
            return false;
        }
        CaptureParameters captureParameters = (CaptureParameters) obj;
        return Intrinsics.areEqual(this.type, captureParameters.type) && Intrinsics.areEqual(this.owner, captureParameters.owner) && Intrinsics.areEqual(this.contentTask, captureParameters.contentTask);
    }

    public final int hashCode() {
        return this.contentTask.hashCode() + ((this.owner.hashCode() + (this.type.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "CaptureParameters(type=" + this.type + ", owner=" + this.owner + ", contentTask=" + this.contentTask + ")";
    }
}
