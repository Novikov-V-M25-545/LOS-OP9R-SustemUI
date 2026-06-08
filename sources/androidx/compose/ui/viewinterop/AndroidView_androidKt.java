package androidx.compose.ui.viewinterop;

import android.content.Context;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewParent;
import android.view.WindowInsets;
import androidx.compose.animation.AnimatedContentKt$$ExternalSyntheticOutline0;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionContext;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.saveable.SaveableStateRegistry;
import androidx.compose.runtime.saveable.SaveableStateRegistryImpl;
import androidx.compose.runtime.saveable.SaveableStateRegistryKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.contentcapture.AndroidContentCaptureManager$$ExternalSyntheticOutline0;
import androidx.compose.ui.draw.DrawModifierKt;
import androidx.compose.ui.graphics.AndroidCanvas;
import androidx.compose.ui.graphics.AndroidCanvas_androidKt;
import androidx.compose.ui.graphics.Canvas;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.input.nestedscroll.NestedScrollDispatcher;
import androidx.compose.ui.input.nestedscroll.NestedScrollModifierKt;
import androidx.compose.ui.input.pointer.PointerInteropFilter_androidKt;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.layout.LayoutCoordinatesKt;
import androidx.compose.ui.layout.OnGloballyPositionedModifierKt;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.node.InnerNodeCoordinator;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.node.Owner;
import androidx.compose.ui.platform.AndroidComposeView;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.WindowRecomposer_androidKt;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.DensityKt;
import androidx.compose.ui.unit.IntOffsetKt;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.core.graphics.Insets;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.NestedScrollingParentHelper;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsAnimationCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.lifecycle.LifecycleOwner;
import androidx.savedstate.SavedStateRegistryOwner;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import java.util.List;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import lineageos.hardware.LineageHardwareManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class AndroidView_androidKt {
    public static final Function1 NoOpUpdate = new Function1() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$NoOpUpdate$1
        @Override // kotlin.jvm.functions.Function1
        public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return Unit.INSTANCE;
        }
    };

    public static final void AndroidView(Function1 function1, Modifier modifier, Function1 function12, Composer composer, final int i, final int i2) {
        int i3;
        Function1 function13;
        final Function1 function14;
        final Modifier modifier2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1783766393);
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changedInstance(function1) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i4 = i2 & 2;
        if (i4 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changed(modifier) ? 32 : 16;
        }
        int i5 = i2 & 4;
        if (i5 != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(function12) ? LineageHardwareManager.FEATURE_SUNLIGHT_ENHANCEMENT : 128;
        }
        if (composerStartRestartGroup.shouldExecute((i3 & 147) != 146, i3 & 1)) {
            if (i4 != 0) {
                modifier = Modifier.Companion;
            }
            Modifier modifier3 = modifier;
            Function1 function15 = NoOpUpdate;
            Function1 function16 = i5 != 0 ? function15 : function12;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("androidx.compose.ui.viewinterop.AndroidView (AndroidView.android.kt:104)");
            }
            function13 = function1;
            AndroidView(function13, modifier3, null, function15, function16, composerStartRestartGroup, (i3 & 14) | 3072 | (i3 & 112) | (57344 & (i3 << 6)), 4);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier2 = modifier3;
            function14 = function16;
        } else {
            function13 = function1;
            composerStartRestartGroup.skipToGroupEnd();
            function14 = function12;
            modifier2 = modifier;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            final Function1 function17 = function13;
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt.AndroidView.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Number) obj2).intValue();
                    AndroidView_androidKt.AndroidView(function17, modifier2, function14, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                    return Unit.INSTANCE;
                }
            });
        }
    }

    public static final ViewFactoryHolder access$requireViewFactoryHolder(LayoutNode layoutNode) {
        ViewFactoryHolder viewFactoryHolder = layoutNode.interopViewFactoryHolder;
        if (viewFactoryHolder != null) {
            return viewFactoryHolder;
        }
        throw AndroidContentCaptureManager$$ExternalSyntheticOutline0.m("Required value was null.");
    }

    public static final Function0 createAndroidViewNodeFactory(final Function1 function1, Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart("androidx.compose.ui.viewinterop.createAndroidViewNodeFactory (AndroidView.android.kt:252)");
        }
        final int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
        final Context context = (Context) composer.consume(AndroidCompositionLocals_androidKt.LocalContext);
        final CompositionContext compositionContextRememberCompositionContext = ComposablesKt.rememberCompositionContext(composer);
        final SaveableStateRegistry saveableStateRegistry = (SaveableStateRegistry) composer.consume(SaveableStateRegistryKt.LocalSaveableStateRegistry);
        final View view = (View) composer.consume(AndroidCompositionLocals_androidKt.LocalView);
        boolean zChangedInstance = composer.changedInstance(context) | ((((i & 14) ^ 6) > 4 && composer.changed(function1)) || (i & 6) == 4) | composer.changedInstance(compositionContextRememberCompositionContext) | composer.changedInstance(saveableStateRegistry) | composer.changed(iHashCode) | composer.changedInstance(view);
        Object objRememberedValue = composer.rememberedValue();
        if (zChangedInstance || objRememberedValue == Composer.Companion.getEmpty()) {
            Object obj = new Function0() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$createAndroidViewNodeFactory$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Context context2 = context;
                    Function1 function12 = function1;
                    CompositionContext compositionContext = compositionContextRememberCompositionContext;
                    SaveableStateRegistry saveableStateRegistry2 = saveableStateRegistry;
                    int i2 = iHashCode;
                    Owner owner = (Owner) view;
                    View view2 = (View) function12.invoke(context2);
                    NestedScrollDispatcher nestedScrollDispatcher = new NestedScrollDispatcher();
                    final ViewFactoryHolder viewFactoryHolder = new ViewFactoryHolder(context2);
                    viewFactoryHolder.dispatcher = nestedScrollDispatcher;
                    viewFactoryHolder.view = view2;
                    viewFactoryHolder.owner = owner;
                    if (compositionContext != null) {
                        Map map = WindowRecomposer_androidKt.animationScale;
                        viewFactoryHolder.setTag(R.id.androidx_compose_ui_view_composition_context, compositionContext);
                    }
                    viewFactoryHolder.setSaveFromParentEnabled(false);
                    viewFactoryHolder.addView(view2);
                    ViewCompat.setWindowInsetsAnimationCallback(viewFactoryHolder, new WindowInsetsAnimationCompat.Callback() { // from class: androidx.compose.ui.viewinterop.AndroidViewHolder.2
                        public AnonymousClass2() {
                            super(1);
                        }

                        @Override // androidx.core.view.WindowInsetsAnimationCompat.Callback
                        public final WindowInsetsCompat onProgress(WindowInsetsCompat windowInsetsCompat, List list) {
                            return viewFactoryHolder.insetToLayoutPosition(windowInsetsCompat);
                        }

                        @Override // androidx.core.view.WindowInsetsAnimationCompat.Callback
                        public final WindowInsetsAnimationCompat.BoundsCompat onStart(WindowInsetsAnimationCompat windowInsetsAnimationCompat, WindowInsetsAnimationCompat.BoundsCompat boundsCompat) {
                            InnerNodeCoordinator innerNodeCoordinator = viewFactoryHolder.layoutNode.nodes.innerCoordinator;
                            if (innerNodeCoordinator.tail.isAttached) {
                                long jM755roundk4lQ0M = IntOffsetKt.m755roundk4lQ0M(innerNodeCoordinator.mo554localToRootMKHz9U(0L));
                                int i3 = (int) (jM755roundk4lQ0M >> 32);
                                if (i3 < 0) {
                                    i3 = 0;
                                }
                                int i4 = (int) (jM755roundk4lQ0M & 4294967295L);
                                if (i4 < 0) {
                                    i4 = 0;
                                }
                                long jMo551getSizeYbymL2g = LayoutCoordinatesKt.findRootCoordinates(innerNodeCoordinator).mo551getSizeYbymL2g();
                                int i5 = (int) (jMo551getSizeYbymL2g >> 32);
                                int i6 = (int) (jMo551getSizeYbymL2g & 4294967295L);
                                long j = innerNodeCoordinator.measuredSize;
                                long jM755roundk4lQ0M2 = IntOffsetKt.m755roundk4lQ0M(innerNodeCoordinator.mo554localToRootMKHz9U((((long) Float.floatToRawIntBits((int) (j >> 32))) << 32) | (((long) Float.floatToRawIntBits((int) (j & 4294967295L))) & 4294967295L)));
                                int i7 = i5 - ((int) (jM755roundk4lQ0M2 >> 32));
                                if (i7 < 0) {
                                    i7 = 0;
                                }
                                int i8 = i6 - ((int) (jM755roundk4lQ0M2 & 4294967295L));
                                int i9 = i8 >= 0 ? i8 : 0;
                                if (i3 != 0 || i4 != 0 || i7 != 0 || i9 != 0) {
                                    Insets insetsInset = AndroidViewHolder.inset(boundsCompat.mLowerBound, i3, i4, i7, i9);
                                    Insets insetsInset2 = AndroidViewHolder.inset(boundsCompat.mUpperBound, i3, i4, i7, i9);
                                    WindowInsetsAnimationCompat.BoundsCompat boundsCompat2 = new WindowInsetsAnimationCompat.BoundsCompat();
                                    boundsCompat2.mLowerBound = insetsInset;
                                    boundsCompat2.mUpperBound = insetsInset2;
                                    return boundsCompat2;
                                }
                            }
                            return boundsCompat;
                        }
                    });
                    ViewCompat.Api21Impl.setOnApplyWindowInsetsListener(viewFactoryHolder, viewFactoryHolder);
                    viewFactoryHolder.update = new Function0() { // from class: androidx.compose.ui.viewinterop.AndroidViewHolder$update$1
                        @Override // kotlin.jvm.functions.Function0
                        public final /* bridge */ /* synthetic */ Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    viewFactoryHolder.reset = new Function0() { // from class: androidx.compose.ui.viewinterop.AndroidViewHolder$reset$1
                        @Override // kotlin.jvm.functions.Function0
                        public final /* bridge */ /* synthetic */ Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    viewFactoryHolder.release = new Function0() { // from class: androidx.compose.ui.viewinterop.AndroidViewHolder$release$1
                        @Override // kotlin.jvm.functions.Function0
                        public final /* bridge */ /* synthetic */ Object invoke() {
                            return Unit.INSTANCE;
                        }
                    };
                    Modifier.Companion companion = Modifier.Companion;
                    viewFactoryHolder.modifier = companion;
                    viewFactoryHolder.density = DensityKt.Density(1.0f, 1.0f);
                    viewFactoryHolder.position = new int[2];
                    viewFactoryHolder.size = 0L;
                    viewFactoryHolder.runUpdate = new AndroidViewHolder$runUpdate$1(viewFactoryHolder);
                    viewFactoryHolder.runInvalidate = new Function0() { // from class: androidx.compose.ui.viewinterop.AndroidViewHolder$runInvalidate$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            viewFactoryHolder.layoutNode.invalidateLayer$ui_release();
                            return Unit.INSTANCE;
                        }
                    };
                    viewFactoryHolder.location = new int[2];
                    viewFactoryHolder.lastWidthMeasureSpec = ConstraintSet.Layout.UNSET_GONE_MARGIN;
                    viewFactoryHolder.lastHeightMeasureSpec = ConstraintSet.Layout.UNSET_GONE_MARGIN;
                    viewFactoryHolder.nestedScrollingParentHelper = new NestedScrollingParentHelper();
                    final LayoutNode layoutNode = new LayoutNode(3);
                    layoutNode.interopViewFactoryHolder = viewFactoryHolder;
                    Modifier modifierOnGloballyPositioned = OnGloballyPositionedModifierKt.onGloballyPositioned(DrawModifierKt.drawBehind(PointerInteropFilter_androidKt.pointerInteropFilter(SemanticsModifierKt.semantics(NestedScrollModifierKt.nestedScroll(companion, AndroidViewHolder_androidKt.NoOpScrollConnection, nestedScrollDispatcher), true, new Function1() { // from class: androidx.compose.ui.viewinterop.AndroidViewHolder$layoutNode$1$coreModifier$1
                        @Override // kotlin.jvm.functions.Function1
                        public final /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                            return Unit.INSTANCE;
                        }
                    }), viewFactoryHolder), new Function1() { // from class: androidx.compose.ui.viewinterop.AndroidViewHolder$layoutNode$1$coreModifier$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            AndroidViewHolder androidViewHolder = viewFactoryHolder;
                            LayoutNode layoutNode2 = layoutNode;
                            AndroidViewHolder androidViewHolder2 = viewFactoryHolder;
                            Canvas canvas = ((DrawScope) obj2).getDrawContext().getCanvas();
                            if (androidViewHolder.view.getVisibility() != 8) {
                                androidViewHolder.isDrawing = true;
                                Owner owner2 = layoutNode2.owner;
                                AndroidComposeView androidComposeView = owner2 instanceof AndroidComposeView ? (AndroidComposeView) owner2 : null;
                                if (androidComposeView != null) {
                                    android.graphics.Canvas canvas2 = AndroidCanvas_androidKt.EmptyCanvas;
                                    android.graphics.Canvas canvas3 = ((AndroidCanvas) canvas).internalCanvas;
                                    androidComposeView.getAndroidViewsHandler$ui_release();
                                    androidViewHolder2.draw(canvas3);
                                }
                                androidViewHolder.isDrawing = false;
                            }
                            return Unit.INSTANCE;
                        }
                    }), new Function1() { // from class: androidx.compose.ui.viewinterop.AndroidViewHolder$layoutNode$1$coreModifier$3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            WindowInsets windowInsets;
                            AndroidViewHolder_androidKt.access$layoutAccordingTo(viewFactoryHolder, layoutNode);
                            AndroidViewHolder androidViewHolder = viewFactoryHolder;
                            ((AndroidComposeView) androidViewHolder.owner).isPendingInteropViewLayoutChangeDispatch = true;
                            int[] iArr = androidViewHolder.position;
                            int i3 = iArr[0];
                            int i4 = iArr[1];
                            androidViewHolder.view.getLocationOnScreen(iArr);
                            AndroidViewHolder androidViewHolder2 = viewFactoryHolder;
                            long j = androidViewHolder2.size;
                            androidViewHolder2.size = ((LayoutCoordinates) obj2).mo551getSizeYbymL2g();
                            AndroidViewHolder androidViewHolder3 = viewFactoryHolder;
                            WindowInsetsCompat windowInsetsCompat = androidViewHolder3.insets;
                            if (windowInsetsCompat != null) {
                                int[] iArr2 = androidViewHolder3.position;
                                if ((i3 != iArr2[0] || i4 != iArr2[1] || !IntSize.m762equalsimpl0(j, androidViewHolder3.size)) && (windowInsets = viewFactoryHolder.insetToLayoutPosition(windowInsetsCompat).toWindowInsets()) != null) {
                                    viewFactoryHolder.view.dispatchApplyWindowInsets(windowInsets);
                                }
                            }
                            return Unit.INSTANCE;
                        }
                    });
                    AndroidViewHolder$layoutNode$1$coreModifier$4 androidViewHolder$layoutNode$1$coreModifier$4 = new AndroidViewHolder$layoutNode$1$coreModifier$4(viewFactoryHolder);
                    BringIntoViewElement bringIntoViewElement = new BringIntoViewElement();
                    bringIntoViewElement.onRequesterReady = androidViewHolder$layoutNode$1$coreModifier$4;
                    VarHandle.storeStoreFence();
                    Modifier modifierThen = modifierOnGloballyPositioned.then(bringIntoViewElement);
                    layoutNode.setModifier(viewFactoryHolder.modifier.then(modifierThen));
                    viewFactoryHolder.onModifierChanged = new AndroidViewHolder$layoutNode$1$1(layoutNode, modifierThen);
                    layoutNode.setDensity$1(viewFactoryHolder.density);
                    viewFactoryHolder.onDensityChanged = new AndroidViewHolder$layoutNode$1$2(layoutNode);
                    layoutNode.onAttach = new Function1() { // from class: androidx.compose.ui.viewinterop.AndroidViewHolder$layoutNode$1$3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            Owner owner2 = (Owner) obj2;
                            final AndroidComposeView androidComposeView = owner2 instanceof AndroidComposeView ? (AndroidComposeView) owner2 : null;
                            if (androidComposeView != null) {
                                AndroidViewHolder androidViewHolder = viewFactoryHolder;
                                final LayoutNode layoutNode2 = layoutNode;
                                androidComposeView.getAndroidViewsHandler$ui_release().holderToLayoutNode.put(androidViewHolder, layoutNode2);
                                androidComposeView.getAndroidViewsHandler$ui_release().addView(androidViewHolder);
                                androidComposeView.getAndroidViewsHandler$ui_release().layoutNodeToHolder.put(layoutNode2, androidViewHolder);
                                androidViewHolder.setImportantForAccessibility(1);
                                ViewCompat.setAccessibilityDelegate(androidViewHolder, new AccessibilityDelegateCompat() { // from class: androidx.compose.ui.platform.AndroidComposeView$addAndroidView$1
                                    /* JADX WARN: Removed duplicated region for block: B:19:0x004a  */
                                    @Override // androidx.core.view.AccessibilityDelegateCompat
                                    /*
                                        Code decompiled incorrectly, please refer to instructions dump.
                                        To view partially-correct code enable 'Show inconsistent code' option in preferences
                                    */
                                    public final void onInitializeAccessibilityNodeInfo(android.view.View r6, androidx.core.view.accessibility.AccessibilityNodeInfoCompat r7) {
                                        /*
                                            r5 = this;
                                            android.view.View$AccessibilityDelegate r0 = r5.mOriginalDelegate
                                            android.view.accessibility.AccessibilityNodeInfo r1 = r7.mInfo
                                            r0.onInitializeAccessibilityNodeInfo(r6, r1)
                                            androidx.compose.ui.platform.AndroidComposeView r6 = r1
                                            androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat r0 = r6.composeAccessibilityDelegate
                                            boolean r0 = r0.isEnabled$ui_release()
                                            if (r0 == 0) goto L17
                                            r0 = 0
                                            android.view.accessibility.AccessibilityNodeInfo r1 = r7.mInfo
                                            r1.setVisibleToUser(r0)
                                        L17:
                                            androidx.compose.ui.node.LayoutNode r0 = r2
                                            androidx.compose.ui.node.LayoutNode r1 = r0.getParent$ui_release()
                                        L1d:
                                            r2 = 0
                                            if (r1 == 0) goto L30
                                            androidx.compose.ui.node.NodeChain r3 = r1.nodes
                                            r4 = 8
                                            boolean r3 = r3.m606hasH91voCI$ui_release(r4)
                                            if (r3 == 0) goto L2b
                                            goto L31
                                        L2b:
                                            androidx.compose.ui.node.LayoutNode r1 = r1.getParent$ui_release()
                                            goto L1d
                                        L30:
                                            r1 = r2
                                        L31:
                                            if (r1 == 0) goto L39
                                            int r1 = r1.semanticsId
                                            java.lang.Integer r2 = java.lang.Integer.valueOf(r1)
                                        L39:
                                            r1 = -1
                                            if (r2 == 0) goto L4a
                                            androidx.compose.ui.semantics.SemanticsOwner r3 = r6.semanticsOwner
                                            androidx.compose.ui.semantics.SemanticsNode r3 = r3.getUnmergedRootSemanticsNode()
                                            int r3 = r3.id
                                            int r4 = r2.intValue()
                                            if (r4 != r3) goto L4e
                                        L4a:
                                            java.lang.Integer r2 = java.lang.Integer.valueOf(r1)
                                        L4e:
                                            int r2 = r2.intValue()
                                            r7.mParentVirtualDescendantId = r2
                                            android.view.accessibility.AccessibilityNodeInfo r3 = r7.mInfo
                                            androidx.compose.ui.platform.AndroidComposeView r5 = r3
                                            r3.setParent(r5, r2)
                                            int r0 = r0.semanticsId
                                            androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat r2 = r6.composeAccessibilityDelegate
                                            androidx.collection.MutableIntIntMap r2 = r2.idToBeforeMap
                                            int r2 = r2.getOrDefault(r0)
                                            if (r2 == r1) goto L85
                                            androidx.compose.ui.platform.AndroidViewsHandler r3 = r6.getAndroidViewsHandler$ui_release()
                                            androidx.compose.ui.viewinterop.AndroidViewHolder r3 = androidx.compose.ui.platform.SemanticsUtils_androidKt.semanticsIdToView(r3, r2)
                                            if (r3 == 0) goto L77
                                            android.view.accessibility.AccessibilityNodeInfo r2 = r7.mInfo
                                            r2.setTraversalBefore(r3)
                                            goto L7c
                                        L77:
                                            android.view.accessibility.AccessibilityNodeInfo r3 = r7.mInfo
                                            r3.setTraversalBefore(r5, r2)
                                        L7c:
                                            android.view.accessibility.AccessibilityNodeInfo r2 = r7.mInfo
                                            androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat r3 = r6.composeAccessibilityDelegate
                                            java.lang.String r3 = r3.ExtraDataTestTraversalBeforeVal
                                            androidx.compose.ui.platform.AndroidComposeView.access$addExtraDataToAccessibilityNodeInfoHelper(r6, r0, r2, r3)
                                        L85:
                                            androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat r2 = r6.composeAccessibilityDelegate
                                            androidx.collection.MutableIntIntMap r2 = r2.idToAfterMap
                                            int r2 = r2.getOrDefault(r0)
                                            if (r2 == r1) goto Lad
                                            androidx.compose.ui.platform.AndroidViewsHandler r1 = r6.getAndroidViewsHandler$ui_release()
                                            androidx.compose.ui.viewinterop.AndroidViewHolder r1 = androidx.compose.ui.platform.SemanticsUtils_androidKt.semanticsIdToView(r1, r2)
                                            if (r1 == 0) goto L9f
                                            android.view.accessibility.AccessibilityNodeInfo r5 = r7.mInfo
                                            r5.setTraversalAfter(r1)
                                            goto La4
                                        L9f:
                                            android.view.accessibility.AccessibilityNodeInfo r1 = r7.mInfo
                                            r1.setTraversalAfter(r5, r2)
                                        La4:
                                            android.view.accessibility.AccessibilityNodeInfo r5 = r7.mInfo
                                            androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat r7 = r6.composeAccessibilityDelegate
                                            java.lang.String r7 = r7.ExtraDataTestTraversalAfterVal
                                            androidx.compose.ui.platform.AndroidComposeView.access$addExtraDataToAccessibilityNodeInfoHelper(r6, r0, r5, r7)
                                        Lad:
                                            return
                                        */
                                        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.platform.AndroidComposeView$addAndroidView$1.onInitializeAccessibilityNodeInfo(android.view.View, androidx.core.view.accessibility.AccessibilityNodeInfoCompat):void");
                                    }
                                });
                            }
                            ViewParent parent = viewFactoryHolder.view.getParent();
                            AndroidViewHolder androidViewHolder2 = viewFactoryHolder;
                            if (parent != androidViewHolder2) {
                                androidViewHolder2.addView(androidViewHolder2.view);
                            }
                            return Unit.INSTANCE;
                        }
                    };
                    layoutNode.onDetach = new Function1() { // from class: androidx.compose.ui.viewinterop.AndroidViewHolder$layoutNode$1$4
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            Owner owner2 = (Owner) obj2;
                            AndroidComposeView androidComposeView = owner2 instanceof AndroidComposeView ? (AndroidComposeView) owner2 : null;
                            if (androidComposeView != null) {
                                AndroidViewHolder androidViewHolder = viewFactoryHolder;
                                androidComposeView.getAndroidViewsHandler$ui_release().removeViewInLayout(androidViewHolder);
                                TypeIntrinsics.asMutableMap(androidComposeView.getAndroidViewsHandler$ui_release().layoutNodeToHolder).remove(androidComposeView.getAndroidViewsHandler$ui_release().holderToLayoutNode.remove(androidViewHolder));
                                androidViewHolder.setImportantForAccessibility(0);
                            }
                            viewFactoryHolder.removeAllViewsInLayout();
                            return Unit.INSTANCE;
                        }
                    };
                    AndroidViewHolder$layoutNode$1$5 androidViewHolder$layoutNode$1$5 = new AndroidViewHolder$layoutNode$1$5();
                    androidViewHolder$layoutNode$1$5.$this_run = viewFactoryHolder;
                    androidViewHolder$layoutNode$1$5.$layoutNode = layoutNode;
                    VarHandle.storeStoreFence();
                    layoutNode.setMeasurePolicy(androidViewHolder$layoutNode$1$5);
                    viewFactoryHolder.layoutNode = layoutNode;
                    viewFactoryHolder.typedView = view2;
                    viewFactoryHolder.setClipChildren(false);
                    String strValueOf = String.valueOf(i2);
                    Object objConsumeRestored = saveableStateRegistry2 != null ? saveableStateRegistry2.consumeRestored(strValueOf) : null;
                    SparseArray<Parcelable> sparseArray = objConsumeRestored instanceof SparseArray ? (SparseArray) objConsumeRestored : null;
                    if (sparseArray != null) {
                        view2.restoreHierarchyState(sparseArray);
                    }
                    if (saveableStateRegistry2 != null) {
                        SaveableStateRegistryImpl.AnonymousClass3 anonymousClass3RegisterProvider = saveableStateRegistry2.registerProvider(strValueOf, new Function0() { // from class: androidx.compose.ui.viewinterop.ViewFactoryHolder$registerSaveStateProvider$1
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                SparseArray<Parcelable> sparseArray2 = new SparseArray<>();
                                viewFactoryHolder.typedView.saveHierarchyState(sparseArray2);
                                return sparseArray2;
                            }
                        });
                        SaveableStateRegistryImpl.AnonymousClass3 anonymousClass3 = viewFactoryHolder.savableRegistryEntry;
                        if (anonymousClass3 != null) {
                            anonymousClass3.unregister();
                        }
                        viewFactoryHolder.savableRegistryEntry = anonymousClass3RegisterProvider;
                    }
                    Function1 function13 = AndroidView_androidKt.NoOpUpdate;
                    viewFactoryHolder.updateBlock = function13;
                    viewFactoryHolder.resetBlock = function13;
                    viewFactoryHolder.releaseBlock = function13;
                    VarHandle.storeStoreFence();
                    return layoutNode;
                }
            };
            composer.updateRememberedValue(obj);
            objRememberedValue = obj;
        }
        Function0 function0 = (Function0) objRememberedValue;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return function0;
    }

    /* JADX INFO: renamed from: updateViewHolderParams-6NefGtU, reason: not valid java name */
    public static final void m783updateViewHolderParams6NefGtU(Composer composer, Modifier modifier, int i, Density density, LifecycleOwner lifecycleOwner, SavedStateRegistryOwner savedStateRegistryOwner, LayoutDirection layoutDirection, CompositionLocalMap compositionLocalMap) {
        ComposeUiNode.Companion companion = ComposeUiNode.Companion;
        Updater.m327setimpl(composer, compositionLocalMap, companion.getSetResolvedCompositionLocals());
        Updater.m327setimpl(composer, modifier, new Function2() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$updateViewHolderParams$1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Modifier modifier2 = (Modifier) obj2;
                ViewFactoryHolder viewFactoryHolderAccess$requireViewFactoryHolder = AndroidView_androidKt.access$requireViewFactoryHolder((LayoutNode) obj);
                if (modifier2 != viewFactoryHolderAccess$requireViewFactoryHolder.modifier) {
                    viewFactoryHolderAccess$requireViewFactoryHolder.modifier = modifier2;
                    Function1 function1 = viewFactoryHolderAccess$requireViewFactoryHolder.onModifierChanged;
                    if (function1 != null) {
                        ((AndroidViewHolder$layoutNode$1$1) function1).invoke(modifier2);
                    }
                }
                return Unit.INSTANCE;
            }
        });
        Updater.m327setimpl(composer, density, new Function2() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$updateViewHolderParams$2
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Density density2 = (Density) obj2;
                ViewFactoryHolder viewFactoryHolderAccess$requireViewFactoryHolder = AndroidView_androidKt.access$requireViewFactoryHolder((LayoutNode) obj);
                if (density2 != viewFactoryHolderAccess$requireViewFactoryHolder.density) {
                    viewFactoryHolderAccess$requireViewFactoryHolder.density = density2;
                    Function1 function1 = viewFactoryHolderAccess$requireViewFactoryHolder.onDensityChanged;
                    if (function1 != null) {
                        ((AndroidViewHolder$layoutNode$1$2) function1).invoke(density2);
                    }
                }
                return Unit.INSTANCE;
            }
        });
        Updater.m327setimpl(composer, lifecycleOwner, new Function2() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$updateViewHolderParams$3
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                LifecycleOwner lifecycleOwner2 = (LifecycleOwner) obj2;
                ViewFactoryHolder viewFactoryHolderAccess$requireViewFactoryHolder = AndroidView_androidKt.access$requireViewFactoryHolder((LayoutNode) obj);
                if (lifecycleOwner2 != viewFactoryHolderAccess$requireViewFactoryHolder.lifecycleOwner) {
                    viewFactoryHolderAccess$requireViewFactoryHolder.lifecycleOwner = lifecycleOwner2;
                    viewFactoryHolderAccess$requireViewFactoryHolder.setTag(R.id.view_tree_lifecycle_owner, lifecycleOwner2);
                }
                return Unit.INSTANCE;
            }
        });
        Updater.m327setimpl(composer, savedStateRegistryOwner, new Function2() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$updateViewHolderParams$4
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                SavedStateRegistryOwner savedStateRegistryOwner2 = (SavedStateRegistryOwner) obj2;
                ViewFactoryHolder viewFactoryHolderAccess$requireViewFactoryHolder = AndroidView_androidKt.access$requireViewFactoryHolder((LayoutNode) obj);
                if (savedStateRegistryOwner2 != viewFactoryHolderAccess$requireViewFactoryHolder.savedStateRegistryOwner) {
                    viewFactoryHolderAccess$requireViewFactoryHolder.savedStateRegistryOwner = savedStateRegistryOwner2;
                    viewFactoryHolderAccess$requireViewFactoryHolder.setTag(R.id.view_tree_saved_state_registry_owner, savedStateRegistryOwner2);
                }
                return Unit.INSTANCE;
            }
        });
        Updater.m327setimpl(composer, layoutDirection, new Function2() { // from class: androidx.compose.ui.viewinterop.AndroidView_androidKt$updateViewHolderParams$5
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                int i2;
                ViewFactoryHolder viewFactoryHolderAccess$requireViewFactoryHolder = AndroidView_androidKt.access$requireViewFactoryHolder((LayoutNode) obj);
                int iOrdinal = ((LayoutDirection) obj2).ordinal();
                if (iOrdinal != 0) {
                    i2 = 1;
                    if (iOrdinal != 1) {
                        throw new NoWhenBranchMatchedException();
                    }
                } else {
                    i2 = 0;
                }
                viewFactoryHolderAccess$requireViewFactoryHolder.setLayoutDirection(i2);
                return Unit.INSTANCE;
            }
        });
        Function2 setCompositeKeyHash = companion.getSetCompositeKeyHash();
        if (composer.getInserting() || !Intrinsics.areEqual(composer.rememberedValue(), Integer.valueOf(i))) {
            AnimatedContentKt$$ExternalSyntheticOutline0.m(i, composer, i, setCompositeKeyHash);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x01ae  */
    /* JADX WARN: Removed duplicated region for block: B:107:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00a2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void AndroidView(final kotlin.jvm.functions.Function1 r22, androidx.compose.ui.Modifier r23, kotlin.jvm.functions.Function1 r24, kotlin.jvm.functions.Function1 r25, kotlin.jvm.functions.Function1 r26, androidx.compose.runtime.Composer r27, final int r28, final int r29) {
        /*
            Method dump skipped, instruction units count: 441
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.viewinterop.AndroidView_androidKt.AndroidView(kotlin.jvm.functions.Function1, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, androidx.compose.runtime.Composer, int, int):void");
    }
}
