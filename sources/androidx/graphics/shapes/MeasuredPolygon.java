package androidx.graphics.shapes;

import androidx.appcompat.view.menu.CascadingMenuPopup$$ExternalSyntheticOutline0;
import androidx.collection.MutableFloatList;
import androidx.collection.internal.RuntimeHelpersKt;
import androidx.graphics.shapes.Feature;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.AbstractList;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.builders.ListBuilder;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class MeasuredPolygon extends AbstractList {
    public final List cubics;
    public final List features;
    public final LengthMeasurer measurer;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public abstract class Companion {
        public static MeasuredPolygon measurePolygon$graphics_shapes(LengthMeasurer lengthMeasurer, RoundedPolygon roundedPolygon) {
            List listSingletonList;
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            int size = roundedPolygon.features.size();
            for (int i = 0; i < size; i++) {
                Feature feature = (Feature) roundedPolygon.features.get(i);
                int size2 = feature.cubics.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    if ((feature instanceof Feature.Corner) && i2 == feature.cubics.size() / 2) {
                        arrayList2.add(new Pair(feature, Integer.valueOf(arrayList.size())));
                    }
                    arrayList.add(feature.cubics.get(i2));
                }
            }
            Float fValueOf = Float.valueOf(0.0f);
            int iCollectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 9);
            if (iCollectionSizeOrDefault == 0) {
                listSingletonList = Collections.singletonList(fValueOf);
            } else {
                ArrayList arrayList3 = new ArrayList(iCollectionSizeOrDefault + 1);
                arrayList3.add(fValueOf);
                int size3 = arrayList.size();
                int i3 = 0;
                while (i3 < size3) {
                    Object obj = arrayList.get(i3);
                    i3++;
                    float fFloatValue = fValueOf.floatValue();
                    float fIntBitsToFloat = Float.intBitsToFloat((int) (LengthMeasurer.m803closestProgressToXgqJiTY((Cubic) obj, Float.POSITIVE_INFINITY) & 4294967295L));
                    if (fIntBitsToFloat < 0.0f) {
                        throw new IllegalArgumentException("Measured cubic is expected to be greater or equal to zero");
                    }
                    fValueOf = Float.valueOf(fFloatValue + fIntBitsToFloat);
                    arrayList3.add(fValueOf);
                }
                listSingletonList = arrayList3;
            }
            float fFloatValue2 = ((Number) CollectionsKt.last(listSingletonList)).floatValue();
            MutableFloatList mutableFloatList = new MutableFloatList(listSingletonList.size());
            int size4 = listSingletonList.size();
            for (int i4 = 0; i4 < size4; i4++) {
                mutableFloatList.add(((Number) listSingletonList.get(i4)).floatValue() / fFloatValue2);
            }
            ListBuilder listBuilderCreateListBuilder = CollectionsKt__CollectionsJVMKt.createListBuilder();
            int size5 = arrayList2.size();
            for (int i5 = 0; i5 < size5; i5++) {
                int iIntValue = ((Number) ((Pair) arrayList2.get(i5)).getSecond()).intValue();
                listBuilderCreateListBuilder.add(new ProgressableFeature(Utils.positiveModulo((mutableFloatList.get(iIntValue + 1) + mutableFloatList.get(iIntValue)) / 2), (Feature) ((Pair) arrayList2.get(i5)).getFirst()));
            }
            return new MeasuredPolygon(lengthMeasurer, listBuilderCreateListBuilder.build(), arrayList, mutableFloatList);
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class MeasuredCubic {
        public final Cubic cubic;
        public float endOutlineProgress;
        public final float measuredSize;
        public float startOutlineProgress;

        public MeasuredCubic(Cubic cubic, float f, float f2) {
            this.cubic = cubic;
            if (f2 < f) {
                throw new IllegalArgumentException("endOutlineProgress is expected to be equal or greater than startOutlineProgress");
            }
            MeasuredPolygon.this.measurer.getClass();
            this.measuredSize = Float.intBitsToFloat((int) (LengthMeasurer.m803closestProgressToXgqJiTY(cubic, Float.POSITIVE_INFINITY) & 4294967295L));
            this.startOutlineProgress = f;
            this.endOutlineProgress = f2;
        }

        public final Pair cutAtProgress(float f) {
            float fCoerceIn = RangesKt.coerceIn(f, this.startOutlineProgress, this.endOutlineProgress);
            float f2 = this.endOutlineProgress;
            float f3 = this.startOutlineProgress;
            float f4 = (fCoerceIn - f3) / (f2 - f3);
            MeasuredPolygon measuredPolygon = MeasuredPolygon.this;
            LengthMeasurer lengthMeasurer = measuredPolygon.measurer;
            float f5 = f4 * this.measuredSize;
            lengthMeasurer.getClass();
            Cubic cubic = this.cubic;
            float fIntBitsToFloat = Float.intBitsToFloat((int) (LengthMeasurer.m803closestProgressToXgqJiTY(cubic, f5) >> 32));
            if (0.0f > fIntBitsToFloat || fIntBitsToFloat > 1.0f) {
                throw new IllegalArgumentException("Cubic cut point is expected to be between 0 and 1");
            }
            Pair pairSplit = cubic.split(fIntBitsToFloat);
            return new Pair(measuredPolygon.new MeasuredCubic((Cubic) pairSplit.component1(), this.startOutlineProgress, fCoerceIn), measuredPolygon.new MeasuredCubic((Cubic) pairSplit.component2(), fCoerceIn, this.endOutlineProgress));
        }

        public final String toString() {
            return "MeasuredCubic(outlineProgress=[" + this.startOutlineProgress + " .. " + this.endOutlineProgress + "], size=" + this.measuredSize + ", cubic=" + this.cubic + ')';
        }
    }

    public MeasuredPolygon(LengthMeasurer lengthMeasurer, ListBuilder listBuilder, List list, MutableFloatList mutableFloatList) {
        ArrayList arrayList = (ArrayList) list;
        if (mutableFloatList._size != arrayList.size() + 1) {
            throw new IllegalArgumentException("Outline progress size is expected to be the cubics size + 1");
        }
        int i = mutableFloatList._size;
        if (i == 0) {
            RuntimeHelpersKt.throwNoSuchElementException("FloatList is empty.");
            throw null;
        }
        float[] fArr = mutableFloatList.content;
        int i2 = 0;
        float f = 0.0f;
        if (fArr[0] != 0.0f) {
            throw new IllegalArgumentException("First outline progress value is expected to be zero");
        }
        if (i == 0) {
            RuntimeHelpersKt.throwNoSuchElementException("FloatList is empty.");
            throw null;
        }
        if (fArr[i - 1] != 1.0f) {
            throw new IllegalArgumentException("Last outline progress value is expected to be one");
        }
        this.measurer = lengthMeasurer;
        this.features = listBuilder;
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        while (i2 < size) {
            int i3 = i2 + 1;
            if (mutableFloatList.get(i3) - mutableFloatList.get(i2) > 1.0E-4f) {
                arrayList2.add(new MeasuredCubic((Cubic) arrayList.get(i2), f, mutableFloatList.get(i3)));
                f = mutableFloatList.get(i3);
            }
            i2 = i3;
        }
        MeasuredCubic measuredCubic = (MeasuredCubic) CascadingMenuPopup$$ExternalSyntheticOutline0.m(arrayList2, 1);
        float f2 = measuredCubic.startOutlineProgress;
        if (1.0f < f2) {
            throw new IllegalArgumentException("endOutlineProgress is expected to be equal or greater than startOutlineProgress");
        }
        measuredCubic.startOutlineProgress = f2;
        measuredCubic.endOutlineProgress = 1.0f;
        this.cubics = arrayList2;
    }

    @Override // kotlin.collections.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof MeasuredCubic) {
            return super.contains((MeasuredCubic) obj);
        }
        return false;
    }

    @Override // java.util.List
    public final Object get(int i) {
        return (MeasuredCubic) ((ArrayList) this.cubics).get(i);
    }

    @Override // kotlin.collections.AbstractCollection
    public final int getSize() {
        return ((ArrayList) this.cubics).size();
    }

    @Override // kotlin.collections.AbstractList, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj instanceof MeasuredCubic) {
            return super.indexOf((MeasuredCubic) obj);
        }
        return -1;
    }

    @Override // kotlin.collections.AbstractList, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj instanceof MeasuredCubic) {
            return super.lastIndexOf((MeasuredCubic) obj);
        }
        return -1;
    }
}
