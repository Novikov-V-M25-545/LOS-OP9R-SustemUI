package com.android.systemui.statusbar.notification.row.data.repository;

import androidx.compose.runtime.ParcelableSnapshotMutableState;
import kotlinx.coroutines.flow.StateFlowImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class BundleRepository {
    public StateFlowImpl appDataList;
    public int bundleIcon;
    public int bundleType;
    public ParcelableSnapshotMutableState lastCollapseTime$delegate;
    public ParcelableSnapshotMutableState numberOfChildren$delegate;
    public ParcelableSnapshotMutableState state$delegate;
    public int summaryText;
    public int titleText;
}
