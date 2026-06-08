package androidx.compose.material3;

import androidx.compose.material3.internal.AnchoredDraggableState;
import androidx.compose.ui.semantics.AccessibilityAction;
import androidx.compose.ui.semantics.SemanticsActions;
import androidx.compose.ui.semantics.SemanticsConfiguration;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ModalBottomSheetKt$ModalBottomSheetContent$7$$ExternalSyntheticLambda2 implements Function1 {
    public /* synthetic */ boolean f$0;
    public /* synthetic */ SheetState f$1;
    public /* synthetic */ String f$2;
    public /* synthetic */ String f$3;
    public /* synthetic */ String f$4;
    public /* synthetic */ Function0 f$5;
    public /* synthetic */ CoroutineScope f$6;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        boolean z = this.f$0;
        SheetState sheetState = this.f$1;
        AnchoredDraggableState anchoredDraggableState = sheetState.anchoredDraggableState;
        String str = this.f$2;
        String str2 = this.f$3;
        String str3 = this.f$4;
        Function0 function0 = this.f$5;
        CoroutineScope coroutineScope = this.f$6;
        SemanticsConfiguration semanticsConfiguration = (SemanticsConfiguration) obj;
        if (z) {
            ModalBottomSheetKt$$ExternalSyntheticLambda16 modalBottomSheetKt$$ExternalSyntheticLambda16 = new ModalBottomSheetKt$$ExternalSyntheticLambda16(1);
            modalBottomSheetKt$$ExternalSyntheticLambda16.f$0 = function0;
            VarHandle.storeStoreFence();
            KProperty[] kPropertyArr = SemanticsPropertiesKt.$$delegatedProperties;
            semanticsConfiguration.set(SemanticsActions.Dismiss, new AccessibilityAction(str, modalBottomSheetKt$$ExternalSyntheticLambda16));
            SheetValue sheetValue = (SheetValue) anchoredDraggableState.currentValue$delegate.getValue();
            SheetValue sheetValue2 = SheetValue.PartiallyExpanded;
            if (sheetValue == sheetValue2) {
                ModalBottomSheetKt$$ExternalSyntheticLambda2 modalBottomSheetKt$$ExternalSyntheticLambda2 = new ModalBottomSheetKt$$ExternalSyntheticLambda2(2);
                modalBottomSheetKt$$ExternalSyntheticLambda2.f$0 = sheetState;
                modalBottomSheetKt$$ExternalSyntheticLambda2.f$1 = coroutineScope;
                modalBottomSheetKt$$ExternalSyntheticLambda2.f$2 = sheetState;
                VarHandle.storeStoreFence();
                semanticsConfiguration.set(SemanticsActions.Expand, new AccessibilityAction(str2, modalBottomSheetKt$$ExternalSyntheticLambda2));
            } else if (anchoredDraggableState.getAnchors().anchors.containsKey(sheetValue2)) {
                ModalBottomSheetKt$ModalBottomSheetContent$7$$ExternalSyntheticLambda5 modalBottomSheetKt$ModalBottomSheetContent$7$$ExternalSyntheticLambda5 = new ModalBottomSheetKt$ModalBottomSheetContent$7$$ExternalSyntheticLambda5();
                modalBottomSheetKt$ModalBottomSheetContent$7$$ExternalSyntheticLambda5.f$0 = sheetState;
                modalBottomSheetKt$ModalBottomSheetContent$7$$ExternalSyntheticLambda5.f$1 = coroutineScope;
                VarHandle.storeStoreFence();
                semanticsConfiguration.set(SemanticsActions.Collapse, new AccessibilityAction(str3, modalBottomSheetKt$ModalBottomSheetContent$7$$ExternalSyntheticLambda5));
            }
        }
        return Unit.INSTANCE;
    }
}
