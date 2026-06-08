package androidx.compose.ui.platform;

import android.content.res.Resources;
import androidx.compose.ui.draganddrop.ComposeDragShadowBuilder;
import androidx.compose.ui.draganddrop.DragAndDropTransferData;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.unit.DensityImpl;
import androidx.compose.ui.unit.DensityKt;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final /* synthetic */ class AndroidComposeView$dragAndDropManager$1 extends FunctionReferenceImpl implements Function3 {
    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        long j = ((Size) obj2).packedValue;
        AndroidComposeView androidComposeView = (AndroidComposeView) this.receiver;
        Resources resources = androidComposeView.getContext().getResources();
        DensityImpl densityImplDensity = DensityKt.Density(resources.getDisplayMetrics().density, resources.getConfiguration().fontScale);
        ComposeDragShadowBuilder composeDragShadowBuilder = new ComposeDragShadowBuilder();
        composeDragShadowBuilder.density = densityImplDensity;
        composeDragShadowBuilder.decorationSize = j;
        composeDragShadowBuilder.drawDragDecoration = (Function1) obj3;
        VarHandle.storeStoreFence();
        return Boolean.valueOf(AndroidComposeViewStartDragAndDropN.INSTANCE.startDragAndDrop(androidComposeView, (DragAndDropTransferData) obj, composeDragShadowBuilder));
    }
}
