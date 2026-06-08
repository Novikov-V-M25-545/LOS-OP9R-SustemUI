package com.android.systemui.customization.clocks.view;

import android.view.View;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class HorizontalAlignment {
    public static final /* synthetic */ HorizontalAlignment[] $VALUES;
    public static final HorizontalAlignment CENTER;
    public static final HorizontalAlignment START;

    static {
        HorizontalAlignment horizontalAlignment = new HorizontalAlignment() { // from class: com.android.systemui.customization.clocks.view.HorizontalAlignment.LEFT
            @Override // com.android.systemui.customization.clocks.view.HorizontalAlignment
            public final XAlignment resolveXAlignment(View view) {
                return XAlignment.LEFT;
            }
        };
        HorizontalAlignment horizontalAlignment2 = new HorizontalAlignment() { // from class: com.android.systemui.customization.clocks.view.HorizontalAlignment.RIGHT
            @Override // com.android.systemui.customization.clocks.view.HorizontalAlignment
            public final XAlignment resolveXAlignment(View view) {
                return XAlignment.RIGHT;
            }
        };
        HorizontalAlignment horizontalAlignment3 = new HorizontalAlignment() { // from class: com.android.systemui.customization.clocks.view.HorizontalAlignment.START
            @Override // com.android.systemui.customization.clocks.view.HorizontalAlignment
            public final XAlignment resolveXAlignment(View view) {
                return view.isLayoutRtl() ? XAlignment.RIGHT : XAlignment.LEFT;
            }
        };
        START = horizontalAlignment3;
        HorizontalAlignment horizontalAlignment4 = new HorizontalAlignment() { // from class: com.android.systemui.customization.clocks.view.HorizontalAlignment.END
            @Override // com.android.systemui.customization.clocks.view.HorizontalAlignment
            public final XAlignment resolveXAlignment(View view) {
                return view.isLayoutRtl() ? XAlignment.LEFT : XAlignment.RIGHT;
            }
        };
        HorizontalAlignment horizontalAlignment5 = new HorizontalAlignment() { // from class: com.android.systemui.customization.clocks.view.HorizontalAlignment.CENTER
            @Override // com.android.systemui.customization.clocks.view.HorizontalAlignment
            public final XAlignment resolveXAlignment(View view) {
                return XAlignment.CENTER;
            }
        };
        CENTER = horizontalAlignment5;
        HorizontalAlignment[] horizontalAlignmentArr = {horizontalAlignment, horizontalAlignment2, horizontalAlignment3, horizontalAlignment4, horizontalAlignment5};
        $VALUES = horizontalAlignmentArr;
        EnumEntriesKt.enumEntries(horizontalAlignmentArr);
    }

    public static HorizontalAlignment valueOf(String str) {
        return (HorizontalAlignment) Enum.valueOf(HorizontalAlignment.class, str);
    }

    public static HorizontalAlignment[] values() {
        return (HorizontalAlignment[]) $VALUES.clone();
    }

    public abstract XAlignment resolveXAlignment(View view);
}
