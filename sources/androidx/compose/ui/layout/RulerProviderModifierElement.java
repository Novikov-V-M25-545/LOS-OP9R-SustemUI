package androidx.compose.ui.layout;

import android.graphics.Rect;
import androidx.collection.MutableObjectList;
import androidx.collection.MutableScatterMap;
import androidx.compose.runtime.MutableState;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.node.DelegatableNodeKt;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.node.LookaheadCapablePlaceable;
import androidx.compose.ui.node.ModifierNodeElement;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.IntOffsetKt;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class RulerProviderModifierElement extends ModifierNodeElement {
    public InsetsListener insetsListener;

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final Modifier.Node create() {
        final InsetsListener insetsListener = this.insetsListener;
        final RulerProviderModifierNode rulerProviderModifierNode = new RulerProviderModifierNode();
        rulerProviderModifierNode.previousGeneration = -1;
        rulerProviderModifierNode.insetsListener = insetsListener;
        rulerProviderModifierNode.rulerLambda = new Function1() { // from class: androidx.compose.ui.layout.RulerProviderModifierNode$rulerLambda$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                LookaheadCapablePlaceable.ResettableRulerScope resettableRulerScope = (LookaheadCapablePlaceable.ResettableRulerScope) obj;
                RulerProviderModifierNode rulerProviderModifierNode2 = rulerProviderModifierNode;
                rulerProviderModifierNode2.previousGeneration = rulerProviderModifierNode2.insetsListener.generation.getIntValue();
                if (rulerProviderModifierNode.previousGeneration > 0) {
                    resettableRulerScope.coordinatesAccessed = true;
                    LookaheadCapablePlaceable lookaheadCapablePlaceable = resettableRulerScope.this$0;
                    LayoutCoordinates coordinates = lookaheadCapablePlaceable.getCoordinates();
                    if (IntOffset.m750equalsimpl0(resettableRulerScope.positionOnScreen, 9223372034707292159L)) {
                        resettableRulerScope.positionOnScreen = IntOffsetKt.m755roundk4lQ0M(coordinates.mo555localToScreenMKHz9U(0L));
                        resettableRulerScope.size = coordinates.mo551getSizeYbymL2g();
                    }
                    lookaheadCapablePlaceable.getLayoutNode().layoutDelegate.onCoordinatesUsed();
                    long jMo551getSizeYbymL2g = coordinates.mo551getSizeYbymL2g();
                    MutableScatterMap mutableScatterMap = insetsListener.insetsValues;
                    int i = (int) (jMo551getSizeYbymL2g >> 32);
                    int i2 = (int) (jMo551getSizeYbymL2g & 4294967295L);
                    for (WindowInsetsRulers windowInsetsRulers : WindowInsetsRulers_androidKt.AnimatableInsetsRulers) {
                        Object obj2 = mutableScatterMap.get(windowInsetsRulers);
                        obj2.getClass();
                        WindowWindowInsetsAnimationValues windowWindowInsetsAnimationValues = (WindowWindowInsetsAnimationValues) obj2;
                        WindowInsetsRulersImpl windowInsetsRulersImpl = (WindowInsetsRulersImpl) windowInsetsRulers;
                        WindowInsetsRulers_androidKt.m574access$provideInsetsValuescytEWk0(resettableRulerScope, windowInsetsRulersImpl.current, windowWindowInsetsAnimationValues.current, i, i2);
                        if (((Boolean) windowWindowInsetsAnimationValues.isAnimating$delegate.getValue()).booleanValue()) {
                            WindowInsetsRulers_androidKt.m574access$provideInsetsValuescytEWk0(resettableRulerScope, windowWindowInsetsAnimationValues.source, windowWindowInsetsAnimationValues.sourceValueInsets, i, i2);
                            WindowInsetsRulers_androidKt.m574access$provideInsetsValuescytEWk0(resettableRulerScope, windowWindowInsetsAnimationValues.target, windowWindowInsetsAnimationValues.targetValueInsets, i, i2);
                        }
                        WindowInsetsRulers_androidKt.m574access$provideInsetsValuescytEWk0(resettableRulerScope, windowInsetsRulersImpl.maximum, windowWindowInsetsAnimationValues.maximum, i, i2);
                    }
                    if (rulerProviderModifierNode.insetsListener.displayCutouts.isNotEmpty()) {
                        RulerProviderModifierNode rulerProviderModifierNode3 = rulerProviderModifierNode;
                        MutableObjectList mutableObjectList = rulerProviderModifierNode3.insetsListener.displayCutouts;
                        Object[] objArr = mutableObjectList.content;
                        int i3 = mutableObjectList._size;
                        for (int i4 = 0; i4 < i3; i4++) {
                            MutableState mutableState = (MutableState) objArr[i4];
                            RectRulers rectRulers = (RectRulers) rulerProviderModifierNode3.insetsListener.displayCutoutRulers.get(i4);
                            Rect rect = (Rect) mutableState.getValue();
                            resettableRulerScope.provides(rectRulers.getLeft(), rect.left);
                            resettableRulerScope.provides(rectRulers.getTop(), rect.top);
                            resettableRulerScope.provides(rectRulers.getRight(), rect.right);
                            resettableRulerScope.provides(rectRulers.getBottom(), rect.bottom);
                        }
                    }
                }
                return Unit.INSTANCE;
            }
        };
        VarHandle.storeStoreFence();
        return rulerProviderModifierNode;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        RulerProviderModifierElement rulerProviderModifierElement = obj instanceof RulerProviderModifierElement ? (RulerProviderModifierElement) obj : null;
        return (rulerProviderModifierElement != null ? rulerProviderModifierElement.insetsListener : null) == this.insetsListener;
    }

    public final int hashCode() {
        return this.insetsListener.hashCode();
    }

    @Override // androidx.compose.ui.node.ModifierNodeElement
    public final void update(Modifier.Node node) {
        RulerProviderModifierNode rulerProviderModifierNode = (RulerProviderModifierNode) node;
        InsetsListener insetsListener = this.insetsListener;
        if (rulerProviderModifierNode.insetsListener != insetsListener) {
            rulerProviderModifierNode.insetsListener = insetsListener;
            LayoutNode.requestRemeasure$ui_release$default(DelegatableNodeKt.requireLayoutNode(rulerProviderModifierNode), false, 7);
        }
    }
}
