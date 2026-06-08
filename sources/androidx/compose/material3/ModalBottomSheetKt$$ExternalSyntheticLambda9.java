package androidx.compose.material3;

import androidx.compose.animation.core.Animatable;
import androidx.compose.ui.graphics.ReusableGraphicsLayerScope;
import androidx.compose.ui.graphics.TransformOriginKt;
import androidx.compose.ui.semantics.SemanticsConfiguration;
import androidx.compose.ui.semantics.SemanticsProperties;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyKey;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.KProperty;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ModalBottomSheetKt$$ExternalSyntheticLambda9 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ ModalBottomSheetKt$$ExternalSyntheticLambda9(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        switch (i) {
            case 0:
                String str = (String) this.f$0;
                Function0 function0 = (Function0) this.f$1;
                SemanticsConfiguration semanticsConfiguration = (SemanticsConfiguration) obj;
                KProperty[] kPropertyArr = SemanticsPropertiesKt.$$delegatedProperties;
                SemanticsPropertyKey semanticsPropertyKey = SemanticsProperties.TraversalIndex;
                KProperty kProperty = SemanticsPropertiesKt.$$delegatedProperties[10];
                semanticsConfiguration.set(semanticsPropertyKey, Float.valueOf(1.0f));
                SemanticsPropertiesKt.setContentDescription(semanticsConfiguration, str);
                ModalBottomSheetKt$$ExternalSyntheticLambda16 modalBottomSheetKt$$ExternalSyntheticLambda16 = new ModalBottomSheetKt$$ExternalSyntheticLambda16(0);
                modalBottomSheetKt$$ExternalSyntheticLambda16.f$0 = function0;
                VarHandle.storeStoreFence();
                SemanticsPropertiesKt.onClick(semanticsConfiguration, null, modalBottomSheetKt$$ExternalSyntheticLambda16);
                break;
            default:
                SheetState sheetState = (SheetState) this.f$0;
                Animatable animatable = (Animatable) this.f$1;
                ReusableGraphicsLayerScope reusableGraphicsLayerScope = (ReusableGraphicsLayerScope) obj;
                float floatValue = sheetState.anchoredDraggableState.offset$delegate.getFloatValue();
                float fIntBitsToFloat = Float.intBitsToFloat((int) (reusableGraphicsLayerScope.size & 4294967295L));
                if (!Float.isNaN(floatValue) && !Float.isNaN(fIntBitsToFloat) && fIntBitsToFloat != 0.0f) {
                    float fFloatValue = ((Number) animatable.internalState.value$delegate.getValue()).floatValue();
                    reusableGraphicsLayerScope.setScaleX(ModalBottomSheetKt.calculatePredictiveBackScaleX(reusableGraphicsLayerScope, fFloatValue));
                    reusableGraphicsLayerScope.setScaleY(ModalBottomSheetKt.calculatePredictiveBackScaleY(reusableGraphicsLayerScope, fFloatValue));
                    reusableGraphicsLayerScope.m461setTransformOrigin__ExYCQ(TransformOriginKt.TransformOrigin(0.5f, (floatValue + fIntBitsToFloat) / fIntBitsToFloat));
                }
                break;
        }
        return unit;
    }
}
