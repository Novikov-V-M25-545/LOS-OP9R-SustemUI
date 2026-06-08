package com.android.compose.animation;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.ui.Modifier;
import com.android.systemui.qs.panels.ui.viewmodel.BounceableTileViewModel;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class BounceableKt {
    public static Modifier bounceable$default(Modifier.Companion companion, BounceableTileViewModel bounceableTileViewModel, BounceableTileViewModel bounceableTileViewModel2, BounceableTileViewModel bounceableTileViewModel3, boolean z) {
        Orientation orientation = Orientation.Horizontal;
        BounceableElement bounceableElement = new BounceableElement();
        bounceableElement.bounceable = bounceableTileViewModel;
        bounceableElement.previousBounceable = bounceableTileViewModel2;
        bounceableElement.nextBounceable = bounceableTileViewModel3;
        bounceableElement.orientation = orientation;
        bounceableElement.bounceEnd = z;
        VarHandle.storeStoreFence();
        companion.getClass();
        return bounceableElement;
    }
}
