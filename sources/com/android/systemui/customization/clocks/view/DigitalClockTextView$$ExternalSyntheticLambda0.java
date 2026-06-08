package com.android.systemui.customization.clocks.view;

import android.graphics.Canvas;
import android.text.Layout;
import android.util.MathUtils;
import com.android.systemui.animation.TextAnimator;
import com.android.systemui.animation.TextInterpolator;
import com.android.systemui.customization.clocks.DigitTranslateAnimator;
import com.android.systemui.plugins.keyguard.VPointF;
import com.android.systemui.plugins.keyguard.VRectF;
import java.util.Iterator;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class DigitalClockTextView$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ DigitalClockTextView f$0;
    public /* synthetic */ Canvas f$1;
    public /* synthetic */ long f$2;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        float f;
        DigitalClockTextView digitalClockTextView = this.f$0;
        Canvas canvas = this.f$1;
        long j = this.f$2;
        DigitTranslateAnimator digitTranslateAnimator = digitalClockTextView.digitTranslateAnimator;
        if (digitTranslateAnimator != null) {
            long j2 = digitTranslateAnimator.currentTranslation;
            canvas.translate(VPointF.m2414getXimpl(j2), VPointF.m2415getYimpl(j2));
        }
        long jM2422minusity_Jpo = VPointF.m2422minusity_Jpo(VPointF.m2404constructorimpl(digitalClockTextView.getMeasuredWidth(), digitalClockTextView.getMeasuredHeight()), VRectF.m2496getSizeksJYWW8(j));
        int iOrdinal = digitalClockTextView.horizontalAlignment.resolveXAlignment(digitalClockTextView).ordinal();
        float f2 = 0.0f;
        if (iOrdinal == 0) {
            f = 0.0f;
        } else if (iOrdinal == 1) {
            f = 1.0f;
        } else {
            if (iOrdinal != 2) {
                throw new NoWhenBranchMatchedException();
            }
            f = 0.5f;
        }
        int iOrdinal2 = digitalClockTextView.verticalAlignment.ordinal();
        if (iOrdinal2 != 0) {
            if (iOrdinal2 == 1) {
                f2 = 1.0f;
            } else {
                if (iOrdinal2 != 2 && iOrdinal2 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                f2 = 0.5f;
            }
        }
        long jM2427plusity_Jpo = VPointF.m2427plusity_Jpo(VPointF.m2431timesity_Jpo(jM2422minusity_Jpo, VPointF.m2400constructorimpl(f, f2)), VPointF.m2400constructorimpl(-VRectF.m2494getLeftimpl(j), (-VRectF.m2497getTopimpl(j)) - (digitalClockTextView.getBaseline() != -1 ? digitalClockTextView.getBaseline() : digitalClockTextView.measuredBaseline)));
        canvas.translate(VPointF.m2414getXimpl(jM2427plusity_Jpo), VPointF.m2415getYimpl(jM2427plusity_Jpo));
        TextAnimator textAnimator = digitalClockTextView.textAnimator;
        if (textAnimator == null) {
            textAnimator = null;
        }
        TextInterpolator textInterpolator = textAnimator.textInterpolator;
        TextInterpolator.lerp(textInterpolator.basePaint, textInterpolator.targetPaint, textInterpolator.progress, textInterpolator.tmpPaint);
        int i = 0;
        for (Object obj2 : textInterpolator.lines) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
                throw null;
            }
            for (TextInterpolator.Run run : ((TextInterpolator.Line) obj2).runs) {
                canvas.save();
                try {
                    float fLerp = MathUtils.lerp(run.baseOffset, run.targetOffset, textInterpolator.progress);
                    Layout layout = textInterpolator.layout;
                    float lineLeft = layout.getParagraphDirection(i) == 1 ? layout.getLineLeft(i) : layout.getLineRight(i);
                    canvas.translate(lineLeft - (fLerp + lineLeft), textInterpolator.layout.getLineBaseline(i));
                    Iterator it = run.fontRuns.iterator();
                    while (it.hasNext()) {
                        textInterpolator.drawFontRun(canvas, run, (TextInterpolator.FontRun) it.next(), i, textInterpolator.tmpPaint);
                    }
                } finally {
                    canvas.restore();
                }
            }
            i = i2;
        }
        return Unit.INSTANCE;
    }
}
