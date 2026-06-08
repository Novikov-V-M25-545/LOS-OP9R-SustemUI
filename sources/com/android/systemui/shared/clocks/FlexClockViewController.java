package com.android.systemui.shared.clocks;

import android.view.View;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockAnimations;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockEvents;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockFaceEvents;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public interface FlexClockViewController {
    ClockAnimations getAnimations();

    ClockEvents getEvents();

    ClockFaceEvents getFaceEvents();

    View getView();

    void setOnViewBoundsChanged(Function1 function1);

    void setOnViewMaxSizeChanged(Function1 function1);
}
