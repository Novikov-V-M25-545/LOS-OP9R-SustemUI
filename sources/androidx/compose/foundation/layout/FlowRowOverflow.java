package androidx.compose.foundation.layout;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class FlowRowOverflow {
    public static final FlowRowOverflow Clip;
    public FlowLayoutOverflow$OverflowType type;

    static {
        FlowLayoutOverflow$OverflowType flowLayoutOverflow$OverflowType = FlowLayoutOverflow$OverflowType.Clip;
        FlowRowOverflow flowRowOverflow = new FlowRowOverflow();
        flowRowOverflow.type = flowLayoutOverflow$OverflowType;
        Clip = flowRowOverflow;
    }
}
