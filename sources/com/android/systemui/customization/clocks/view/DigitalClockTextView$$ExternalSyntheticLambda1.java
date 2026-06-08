package com.android.systemui.customization.clocks.view;

import androidx.compose.foundation.gestures.ContentInViewNode$Request$$ExternalSyntheticOutline0;
import androidx.constraintlayout.motion.widget.MotionLayout$$ExternalSyntheticOutline0;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.plugins.keyguard.VPoint;
import com.android.systemui.plugins.keyguard.VPointF;
import com.android.systemui.plugins.keyguard.VRectF;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class DigitalClockTextView$$ExternalSyntheticLambda1 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ DigitalClockTextView$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LogMessage logMessage = (LogMessage) obj;
        switch (this.$r8$classId) {
            case 0:
                return ContentInViewNode$Request$$ExternalSyntheticOutline0.m("setInterpolatedLocation(", VRectF.m2502toStringimpl(VRectF.Companion.m2506fromLongqMwHgNY(logMessage.getLong1())), ")");
            default:
                return MotionLayout$$ExternalSyntheticOutline0.m("setInterpolatedSize(size=", VPointF.m2434toStringimpl(VPointF.Companion.m2439fromLongP4Swj8A(logMessage.getLong1())), ", mode=", VPoint.m2378toStringimpl(VPoint.Companion.m2383fromLongHu75qyY(logMessage.getLong2())), ")");
        }
    }
}
