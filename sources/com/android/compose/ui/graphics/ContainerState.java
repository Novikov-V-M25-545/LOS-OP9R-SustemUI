package com.android.compose.ui.graphics;

import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.compose.ui.geometry.Offset;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ContainerState {
    public final SnapshotStateList renderers = new SnapshotStateList();
    public final ParcelableSnapshotMutableState lastOffsetInWindow$delegate = SnapshotStateKt.mutableStateOf$default(Offset.m379boximpl(0));
}
