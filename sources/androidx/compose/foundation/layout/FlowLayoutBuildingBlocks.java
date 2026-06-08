package androidx.compose.foundation.layout;

import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.Placeable;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class FlowLayoutBuildingBlocks {
    public final long constraints;
    public final int crossAxisSpacing;
    public final int mainAxisSpacing;
    public final FlowLayoutOverflowState overflow;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class WrapEllipsisInfo {
        public Measurable ellipsis;
        public long ellipsisSize;
        public boolean placeEllipsisOnLastContentLine;
        public Placeable placeable;
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class WrapInfo {
        public final boolean isLastItemInContainer;
        public final boolean isLastItemInLine;

        public WrapInfo(boolean z, boolean z2) {
            this.isLastItemInLine = z;
            this.isLastItemInContainer = z2;
        }
    }

    public FlowLayoutBuildingBlocks(FlowLayoutOverflowState flowLayoutOverflowState, long j, int i, int i2) {
        this.overflow = flowLayoutOverflowState;
        this.constraints = j;
        this.mainAxisSpacing = i;
        this.crossAxisSpacing = i2;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0052  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final androidx.compose.foundation.layout.FlowLayoutBuildingBlocks.WrapEllipsisInfo getWrapEllipsisInfo(androidx.compose.foundation.layout.FlowLayoutBuildingBlocks.WrapInfo r5, boolean r6, int r7, int r8, int r9, int r10) {
        /*
            r4 = this;
            boolean r5 = r5.isLastItemInContainer
            r0 = 0
            if (r5 != 0) goto L6
            goto L51
        L6:
            androidx.compose.foundation.layout.FlowLayoutOverflowState r4 = r4.overflow
            androidx.compose.foundation.layout.FlowLayoutOverflow$OverflowType r5 = r4.type
            int r5 = r5.ordinal()
            r1 = 1
            if (r5 == 0) goto L38
            if (r5 == r1) goto L38
            r2 = 2
            if (r5 == r2) goto L20
            r2 = 3
            if (r5 != r2) goto L1a
            goto L20
        L1a:
            kotlin.NoWhenBranchMatchedException r4 = new kotlin.NoWhenBranchMatchedException
            r4.<init>()
            throw r4
        L20:
            if (r6 == 0) goto L29
            androidx.compose.ui.layout.Measurable r5 = r4.seeMoreMeasurable
            androidx.collection.IntIntPair r6 = r4.seeMoreSize
            androidx.compose.ui.layout.Placeable r4 = r4.seeMorePlaceable
            goto L36
        L29:
            r5 = -1
            if (r7 < r5) goto L31
            if (r8 < 0) goto L31
            androidx.compose.ui.layout.Measurable r5 = r4.collapseMeasurable
            goto L32
        L31:
            r5 = r0
        L32:
            androidx.collection.IntIntPair r6 = r4.collapseSize
            androidx.compose.ui.layout.Placeable r4 = r4.collapsePlaceable
        L36:
            if (r5 != 0) goto L3a
        L38:
            r8 = r0
            goto L4f
        L3a:
            androidx.compose.foundation.layout.FlowLayoutBuildingBlocks$WrapEllipsisInfo r8 = new androidx.compose.foundation.layout.FlowLayoutBuildingBlocks$WrapEllipsisInfo
            r6.getClass()
            long r2 = r6.packedValue
            r8.<init>()
            r8.ellipsis = r5
            r8.placeable = r4
            r8.ellipsisSize = r2
            r8.placeEllipsisOnLastContentLine = r1
            java.lang.invoke.VarHandle.storeStoreFence()
        L4f:
            if (r8 != 0) goto L52
        L51:
            return r0
        L52:
            if (r7 < 0) goto L65
            if (r10 == 0) goto L66
            long r4 = r8.ellipsisSize
            r6 = 32
            long r4 = r4 >> r6
            int r4 = (int) r4
            int r9 = r9 - r4
            if (r9 < 0) goto L65
            r4 = 2147483647(0x7fffffff, float:NaN)
            if (r10 >= r4) goto L65
            goto L66
        L65:
            r1 = 0
        L66:
            r8.placeEllipsisOnLastContentLine = r1
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.layout.FlowLayoutBuildingBlocks.getWrapEllipsisInfo(androidx.compose.foundation.layout.FlowLayoutBuildingBlocks$WrapInfo, boolean, int, int, int, int):androidx.compose.foundation.layout.FlowLayoutBuildingBlocks$WrapEllipsisInfo");
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0055, code lost:
    
        if ((((int) (r22 >> 32)) - ((int) (r5 >> 32))) < 0) goto L22;
     */
    /* JADX INFO: renamed from: getWrapInfo-OpUlnko, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final androidx.compose.foundation.layout.FlowLayoutBuildingBlocks.WrapInfo m109getWrapInfoOpUlnko(boolean r20, int r21, long r22, androidx.collection.IntIntPair r24, int r25, int r26, int r27, boolean r28, boolean r29) {
        /*
            Method dump skipped, instruction units count: 248
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.layout.FlowLayoutBuildingBlocks.m109getWrapInfoOpUlnko(boolean, int, long, androidx.collection.IntIntPair, int, int, int, boolean, boolean):androidx.compose.foundation.layout.FlowLayoutBuildingBlocks$WrapInfo");
    }
}
