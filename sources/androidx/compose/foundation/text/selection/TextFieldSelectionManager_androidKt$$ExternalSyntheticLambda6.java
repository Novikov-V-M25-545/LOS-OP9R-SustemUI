package androidx.compose.foundation.text.selection;

import androidx.compose.foundation.MagnifierElement;
import androidx.compose.foundation.Magnifier_androidKt;
import androidx.compose.foundation.PlatformMagnifierFactoryApi29Impl;
import androidx.compose.foundation.text.contextmenu.data.TextContextMenuSession;
import androidx.compose.runtime.MutableState;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.semantics.SemanticsPropertyKey;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.DpSize;
import androidx.compose.ui.unit.IntSize;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class TextFieldSelectionManager_androidKt$$ExternalSyntheticLambda6 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ TextFieldSelectionManager_androidKt$$ExternalSyntheticLambda6(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        switch (i) {
            case 0:
                Function0 function0 = (Function0) this.f$0;
                Function0 function02 = (Function0) this.f$1;
                TextContextMenuSession textContextMenuSession = (TextContextMenuSession) obj;
                function0.invoke();
                if (function02 != null ? ((Boolean) function02.invoke()).booleanValue() : true) {
                    textContextMenuSession.close();
                }
                return unit;
            case 1:
                Density density = (Density) this.f$0;
                MutableState mutableState = (MutableState) this.f$1;
                Modifier.Companion companion = Modifier.Companion;
                TextFieldSelectionManager_androidKt$textFieldMagnifier$1$$ExternalSyntheticLambda2 textFieldSelectionManager_androidKt$textFieldMagnifier$1$$ExternalSyntheticLambda2 = new TextFieldSelectionManager_androidKt$textFieldMagnifier$1$$ExternalSyntheticLambda2();
                textFieldSelectionManager_androidKt$textFieldMagnifier$1$$ExternalSyntheticLambda2.f$0 = (Function0) obj;
                VarHandle.storeStoreFence();
                TextFieldSelectionManager_androidKt$$ExternalSyntheticLambda6 textFieldSelectionManager_androidKt$$ExternalSyntheticLambda6 = new TextFieldSelectionManager_androidKt$$ExternalSyntheticLambda6(2);
                textFieldSelectionManager_androidKt$$ExternalSyntheticLambda6.f$0 = density;
                textFieldSelectionManager_androidKt$$ExternalSyntheticLambda6.f$1 = mutableState;
                VarHandle.storeStoreFence();
                SemanticsPropertyKey semanticsPropertyKey = Magnifier_androidKt.MagnifierPositionInRoot;
                float f = Dp.Unspecified;
                MagnifierElement magnifierElement = new MagnifierElement();
                magnifierElement.sourceCenter = textFieldSelectionManager_androidKt$textFieldMagnifier$1$$ExternalSyntheticLambda2;
                magnifierElement.onSizeChanged = textFieldSelectionManager_androidKt$$ExternalSyntheticLambda6;
                magnifierElement.zoom = Float.NaN;
                magnifierElement.useTextDefault = true;
                magnifierElement.size = 9205357640488583168L;
                magnifierElement.cornerRadius = f;
                magnifierElement.elevation = f;
                magnifierElement.clippingEnabled = true;
                magnifierElement.platformMagnifierFactory = PlatformMagnifierFactoryApi29Impl.INSTANCE;
                VarHandle.storeStoreFence();
                companion.getClass();
                return magnifierElement;
            default:
                Density density2 = (Density) this.f$0;
                DpSize dpSize = (DpSize) obj;
                ((MutableState) this.f$1).setValue(IntSize.m760boximpl((((long) density2.mo52roundToPx0680j_4(DpSize.m746getWidthD9Ej5fM(dpSize.packedValue))) << 32) | (((long) density2.mo52roundToPx0680j_4(DpSize.m745getHeightD9Ej5fM(dpSize.packedValue))) & 4294967295L)));
                return unit;
        }
    }
}
