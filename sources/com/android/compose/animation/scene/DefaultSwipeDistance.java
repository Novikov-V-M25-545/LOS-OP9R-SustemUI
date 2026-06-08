package com.android.compose.animation.scene;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.ui.unit.IntSize;
import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DefaultSwipeDistance implements UserActionDistance {
    public static final DefaultSwipeDistance INSTANCE = new DefaultSwipeDistance();

    @Override // com.android.compose.animation.scene.UserActionDistance
    public final float absoluteDistance(UserActionDistanceScopeImpl userActionDistanceScopeImpl, ContentKey contentKey, ContentKey contentKey2, Orientation orientation) {
        long j;
        IntSize intSizeM833targetSizeGG5KONw = userActionDistanceScopeImpl.$$delegate_0.m833targetSizeGG5KONw(contentKey);
        if (intSizeM833targetSizeGG5KONw == null) {
            throw new IllegalStateException("Required value was null.");
        }
        long j2 = intSizeM833targetSizeGG5KONw.packedValue;
        int iOrdinal = orientation.ordinal();
        if (iOrdinal == 0) {
            j = j2 & 4294967295L;
        } else {
            if (iOrdinal != 1) {
                throw new NoWhenBranchMatchedException();
            }
            j = j2 >> 32;
        }
        return (int) j;
    }
}
