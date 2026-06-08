package androidx.compose.foundation.lazy.layout;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.node.SemanticsModifierNode;
import androidx.compose.ui.semantics.AccessibilityAction;
import androidx.compose.ui.semantics.CollectionInfo;
import androidx.compose.ui.semantics.ScrollAxisRange;
import androidx.compose.ui.semantics.SemanticsActions;
import androidx.compose.ui.semantics.SemanticsConfiguration;
import androidx.compose.ui.semantics.SemanticsProperties;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyKey;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.KProperty;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class LazyLayoutSemanticsModifierNode extends Modifier.Node implements SemanticsModifierNode {
    public LazyLayoutSemanticsModifierNode$$ExternalSyntheticLambda3 indexForKeyMapping;
    public Function0 itemProviderLambda;
    public Orientation orientation;
    public ScrollAxisRange scrollAxisRange;
    public LazyLayoutSemanticsModifierNode$$ExternalSyntheticLambda3 scrollToIndexAction;
    public LazyLayoutSemanticState state;
    public boolean userScrollEnabled;

    @Override // androidx.compose.ui.node.SemanticsModifierNode
    public final void applySemantics(SemanticsConfiguration semanticsConfiguration) {
        SemanticsPropertiesKt.setTraversalGroup(semanticsConfiguration);
        semanticsConfiguration.set(SemanticsProperties.IndexForKey, this.indexForKeyMapping);
        if (this.orientation == Orientation.Vertical) {
            ScrollAxisRange scrollAxisRange = this.scrollAxisRange;
            if (scrollAxisRange == null) {
                scrollAxisRange = null;
            }
            SemanticsPropertyKey semanticsPropertyKey = SemanticsProperties.VerticalScrollAxisRange;
            KProperty kProperty = SemanticsPropertiesKt.$$delegatedProperties[12];
            semanticsConfiguration.set(semanticsPropertyKey, scrollAxisRange);
        } else {
            ScrollAxisRange scrollAxisRange2 = this.scrollAxisRange;
            if (scrollAxisRange2 == null) {
                scrollAxisRange2 = null;
            }
            SemanticsPropertyKey semanticsPropertyKey2 = SemanticsProperties.HorizontalScrollAxisRange;
            KProperty kProperty2 = SemanticsPropertiesKt.$$delegatedProperties[11];
            semanticsConfiguration.set(semanticsPropertyKey2, scrollAxisRange2);
        }
        LazyLayoutSemanticsModifierNode$$ExternalSyntheticLambda3 lazyLayoutSemanticsModifierNode$$ExternalSyntheticLambda3 = this.scrollToIndexAction;
        if (lazyLayoutSemanticsModifierNode$$ExternalSyntheticLambda3 != null) {
            semanticsConfiguration.set(SemanticsActions.ScrollToIndex, new AccessibilityAction(null, lazyLayoutSemanticsModifierNode$$ExternalSyntheticLambda3));
        }
        LazyLayoutSemanticsModifierNode$$ExternalSyntheticLambda1 lazyLayoutSemanticsModifierNode$$ExternalSyntheticLambda1 = new LazyLayoutSemanticsModifierNode$$ExternalSyntheticLambda1(2);
        lazyLayoutSemanticsModifierNode$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        semanticsConfiguration.set(SemanticsActions.GetScrollViewportLength, new AccessibilityAction(null, new Function1() { // from class: androidx.compose.ui.semantics.SemanticsPropertiesKt$getScrollViewportLength$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                boolean z;
                List list = (List) obj;
                Float f = (Float) lazyLayoutSemanticsModifierNode$$ExternalSyntheticLambda1.invoke();
                if (f == null) {
                    z = false;
                } else {
                    list.add(f);
                    z = true;
                }
                return Boolean.valueOf(z);
            }
        }));
        CollectionInfo collectionInfo = this.state.collectionInfo();
        SemanticsPropertyKey semanticsPropertyKey3 = SemanticsProperties.CollectionInfo;
        KProperty kProperty3 = SemanticsPropertiesKt.$$delegatedProperties[22];
        semanticsConfiguration.set(semanticsPropertyKey3, collectionInfo);
    }

    @Override // androidx.compose.ui.Modifier.Node
    public final boolean getShouldAutoInvalidate() {
        return false;
    }

    public final void updateCachedSemanticsValues() {
        LazyLayoutSemanticsModifierNode$$ExternalSyntheticLambda3 lazyLayoutSemanticsModifierNode$$ExternalSyntheticLambda3;
        int i = 0;
        LazyLayoutSemanticsModifierNode$$ExternalSyntheticLambda1 lazyLayoutSemanticsModifierNode$$ExternalSyntheticLambda1 = new LazyLayoutSemanticsModifierNode$$ExternalSyntheticLambda1(0);
        lazyLayoutSemanticsModifierNode$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        LazyLayoutSemanticsModifierNode$$ExternalSyntheticLambda1 lazyLayoutSemanticsModifierNode$$ExternalSyntheticLambda12 = new LazyLayoutSemanticsModifierNode$$ExternalSyntheticLambda1(1);
        lazyLayoutSemanticsModifierNode$$ExternalSyntheticLambda12.f$0 = this;
        VarHandle.storeStoreFence();
        this.scrollAxisRange = new ScrollAxisRange(lazyLayoutSemanticsModifierNode$$ExternalSyntheticLambda1, lazyLayoutSemanticsModifierNode$$ExternalSyntheticLambda12);
        if (this.userScrollEnabled) {
            lazyLayoutSemanticsModifierNode$$ExternalSyntheticLambda3 = new LazyLayoutSemanticsModifierNode$$ExternalSyntheticLambda3(i);
            lazyLayoutSemanticsModifierNode$$ExternalSyntheticLambda3.f$0 = this;
            VarHandle.storeStoreFence();
        } else {
            lazyLayoutSemanticsModifierNode$$ExternalSyntheticLambda3 = null;
        }
        this.scrollToIndexAction = lazyLayoutSemanticsModifierNode$$ExternalSyntheticLambda3;
    }
}
