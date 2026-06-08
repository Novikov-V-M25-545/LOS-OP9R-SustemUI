package com.android.systemui.appops;

import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import androidx.collection.MutableObjectList$$ExternalSyntheticOutline0;
import androidx.compose.foundation.content.MediaType$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class AppOpItem {
    public final int mCode;
    public boolean mIsDisabled;
    public final String mPackageName;
    public final String mState;
    public final long mTimeStartedElapsed;
    public final int mUid;

    public AppOpItem(int i, int i2, String str, long j) {
        this.mCode = i;
        this.mUid = i2;
        this.mPackageName = str;
        this.mTimeStartedElapsed = j;
        this.mState = MediaType$$ExternalSyntheticOutline0.m(MutableObjectList$$ExternalSyntheticOutline0.m(i, i2, "AppOpItem(Op code=", ", UID=", ", Package name="), str, ", Paused=");
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.mState);
        return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(sb, this.mIsDisabled, ")");
    }
}
