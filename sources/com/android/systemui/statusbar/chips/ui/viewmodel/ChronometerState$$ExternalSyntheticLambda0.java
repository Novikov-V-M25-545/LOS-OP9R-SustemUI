package com.android.systemui.statusbar.chips.ui.viewmodel;

import android.text.format.DateUtils;
import androidx.compose.runtime.ParcelableSnapshotMutableLongState;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ChronometerState$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ ChronometerState f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        ChronometerState chronometerState = this.f$0;
        ParcelableSnapshotMutableLongState parcelableSnapshotMutableLongState = chronometerState.currentTimeMillis$delegate;
        long j = chronometerState.eventTimeMillis;
        boolean z = chronometerState.isEventInFuture;
        if ((z ? j - parcelableSnapshotMutableLongState.getLongValue() : parcelableSnapshotMutableLongState.getLongValue() - j) < 0) {
            return null;
        }
        return DateUtils.formatElapsedTime((z ? j - parcelableSnapshotMutableLongState.getLongValue() : parcelableSnapshotMutableLongState.getLongValue() - j) / ((long) 1000));
    }
}
