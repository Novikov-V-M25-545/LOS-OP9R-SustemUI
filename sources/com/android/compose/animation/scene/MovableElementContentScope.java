package com.android.compose.animation.scene;

import androidx.compose.runtime.Composer;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.layout.LookaheadScope;
import androidx.compose.ui.unit.IntSize;
import com.android.compose.gesture.NestedScrollableBound;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public interface MovableElementContentScope extends BaseContentScope {
    @Override // com.android.compose.animation.scene.BaseContentScope
    /* synthetic */ void Element(ElementKey elementKey, Modifier modifier, Function3 function3, Composer composer, int i);

    @Override // com.android.compose.animation.scene.BaseContentScope
    /* synthetic */ void ElementWithValues(ElementKey elementKey, Modifier modifier, Function3 function3, Composer composer, int i);

    /* synthetic */ void MovableElement(MovableElementKey movableElementKey, Modifier modifier, Function3 function3, Composer composer, int i);

    /* synthetic */ Modifier align(Modifier modifier, Alignment alignment);

    /* synthetic */ Float currentAlpha(ElementKey elementKey);

    /* synthetic */ Modifier disableSwipesWhenScrolling(Modifier modifier, NestedScrollableBound nestedScrollableBound);

    @Override // com.android.compose.animation.scene.BaseContentScope
    /* synthetic */ Modifier element(Modifier modifier, ElementKey elementKey);

    /* synthetic */ ContentKey getContentKey();

    @Override // com.android.compose.animation.scene.BaseContentScope
    /* synthetic */ SceneTransitionLayoutState getLayoutState();

    /* synthetic */ LookaheadScope getLookaheadScope();

    /* synthetic */ Modifier matchParentSize(Modifier modifier);

    /* synthetic */ Modifier noResizeDuringTransitions(Modifier modifier);

    /* JADX INFO: renamed from: targetOffset-GcwITfU, reason: not valid java name */
    /* synthetic */ Offset m835targetOffsetGcwITfU(ElementKey elementKey, ContentKey contentKey);

    /* JADX INFO: renamed from: targetSize-GG5KONw, reason: not valid java name */
    /* synthetic */ IntSize m836targetSizeGG5KONw(ContentKey contentKey);

    /* JADX INFO: renamed from: targetSize-MVAzaBE, reason: not valid java name */
    /* synthetic */ IntSize m837targetSizeMVAzaBE(ElementKey elementKey, ContentKey contentKey);
}
