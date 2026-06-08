package com.android.systemui.complication;

import androidx.lifecycle.ViewModel;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ComplicationViewModel extends ViewModel {
    public Complication mComplication;
    public ComplicationId mId;

    public final String toString() {
        return this.mId + "=" + this.mComplication.toString();
    }
}
