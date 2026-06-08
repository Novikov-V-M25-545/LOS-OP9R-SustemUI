package androidx.compose.foundation.layout;

import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class FlowLayoutOverflow$OverflowType {
    public static final /* synthetic */ FlowLayoutOverflow$OverflowType[] $VALUES;
    public static final FlowLayoutOverflow$OverflowType Clip;
    public static final FlowLayoutOverflow$OverflowType ExpandIndicator;
    public static final FlowLayoutOverflow$OverflowType ExpandOrCollapseIndicator;
    public static final FlowLayoutOverflow$OverflowType Visible;

    static {
        FlowLayoutOverflow$OverflowType flowLayoutOverflow$OverflowType = new FlowLayoutOverflow$OverflowType("Visible", 0);
        Visible = flowLayoutOverflow$OverflowType;
        FlowLayoutOverflow$OverflowType flowLayoutOverflow$OverflowType2 = new FlowLayoutOverflow$OverflowType("Clip", 1);
        Clip = flowLayoutOverflow$OverflowType2;
        FlowLayoutOverflow$OverflowType flowLayoutOverflow$OverflowType3 = new FlowLayoutOverflow$OverflowType("ExpandIndicator", 2);
        ExpandIndicator = flowLayoutOverflow$OverflowType3;
        FlowLayoutOverflow$OverflowType flowLayoutOverflow$OverflowType4 = new FlowLayoutOverflow$OverflowType("ExpandOrCollapseIndicator", 3);
        ExpandOrCollapseIndicator = flowLayoutOverflow$OverflowType4;
        FlowLayoutOverflow$OverflowType[] flowLayoutOverflow$OverflowTypeArr = {flowLayoutOverflow$OverflowType, flowLayoutOverflow$OverflowType2, flowLayoutOverflow$OverflowType3, flowLayoutOverflow$OverflowType4};
        $VALUES = flowLayoutOverflow$OverflowTypeArr;
        EnumEntriesKt.enumEntries(flowLayoutOverflow$OverflowTypeArr);
    }

    public static FlowLayoutOverflow$OverflowType valueOf(String str) {
        return (FlowLayoutOverflow$OverflowType) Enum.valueOf(FlowLayoutOverflow$OverflowType.class, str);
    }

    public static FlowLayoutOverflow$OverflowType[] values() {
        return (FlowLayoutOverflow$OverflowType[]) $VALUES.clone();
    }
}
