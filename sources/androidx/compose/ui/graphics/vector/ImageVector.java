package androidx.compose.ui.graphics.vector;

import androidx.appcompat.view.menu.CascadingMenuPopup$$ExternalSyntheticOutline0;
import androidx.compose.animation.FlingCalculator$FlingInfo$$ExternalSyntheticOutline0;
import androidx.compose.animation.Scale$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.internal.InlineClassHelperKt;
import androidx.compose.ui.unit.Dp;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import kotlin.ULong;
import kotlin.jvm.internal.Intrinsics;
import lineageos.hardware.LineageHardwareManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ImageVector {
    public static final Companion Companion = null;
    public static int imageVectorCount;
    public static final Companion lock = new Companion();
    public boolean autoMirror;
    public float defaultHeight;
    public float defaultWidth;
    public int genId;
    public String name;
    public VectorGroup root;
    public int tintBlendMode;
    public long tintColor;
    public float viewportHeight;
    public float viewportWidth;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Builder {
        public final boolean autoMirror;
        public final float defaultHeight;
        public final float defaultWidth;
        public boolean isConsumed;
        public final String name;
        public final ArrayList nodes;
        public final GroupParams root;
        public final int tintBlendMode;
        public final long tintColor;
        public final float viewportHeight;
        public final float viewportWidth;

        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class GroupParams {
            public final List children;
            public final List clipPathData;
            public final String name;
            public final float pivotX;
            public final float pivotY;
            public final float rotate;
            public final float scaleX;
            public final float scaleY;
            public final float translationX;
            public final float translationY;

            public GroupParams(String str, float f, float f2, float f3, float f4, float f5, float f6, float f7, List list, int i) {
                str = (i & 1) != 0 ? "" : str;
                f = (i & 2) != 0 ? 0.0f : f;
                f2 = (i & 4) != 0 ? 0.0f : f2;
                f3 = (i & 8) != 0 ? 0.0f : f3;
                f4 = (i & 16) != 0 ? 1.0f : f4;
                f5 = (i & 32) != 0 ? 1.0f : f5;
                f6 = (i & 64) != 0 ? 0.0f : f6;
                f7 = (i & 128) != 0 ? 0.0f : f7;
                list = (i & LineageHardwareManager.FEATURE_SUNLIGHT_ENHANCEMENT) != 0 ? VectorKt.EmptyPath : list;
                ArrayList arrayList = new ArrayList();
                this.name = str;
                this.rotate = f;
                this.pivotX = f2;
                this.pivotY = f3;
                this.scaleX = f4;
                this.scaleY = f5;
                this.translationX = f6;
                this.translationY = f7;
                this.clipPathData = list;
                this.children = arrayList;
            }
        }

        public Builder(String str, float f, float f2, float f3, float f4, long j, int i, boolean z, int i2) {
            str = (i2 & 1) != 0 ? "" : str;
            long j2 = (i2 & 32) != 0 ? Color.Unspecified : j;
            int i3 = (i2 & 64) != 0 ? 5 : i;
            boolean z2 = (i2 & 128) != 0 ? false : z;
            this.name = str;
            this.defaultWidth = f;
            this.defaultHeight = f2;
            this.viewportWidth = f3;
            this.viewportHeight = f4;
            this.tintColor = j2;
            this.tintBlendMode = i3;
            this.autoMirror = z2;
            ArrayList arrayList = new ArrayList();
            this.nodes = arrayList;
            GroupParams groupParams = new GroupParams(null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, 1023);
            this.root = groupParams;
            arrayList.add(groupParams);
        }

        public static VectorGroup asVectorGroup(GroupParams groupParams) {
            String str = groupParams.name;
            float f = groupParams.rotate;
            float f2 = groupParams.pivotX;
            float f3 = groupParams.pivotY;
            float f4 = groupParams.scaleX;
            float f5 = groupParams.scaleY;
            float f6 = groupParams.translationX;
            float f7 = groupParams.translationY;
            List list = groupParams.clipPathData;
            List list2 = groupParams.children;
            VectorGroup vectorGroup = new VectorGroup();
            vectorGroup.name = str;
            vectorGroup.rotation = f;
            vectorGroup.pivotX = f2;
            vectorGroup.pivotY = f3;
            vectorGroup.scaleX = f4;
            vectorGroup.scaleY = f5;
            vectorGroup.translationX = f6;
            vectorGroup.translationY = f7;
            vectorGroup.clipPathData = list;
            vectorGroup.children = list2;
            VarHandle.storeStoreFence();
            return vectorGroup;
        }

        /* JADX INFO: renamed from: addPath-oIyEayM, reason: not valid java name */
        public final void m514addPathoIyEayM(List list, int i, String str, Brush brush, float f, Brush brush2, float f2, float f3, int i2, int i3, float f4, float f5, float f6, float f7) {
            if (this.isConsumed) {
                InlineClassHelperKt.throwIllegalStateException("ImageVector.Builder is single use, create a new instance to create a new ImageVector");
            }
            List list2 = ((GroupParams) CascadingMenuPopup$$ExternalSyntheticOutline0.m(this.nodes, 1)).children;
            VectorPath vectorPath = new VectorPath();
            vectorPath.name = str;
            vectorPath.pathData = list;
            vectorPath.pathFillType = i;
            vectorPath.fill = brush;
            vectorPath.fillAlpha = f;
            vectorPath.stroke = brush2;
            vectorPath.strokeAlpha = f2;
            vectorPath.strokeLineWidth = f3;
            vectorPath.strokeLineCap = i2;
            vectorPath.strokeLineJoin = i3;
            vectorPath.strokeLineMiter = f4;
            vectorPath.trimPathStart = f5;
            vectorPath.trimPathEnd = f6;
            vectorPath.trimPathOffset = f7;
            VarHandle.storeStoreFence();
            list2.add(vectorPath);
        }

        public final ImageVector build() {
            int i;
            if (this.isConsumed) {
                InlineClassHelperKt.throwIllegalStateException("ImageVector.Builder is single use, create a new instance to create a new ImageVector");
            }
            while (this.nodes.size() > 1) {
                if (this.isConsumed) {
                    InlineClassHelperKt.throwIllegalStateException("ImageVector.Builder is single use, create a new instance to create a new ImageVector");
                }
                ArrayList arrayList = this.nodes;
                ((GroupParams) CascadingMenuPopup$$ExternalSyntheticOutline0.m(this.nodes, 1)).children.add(asVectorGroup((GroupParams) arrayList.remove(arrayList.size() - 1)));
            }
            String str = this.name;
            float f = this.defaultWidth;
            float f2 = this.defaultHeight;
            float f3 = this.viewportWidth;
            float f4 = this.viewportHeight;
            VectorGroup vectorGroupAsVectorGroup = asVectorGroup(this.root);
            long j = this.tintColor;
            int i2 = this.tintBlendMode;
            boolean z = this.autoMirror;
            synchronized (ImageVector.lock) {
                i = ImageVector.imageVectorCount;
                ImageVector.imageVectorCount = i + 1;
            }
            ImageVector imageVector = new ImageVector();
            imageVector.name = str;
            imageVector.defaultWidth = f;
            imageVector.defaultHeight = f2;
            imageVector.viewportWidth = f3;
            imageVector.viewportHeight = f4;
            imageVector.root = vectorGroupAsVectorGroup;
            imageVector.tintColor = j;
            imageVector.tintBlendMode = i2;
            imageVector.autoMirror = z;
            imageVector.genId = i;
            VarHandle.storeStoreFence();
            this.isConsumed = true;
            return imageVector;
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Companion {
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ImageVector)) {
            return false;
        }
        ImageVector imageVector = (ImageVector) obj;
        if (!Intrinsics.areEqual(this.name, imageVector.name) || !Dp.m740equalsimpl0(this.defaultWidth, imageVector.defaultWidth) || !Dp.m740equalsimpl0(this.defaultHeight, imageVector.defaultHeight) || this.viewportWidth != imageVector.viewportWidth || this.viewportHeight != imageVector.viewportHeight || !Intrinsics.areEqual(this.root, imageVector.root)) {
            return false;
        }
        long j = this.tintColor;
        long j2 = imageVector.tintColor;
        int i = Color.$r8$clinit;
        return ULong.m2651equalsimpl0(j, j2) && this.tintBlendMode == imageVector.tintBlendMode && this.autoMirror == imageVector.autoMirror;
    }

    public final int hashCode() {
        int iHashCode = this.name.hashCode() * 31;
        float f = this.defaultWidth;
        float f2 = Dp.Hairline;
        int iHashCode2 = (this.root.hashCode() + FlingCalculator$FlingInfo$$ExternalSyntheticOutline0.m(FlingCalculator$FlingInfo$$ExternalSyntheticOutline0.m(FlingCalculator$FlingInfo$$ExternalSyntheticOutline0.m(FlingCalculator$FlingInfo$$ExternalSyntheticOutline0.m(iHashCode, f, 31), this.defaultHeight, 31), this.viewportWidth, 31), this.viewportHeight, 31)) * 31;
        long j = this.tintColor;
        int i = Color.$r8$clinit;
        return Boolean.hashCode(this.autoMirror) + KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.tintBlendMode, Scale$$ExternalSyntheticOutline0.m(iHashCode2, 31, j), 31);
    }
}
