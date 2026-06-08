package androidx.compose.foundation;

import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.layout.LayoutCoordinates;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class MagnifierNode$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ MagnifierNode f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        MagnifierNode magnifierNode = this.f$0;
        switch (i) {
            case 0:
                magnifierNode.updateMagnifier();
                return Unit.INSTANCE;
            case 1:
                return Offset.m379boximpl(magnifierNode.sourceCenterInRoot);
            default:
                LayoutCoordinates layoutCoordinates = (LayoutCoordinates) magnifierNode.layoutCoordinates$delegate.getValue();
                return Offset.m379boximpl(layoutCoordinates != null ? layoutCoordinates.mo554localToRootMKHz9U(0L) : 9205357640488583168L);
        }
    }
}
