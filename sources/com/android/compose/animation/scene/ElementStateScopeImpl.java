package com.android.compose.animation.scene;

import androidx.compose.runtime.snapshots.SnapshotStateMap;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.unit.IntSize;
import com.android.compose.animation.scene.Element;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ElementStateScopeImpl {
    public SceneTransitionLayoutImpl layoutImpl;

    /* JADX INFO: renamed from: targetOffset-GcwITfU, reason: not valid java name */
    public final Offset m832targetOffsetGcwITfU(ElementKey elementKey, ContentKey contentKey) {
        SnapshotStateMap snapshotStateMap;
        Element.State state;
        Element element = (Element) this.layoutImpl.elements.get(elementKey);
        Offset offsetM379boximpl = (element == null || (snapshotStateMap = element.stateByContent) == null || (state = (Element.State) snapshotStateMap.get(contentKey)) == null) ? null : Offset.m379boximpl(((Offset) state.targetOffset$delegate.getValue()).packedValue);
        if (offsetM379boximpl == null ? false : Offset.m381equalsimpl0(offsetM379boximpl.packedValue, 9205357640488583168L)) {
            return null;
        }
        return offsetM379boximpl;
    }

    /* JADX INFO: renamed from: targetSize-GG5KONw, reason: not valid java name */
    public final IntSize m833targetSizeGG5KONw(ContentKey contentKey) {
        IntSize intSizeM760boximpl = IntSize.m760boximpl(((IntSize) this.layoutImpl.content$frameworks__base__packages__SystemUI__compose__scene__android_common__PlatformComposeSceneTransitionLayout(contentKey).targetSize$delegate.getValue()).packedValue);
        if (IntSize.m762equalsimpl0(intSizeM760boximpl.packedValue, Element.SizeUnspecified)) {
            return null;
        }
        return intSizeM760boximpl;
    }
}
