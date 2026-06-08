package com.android.systemui.keyguard.ui.composable.layout;

import androidx.compose.ui.layout.HorizontalAlignmentLine;
import androidx.compose.ui.layout.VerticalAlignmentLine;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class LockIconAlignmentLines {
    public static final HorizontalAlignmentLine Bottom;
    public static final VerticalAlignmentLine Left;
    public static final VerticalAlignmentLine Right;
    public static final HorizontalAlignmentLine Top;

    static {
        final int i = 0;
        Left = new VerticalAlignmentLine(new Function2() { // from class: com.android.systemui.keyguard.ui.composable.layout.LockIconAlignmentLines$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                int iMin;
                Integer num = (Integer) obj;
                switch (i) {
                    case 0:
                        iMin = Math.min(num.intValue(), ((Integer) obj2).intValue());
                        break;
                    case 1:
                        iMin = Math.min(num.intValue(), ((Integer) obj2).intValue());
                        break;
                    case 2:
                        iMin = Math.max(num.intValue(), ((Integer) obj2).intValue());
                        break;
                    default:
                        iMin = Math.max(num.intValue(), ((Integer) obj2).intValue());
                        break;
                }
                return Integer.valueOf(iMin);
            }
        });
        final int i2 = 1;
        Top = new HorizontalAlignmentLine(new Function2() { // from class: com.android.systemui.keyguard.ui.composable.layout.LockIconAlignmentLines$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                int iMin;
                Integer num = (Integer) obj;
                switch (i2) {
                    case 0:
                        iMin = Math.min(num.intValue(), ((Integer) obj2).intValue());
                        break;
                    case 1:
                        iMin = Math.min(num.intValue(), ((Integer) obj2).intValue());
                        break;
                    case 2:
                        iMin = Math.max(num.intValue(), ((Integer) obj2).intValue());
                        break;
                    default:
                        iMin = Math.max(num.intValue(), ((Integer) obj2).intValue());
                        break;
                }
                return Integer.valueOf(iMin);
            }
        });
        final int i3 = 2;
        Right = new VerticalAlignmentLine(new Function2() { // from class: com.android.systemui.keyguard.ui.composable.layout.LockIconAlignmentLines$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                int iMin;
                Integer num = (Integer) obj;
                switch (i3) {
                    case 0:
                        iMin = Math.min(num.intValue(), ((Integer) obj2).intValue());
                        break;
                    case 1:
                        iMin = Math.min(num.intValue(), ((Integer) obj2).intValue());
                        break;
                    case 2:
                        iMin = Math.max(num.intValue(), ((Integer) obj2).intValue());
                        break;
                    default:
                        iMin = Math.max(num.intValue(), ((Integer) obj2).intValue());
                        break;
                }
                return Integer.valueOf(iMin);
            }
        });
        final int i4 = 3;
        Bottom = new HorizontalAlignmentLine(new Function2() { // from class: com.android.systemui.keyguard.ui.composable.layout.LockIconAlignmentLines$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                int iMin;
                Integer num = (Integer) obj;
                switch (i4) {
                    case 0:
                        iMin = Math.min(num.intValue(), ((Integer) obj2).intValue());
                        break;
                    case 1:
                        iMin = Math.min(num.intValue(), ((Integer) obj2).intValue());
                        break;
                    case 2:
                        iMin = Math.max(num.intValue(), ((Integer) obj2).intValue());
                        break;
                    default:
                        iMin = Math.max(num.intValue(), ((Integer) obj2).intValue());
                        break;
                }
                return Integer.valueOf(iMin);
            }
        });
    }
}
