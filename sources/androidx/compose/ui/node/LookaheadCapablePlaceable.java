package androidx.compose.ui.node;

import androidx.collection.MutableScatterMap;
import androidx.collection.MutableScatterSet;
import androidx.compose.ui.internal.InlineClassHelperKt;
import androidx.compose.ui.layout.AlignmentLine;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.layout.LookaheadCapablePlacementScope;
import androidx.compose.ui.layout.MeasureResult;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.layout.Ruler;
import androidx.compose.ui.layout.VerticalAlignmentLine;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.platform.AndroidComposeView;
import androidx.compose.ui.unit.Density;
import androidx.constraintlayout.widget.ConstraintSet;
import com.android.systemui.plugins.DarkIconDispatcher;
import java.lang.invoke.VarHandle;
import java.util.Arrays;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class LookaheadCapablePlaceable extends Placeable implements MotionReferencePlacementDelegate, MeasureScope {
    public static final Function1 onCommitAffectingRuler = new Function1() { // from class: androidx.compose.ui.node.LookaheadCapablePlaceable$Companion$onCommitAffectingRuler$1
        /* JADX WARN: Removed duplicated region for block: B:22:0x005c  */
        @Override // kotlin.jvm.functions.Function1
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invoke(java.lang.Object r15) {
            /*
                r14 = this;
                r1 = r15
                androidx.compose.ui.node.PlaceableResult r1 = (androidx.compose.ui.node.PlaceableResult) r1
                boolean r14 = r1.isValidOwnerScope()
                if (r14 == 0) goto L71
                androidx.compose.ui.node.LookaheadCapablePlaceable r0 = r1.placeable
                boolean r14 = r0.isPlacingForAlignment
                if (r14 == 0) goto L10
                goto L71
            L10:
                androidx.compose.ui.layout.MeasureResult r14 = r1.result
                kotlin.jvm.functions.Function1 r14 = r14.getRulers()
                androidx.collection.MutableScatterMap r15 = r0.rulerReaders
                if (r14 != 0) goto L65
                if (r15 == 0) goto L71
                java.lang.Object[] r14 = r15.values
                long[] r1 = r15.metadata
                int r2 = r1.length
                int r2 = r2 + (-2)
                if (r2 < 0) goto L61
                r3 = 0
                r4 = r3
            L27:
                r5 = r1[r4]
                long r7 = ~r5
                r9 = 7
                long r7 = r7 << r9
                long r7 = r7 & r5
                r9 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
                long r7 = r7 & r9
                int r7 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
                if (r7 == 0) goto L5c
                int r7 = r4 - r2
                int r7 = ~r7
                int r7 = r7 >>> 31
                r8 = 8
                int r7 = 8 - r7
                r9 = r3
            L41:
                if (r9 >= r7) goto L5a
                r10 = 255(0xff, double:1.26E-321)
                long r10 = r10 & r5
                r12 = 128(0x80, double:6.3E-322)
                int r10 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
                if (r10 >= 0) goto L56
                int r10 = r4 << 3
                int r10 = r10 + r9
                r10 = r14[r10]
                androidx.collection.MutableScatterSet r10 = (androidx.collection.MutableScatterSet) r10
                r0.notifyRulerValueChange(r10)
            L56:
                long r5 = r5 >> r8
                int r9 = r9 + 1
                goto L41
            L5a:
                if (r7 != r8) goto L61
            L5c:
                if (r4 == r2) goto L61
                int r4 = r4 + 1
                goto L27
            L61:
                r15.clear()
                goto L71
            L65:
                r2 = 9223372034707292159(0x7fffffff7fffffff, double:NaN)
                r4 = 0
                r0.m591captureRulersOSxE8f4(r1, r2, r4)
                r0.rulersLambda = r14
            L71:
                kotlin.Unit r14 = kotlin.Unit.INSTANCE
                return r14
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.node.LookaheadCapablePlaceable$Companion$onCommitAffectingRuler$1.invoke(java.lang.Object):java.lang.Object");
        }
    };
    public ResettableRulerScope _rulerScope;
    public PlaceableResult cachedRulerPlaceableResult;
    public boolean isPlacedUnderMotionFrameOfReference;
    public boolean isPlacingForAlignment;
    public boolean isShallowPlacing;
    public final LookaheadCapablePlacementScope placementScope;
    public MutableScatterMap rulerReaders;
    public RulerTrackingMap rulerValues;
    public Function1 rulersLambda;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class ResettableRulerScope implements Density {
        public boolean coordinatesAccessed;
        public long positionOnScreen;
        public long size;
        public /* synthetic */ LookaheadCapablePlaceable this$0;

        @Override // androidx.compose.ui.unit.Density
        public final float getDensity() {
            return this.this$0.getDensity();
        }

        @Override // androidx.compose.ui.unit.Density
        public final float getFontScale() {
            return this.this$0.getFontScale();
        }

        public final void provides(Ruler ruler, float f) {
            LookaheadCapablePlaceable lookaheadCapablePlaceable = this.this$0;
            RulerTrackingMap rulerTrackingMap = lookaheadCapablePlaceable.rulerValues;
            if (rulerTrackingMap == null) {
                rulerTrackingMap = new RulerTrackingMap();
                lookaheadCapablePlaceable.rulerValues = rulerTrackingMap;
            }
            int iIndexOf = ArraysKt.indexOf(rulerTrackingMap.rulers, ruler);
            if (iIndexOf >= 0) {
                float[] fArr = rulerTrackingMap.values;
                if (fArr[iIndexOf] != f) {
                    fArr[iIndexOf] = f;
                    rulerTrackingMap.accessFlags[iIndexOf] = 1;
                    return;
                } else {
                    byte[] bArr = rulerTrackingMap.accessFlags;
                    if (bArr[iIndexOf] == 2) {
                        bArr[iIndexOf] = 0;
                        return;
                    }
                    return;
                }
            }
            int i = rulerTrackingMap.size;
            Ruler[] rulerArr = rulerTrackingMap.rulers;
            if (i == rulerArr.length) {
                int i2 = i * 2;
                rulerTrackingMap.rulers = (Ruler[]) Arrays.copyOf(rulerArr, i2);
                rulerTrackingMap.values = Arrays.copyOf(rulerTrackingMap.values, i2);
                rulerTrackingMap.accessFlags = Arrays.copyOf(rulerTrackingMap.accessFlags, i2);
            }
            rulerTrackingMap.rulers[i] = ruler;
            rulerTrackingMap.accessFlags[i] = 3;
            rulerTrackingMap.values[i] = f;
            rulerTrackingMap.size++;
        }
    }

    /* JADX INFO: renamed from: androidx.compose.ui.node.LookaheadCapablePlaceable$layout$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements MeasureResult {
        public /* synthetic */ Map $alignmentLines;
        public /* synthetic */ int $height;
        public /* synthetic */ Function1 $placementBlock;
        public /* synthetic */ Function1 $rulers;
        public /* synthetic */ int $width;
        public /* synthetic */ LookaheadCapablePlaceable this$0;

        @Override // androidx.compose.ui.layout.MeasureResult
        public final Map getAlignmentLines() {
            return this.$alignmentLines;
        }

        @Override // androidx.compose.ui.layout.MeasureResult
        public final int getHeight() {
            return this.$height;
        }

        @Override // androidx.compose.ui.layout.MeasureResult
        public final Function1 getRulers() {
            return this.$rulers;
        }

        @Override // androidx.compose.ui.layout.MeasureResult
        public final int getWidth() {
            return this.$width;
        }

        @Override // androidx.compose.ui.layout.MeasureResult
        public final void placeChildren() {
            this.$placementBlock.invoke(this.this$0.placementScope);
        }
    }

    public LookaheadCapablePlaceable() {
        LookaheadCapablePlacementScope lookaheadCapablePlacementScope = new LookaheadCapablePlacementScope();
        lookaheadCapablePlacementScope.within = this;
        VarHandle.storeStoreFence();
        this.placementScope = lookaheadCapablePlacementScope;
    }

    public static void invalidateAlignmentLinesFromPositionChange(NodeCoordinator nodeCoordinator) {
        LayoutNodeAlignmentLines layoutNodeAlignmentLines;
        NodeCoordinator nodeCoordinator2 = nodeCoordinator.wrapped;
        LayoutNode layoutNode = nodeCoordinator.layoutNode;
        if (!Intrinsics.areEqual(nodeCoordinator2 != null ? nodeCoordinator2.layoutNode : null, layoutNode)) {
            layoutNode.layoutDelegate.measurePassDelegate.alignmentLines.onAlignmentsChanged();
            return;
        }
        AlignmentLinesOwner parentAlignmentLinesOwner = layoutNode.layoutDelegate.measurePassDelegate.getParentAlignmentLinesOwner();
        if (parentAlignmentLinesOwner == null || (layoutNodeAlignmentLines = ((MeasurePassDelegate) parentAlignmentLinesOwner).alignmentLines) == null) {
            return;
        }
        layoutNodeAlignmentLines.onAlignmentsChanged();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0108  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void addRulerReader(androidx.compose.ui.node.LayoutNode r32, androidx.compose.ui.layout.Ruler r33) {
        /*
            Method dump skipped, instruction units count: 394
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.node.LookaheadCapablePlaceable.addRulerReader(androidx.compose.ui.node.LayoutNode, androidx.compose.ui.layout.Ruler):void");
    }

    public abstract int calculateAlignmentLine(AlignmentLine alignmentLine);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: captureRulers-OSxE8f4, reason: not valid java name */
    public final void m591captureRulersOSxE8f4(final PlaceableResult placeableResult, final long j, final long j2) {
        char c;
        long j3;
        long j4;
        long j5;
        LayoutNode layoutNode;
        int i;
        char c2;
        long j6;
        LookaheadCapablePlaceable parent;
        OwnerSnapshotObserver ownerSnapshotObserver;
        MutableScatterMap mutableScatterMap = this.rulerReaders;
        RulerTrackingMap rulerTrackingMap = this.rulerValues;
        if (rulerTrackingMap == null) {
            rulerTrackingMap = new RulerTrackingMap();
            this.rulerValues = rulerTrackingMap;
        }
        RulerTrackingMap rulerTrackingMap2 = rulerTrackingMap;
        Owner owner = getLayoutNode().owner;
        if (owner != null && (ownerSnapshotObserver = ((AndroidComposeView) owner).snapshotObserver) != null) {
            ownerSnapshotObserver.observeReads$ui_release(placeableResult, onCommitAffectingRuler, new Function0() { // from class: androidx.compose.ui.node.LookaheadCapablePlaceable$captureRulers$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    this.this$0.getRulerScope().coordinatesAccessed = false;
                    this.this$0.getRulerScope().positionOnScreen = j;
                    this.this$0.getRulerScope().size = j2;
                    Function1 rulers = placeableResult.result.getRulers();
                    if (rulers != null) {
                        rulers.invoke(this.this$0.getRulerScope());
                    }
                    return Unit.INSTANCE;
                }
            });
        }
        boolean zIsLookingAhead = isLookingAhead();
        MutableScatterSet mutableScatterSet = rulerTrackingMap2.layoutNodes;
        MutableScatterSet mutableScatterSet2 = rulerTrackingMap2.newRulers;
        int i2 = rulerTrackingMap2.size;
        for (int i3 = 0; i3 < i2; i3++) {
            byte b = rulerTrackingMap2.accessFlags[i3];
            if (b == 3) {
                Ruler ruler = rulerTrackingMap2.rulers[i3];
                ruler.getClass();
                mutableScatterSet2.plusAssign(ruler);
            } else if (b != 0 && mutableScatterMap != null) {
                Ruler ruler2 = rulerTrackingMap2.rulers[i3];
                ruler2.getClass();
                MutableScatterSet mutableScatterSet3 = (MutableScatterSet) mutableScatterMap.remove(ruler2);
                if (mutableScatterSet3 != null) {
                    mutableScatterSet.plusAssign(mutableScatterSet3);
                }
            }
        }
        int i4 = rulerTrackingMap2.size;
        int i5 = 0;
        for (int i6 = 0; i6 < i4; i6++) {
            byte[] bArr = rulerTrackingMap2.accessFlags;
            if (bArr[i6] == 2) {
                i5++;
            } else if (i5 > 0) {
                Ruler[] rulerArr = rulerTrackingMap2.rulers;
                rulerArr[i6 - i5] = rulerArr[i6];
            }
            bArr[i6] = 2;
        }
        int i7 = rulerTrackingMap2.size;
        for (int i8 = i7 - i5; i8 < i7; i8++) {
            rulerTrackingMap2.rulers[i8] = null;
        }
        rulerTrackingMap2.size -= i5;
        LookaheadCapablePlaceable parent2 = getParent();
        Object[] objArr = mutableScatterSet2.elements;
        long[] jArr = mutableScatterSet2.metadata;
        int length = jArr.length - 2;
        char c3 = 7;
        long j7 = -9187201950435737472L;
        int i9 = 8;
        if (length >= 0) {
            j4 = 128;
            int i10 = 0;
            while (true) {
                long j8 = jArr[i10];
                j5 = 255;
                if ((((~j8) << c3) & j8 & j7) != j7) {
                    int i11 = 8 - ((~(i10 - length)) >>> 31);
                    int i12 = 0;
                    while (i12 < i11) {
                        if ((j8 & 255) < 128) {
                            c2 = c3;
                            Ruler ruler3 = (Ruler) objArr[(i10 << 3) + i12];
                            j6 = j7;
                            LookaheadCapablePlaceable lookaheadCapablePlaceable = parent2 == null ? this : parent2;
                            i = i9;
                            LookaheadCapablePlaceable lookaheadCapablePlaceable2 = lookaheadCapablePlaceable;
                            while (true) {
                                RulerTrackingMap rulerTrackingMap3 = lookaheadCapablePlaceable2.rulerValues;
                                if ((rulerTrackingMap3 != null && ArraysKt.indexOf(rulerTrackingMap3.rulers, ruler3) >= 0) || (parent = lookaheadCapablePlaceable2.getParent()) == null) {
                                    break;
                                } else {
                                    lookaheadCapablePlaceable2 = parent;
                                }
                            }
                            MutableScatterMap mutableScatterMap2 = lookaheadCapablePlaceable2.rulerReaders;
                            MutableScatterSet mutableScatterSet4 = mutableScatterMap2 != null ? (MutableScatterSet) mutableScatterMap2.remove(ruler3) : null;
                            if (mutableScatterSet4 != null) {
                                lookaheadCapablePlaceable.notifyRulerValueChange(mutableScatterSet4);
                            }
                        } else {
                            i = i9;
                            c2 = c3;
                            j6 = j7;
                        }
                        j8 >>= i;
                        i12++;
                        c3 = c2;
                        j7 = j6;
                        i9 = i;
                    }
                    c = c3;
                    j3 = j7;
                    if (i11 != i9) {
                        break;
                    }
                } else {
                    c = c3;
                    j3 = j7;
                }
                if (i10 == length) {
                    break;
                }
                i10++;
                c3 = c;
                j7 = j3;
                i9 = 8;
            }
        } else {
            c = 7;
            j3 = -9187201950435737472L;
            j4 = 128;
            j5 = 255;
        }
        mutableScatterSet2.clear();
        Object[] objArr2 = mutableScatterSet.elements;
        long[] jArr2 = mutableScatterSet.metadata;
        int length2 = jArr2.length - 2;
        if (length2 >= 0) {
            int i13 = 0;
            while (true) {
                long j9 = jArr2[i13];
                if ((((~j9) << c) & j9 & j3) != j3) {
                    int i14 = 8 - ((~(i13 - length2)) >>> 31);
                    for (int i15 = 0; i15 < i14; i15++) {
                        if ((j9 & j5) < j4 && (layoutNode = (LayoutNode) ((WeakReference) objArr2[(i13 << 3) + i15]).get()) != null) {
                            if (zIsLookingAhead) {
                                layoutNode.requestLookaheadRelayout$ui_release(false);
                            } else {
                                layoutNode.requestRelayout$ui_release(false);
                            }
                        }
                        j9 >>= 8;
                    }
                    if (i14 != 8) {
                        break;
                    }
                }
                if (i13 == length2) {
                    break;
                } else {
                    i13++;
                }
            }
        }
        mutableScatterSet.clear();
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0050  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void captureRulersIfNeeded$ui_release(androidx.compose.ui.layout.MeasureResult r15) {
        /*
            r14 = this;
            androidx.collection.MutableScatterMap r0 = r14.rulerReaders
            boolean r1 = r14.isPlacingForAlignment
            if (r1 == 0) goto L8
            goto Lc4
        L8:
            kotlin.jvm.functions.Function1 r1 = r15.getRulers()
            r2 = 0
            if (r1 != 0) goto L59
            if (r0 == 0) goto Lc4
            java.lang.Object[] r15 = r0.values
            long[] r1 = r0.metadata
            int r3 = r1.length
            int r3 = r3 + (-2)
            if (r3 < 0) goto L55
            r4 = r2
        L1b:
            r5 = r1[r4]
            long r7 = ~r5
            r9 = 7
            long r7 = r7 << r9
            long r7 = r7 & r5
            r9 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r7 = r7 & r9
            int r7 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r7 == 0) goto L50
            int r7 = r4 - r3
            int r7 = ~r7
            int r7 = r7 >>> 31
            r8 = 8
            int r7 = 8 - r7
            r9 = r2
        L35:
            if (r9 >= r7) goto L4e
            r10 = 255(0xff, double:1.26E-321)
            long r10 = r10 & r5
            r12 = 128(0x80, double:6.3E-322)
            int r10 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r10 >= 0) goto L4a
            int r10 = r4 << 3
            int r10 = r10 + r9
            r10 = r15[r10]
            androidx.collection.MutableScatterSet r10 = (androidx.collection.MutableScatterSet) r10
            r14.notifyRulerValueChange(r10)
        L4a:
            long r5 = r5 >> r8
            int r9 = r9 + 1
            goto L35
        L4e:
            if (r7 != r8) goto L55
        L50:
            if (r4 == r3) goto L55
            int r4 = r4 + 1
            goto L1b
        L55:
            r0.clear()
            return
        L59:
            kotlin.jvm.functions.Function1 r0 = r14.rulersLambda
            r3 = 1
            if (r0 == r1) goto L60
            r0 = r3
            goto L61
        L60:
            r0 = r2
        L61:
            r4 = 0
            if (r0 != 0) goto L9a
            androidx.compose.ui.node.LookaheadCapablePlaceable$ResettableRulerScope r1 = r14.getRulerScope()
            boolean r1 = r1.coordinatesAccessed
            if (r1 == 0) goto L9a
            androidx.compose.ui.layout.LayoutCoordinates r0 = r14.getCoordinates()
            long r4 = r0.mo555localToScreenMKHz9U(r4)
            long r4 = androidx.compose.ui.unit.IntOffsetKt.m755roundk4lQ0M(r4)
            long r0 = r0.mo551getSizeYbymL2g()
            androidx.compose.ui.node.LookaheadCapablePlaceable$ResettableRulerScope r6 = r14.getRulerScope()
            long r6 = r6.positionOnScreen
            boolean r6 = androidx.compose.ui.unit.IntOffset.m750equalsimpl0(r4, r6)
            if (r6 == 0) goto L95
            androidx.compose.ui.node.LookaheadCapablePlaceable$ResettableRulerScope r6 = r14.getRulerScope()
            long r6 = r6.size
            boolean r6 = androidx.compose.ui.unit.IntSize.m762equalsimpl0(r0, r6)
            if (r6 != 0) goto L96
        L95:
            r2 = r3
        L96:
            r3 = r4
            r5 = r0
            r0 = r2
            goto La1
        L9a:
            r1 = 9223372034707292159(0x7fffffff7fffffff, double:NaN)
            r5 = r4
            r3 = r1
        La1:
            if (r0 == 0) goto Lc4
            androidx.compose.ui.node.PlaceableResult r0 = r14.cachedRulerPlaceableResult
            if (r0 == 0) goto Lac
            r0.result = r15
        La9:
            r1 = r14
            r2 = r0
            goto Lbb
        Lac:
            androidx.compose.ui.node.PlaceableResult r0 = new androidx.compose.ui.node.PlaceableResult
            r0.<init>()
            r0.result = r15
            r0.placeable = r14
            java.lang.invoke.VarHandle.storeStoreFence()
            r14.cachedRulerPlaceableResult = r0
            goto La9
        Lbb:
            r1.m591captureRulersOSxE8f4(r2, r3, r5)
            kotlin.jvm.functions.Function1 r14 = r15.getRulers()
            r1.rulersLambda = r14
        Lc4:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.node.LookaheadCapablePlaceable.captureRulersIfNeeded$ui_release(androidx.compose.ui.layout.MeasureResult):void");
    }

    @Override // androidx.compose.ui.layout.Placeable
    public final int get(AlignmentLine alignmentLine) {
        int iCalculateAlignmentLine;
        if (getHasMeasureResult() && (iCalculateAlignmentLine = calculateAlignmentLine(alignmentLine)) != Integer.MIN_VALUE) {
            return iCalculateAlignmentLine + ((int) (alignmentLine instanceof VerticalAlignmentLine ? this.apparentToRealOffset >> 32 : this.apparentToRealOffset & 4294967295L));
        }
        return ConstraintSet.Layout.UNSET_GONE_MARGIN;
    }

    public abstract LookaheadCapablePlaceable getChild();

    public abstract LayoutCoordinates getCoordinates();

    public abstract boolean getHasMeasureResult();

    public abstract LayoutNode getLayoutNode();

    public abstract MeasureResult getMeasureResult$ui_release();

    public abstract LookaheadCapablePlaceable getParent();

    /* JADX INFO: renamed from: getPosition-nOcc-ac, reason: not valid java name */
    public abstract long mo592getPositionnOccac();

    public final ResettableRulerScope getRulerScope() {
        ResettableRulerScope resettableRulerScope = this._rulerScope;
        if (resettableRulerScope != null) {
            return resettableRulerScope;
        }
        ResettableRulerScope resettableRulerScope2 = new ResettableRulerScope();
        resettableRulerScope2.this$0 = this;
        resettableRulerScope2.positionOnScreen = 9223372034707292159L;
        resettableRulerScope2.size = 0L;
        VarHandle.storeStoreFence();
        this._rulerScope = resettableRulerScope2;
        return resettableRulerScope2;
    }

    @Override // androidx.compose.ui.layout.IntrinsicMeasureScope
    public boolean isLookingAhead() {
        return false;
    }

    @Override // androidx.compose.ui.layout.MeasureScope
    public final MeasureResult layout(int i, int i2, Map map, Function1 function1, Function1 function12) {
        if (!((i & DarkIconDispatcher.DEFAULT_INVERSE_ICON_TINT) == 0 && ((-16777216) & i2) == 0)) {
            InlineClassHelperKt.throwIllegalStateException("Size(" + i + " x " + i2 + ") is out of range. Each dimension must be between 0 and 16777215.");
        }
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$width = i;
        anonymousClass1.$height = i2;
        anonymousClass1.$alignmentLines = map;
        anonymousClass1.$rulers = function1;
        anonymousClass1.$placementBlock = function12;
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        return anonymousClass1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void notifyRulerValueChange(MutableScatterSet mutableScatterSet) {
        LayoutNode layoutNode;
        Object[] objArr = mutableScatterSet.elements;
        long[] jArr = mutableScatterSet.metadata;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i = 0;
        while (true) {
            long j = jArr[i];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i2 = 8 - ((~(i - length)) >>> 31);
                for (int i3 = 0; i3 < i2; i3++) {
                    if ((255 & j) < 128 && (layoutNode = (LayoutNode) ((WeakReference) objArr[(i << 3) + i3]).get()) != null) {
                        if (isLookingAhead()) {
                            layoutNode.requestLookaheadRelayout$ui_release(false);
                        } else {
                            layoutNode.requestRelayout$ui_release(false);
                        }
                    }
                    j >>= 8;
                }
                if (i2 != 8) {
                    return;
                }
            }
            if (i == length) {
                return;
            } else {
                i++;
            }
        }
    }

    public abstract void replace$ui_release();

    @Override // androidx.compose.ui.node.MotionReferencePlacementDelegate
    public final void updatePlacedUnderMotionFrameOfReference(boolean z) {
        LookaheadCapablePlaceable parent = getParent();
        LayoutNode layoutNode = parent != null ? parent.getLayoutNode() : null;
        if (Intrinsics.areEqual(layoutNode, getLayoutNode())) {
            this.isPlacedUnderMotionFrameOfReference = z;
            return;
        }
        if ((layoutNode != null ? layoutNode.layoutDelegate.layoutState : null) != LayoutNode.LayoutState.LayingOut) {
            if ((layoutNode != null ? layoutNode.layoutDelegate.layoutState : null) != LayoutNode.LayoutState.LookaheadLayingOut) {
                return;
            }
        }
        this.isPlacedUnderMotionFrameOfReference = z;
    }
}
