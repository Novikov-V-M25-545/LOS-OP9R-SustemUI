package com.airbnb.lottie.compose;

import androidx.compose.runtime.DerivedSnapshotState;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.runtime.State;
import com.airbnb.lottie.LottieComposition;
import kotlinx.coroutines.CompletableDeferredImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class LottieCompositionResultImpl implements State {
    public CompletableDeferredImpl compositionDeferred;
    public ParcelableSnapshotMutableState error$delegate;
    public DerivedSnapshotState isComplete$delegate;
    public DerivedSnapshotState isSuccess$delegate;
    public ParcelableSnapshotMutableState value$delegate;

    @Override // androidx.compose.runtime.State
    public final Object getValue() {
        return (LottieComposition) this.value$delegate.getValue();
    }
}
