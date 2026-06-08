package androidx.slice.widget;

import androidx.slice.Slice;
import androidx.slice.SliceViewManager;
import androidx.slice.widget.SliceLiveData;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class SliceLiveData$SliceLiveDataImpl$$ExternalSyntheticLambda0 implements SliceViewManager.SliceCallback {
    public /* synthetic */ SliceLiveData.SliceLiveDataImpl f$0;

    @Override // androidx.slice.SliceViewManager.SliceCallback
    public final void onSliceUpdated(Slice slice) {
        this.f$0.postValue(slice);
    }
}
