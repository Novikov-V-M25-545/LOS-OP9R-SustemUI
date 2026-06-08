package com.android.systemui.shared.clocks.view;

import com.android.systemui.customization.clocks.R$dimen;
import com.android.systemui.plugins.keyguard.VPointF;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockViewIds;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class FlexClockViewGroup$onViewAdded$1$1 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ FlexClockViewGroup this$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                ((VPointF) obj).m2436unboximpl();
                this.this$0.invalidate();
                break;
            default:
                ((VPointF) obj).m2436unboximpl();
                FlexClockViewGroup flexClockViewGroup = this.this$0;
                long jM2399constructorimpl = VPointF.m2399constructorimpl(-1.0f);
                for (FlexClockTextView flexClockTextView : flexClockViewGroup.getChildViews()) {
                    VPointF.Companion companion = VPointF.Companion;
                    int id = flexClockTextView.getId();
                    ClockViewIds clockViewIds = ClockViewIds.INSTANCE;
                    jM2399constructorimpl = companion.m2443maxGUw2cu0(jM2399constructorimpl, (id == clockViewIds.getHOUR_DIGIT_PAIR() || id == clockViewIds.getMINUTE_DIGIT_PAIR()) ? VPointF.m2431timesity_Jpo(flexClockTextView.maxSize, VPointF.m2400constructorimpl(1.0f, 2.0f)) : (id == clockViewIds.getHOUR_FIRST_DIGIT() || id == clockViewIds.getHOUR_SECOND_DIGIT() || id == clockViewIds.getMINUTE_FIRST_DIGIT() || id == clockViewIds.getMINUTE_SECOND_DIGIT()) ? VPointF.m2428timesP4Swj8A(flexClockTextView.maxSize, 2.0f) : VPointF.m2402constructorimpl(-1));
                }
                long jM2427plusity_Jpo = VPointF.m2427plusity_Jpo(jM2399constructorimpl, VPointF.m2401constructorimpl(0.0f, flexClockViewGroup.getContext().getResources().getDimensionPixelSize(R$dimen.clock_vertical_digit_buffer)));
                Function1 function1 = flexClockViewGroup.onViewMaxSizeChanged;
                if (function1 != null) {
                    function1.invoke(VPointF.m2396boximpl(jM2427plusity_Jpo));
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
