package com.android.compose.modifiers;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.node.CompositionLocalConsumerModifierNode;
import androidx.compose.ui.node.ObserverModifierNode;
import androidx.compose.ui.node.ObserverModifierNodeKt;
import androidx.compose.ui.node.SemanticsModifierNode;
import androidx.compose.ui.semantics.SemanticsConfiguration;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import java.lang.invoke.VarHandle;
import java.text.NumberFormat;
import java.util.Locale;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class SliderPercentageNode extends Modifier.Node implements SemanticsModifierNode, CompositionLocalConsumerModifierNode, ObserverModifierNode {
    public Locale locale;
    public Function0 percentage;

    @Override // androidx.compose.ui.node.SemanticsModifierNode
    public final void applySemantics(SemanticsConfiguration semanticsConfiguration) {
        NumberFormat percentInstance;
        Locale locale = this.locale;
        if (locale == null || (percentInstance = NumberFormat.getPercentInstance(locale)) == null) {
            percentInstance = NumberFormat.getPercentInstance();
        }
        SemanticsPropertiesKt.setStateDescription(semanticsConfiguration, percentInstance.format(this.percentage.invoke()));
    }

    @Override // androidx.compose.ui.node.SemanticsModifierNode
    public final boolean getShouldMergeDescendantSemantics() {
        return true;
    }

    @Override // androidx.compose.ui.Modifier.Node
    public final void onAttach() {
        onObservedReadsChanged();
    }

    @Override // androidx.compose.ui.Modifier.Node
    public final void onDetach() {
        this.locale = null;
    }

    @Override // androidx.compose.ui.node.ObserverModifierNode
    public final void onObservedReadsChanged() {
        SliderPercentageNode$$ExternalSyntheticLambda0 sliderPercentageNode$$ExternalSyntheticLambda0 = new SliderPercentageNode$$ExternalSyntheticLambda0();
        sliderPercentageNode$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        ObserverModifierNodeKt.observeReads(this, sliderPercentageNode$$ExternalSyntheticLambda0);
    }
}
