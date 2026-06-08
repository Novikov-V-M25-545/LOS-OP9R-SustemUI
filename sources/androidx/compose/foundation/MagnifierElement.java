package androidx.compose.foundation;

import android.view.View;
import androidx.compose.animation.FlingCalculator$FlingInfo$$ExternalSyntheticOutline0;
import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import androidx.compose.animation.TransitionData$$ExternalSyntheticOutline0;
import androidx.compose.foundation.text.selection.TextFieldSelectionManager_androidKt$$ExternalSyntheticLambda6;
import androidx.compose.foundation.text.selection.TextFieldSelectionManager_androidKt$textFieldMagnifier$1$$ExternalSyntheticLambda2;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.node.DelegatableNodeKt;
import androidx.compose.ui.node.DelegatableNode_androidKt;
import androidx.compose.ui.node.ModifierNodeElement;
import androidx.compose.ui.semantics.SemanticsPropertyKey;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class MagnifierElement extends ModifierNodeElement {
    public boolean clippingEnabled;
    public float cornerRadius;
    public float elevation;
    public TextFieldSelectionManager_androidKt$$ExternalSyntheticLambda6 onSizeChanged;
    public PlatformMagnifierFactoryApi29Impl platformMagnifierFactory;
    public long size;
    public TextFieldSelectionManager_androidKt$textFieldMagnifier$1$$ExternalSyntheticLambda2 sourceCenter;
    public boolean useTextDefault;
    public float zoom;

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final Modifier.Node create() {
        return new MagnifierNode(this.sourceCenter, this.onSizeChanged, this.zoom, this.useTextDefault, this.size, this.cornerRadius, this.elevation, this.clippingEnabled, this.platformMagnifierFactory);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof MagnifierElement) {
            MagnifierElement magnifierElement = (MagnifierElement) obj;
            if (this.sourceCenter == magnifierElement.sourceCenter && this.zoom == magnifierElement.zoom && this.useTextDefault == magnifierElement.useTextDefault && this.size == magnifierElement.size && Dp.m740equalsimpl0(this.cornerRadius, magnifierElement.cornerRadius) && Dp.m740equalsimpl0(this.elevation, magnifierElement.elevation) && this.clippingEnabled == magnifierElement.clippingEnabled && this.onSizeChanged == magnifierElement.onSizeChanged && Intrinsics.areEqual(this.platformMagnifierFactory, magnifierElement.platformMagnifierFactory)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iM = Scale$$ExternalSyntheticOutline0.m(TransitionData$$ExternalSyntheticOutline0.m(FlingCalculator$FlingInfo$$ExternalSyntheticOutline0.m(this.sourceCenter.hashCode() * 961, this.zoom, 31), 31, this.useTextDefault), 31, this.size);
        float f = this.cornerRadius;
        float f2 = Dp.Hairline;
        int iM2 = TransitionData$$ExternalSyntheticOutline0.m(FlingCalculator$FlingInfo$$ExternalSyntheticOutline0.m(FlingCalculator$FlingInfo$$ExternalSyntheticOutline0.m(iM, f, 31), this.elevation, 31), 31, this.clippingEnabled);
        TextFieldSelectionManager_androidKt$$ExternalSyntheticLambda6 textFieldSelectionManager_androidKt$$ExternalSyntheticLambda6 = this.onSizeChanged;
        return this.platformMagnifierFactory.hashCode() + ((iM2 + (textFieldSelectionManager_androidKt$$ExternalSyntheticLambda6 != null ? textFieldSelectionManager_androidKt$$ExternalSyntheticLambda6.hashCode() : 0)) * 31);
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final void update(Modifier.Node node) {
        MagnifierNode magnifierNode = (MagnifierNode) node;
        TextFieldSelectionManager_androidKt$textFieldMagnifier$1$$ExternalSyntheticLambda2 textFieldSelectionManager_androidKt$textFieldMagnifier$1$$ExternalSyntheticLambda2 = this.sourceCenter;
        float f = this.zoom;
        boolean z = this.useTextDefault;
        long j = this.size;
        float f2 = this.cornerRadius;
        float f3 = this.elevation;
        boolean z2 = this.clippingEnabled;
        TextFieldSelectionManager_androidKt$$ExternalSyntheticLambda6 textFieldSelectionManager_androidKt$$ExternalSyntheticLambda6 = this.onSizeChanged;
        PlatformMagnifierFactoryApi29Impl platformMagnifierFactoryApi29Impl = this.platformMagnifierFactory;
        float f4 = magnifierNode.zoom;
        long j2 = magnifierNode.size;
        float f5 = magnifierNode.cornerRadius;
        boolean z3 = magnifierNode.useTextDefault;
        float f6 = magnifierNode.elevation;
        boolean z4 = magnifierNode.clippingEnabled;
        PlatformMagnifierFactoryApi29Impl platformMagnifierFactoryApi29Impl2 = magnifierNode.platformMagnifierFactory;
        View view = magnifierNode.view;
        Density density = magnifierNode.density;
        magnifierNode.sourceCenter = textFieldSelectionManager_androidKt$textFieldMagnifier$1$$ExternalSyntheticLambda2;
        magnifierNode.zoom = f;
        magnifierNode.useTextDefault = z;
        magnifierNode.size = j;
        magnifierNode.cornerRadius = f2;
        magnifierNode.elevation = f3;
        magnifierNode.clippingEnabled = z2;
        magnifierNode.onSizeChanged = textFieldSelectionManager_androidKt$$ExternalSyntheticLambda6;
        magnifierNode.platformMagnifierFactory = platformMagnifierFactoryApi29Impl;
        View viewRequireView = DelegatableNode_androidKt.requireView(magnifierNode);
        Density density2 = DelegatableNodeKt.requireLayoutNode(magnifierNode).density;
        if (magnifierNode.magnifier != null) {
            SemanticsPropertyKey semanticsPropertyKey = Magnifier_androidKt.MagnifierPositionInRoot;
            if ((!Float.isNaN(f) || !Float.isNaN(f4)) && f != f4) {
                platformMagnifierFactoryApi29Impl.getClass();
            }
            if (j != j2 || !Dp.m740equalsimpl0(f2, f5) || !Dp.m740equalsimpl0(f3, f6) || z != z3 || z2 != z4 || !Intrinsics.areEqual(platformMagnifierFactoryApi29Impl, platformMagnifierFactoryApi29Impl2) || !viewRequireView.equals(view) || !Intrinsics.areEqual(density2, density)) {
                magnifierNode.recreateMagnifier();
            }
        }
        magnifierNode.updateMagnifier();
    }
}
