package com.android.systemui.util.kotlin;

import com.android.systemui.biometrics.ui.viewmodel.PromptAuthState;
import com.android.systemui.display.shared.model.DisplayRotation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class Sextuple {
    public Object fifth;
    public DisplayRotation first;
    public Object fourth;
    public Object second;
    public Object sixth;
    public PromptAuthState third;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Sextuple)) {
            return false;
        }
        Sextuple sextuple = (Sextuple) obj;
        return Intrinsics.areEqual(this.first, sextuple.first) && this.second.equals(sextuple.second) && Intrinsics.areEqual(this.third, sextuple.third) && this.fourth.equals(sextuple.fourth) && this.fifth.equals(sextuple.fifth) && this.sixth.equals(sextuple.sixth);
    }

    public final int hashCode() {
        DisplayRotation displayRotation = this.first;
        int iHashCode = (this.second.hashCode() + ((displayRotation == null ? 0 : displayRotation.hashCode()) * 31)) * 31;
        PromptAuthState promptAuthState = this.third;
        return this.sixth.hashCode() + ((this.fifth.hashCode() + ((this.fourth.hashCode() + ((iHashCode + (promptAuthState != null ? promptAuthState.hashCode() : 0)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "Sextuple(first=" + this.first + ", second=" + this.second + ", third=" + this.third + ", fourth=" + this.fourth + ", fifth=" + this.fifth + ", sixth=" + this.sixth + ")";
    }
}
