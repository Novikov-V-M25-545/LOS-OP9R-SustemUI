package androidx.compose.animation.graphics.vector;

import androidx.collection.MutableScatterMap;
import androidx.compose.animation.core.KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.RepeatMode;
import java.util.ArrayList;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ObjectAnimator extends Animator {
    public int duration;
    public List holders;
    public int repeatCount;
    public RepeatMode repeatMode;
    public int startDelay;
    public int totalDuration;

    @Override // androidx.compose.animation.graphics.vector.Animator
    public final void collectPropertyValues(MutableScatterMap mutableScatterMap, int i, int i2) {
        int i3 = this.startDelay;
        ArrayList arrayList = (ArrayList) this.holders;
        int size = arrayList.size();
        for (int i4 = 0; i4 < size; i4++) {
            PropertyValuesHolder propertyValuesHolder = (PropertyValuesHolder) arrayList.get(i4);
            if (!(propertyValuesHolder instanceof PropertyValuesHolder2D)) {
                if (propertyValuesHolder instanceof PropertyValuesHolderFloat) {
                    Object obj = ((PropertyValuesHolderFloat) propertyValuesHolder).propertyName;
                    FloatPropertyValues floatPropertyValues = (FloatPropertyValues) mutableScatterMap.get(obj);
                    if (floatPropertyValues == null) {
                        floatPropertyValues = new FloatPropertyValues();
                    }
                    floatPropertyValues.timestamps.add(new Timestamp(i2 + i3, this.duration, this.repeatCount, this.repeatMode, (PropertyValuesHolder1D) propertyValuesHolder));
                    mutableScatterMap.set(obj, floatPropertyValues);
                } else if (propertyValuesHolder instanceof PropertyValuesHolderColor) {
                    Object obj2 = ((PropertyValuesHolderColor) propertyValuesHolder).propertyName;
                    ColorPropertyValues colorPropertyValues = (ColorPropertyValues) mutableScatterMap.get(obj2);
                    if (colorPropertyValues == null) {
                        colorPropertyValues = new ColorPropertyValues();
                    }
                    colorPropertyValues.timestamps.add(new Timestamp(i2 + i3, this.duration, this.repeatCount, this.repeatMode, (PropertyValuesHolder1D) propertyValuesHolder));
                    mutableScatterMap.set(obj2, colorPropertyValues);
                } else if (propertyValuesHolder instanceof PropertyValuesHolderPath) {
                    Object obj3 = ((PropertyValuesHolderPath) propertyValuesHolder).propertyName;
                    PathPropertyValues pathPropertyValues = (PathPropertyValues) mutableScatterMap.get(obj3);
                    if (pathPropertyValues == null) {
                        pathPropertyValues = new PathPropertyValues();
                    }
                    pathPropertyValues.timestamps.add(new Timestamp(i2 + i3, this.duration, this.repeatCount, this.repeatMode, (PropertyValuesHolder1D) propertyValuesHolder));
                    mutableScatterMap.set(obj3, pathPropertyValues);
                } else if (!(propertyValuesHolder instanceof PropertyValuesHolderInt)) {
                    throw new NoWhenBranchMatchedException();
                }
            }
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ObjectAnimator)) {
            return false;
        }
        ObjectAnimator objectAnimator = (ObjectAnimator) obj;
        return this.duration == objectAnimator.duration && this.startDelay == objectAnimator.startDelay && this.repeatCount == objectAnimator.repeatCount && this.repeatMode == objectAnimator.repeatMode && Intrinsics.areEqual(this.holders, objectAnimator.holders);
    }

    @Override // androidx.compose.animation.graphics.vector.Animator
    public final int getTotalDuration() {
        return this.totalDuration;
    }

    public final int hashCode() {
        return this.holders.hashCode() + ((this.repeatMode.hashCode() + KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.repeatCount, KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.startDelay, Integer.hashCode(this.duration) * 31, 31), 31)) * 31);
    }

    public final String toString() {
        return "ObjectAnimator(duration=" + this.duration + ", startDelay=" + this.startDelay + ", repeatCount=" + this.repeatCount + ", repeatMode=" + this.repeatMode + ", holders=" + this.holders + ')';
    }
}
