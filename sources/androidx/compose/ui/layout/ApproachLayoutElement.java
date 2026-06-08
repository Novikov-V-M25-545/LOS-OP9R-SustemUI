package androidx.compose.ui.layout;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.node.ModifierNodeElement;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ApproachLayoutElement extends ModifierNodeElement {
    public Function3 approachMeasure;
    public Function1 isMeasurementApproachInProgress;
    public Function2 isPlacementApproachInProgress;

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final Modifier.Node create() {
        Function3 function3 = this.approachMeasure;
        Function1 function1 = this.isMeasurementApproachInProgress;
        Function2 function2 = this.isPlacementApproachInProgress;
        ApproachLayoutModifierNodeImpl approachLayoutModifierNodeImpl = new ApproachLayoutModifierNodeImpl();
        approachLayoutModifierNodeImpl.measureBlock = function3;
        approachLayoutModifierNodeImpl.isMeasurementApproachInProgress = function1;
        approachLayoutModifierNodeImpl.isPlacementApproachInProgress = function2;
        return approachLayoutModifierNodeImpl;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ApproachLayoutElement)) {
            return false;
        }
        ApproachLayoutElement approachLayoutElement = (ApproachLayoutElement) obj;
        return this.approachMeasure == approachLayoutElement.approachMeasure && this.isMeasurementApproachInProgress == approachLayoutElement.isMeasurementApproachInProgress && this.isPlacementApproachInProgress == approachLayoutElement.isPlacementApproachInProgress;
    }

    public final int hashCode() {
        return this.isPlacementApproachInProgress.hashCode() + ((this.isMeasurementApproachInProgress.hashCode() + (this.approachMeasure.hashCode() * 31)) * 31);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final void update(Modifier.Node node) {
        ApproachLayoutModifierNodeImpl approachLayoutModifierNodeImpl = (ApproachLayoutModifierNodeImpl) node;
        approachLayoutModifierNodeImpl.measureBlock = this.approachMeasure;
        approachLayoutModifierNodeImpl.isMeasurementApproachInProgress = this.isMeasurementApproachInProgress;
        approachLayoutModifierNodeImpl.isPlacementApproachInProgress = this.isPlacementApproachInProgress;
    }
}
