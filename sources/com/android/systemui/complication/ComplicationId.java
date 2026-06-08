package com.android.systemui.complication;

import androidx.compose.foundation.layout.FixedIntInsets$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ComplicationId {
    public int mId;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Factory {
        public int mNextId;
    }

    public final String toString() {
        return FixedIntInsets$$ExternalSyntheticOutline0.m(new StringBuilder("ComplicationId{mId="), this.mId, "}");
    }
}
