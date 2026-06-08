package androidx.compose.foundation.text.contextmenu.internal;

import androidx.compose.foundation.text.contextmenu.data.TextContextMenuData;
import androidx.compose.foundation.text.contextmenu.provider.TextContextMenuDataProvider;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.layout.LayoutCoordinates;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class AndroidTextContextMenuToolbarProvider$$ExternalSyntheticLambda3 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ AndroidTextContextMenuToolbarProvider$$ExternalSyntheticLambda3(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                AndroidTextContextMenuToolbarProvider androidTextContextMenuToolbarProvider = (AndroidTextContextMenuToolbarProvider) this.f$0;
                TextContextMenuDataProvider textContextMenuDataProvider = (TextContextMenuDataProvider) this.f$1;
                AndroidTextContextMenuToolbarProvider$$ExternalSyntheticLambda0 androidTextContextMenuToolbarProvider$$ExternalSyntheticLambda0 = androidTextContextMenuToolbarProvider.onDataChange;
                AndroidTextContextMenuToolbarProvider$$ExternalSyntheticLambda6 androidTextContextMenuToolbarProvider$$ExternalSyntheticLambda6 = new AndroidTextContextMenuToolbarProvider$$ExternalSyntheticLambda6();
                androidTextContextMenuToolbarProvider$$ExternalSyntheticLambda6.f$0 = textContextMenuDataProvider;
                VarHandle.storeStoreFence();
                return (TextContextMenuData) androidTextContextMenuToolbarProvider.observeReadsAndGet("dataBuilder", androidTextContextMenuToolbarProvider$$ExternalSyntheticLambda0, androidTextContextMenuToolbarProvider$$ExternalSyntheticLambda6);
            case 1:
                AndroidTextContextMenuToolbarProvider androidTextContextMenuToolbarProvider2 = (AndroidTextContextMenuToolbarProvider) this.f$0;
                TextContextMenuDataProvider textContextMenuDataProvider2 = (TextContextMenuDataProvider) this.f$1;
                AndroidTextContextMenuToolbarProvider$$ExternalSyntheticLambda0 androidTextContextMenuToolbarProvider$$ExternalSyntheticLambda02 = androidTextContextMenuToolbarProvider2.onPositionChange;
                AndroidTextContextMenuToolbarProvider$$ExternalSyntheticLambda3 androidTextContextMenuToolbarProvider$$ExternalSyntheticLambda3 = new AndroidTextContextMenuToolbarProvider$$ExternalSyntheticLambda3(2);
                androidTextContextMenuToolbarProvider$$ExternalSyntheticLambda3.f$0 = androidTextContextMenuToolbarProvider2;
                androidTextContextMenuToolbarProvider$$ExternalSyntheticLambda3.f$1 = textContextMenuDataProvider2;
                VarHandle.storeStoreFence();
                return (Rect) androidTextContextMenuToolbarProvider2.observeReadsAndGet("positioner", androidTextContextMenuToolbarProvider$$ExternalSyntheticLambda02, androidTextContextMenuToolbarProvider$$ExternalSyntheticLambda3);
            case 2:
                AndroidTextContextMenuToolbarProvider androidTextContextMenuToolbarProvider3 = (AndroidTextContextMenuToolbarProvider) this.f$0;
                TextContextMenuDataProvider textContextMenuDataProvider3 = (TextContextMenuDataProvider) this.f$1;
                LayoutCoordinates layoutCoordinates = (LayoutCoordinates) androidTextContextMenuToolbarProvider3.coordinatesProvider.invoke();
                return textContextMenuDataProvider3.contentBounds(layoutCoordinates).m394translatek4lQ0M(layoutCoordinates.mo554localToRootMKHz9U(0L));
            default:
                ((Ref$ObjectRef) this.f$0).element = ((Function0) this.f$1).invoke();
                return Unit.INSTANCE;
        }
    }
}
