package androidx.compose.ui.layout;

import androidx.compose.ui.internal.InlineClassHelperKt;
import androidx.compose.ui.node.LookaheadCapablePlaceable;
import androidx.compose.ui.unit.LayoutDirection;
import com.android.systemui.plugins.DarkIconDispatcher;
import java.lang.invoke.VarHandle;
import java.util.Map;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public interface MeasureScope extends IntrinsicMeasureScope {

    /* JADX INFO: renamed from: androidx.compose.ui.layout.MeasureScope$layout$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements MeasureResult {
        public /* synthetic */ Function1 $placementBlock;
        public /* synthetic */ int $width;
        public Map alignmentLines;
        public int height;
        public Function1 rulers;
        public /* synthetic */ MeasureScope this$0;
        public int width;

        @Override // androidx.compose.ui.layout.MeasureResult
        public final Map getAlignmentLines() {
            return this.alignmentLines;
        }

        @Override // androidx.compose.ui.layout.MeasureResult
        public final int getHeight() {
            return this.height;
        }

        @Override // androidx.compose.ui.layout.MeasureResult
        public final Function1 getRulers() {
            return this.rulers;
        }

        @Override // androidx.compose.ui.layout.MeasureResult
        public final int getWidth() {
            return this.width;
        }

        @Override // androidx.compose.ui.layout.MeasureResult
        public final void placeChildren() {
            Function1 function1 = this.$placementBlock;
            MeasureScope measureScope = this.this$0;
            if (measureScope instanceof LookaheadCapablePlaceable) {
                function1.invoke(((LookaheadCapablePlaceable) measureScope).placementScope);
                return;
            }
            int i = this.$width;
            LayoutDirection layoutDirection = measureScope.getLayoutDirection();
            float density = measureScope.getDensity();
            float fontScale = measureScope.getFontScale();
            SimplePlacementScope simplePlacementScope = new SimplePlacementScope();
            simplePlacementScope.parentWidth = i;
            simplePlacementScope.parentLayoutDirection = layoutDirection;
            simplePlacementScope.density = density;
            simplePlacementScope.fontScale = fontScale;
            VarHandle.storeStoreFence();
            function1.invoke(simplePlacementScope);
        }
    }

    static /* synthetic */ MeasureResult layout$default(MeasureScope measureScope, int i, int i2, Map map, Function1 function1, int i3, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: layout");
        }
        if ((i3 & 4) != 0) {
            map = MapsKt.emptyMap();
        }
        return measureScope.layout(i, i2, map, function1);
    }

    default MeasureResult layout(int i, int i2, Map map, Function1 function1) {
        return layout(i, i2, map, null, function1);
    }

    default MeasureResult layout(int i, int i2, Map map, Function1 function1, Function1 function12) {
        if (!((i & DarkIconDispatcher.DEFAULT_INVERSE_ICON_TINT) == 0 && ((-16777216) & i2) == 0)) {
            InlineClassHelperKt.throwIllegalStateException("Size(" + i + " x " + i2 + ") is out of range. Each dimension must be between 0 and 16777215.");
        }
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$width = i;
        anonymousClass1.this$0 = this;
        anonymousClass1.$placementBlock = function12;
        anonymousClass1.width = i;
        anonymousClass1.height = i2;
        anonymousClass1.alignmentLines = map;
        anonymousClass1.rulers = function1;
        VarHandle.storeStoreFence();
        return anonymousClass1;
    }

    static /* synthetic */ MeasureResult layout$default(MeasureScope measureScope, int i, int i2, Map map, Function1 function1, Function1 function12, int i3, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: layout");
        }
        if ((i3 & 4) != 0) {
            map = MapsKt.emptyMap();
        }
        Map map2 = map;
        if ((i3 & 8) != 0) {
            function1 = null;
        }
        return measureScope.layout(i, i2, map2, function1, function12);
    }
}
