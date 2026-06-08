package androidx.compose.ui.node;

import androidx.compose.ui.contentcapture.AndroidContentCaptureManager$$ExternalSyntheticOutline0;
import androidx.compose.ui.unit.DensityImpl;
import androidx.compose.ui.unit.DensityKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class LayoutNodeKt {
    public static final DensityImpl DefaultDensity = DensityKt.Density(1.0f, 1.0f);

    public static final Owner requireOwner(LayoutNode layoutNode) {
        Owner owner = layoutNode.owner;
        if (owner != null) {
            return owner;
        }
        throw AndroidContentCaptureManager$$ExternalSyntheticOutline0.m("LayoutNode should be attached to an owner");
    }
}
