package com.android.systemui.common.shared.model;

import android.graphics.Bitmap;
import android.os.UserHandle;
import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.BiometricUnlockLogger$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class PackageInstallSession {
    public Bitmap icon;
    public String packageName;
    public int sessionId;
    public UserHandle user;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PackageInstallSession)) {
            return false;
        }
        PackageInstallSession packageInstallSession = (PackageInstallSession) obj;
        return this.sessionId == packageInstallSession.sessionId && Intrinsics.areEqual(this.packageName, packageInstallSession.packageName) && Intrinsics.areEqual(this.icon, packageInstallSession.icon) && Intrinsics.areEqual(this.user, packageInstallSession.user);
    }

    public final int hashCode() {
        int iM = PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(Integer.hashCode(this.sessionId) * 31, this.packageName, 31);
        Bitmap bitmap = this.icon;
        return this.user.hashCode() + ((iM + (bitmap == null ? 0 : bitmap.hashCode())) * 31);
    }

    public final String toString() {
        int i = this.sessionId;
        String str = this.packageName;
        Bitmap bitmap = this.icon;
        UserHandle userHandle = this.user;
        StringBuilder sbM = BiometricUnlockLogger$$ExternalSyntheticOutline0.m(i, "PackageInstallSession(sessionId=", ", packageName=", str, ", icon=");
        sbM.append(bitmap);
        sbM.append(", user=");
        sbM.append(userHandle);
        sbM.append(")");
        return sbM.toString();
    }
}
