package androidx.core.animation;

import androidx.core.animation.Keyframe;
import java.util.List;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class FloatKeyframeSet extends KeyframeSet {
    @Override // androidx.core.animation.KeyframeSet
    /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
    public final FloatKeyframeSet m794clone() {
        List list = this.mKeyframes;
        int size = list.size();
        Keyframe.FloatKeyframe[] floatKeyframeArr = new Keyframe.FloatKeyframe[size];
        for (int i = 0; i < size; i++) {
            floatKeyframeArr[i] = (Keyframe.FloatKeyframe) ((Keyframe) list.get(i)).m797clone();
        }
        return new FloatKeyframeSet(floatKeyframeArr);
    }
}
