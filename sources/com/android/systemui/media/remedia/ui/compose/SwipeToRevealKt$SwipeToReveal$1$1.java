package com.android.systemui.media.remedia.ui.compose;

import androidx.compose.ui.input.pointer.PointerType;
import com.android.compose.gesture.NestedDraggable;
import kotlin.jvm.functions.Function0;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class SwipeToRevealKt$SwipeToReveal$1$1 implements NestedDraggable {
    public /* synthetic */ RevealedContentDragController $revealedContentDragController;

    @Override // com.android.compose.gesture.NestedDraggable
    /* JADX INFO: renamed from: onDragStarted-w4f02Oo */
    public final NestedDraggable.Controller mo829onDragStartedw4f02Oo(long j, float f, int i, PointerType pointerType) {
        return this.$revealedContentDragController;
    }

    @Override // com.android.compose.gesture.NestedDraggable
    public final boolean shouldConsumeNestedPostScroll(float f) {
        RevealedContentDragController revealedContentDragController = this.$revealedContentDragController;
        Function0 function0 = revealedContentDragController.maxBound;
        float fFloatValue = ((Number) function0.invoke()).floatValue();
        if (f > 0.0f && revealedContentDragController.lastTarget < fFloatValue) {
            revealedContentDragController.range = RangesKt.rangeTo(0.0f, ((Number) function0.invoke()).floatValue());
            return true;
        }
        if (f >= 0.0f || revealedContentDragController.lastTarget <= (-fFloatValue)) {
            return false;
        }
        revealedContentDragController.range = RangesKt.rangeTo(-((Number) function0.invoke()).floatValue(), 0.0f);
        return true;
    }

    @Override // com.android.compose.gesture.NestedDraggable
    public final boolean shouldConsumeNestedPreScroll(float f) {
        RevealedContentDragController revealedContentDragController = this.$revealedContentDragController;
        Function0 function0 = revealedContentDragController.maxBound;
        if (!((Boolean) revealedContentDragController.shouldConsumePreScrolls$delegate.getValue()).booleanValue()) {
            return false;
        }
        float f2 = revealedContentDragController.lastTarget;
        if (f2 > 0.0f && f < 0.0f) {
            revealedContentDragController.range = RangesKt.rangeTo(0.0f, ((Number) function0.invoke()).floatValue());
            return true;
        }
        if (f2 >= 0.0f || f <= 0.0f) {
            return false;
        }
        revealedContentDragController.range = RangesKt.rangeTo(-((Number) function0.invoke()).floatValue(), 0.0f);
        return true;
    }
}
