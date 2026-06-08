package androidx.compose.ui.graphics.vector;

import androidx.compose.animation.SharedTransitionScopeKt$SharedTransitionScope$1$2$1$$ExternalSyntheticOutline0;
import androidx.compose.runtime.Composition;
import androidx.compose.runtime.ParcelableSnapshotMutableIntState;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.BlendModeColorFilter;
import androidx.compose.ui.graphics.drawscope.CanvasDrawScope;
import androidx.compose.ui.graphics.drawscope.CanvasDrawScope$drawContext$1;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.unit.LayoutDirection;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class VectorPainter extends Painter {
    public Composition composition;
    public float currentAlpha;
    public BlendModeColorFilter currentColorFilter;
    public int drawCount;
    public final ParcelableSnapshotMutableIntState invalidateCount$delegate;
    public final VectorComponent vector;
    public final ParcelableSnapshotMutableState size$delegate = SnapshotStateKt.mutableStateOf$default(Size.m398boximpl(0));
    public final ParcelableSnapshotMutableState autoMirror$delegate = SnapshotStateKt.mutableStateOf$default(Boolean.FALSE);

    public VectorPainter(GroupComponent groupComponent) {
        final VectorComponent vectorComponent = new VectorComponent();
        vectorComponent.root = groupComponent;
        groupComponent.invalidateListener = new Function1() { // from class: androidx.compose.ui.graphics.vector.VectorComponent.1
            public AnonymousClass1() {
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                VectorComponent vectorComponent2 = VectorComponent.this;
                vectorComponent2.isDirty = true;
                vectorComponent2.invalidateCallback.invoke();
                return Unit.INSTANCE;
            }
        };
        vectorComponent.name = "";
        vectorComponent.isDirty = true;
        DrawCache drawCache = new DrawCache();
        LayoutDirection layoutDirection = LayoutDirection.Ltr;
        drawCache.size = 0L;
        drawCache.config = 0;
        drawCache.cacheScope = new CanvasDrawScope();
        VarHandle.storeStoreFence();
        vectorComponent.cacheDrawScope = drawCache;
        vectorComponent.invalidateCallback = new Function0() { // from class: androidx.compose.ui.graphics.vector.VectorComponent$invalidateCallback$1
            @Override // kotlin.jvm.functions.Function0
            public final /* bridge */ /* synthetic */ Object invoke() {
                return Unit.INSTANCE;
            }
        };
        vectorComponent.intrinsicColorFilter$delegate = SnapshotStateKt.mutableStateOf$default(null);
        vectorComponent.viewportSize$delegate = SnapshotStateKt.mutableStateOf$default(Size.m398boximpl(0L));
        vectorComponent.previousDrawSize = 9205357640488583168L;
        vectorComponent.rootScaleX = 1.0f;
        vectorComponent.rootScaleY = 1.0f;
        vectorComponent.drawVectorBlock = new VectorComponent$drawVectorBlock$1(vectorComponent);
        VarHandle.storeStoreFence();
        vectorComponent.invalidateCallback = new Function0() { // from class: androidx.compose.ui.graphics.vector.VectorPainter$vector$1$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                VectorPainter vectorPainter = this.this$0;
                if (vectorPainter.drawCount == vectorPainter.invalidateCount$delegate.getIntValue()) {
                    int intValue = this.this$0.invalidateCount$delegate.getIntValue();
                    this.this$0.invalidateCount$delegate.setIntValue(intValue + 1);
                }
                return Unit.INSTANCE;
            }
        };
        this.vector = vectorComponent;
        this.invalidateCount$delegate = new ParcelableSnapshotMutableIntState(0);
        this.currentAlpha = 1.0f;
        this.drawCount = -1;
    }

    @Override // androidx.compose.ui.graphics.painter.Painter
    public final boolean applyAlpha(float f) {
        this.currentAlpha = f;
        return true;
    }

    @Override // androidx.compose.ui.graphics.painter.Painter
    public final boolean applyColorFilter(BlendModeColorFilter blendModeColorFilter) {
        this.currentColorFilter = blendModeColorFilter;
        return true;
    }

    @Override // androidx.compose.ui.graphics.painter.Painter
    /* JADX INFO: renamed from: getIntrinsicSize-NH-jbRc */
    public final long mo510getIntrinsicSizeNHjbRc() {
        return ((Size) this.size$delegate.getValue()).packedValue;
    }

    @Override // androidx.compose.ui.graphics.painter.Painter
    public final void onDraw(DrawScope drawScope) {
        BlendModeColorFilter blendModeColorFilter = this.currentColorFilter;
        VectorComponent vectorComponent = this.vector;
        if (blendModeColorFilter == null) {
            blendModeColorFilter = (BlendModeColorFilter) vectorComponent.intrinsicColorFilter$delegate.getValue();
        }
        if (((Boolean) this.autoMirror$delegate.getValue()).booleanValue() && drawScope.getLayoutDirection() == LayoutDirection.Rtl) {
            long jMo503getCenterF1C5BW0 = drawScope.mo503getCenterF1C5BW0();
            CanvasDrawScope$drawContext$1 drawContext = drawScope.getDrawContext();
            long jM485getSizeNHjbRc = drawContext.m485getSizeNHjbRc();
            drawContext.getCanvas().save();
            try {
                drawContext.transform.m490scale0AR0LA0(-1.0f, 1.0f, jMo503getCenterF1C5BW0);
                vectorComponent.draw(drawScope, this.currentAlpha, blendModeColorFilter);
            } finally {
                SharedTransitionScopeKt$SharedTransitionScope$1$2$1$$ExternalSyntheticOutline0.m(drawContext, jM485getSizeNHjbRc);
            }
        } else {
            vectorComponent.draw(drawScope, this.currentAlpha, blendModeColorFilter);
        }
        this.drawCount = this.invalidateCount$delegate.getIntValue();
    }
}
