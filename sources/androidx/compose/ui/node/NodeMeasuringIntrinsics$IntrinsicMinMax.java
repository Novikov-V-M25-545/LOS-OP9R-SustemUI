package androidx.compose.ui.node;

import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class NodeMeasuringIntrinsics$IntrinsicMinMax {
    public static final /* synthetic */ NodeMeasuringIntrinsics$IntrinsicMinMax[] $VALUES;
    public static final NodeMeasuringIntrinsics$IntrinsicMinMax Max;
    public static final NodeMeasuringIntrinsics$IntrinsicMinMax Min;

    static {
        NodeMeasuringIntrinsics$IntrinsicMinMax nodeMeasuringIntrinsics$IntrinsicMinMax = new NodeMeasuringIntrinsics$IntrinsicMinMax("Min", 0);
        Min = nodeMeasuringIntrinsics$IntrinsicMinMax;
        NodeMeasuringIntrinsics$IntrinsicMinMax nodeMeasuringIntrinsics$IntrinsicMinMax2 = new NodeMeasuringIntrinsics$IntrinsicMinMax("Max", 1);
        Max = nodeMeasuringIntrinsics$IntrinsicMinMax2;
        NodeMeasuringIntrinsics$IntrinsicMinMax[] nodeMeasuringIntrinsics$IntrinsicMinMaxArr = {nodeMeasuringIntrinsics$IntrinsicMinMax, nodeMeasuringIntrinsics$IntrinsicMinMax2};
        $VALUES = nodeMeasuringIntrinsics$IntrinsicMinMaxArr;
        EnumEntriesKt.enumEntries(nodeMeasuringIntrinsics$IntrinsicMinMaxArr);
    }

    public static NodeMeasuringIntrinsics$IntrinsicMinMax valueOf(String str) {
        return (NodeMeasuringIntrinsics$IntrinsicMinMax) Enum.valueOf(NodeMeasuringIntrinsics$IntrinsicMinMax.class, str);
    }

    public static NodeMeasuringIntrinsics$IntrinsicMinMax[] values() {
        return (NodeMeasuringIntrinsics$IntrinsicMinMax[]) $VALUES.clone();
    }
}
