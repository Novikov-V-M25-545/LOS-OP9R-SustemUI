package com.android.systemui.complication;

import android.view.View;
import androidx.constraintlayout.widget.Constraints;
import com.android.systemui.complication.ComplicationLayoutEngine;
import java.util.Iterator;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ComplicationLayoutEngine$ViewEntry$$ExternalSyntheticLambda0 implements Consumer {
    public /* synthetic */ ComplicationLayoutEngine.ViewEntry f$0;
    public /* synthetic */ boolean f$1;
    public /* synthetic */ int f$2;
    public /* synthetic */ Constraints.LayoutParams f$3;
    public /* synthetic */ View f$4;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        ComplicationLayoutEngine.Margins margins;
        ComplicationLayoutEngine.ViewEntry viewEntry = this.f$0;
        boolean z = this.f$1;
        int i = this.f$2;
        Constraints.LayoutParams layoutParams = this.f$3;
        View view = this.f$4;
        int iIntValue = ((Integer) obj).intValue();
        if (iIntValue != 1) {
            if (iIntValue != 2) {
                if (iIntValue != 4) {
                    if (iIntValue == 8) {
                        if (z || i != 4) {
                            layoutParams.endToEnd = 0;
                        } else {
                            layoutParams.endToStart = view.getId();
                        }
                    }
                } else if (z || i != 8) {
                    layoutParams.startToStart = 0;
                } else {
                    layoutParams.startToEnd = view.getId();
                }
            } else if (z || i != 1) {
                layoutParams.bottomToBottom = 0;
            } else {
                layoutParams.bottomToTop = view.getId();
            }
        } else if (z || i != 2) {
            layoutParams.topToTop = 0;
        } else {
            layoutParams.topToBottom = view.getId();
        }
        ComplicationLayoutEngine.DirectionGroup directionGroup = viewEntry.mParent;
        ComplicationLayoutParams complicationLayoutParams = viewEntry.mLayoutParams;
        ComplicationLayoutEngine.PositionGroup positionGroup = directionGroup.mParent;
        int i2 = positionGroup.mDefaultDirectionalSpacing;
        int i3 = complicationLayoutParams.mDirectionalSpacing;
        if (i3 != -1) {
            i2 = i3;
        }
        ComplicationLayoutEngine.Margins margins2 = new ComplicationLayoutEngine.Margins(0, 0, 0, 0);
        if (!z) {
            int i4 = complicationLayoutParams.mDirection;
            if (i4 == 1) {
                margins2 = new ComplicationLayoutEngine.Margins(0, 0, 0, i2);
            } else if (i4 == 2) {
                margins2 = new ComplicationLayoutEngine.Margins(0, i2, 0, 0);
            } else if (i4 == 4) {
                margins2 = new ComplicationLayoutEngine.Margins(0, 0, i2, 0);
            } else if (i4 == 8) {
                margins2 = new ComplicationLayoutEngine.Margins(i2, 0, 0, 0);
            }
        }
        if (z) {
            margins = new ComplicationLayoutEngine.Margins(0, 0, 0, 0);
            Iterator it = positionGroup.mDirectionalMargins.values().iterator();
            while (it.hasNext()) {
                margins = ComplicationLayoutEngine.Margins.combine((ComplicationLayoutEngine.Margins) it.next(), margins);
            }
        } else {
            margins = (ComplicationLayoutEngine.Margins) positionGroup.mDirectionalMargins.get(Integer.valueOf(complicationLayoutParams.mDirection));
        }
        ComplicationLayoutEngine.Margins marginsCombine = ComplicationLayoutEngine.Margins.combine(margins, margins2);
        layoutParams.setMarginsRelative(marginsCombine.start, marginsCombine.top, marginsCombine.end, marginsCombine.bottom);
    }
}
