package com.android.compose.ui.util;

import androidx.compose.foundation.gestures.Orientation;
import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class SpaceVectorConverterKt {
    public static final SpaceVectorConverter SpaceVectorConverter(Orientation orientation) {
        int iOrdinal = orientation.ordinal();
        if (iOrdinal == 0) {
            return VerticalSpaceVectorConverter.INSTANCE;
        }
        if (iOrdinal == 1) {
            return HorizontalSpaceVectorConverter.INSTANCE;
        }
        throw new NoWhenBranchMatchedException();
    }
}
