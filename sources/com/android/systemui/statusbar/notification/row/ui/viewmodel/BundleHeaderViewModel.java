package com.android.systemui.statusbar.notification.row.ui.viewmodel;

import androidx.compose.runtime.ParcelableSnapshotMutableState;
import com.android.systemui.lifecycle.HydratedActivatable;
import com.android.systemui.statusbar.notification.row.domain.interactor.BundleInteractor;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class BundleHeaderViewModel extends HydratedActivatable {
    public ParcelableSnapshotMutableState backgroundDrawable$delegate;
    public BundleInteractor interactor;
    public ParcelableSnapshotMutableState previewIcons$delegate;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public interface Factory {
        BundleHeaderViewModel create();
    }
}
