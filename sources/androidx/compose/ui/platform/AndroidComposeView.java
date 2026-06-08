package androidx.compose.ui.platform;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Canvas;
import android.graphics.Point;
import android.os.Looper;
import android.os.StrictMode;
import android.os.Trace;
import android.util.Log;
import android.util.LongSparseArray;
import android.util.SparseArray;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.PointerIcon;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewStructure;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.animation.AnimationUtils;
import android.view.autofill.AutofillId;
import android.view.autofill.AutofillValue;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.translation.TranslationRequestValue;
import android.view.translation.ViewTranslationRequest;
import androidx.collection.MutableIntObjectMap;
import androidx.collection.MutableIntSet;
import androidx.collection.MutableObjectList;
import androidx.collection.ObjectListKt;
import androidx.compose.runtime.DerivedSnapshotState;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.runtime.snapshots.Snapshot$Companion$$ExternalSyntheticLambda0;
import androidx.compose.runtime.snapshots.SnapshotKt;
import androidx.compose.runtime.snapshots.SnapshotStateObserver;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.SessionMutex;
import androidx.compose.ui.autofill.AndroidAutofill;
import androidx.compose.ui.autofill.AndroidAutofillManager;
import androidx.compose.ui.autofill.AutofillCallback;
import androidx.compose.ui.autofill.AutofillTree;
import androidx.compose.ui.autofill.ContentDataType;
import androidx.compose.ui.autofill.PopulateViewStructure_androidKt;
import androidx.compose.ui.contentcapture.AndroidContentCaptureManager;
import androidx.compose.ui.contentcapture.AndroidContentCaptureManager$$ExternalSyntheticOutline0;
import androidx.compose.ui.contentcapture.AndroidContentCaptureManager$ViewTranslationHelperMethods$$ExternalSyntheticLambda0;
import androidx.compose.ui.draganddrop.AndroidDragAndDropManager;
import androidx.compose.ui.focus.FocusDirection;
import androidx.compose.ui.focus.FocusInteropUtils_androidKt;
import androidx.compose.ui.focus.FocusOwnerImpl;
import androidx.compose.ui.focus.FocusTargetNode;
import androidx.compose.ui.focus.FocusTransactionsKt;
import androidx.compose.ui.focus.FocusTraversalKt;
import androidx.compose.ui.focus.TwoDimensionalFocusSearchKt;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.graphics.AndroidCanvas;
import androidx.compose.ui.graphics.AndroidGraphicsContext;
import androidx.compose.ui.graphics.CanvasHolder;
import androidx.compose.ui.graphics.GraphicsContext;
import androidx.compose.ui.graphics.Matrix;
import androidx.compose.ui.graphics.RectHelper_androidKt;
import androidx.compose.ui.graphics.TransformOrigin;
import androidx.compose.ui.graphics.layer.GraphicsLayer;
import androidx.compose.ui.hapticfeedback.PlatformHapticFeedback;
import androidx.compose.ui.input.InputMode;
import androidx.compose.ui.input.InputModeManagerImpl;
import androidx.compose.ui.input.key.InterceptedKeyInputNode;
import androidx.compose.ui.input.pointer.AndroidPointerIcon;
import androidx.compose.ui.input.pointer.AndroidPointerIconType;
import androidx.compose.ui.input.pointer.HitPathTracker;
import androidx.compose.ui.input.pointer.MotionEventAdapter;
import androidx.compose.ui.input.pointer.PointerInputEvent;
import androidx.compose.ui.input.pointer.PointerInputEventData;
import androidx.compose.ui.input.pointer.PointerInputEventProcessor;
import androidx.compose.ui.input.pointer.PointerKeyboardModifiers;
import androidx.compose.ui.internal.InlineClassHelperKt;
import androidx.compose.ui.layout.InsetsListener;
import androidx.compose.ui.layout.OuterPlacementScope;
import androidx.compose.ui.layout.PlaceableKt;
import androidx.compose.ui.modifier.ModifierLocalManager;
import androidx.compose.ui.node.DelegatableNodeKt;
import androidx.compose.ui.node.DelegatingNode;
import androidx.compose.ui.node.DepthSortedSetsForDifferentPasses;
import androidx.compose.ui.node.Invalidation;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.node.LayoutNodeDrawScope;
import androidx.compose.ui.node.LayoutNodeLayoutDelegate;
import androidx.compose.ui.node.MeasureAndLayoutDelegate;
import androidx.compose.ui.node.MeasurePassDelegate;
import androidx.compose.ui.node.NodeChain;
import androidx.compose.ui.node.OwnedLayer;
import androidx.compose.ui.node.Owner;
import androidx.compose.ui.node.OwnerSnapshotObserver;
import androidx.compose.ui.platform.AndroidPlatformTextInputSession;
import androidx.compose.ui.platform.WrappedComposition;
import androidx.compose.ui.scrollcapture.ScrollCapture;
import androidx.compose.ui.semantics.AccessibilityAction;
import androidx.compose.ui.semantics.SemanticsActions;
import androidx.compose.ui.semantics.SemanticsConfiguration;
import androidx.compose.ui.semantics.SemanticsConfigurationKt;
import androidx.compose.ui.semantics.SemanticsInfo;
import androidx.compose.ui.semantics.SemanticsNode;
import androidx.compose.ui.semantics.SemanticsNodeWithAdjustedBounds;
import androidx.compose.ui.semantics.SemanticsOwner;
import androidx.compose.ui.semantics.SemanticsProperties;
import androidx.compose.ui.spatial.RectManager;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.font.FontFamilyResolver_androidKt;
import androidx.compose.ui.text.input.ImeOptions;
import androidx.compose.ui.text.input.NullableInputConnectionWrapper;
import androidx.compose.ui.text.input.NullableInputConnectionWrapperApi34;
import androidx.compose.ui.text.input.RecordingInputConnection;
import androidx.compose.ui.text.input.TextFieldValue;
import androidx.compose.ui.text.input.TextInputService;
import androidx.compose.ui.text.input.TextInputServiceAndroid;
import androidx.compose.ui.text.input.TextInputServiceAndroid$createInputConnection$1;
import androidx.compose.ui.unit.AndroidDensity_androidKt;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.compose.ui.util.ListUtilsKt;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.emoji2.text.EmojiCompat;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewTreeLifecycleOwner;
import androidx.savedstate.SavedStateRegistryOwner;
import androidx.savedstate.ViewTreeSavedStateRegistryOwner;
import java.lang.invoke.VarHandle;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Consumer;
import kotlin.NoWhenBranchMatchedException;
import kotlin.NotImplementedError;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import lineageos.hardware.LineageHardwareManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class AndroidComposeView extends ViewGroup implements Owner, DefaultLifecycleObserver {
    public static Method addChangeCallbackMethod;
    public static final MutableObjectList composeViews = new MutableObjectList();
    public static Method dispatchOnScrollChangedMethod;
    public static AndroidComposeView$Companion$$ExternalSyntheticLambda0 systemPropertiesChangedRunnable;
    public static Class systemPropertiesClass;
    public AndroidViewsHandler _androidViewsHandler;
    public AndroidAutofill _autofill;
    public AndroidAutofillManager _autofillManager;
    public InputModeManagerImpl _inputModeManager;
    public View _rootView;
    public ParcelableSnapshotMutableState _viewTreeOwners$delegate;
    public LazyWindowInfo _windowInfo;
    public AndroidAccessibilityManager accessibilityManager;
    public AutofillTree autofillTree;
    public CanvasHolder canvasHolder;
    public AndroidClipboard clipboard;
    public AndroidClipboardManager clipboardManager;
    public AndroidComposeViewAccessibilityDelegateCompat composeAccessibilityDelegate;
    public Function1 configurationChangeObserver;
    public AndroidContentCaptureManager contentCaptureManager;
    public CoroutineContext coroutineContext;
    public int currentFontWeightAdjustment;
    public float currentFrameRate;
    public float currentFrameRateCategory;
    public ParcelableSnapshotMutableState density$delegate;
    public List dirtyLayers;
    public AndroidDragAndDropManager dragAndDropManager;
    public MutableObjectList endApplyChangesListeners;
    public FocusOwnerImpl focusOwner;
    public ParcelableSnapshotMutableState fontFamilyResolver$delegate;
    public AndroidFontResourceLoader fontLoader;
    public boolean forceUseMatrixCache;
    public View frameRateCategoryView;
    public AndroidComposeView$$ExternalSyntheticLambda0 globalLayoutListener;
    public long globalPosition;
    public AndroidGraphicsContext graphicsContext;
    public PlatformHapticFeedback hapticFeedBack;
    public boolean hoverExitReceived;
    public InsetsListener insetsListener;
    public boolean isArrEnabled;
    public boolean isDrawingContent;
    public boolean isPendingInteropViewLayoutChangeDispatch;
    public Modifier keyInputModifier;
    public boolean keyboardModifiersRequireUpdate;
    public long lastDownPointerPosition;
    public long lastMatrixRecalculationAnimationTime;
    public WeakCache layerCache;
    public ParcelableSnapshotMutableState layoutDirection$delegate;
    public MutableIntObjectMap layoutNodes;
    public TextInputServiceAndroid legacyTextInputServiceAndroid;
    public CalculateMatrixToWindowApi29 matrixToWindow;
    public MeasureAndLayoutDelegate measureAndLayoutDelegate;
    public ModifierLocalManager modifierLocalManager;
    public MotionEventAdapter motionEventAdapter;
    public boolean observationClearRequested;
    public Constraints onMeasureConstraints;
    public Function1 onViewTreeOwnersAvailable;
    public AndroidComposeView$pointerIconService$1 pointerIconService;
    public PointerInputEventProcessor pointerInputEventProcessor;
    public List postponedDirtyLayers;
    public MotionEvent previousMotionEvent;
    public RectManager rectManager;
    public long relayoutTime;
    public Function0 resendMotionEventOnLayout;
    public AndroidComposeView$resendMotionEventRunnable$1 resendMotionEventRunnable;
    public LayoutNode root;
    public Modifier rotaryInputModifier;
    public ScrollCapture scrollCapture;
    public AndroidComposeView$$ExternalSyntheticLambda1 scrollChangedListener;
    public SemanticsOwner semanticsOwner;
    public AndroidComposeView$$ExternalSyntheticLambda4 sendHoverExitEvent;
    public LayoutNodeDrawScope sharedDrawScope;
    public OwnerSnapshotObserver snapshotObserver;
    public DelegatingSoftwareKeyboardController softwareKeyboardController;
    public boolean superclassInitComplete;
    public TextInputService textInputService;
    public AtomicReference textInputSessionMutex;
    public AndroidTextToolbar textToolbar;
    public float[] tmpMatrix;
    public int[] tmpPositionArray;
    public AndroidComposeView$$ExternalSyntheticLambda2 touchModeChangeListener;
    public AndroidViewConfiguration viewConfiguration;
    public float[] viewToWindowMatrix;
    public DerivedSnapshotState viewTreeOwners$delegate;
    public boolean wasMeasuredWithMultipleConstraints;
    public long windowPosition;
    public float[] windowToViewMatrix;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class ViewTreeOwners {
        public LifecycleOwner lifecycleOwner;
        public SavedStateRegistryOwner savedStateRegistryOwner;
    }

    /* JADX INFO: renamed from: androidx.compose.ui.platform.AndroidComposeView$textInputSession$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C05431 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C05431(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
            AndroidComposeView.this.textInputSession(null, this);
            return CoroutineSingletons.COROUTINE_SUSPENDED;
        }
    }

    public static final void access$addExtraDataToAccessibilityNodeInfoHelper(AndroidComposeView androidComposeView, int i, AccessibilityNodeInfo accessibilityNodeInfo, String str) {
        int orDefault;
        if (Intrinsics.areEqual(str, androidComposeView.composeAccessibilityDelegate.ExtraDataTestTraversalBeforeVal)) {
            int orDefault2 = androidComposeView.composeAccessibilityDelegate.idToBeforeMap.getOrDefault(i);
            if (orDefault2 != -1) {
                accessibilityNodeInfo.getExtras().putInt(str, orDefault2);
                return;
            }
            return;
        }
        if (!Intrinsics.areEqual(str, androidComposeView.composeAccessibilityDelegate.ExtraDataTestTraversalAfterVal) || (orDefault = androidComposeView.composeAccessibilityDelegate.idToAfterMap.getOrDefault(i)) == -1) {
            return;
        }
        accessibilityNodeInfo.getExtras().putInt(str, orDefault);
    }

    public static void clearChildInvalidObservations(ViewGroup viewGroup) {
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            if (childAt instanceof AndroidComposeView) {
                ((AndroidComposeView) childAt).onEndApplyChanges();
            } else if (childAt instanceof ViewGroup) {
                clearChildInvalidObservations((ViewGroup) childAt);
            }
        }
    }

    /* JADX INFO: renamed from: convertMeasureSpec-I7RO_PI, reason: not valid java name */
    public static long m625convertMeasureSpecI7RO_PI(int i) {
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        if (mode == Integer.MIN_VALUE) {
            return (((long) 0) << 32) | ((long) size);
        }
        if (mode == 0) {
            return (((long) 0) << 32) | ((long) Integer.MAX_VALUE);
        }
        if (mode != 1073741824) {
            throw new IllegalStateException();
        }
        long j = size;
        return j | (j << 32);
    }

    public static void invalidateLayers(LayoutNode layoutNode) {
        layoutNode.invalidateLayers$ui_release();
        MutableVector mutableVector = layoutNode.get_children$ui_release();
        Object[] objArr = mutableVector.content;
        int i = mutableVector.size;
        for (int i2 = 0; i2 < i; i2++) {
            invalidateLayers((LayoutNode) objArr[i2]);
        }
    }

    public static boolean isBadMotionEvent(MotionEvent motionEvent) {
        boolean z = (Float.floatToRawIntBits(motionEvent.getX()) & Integer.MAX_VALUE) >= 2139095040 || (Float.floatToRawIntBits(motionEvent.getY()) & Integer.MAX_VALUE) >= 2139095040 || (Float.floatToRawIntBits(motionEvent.getRawX()) & Integer.MAX_VALUE) >= 2139095040 || (Float.floatToRawIntBits(motionEvent.getRawY()) & Integer.MAX_VALUE) >= 2139095040;
        if (!z) {
            int pointerCount = motionEvent.getPointerCount();
            for (int i = 1; i < pointerCount; i++) {
                z = (Float.floatToRawIntBits(motionEvent.getX(i)) & Integer.MAX_VALUE) >= 2139095040 || (Float.floatToRawIntBits(motionEvent.getY(i)) & Integer.MAX_VALUE) >= 2139095040 || !MotionEventVerifierApi29.INSTANCE.isValidMotionEvent(motionEvent, i);
                if (z) {
                    break;
                }
            }
        }
        return z;
    }

    @Override // android.view.ViewGroup
    public final void addView(View view) {
        addView(view, -1);
    }

    @Override // android.view.View
    public final void autofill(SparseArray sparseArray) {
        SemanticsConfiguration semanticsConfiguration;
        AccessibilityAction accessibilityAction;
        Function1 function1;
        AndroidAutofillManager androidAutofillManager = this._autofillManager;
        if (androidAutofillManager != null) {
            int size = sparseArray.size();
            for (int i = 0; i < size; i++) {
                int iKeyAt = sparseArray.keyAt(i);
                AutofillValue autofillValue = (AutofillValue) sparseArray.get(iKeyAt);
                if (autofillValue.isText()) {
                    SemanticsInfo semanticsInfo = (SemanticsInfo) androidAutofillManager.semanticsOwner.nodes.get(iKeyAt);
                    if (semanticsInfo != null && (semanticsConfiguration = ((LayoutNode) semanticsInfo).getSemanticsConfiguration()) != null && (accessibilityAction = (AccessibilityAction) SemanticsConfigurationKt.getOrNull(semanticsConfiguration, SemanticsActions.OnAutofillText)) != null && (function1 = (Function1) accessibilityAction.action) != null) {
                    }
                } else if (autofillValue.isDate()) {
                    Log.w("ComposeAutofillManager", "Auto filling Date fields is not yet supported.");
                } else if (autofillValue.isList()) {
                    Log.w("ComposeAutofillManager", "Auto filling dropdown lists is not yet supported.");
                } else if (autofillValue.isToggle()) {
                    Log.w("ComposeAutofillManager", "Auto filling toggle fields are not yet supported.");
                }
            }
        }
        AndroidAutofill androidAutofill = this._autofill;
        if (androidAutofill != null) {
            AutofillTree autofillTree = androidAutofill.autofillTree;
            if (autofillTree.children.isEmpty()) {
                return;
            }
            int size2 = sparseArray.size();
            for (int i2 = 0; i2 < size2; i2++) {
                int iKeyAt2 = sparseArray.keyAt(i2);
                AutofillValue autofillValue2 = (AutofillValue) sparseArray.get(iKeyAt2);
                if (autofillValue2.isText()) {
                    autofillValue2.getTextValue().toString();
                    if (autofillTree.children.get(Integer.valueOf(iKeyAt2)) != null) {
                        throw new ClassCastException();
                    }
                } else {
                    if (autofillValue2.isDate()) {
                        throw new NotImplementedError("An operation is not implemented: b/138604541: Add onFill() callback for date");
                    }
                    if (autofillValue2.isList()) {
                        throw new NotImplementedError("An operation is not implemented: b/138604541: Add onFill() callback for list");
                    }
                    if (autofillValue2.isToggle()) {
                        throw new NotImplementedError("An operation is not implemented: b/138604541:  Add onFill() callback for toggle");
                    }
                }
            }
        }
    }

    @Override // android.view.View
    public final boolean canScrollHorizontally(int i) {
        return this.composeAccessibilityDelegate.m633canScroll0AR0LA0$ui_release(i, this.lastDownPointerPosition, false);
    }

    @Override // android.view.View
    public final boolean canScrollVertically(int i) {
        return this.composeAccessibilityDelegate.m633canScroll0AR0LA0$ui_release(i, this.lastDownPointerPosition, true);
    }

    public final OwnedLayer createLayer(Function2 function2, Function0 function0, GraphicsLayer graphicsLayer) {
        MutableVector mutableVector;
        Reference referencePoll;
        Object obj;
        if (graphicsLayer != null) {
            return new GraphicsLayerOwnerLayer(graphicsLayer, null, this, function2, function0);
        }
        WeakCache weakCache = this.layerCache;
        do {
            ReferenceQueue referenceQueue = weakCache.referenceQueue;
            mutableVector = weakCache.values;
            referencePoll = referenceQueue.poll();
            if (referencePoll != null) {
                mutableVector.remove(referencePoll);
            }
        } while (referencePoll != null);
        while (true) {
            int i = mutableVector.size;
            if (i == 0) {
                obj = null;
                break;
            }
            obj = ((Reference) mutableVector.removeAt(i - 1)).get();
            if (obj != null) {
                break;
            }
        }
        OwnedLayer ownedLayer = (OwnedLayer) obj;
        if (ownedLayer == null) {
            return new GraphicsLayerOwnerLayer(this.graphicsContext.createGraphicsLayer(), this.graphicsContext, this, function2, function0);
        }
        GraphicsLayerOwnerLayer graphicsLayerOwnerLayer = (GraphicsLayerOwnerLayer) ownedLayer;
        GraphicsContext graphicsContext = graphicsLayerOwnerLayer.context;
        if (graphicsContext == null) {
            throw AndroidContentCaptureManager$$ExternalSyntheticOutline0.m("currently reuse is only supported when we manage the layer lifecycle");
        }
        if (!graphicsLayerOwnerLayer.graphicsLayer.isReleased) {
            InlineClassHelperKt.throwIllegalArgumentException("layer should have been released before reuse");
        }
        graphicsLayerOwnerLayer.graphicsLayer = graphicsContext.createGraphicsLayer();
        graphicsLayerOwnerLayer.isDestroyed = false;
        graphicsLayerOwnerLayer.drawBlock = function2;
        graphicsLayerOwnerLayer.invalidateParentLayer = function0;
        graphicsLayerOwnerLayer.isMatrixDirty = false;
        graphicsLayerOwnerLayer.isInverseMatrixDirty = false;
        graphicsLayerOwnerLayer.isIdentity = true;
        Matrix.m453resetimpl(graphicsLayerOwnerLayer.matrixCache);
        float[] fArr = graphicsLayerOwnerLayer.inverseMatrixCache;
        if (fArr != null) {
            Matrix.m453resetimpl(fArr);
        }
        graphicsLayerOwnerLayer.transformOrigin = TransformOrigin.Center;
        graphicsLayerOwnerLayer.drawnWithEnabledZ = false;
        long j = Integer.MAX_VALUE;
        graphicsLayerOwnerLayer.size = (j & 4294967295L) | (j << 32);
        graphicsLayerOwnerLayer.outline = null;
        graphicsLayerOwnerLayer.mutatedFields = 0;
        return ownedLayer;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) throws Throwable {
        if (!isAttachedToWindow()) {
            invalidateLayers(this.root);
        }
        measureAndLayout(true);
        SnapshotKt.currentSnapshot().notifyObjectsInitialized$runtime();
        this.isDrawingContent = true;
        CanvasHolder canvasHolder = this.canvasHolder;
        AndroidCanvas androidCanvas = canvasHolder.androidCanvas;
        Canvas canvas2 = androidCanvas.internalCanvas;
        androidCanvas.internalCanvas = canvas;
        this.root.draw$ui_release(androidCanvas, null);
        canvasHolder.androidCanvas.internalCanvas = canvas2;
        if (!this.dirtyLayers.isEmpty()) {
            int size = ((ArrayList) this.dirtyLayers).size();
            for (int i = 0; i < size; i++) {
                ((GraphicsLayerOwnerLayer) ((OwnedLayer) ((ArrayList) this.dirtyLayers).get(i))).updateDisplayList();
            }
        }
        int i2 = ViewLayer.$r8$clinit;
        this.dirtyLayers.clear();
        this.isDrawingContent = false;
        List list = this.postponedDirtyLayers;
        if (list != null) {
            this.dirtyLayers.addAll(list);
            list.clear();
        }
        if (this.isArrEnabled) {
            Api35Impl.setRequestedFrameRate(this, this.currentFrameRate);
            View view = this.frameRateCategoryView;
            if (view == null) {
                view = null;
            }
            Api35Impl.setRequestedFrameRate(view, this.currentFrameRateCategory);
            if (!Float.isNaN(this.currentFrameRateCategory)) {
                View view2 = this.frameRateCategoryView;
                if (view2 == null) {
                    view2 = null;
                }
                view2.invalidate();
                View view3 = this.frameRateCategoryView;
                drawChild(canvas, view3 != null ? view3 : null, getDrawingTime());
            }
            this.currentFrameRate = Float.NaN;
            this.currentFrameRateCategory = Float.NaN;
        }
        this.rectManager.dispatchCallbacks();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:234:0x033a  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x0343  */
    /* JADX WARN: Type inference failed for: r12v21 */
    /* JADX WARN: Type inference failed for: r12v22 */
    /* JADX WARN: Type inference failed for: r12v30 */
    /* JADX WARN: Type inference failed for: r12v31, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r12v32 */
    /* JADX WARN: Type inference failed for: r12v33, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r12v34, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v35 */
    /* JADX WARN: Type inference failed for: r12v36 */
    /* JADX WARN: Type inference failed for: r12v37 */
    /* JADX WARN: Type inference failed for: r12v38 */
    /* JADX WARN: Type inference failed for: r12v55 */
    /* JADX WARN: Type inference failed for: r12v56 */
    /* JADX WARN: Type inference failed for: r12v57 */
    /* JADX WARN: Type inference failed for: r13v16 */
    /* JADX WARN: Type inference failed for: r13v17 */
    /* JADX WARN: Type inference failed for: r13v18 */
    /* JADX WARN: Type inference failed for: r13v19, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r13v20 */
    /* JADX WARN: Type inference failed for: r13v21 */
    /* JADX WARN: Type inference failed for: r13v22, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r13v34 */
    /* JADX WARN: Type inference failed for: r13v35 */
    /* JADX WARN: Type inference failed for: r13v36 */
    /* JADX WARN: Type inference failed for: r13v37 */
    /* JADX WARN: Type inference failed for: r13v38 */
    /* JADX WARN: Type inference failed for: r13v39 */
    /* JADX WARN: Type inference failed for: r13v40 */
    /* JADX WARN: Type inference failed for: r14v16 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r2v14, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v7, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r2v8, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r2v83 */
    /* JADX WARN: Type inference failed for: r2v84 */
    /* JADX WARN: Type inference failed for: r5v0, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r5v1, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v14, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r5v17 */
    /* JADX WARN: Type inference failed for: r5v18, types: [androidx.compose.ui.Modifier$Node] */
    /* JADX WARN: Type inference failed for: r5v19, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v20 */
    /* JADX WARN: Type inference failed for: r5v21 */
    /* JADX WARN: Type inference failed for: r5v22 */
    /* JADX WARN: Type inference failed for: r5v23 */
    /* JADX WARN: Type inference failed for: r5v35 */
    /* JADX WARN: Type inference failed for: r5v36 */
    /* JADX WARN: Type inference failed for: r5v37 */
    /* JADX WARN: Type inference failed for: r5v38 */
    /* JADX WARN: Type inference failed for: r5v39 */
    /* JADX WARN: Type inference failed for: r5v40 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v16, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r7v17 */
    /* JADX WARN: Type inference failed for: r7v18 */
    /* JADX WARN: Type inference failed for: r7v19, types: [androidx.compose.runtime.collection.MutableVector] */
    /* JADX WARN: Type inference failed for: r7v37 */
    /* JADX WARN: Type inference failed for: r7v38 */
    /* JADX WARN: Type inference failed for: r7v39 */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v40 */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r9v21 */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean dispatchGenericMotionEvent(final android.view.MotionEvent r21) {
        /*
            Method dump skipped, instruction units count: 1361
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.platform.AndroidComposeView.dispatchGenericMotionEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x0151  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean dispatchHoverEvent(android.view.MotionEvent r23) {
        /*
            Method dump skipped, instruction units count: 346
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.platform.AndroidComposeView.dispatchHoverEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(final KeyEvent keyEvent) {
        if (!isFocused()) {
            return this.focusOwner.m359dispatchKeyEventYhN2O0w(keyEvent, new Function0() { // from class: androidx.compose.ui.platform.AndroidComposeView.dispatchKeyEvent.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Boolean.valueOf(AndroidComposeView.super.dispatchKeyEvent(keyEvent));
                }
            });
        }
        LazyWindowInfo lazyWindowInfo = this._windowInfo;
        int metaState = keyEvent.getMetaState();
        lazyWindowInfo.getClass();
        ParcelableSnapshotMutableState parcelableSnapshotMutableState = WindowInfoImpl.GlobalKeyboardModifiers;
        PointerKeyboardModifiers pointerKeyboardModifiers = new PointerKeyboardModifiers();
        pointerKeyboardModifiers.packedValue = metaState;
        VarHandle.storeStoreFence();
        parcelableSnapshotMutableState.setValue(pointerKeyboardModifiers);
        return this.focusOwner.m359dispatchKeyEventYhN2O0w(keyEvent, new Function0() { // from class: androidx.compose.ui.focus.FocusOwner$dispatchKeyEvent$1
            @Override // kotlin.jvm.functions.Function0
            public final /* bridge */ /* synthetic */ Object invoke() {
                return Boolean.FALSE;
            }
        }) || super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEventPreIme(KeyEvent keyEvent) {
        NodeChain nodeChain;
        if (isFocused()) {
            FocusOwnerImpl focusOwnerImpl = this.focusOwner;
            if (focusOwnerImpl.focusInvalidationManager.isInvalidationScheduled) {
                System.out.println((Object) "FocusRelatedWarning: Dispatching intercepted soft keyboard event while the focus system is invalidated.");
            } else {
                FocusTargetNode focusTargetNodeFindActiveFocusNode = FocusTraversalKt.findActiveFocusNode(focusOwnerImpl.rootFocusNode);
                Modifier.Node node = null;
                if (focusTargetNodeFindActiveFocusNode != null) {
                    if (!focusTargetNodeFindActiveFocusNode.node.isAttached) {
                        InlineClassHelperKt.throwIllegalStateException("visitAncestors called on an unattached node");
                    }
                    Modifier.Node node2 = focusTargetNodeFindActiveFocusNode.node;
                    LayoutNode layoutNodeRequireLayoutNode = DelegatableNodeKt.requireLayoutNode(focusTargetNodeFindActiveFocusNode);
                    loop0: while (true) {
                        if (layoutNodeRequireLayoutNode == null) {
                            break;
                        }
                        if ((layoutNodeRequireLayoutNode.nodes.head.aggregateChildKindSet & LineageHardwareManager.FEATURE_COLOR_BALANCE) != 0) {
                            while (node2 != null) {
                                if ((node2.kindSet & LineageHardwareManager.FEATURE_COLOR_BALANCE) != 0) {
                                    Modifier.Node nodeAccess$pop = node2;
                                    MutableVector mutableVector = null;
                                    while (nodeAccess$pop != null) {
                                        if (nodeAccess$pop instanceof InterceptedKeyInputNode) {
                                            node = nodeAccess$pop;
                                            break loop0;
                                        }
                                        if ((nodeAccess$pop.kindSet & LineageHardwareManager.FEATURE_COLOR_BALANCE) != 0 && (nodeAccess$pop instanceof DelegatingNode)) {
                                            int i = 0;
                                            for (Modifier.Node node3 = ((DelegatingNode) nodeAccess$pop).delegate; node3 != null; node3 = node3.child) {
                                                if ((node3.kindSet & LineageHardwareManager.FEATURE_COLOR_BALANCE) != 0) {
                                                    i++;
                                                    if (i == 1) {
                                                        nodeAccess$pop = node3;
                                                    } else {
                                                        if (mutableVector == null) {
                                                            mutableVector = new MutableVector(0, new Modifier.Node[16]);
                                                        }
                                                        if (nodeAccess$pop != null) {
                                                            mutableVector.add(nodeAccess$pop);
                                                            nodeAccess$pop = null;
                                                        }
                                                        mutableVector.add(node3);
                                                    }
                                                }
                                            }
                                            if (i == 1) {
                                            }
                                        }
                                        nodeAccess$pop = DelegatableNodeKt.access$pop(mutableVector);
                                    }
                                }
                                node2 = node2.parent;
                            }
                        }
                        layoutNodeRequireLayoutNode = layoutNodeRequireLayoutNode.getParent$ui_release();
                        node2 = (layoutNodeRequireLayoutNode == null || (nodeChain = layoutNodeRequireLayoutNode.nodes) == null) ? null : nodeChain.tail;
                    }
                }
            }
        }
        return super.dispatchKeyEventPreIme(keyEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.hoverExitReceived) {
            removeCallbacks(this.sendHoverExitEvent);
            MotionEvent motionEvent2 = this.previousMotionEvent;
            motionEvent2.getClass();
            if (motionEvent.getActionMasked() == 0 && motionEvent2.getSource() == motionEvent.getSource() && motionEvent2.getToolType(0) == motionEvent.getToolType(0)) {
                this.hoverExitReceived = false;
            } else {
                this.sendHoverExitEvent.run();
            }
        }
        if (!isBadMotionEvent(motionEvent) && isAttachedToWindow() && (motionEvent.getActionMasked() != 2 || isPositionChanged(motionEvent))) {
            int iM626handleMotionEvent8iAsVTc = m626handleMotionEvent8iAsVTc(motionEvent);
            if ((iM626handleMotionEvent8iAsVTc & 2) != 0) {
                getParent().requestDisallowInterceptTouchEvent(true);
            }
            if ((iM626handleMotionEvent8iAsVTc & 1) != 0) {
                return true;
            }
        }
        return false;
    }

    public final View findViewByAccessibilityIdTraversal(int i) throws IllegalAccessException, InvocationTargetException {
        try {
            Method declaredMethod = Class.forName("android.view.View").getDeclaredMethod("findViewByAccessibilityIdTraversal", Integer.TYPE);
            declaredMethod.setAccessible(true);
            Object objInvoke = declaredMethod.invoke(this, Integer.valueOf(i));
            if (objInvoke instanceof View) {
                return (View) objInvoke;
            }
        } catch (NoSuchMethodException unused) {
        }
        return null;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final View focusSearch(View view, int i) {
        Rect rectCalculateBoundingRectRelativeTo;
        if (view == null || this.measureAndLayoutDelegate.duringMeasureLayout) {
            return super.focusSearch(view, i);
        }
        Object obj = FocusFinderCompat.FocusFinderThreadLocal.get();
        obj.getClass();
        View viewFindNextFocus = ((FocusFinderCompat) obj).findNextFocus(i, view, this);
        if (view == this) {
            FocusTargetNode focusTargetNodeFindActiveFocusNode = FocusTraversalKt.findActiveFocusNode(this.focusOwner.rootFocusNode);
            rectCalculateBoundingRectRelativeTo = focusTargetNodeFindActiveFocusNode != null ? FocusTraversalKt.focusRect(focusTargetNodeFindActiveFocusNode) : null;
            if (rectCalculateBoundingRectRelativeTo == null) {
                rectCalculateBoundingRectRelativeTo = FocusInteropUtils_androidKt.calculateBoundingRectRelativeTo(view, this);
            }
        } else {
            rectCalculateBoundingRectRelativeTo = FocusInteropUtils_androidKt.calculateBoundingRectRelativeTo(view, this);
        }
        FocusDirection focusDirection = FocusInteropUtils_androidKt.toFocusDirection(i);
        int i2 = focusDirection != null ? focusDirection.value : 6;
        final Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        if (this.focusOwner.m360focusSearchULY8qGw(i2, rectCalculateBoundingRectRelativeTo, new Function1() { // from class: androidx.compose.ui.platform.AndroidComposeView$focusSearch$searchResult$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                ref$ObjectRef.element = (FocusTargetNode) obj2;
                return Boolean.TRUE;
            }
        }) != null) {
            Object obj2 = ref$ObjectRef.element;
            if (obj2 != null) {
                if (viewFindNextFocus != null) {
                    if (i2 == 1 || i2 == 2) {
                        return super.focusSearch(view, i);
                    }
                    if (TwoDimensionalFocusSearchKt.m374isBetterCandidateI7lrPNg(FocusTraversalKt.focusRect((FocusTargetNode) obj2), FocusInteropUtils_androidKt.calculateBoundingRectRelativeTo(viewFindNextFocus, this), rectCalculateBoundingRectRelativeTo, i2)) {
                    }
                }
                return this;
            }
            if (viewFindNextFocus == null) {
            }
            return viewFindNextFocus;
        }
        return view;
    }

    public final void forceMeasureTheSubtree(LayoutNode layoutNode, boolean z) {
        this.measureAndLayoutDelegate.forceMeasureTheSubtree(layoutNode, z);
    }

    public final AndroidViewsHandler getAndroidViewsHandler$ui_release() {
        if (this._androidViewsHandler == null) {
            AndroidViewsHandler androidViewsHandler = new AndroidViewsHandler(getContext());
            androidViewsHandler.setClipChildren(false);
            androidViewsHandler.holderToLayoutNode = new HashMap();
            androidViewsHandler.layoutNodeToHolder = new HashMap();
            VarHandle.storeStoreFence();
            this._androidViewsHandler = androidViewsHandler;
            addView(androidViewsHandler, -1);
            requestLayout();
        }
        AndroidViewsHandler androidViewsHandler2 = this._androidViewsHandler;
        androidViewsHandler2.getClass();
        return androidViewsHandler2;
    }

    public final Density getDensity() {
        return (Density) this.density$delegate.getValue();
    }

    public final Rect getEmbeddedViewFocusRect() {
        if (isFocused()) {
            FocusTargetNode focusTargetNodeFindActiveFocusNode = FocusTraversalKt.findActiveFocusNode(this.focusOwner.rootFocusNode);
            if (focusTargetNodeFindActiveFocusNode != null) {
                return FocusTraversalKt.focusRect(focusTargetNodeFindActiveFocusNode);
            }
            return null;
        }
        View viewFindFocus = findFocus();
        if (viewFindFocus != null) {
            return FocusInteropUtils_androidKt.calculateBoundingRectRelativeTo(viewFindFocus, this);
        }
        return null;
    }

    @Override // android.view.View
    public final void getFocusedRect(android.graphics.Rect rect) {
        Rect embeddedViewFocusRect = getEmbeddedViewFocusRect();
        if (embeddedViewFocusRect != null) {
            rect.left = Math.round(embeddedViewFocusRect.left);
            rect.top = Math.round(embeddedViewFocusRect.top);
            rect.right = Math.round(embeddedViewFocusRect.right);
            rect.bottom = Math.round(embeddedViewFocusRect.bottom);
            return;
        }
        if (Intrinsics.areEqual(this.focusOwner.m360focusSearchULY8qGw(6, null, new Function1() { // from class: androidx.compose.ui.platform.AndroidComposeView.getFocusedRect.1
            @Override // kotlin.jvm.functions.Function1
            public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return Boolean.TRUE;
            }
        }), Boolean.TRUE)) {
            super.getFocusedRect(rect);
        } else {
            rect.set(ConstraintSet.Layout.UNSET_GONE_MARGIN, ConstraintSet.Layout.UNSET_GONE_MARGIN, ConstraintSet.Layout.UNSET_GONE_MARGIN, ConstraintSet.Layout.UNSET_GONE_MARGIN);
        }
    }

    @Override // android.view.View
    public final int getImportantForAutofill() {
        return 1;
    }

    public final OuterPlacementScope getPlacementScope() {
        Function1 function1 = PlaceableKt.DefaultLayerBlock;
        OuterPlacementScope outerPlacementScope = new OuterPlacementScope();
        outerPlacementScope.owner = this;
        VarHandle.storeStoreFence();
        return outerPlacementScope;
    }

    public final ViewTreeOwners getViewTreeOwners() {
        return (ViewTreeOwners) this.viewTreeOwners$delegate.getValue();
    }

    /* JADX INFO: renamed from: handleMotionEvent-8iAsVTc, reason: not valid java name */
    public final int m626handleMotionEvent8iAsVTc(MotionEvent motionEvent) {
        int actionMasked;
        removeCallbacks(this.resendMotionEventRunnable);
        try {
            recalculateWindowPosition(motionEvent);
            this.forceUseMatrixCache = true;
            measureAndLayout(false);
            Trace.beginSection("AndroidOwner:onTouch");
            try {
                int actionMasked2 = motionEvent.getActionMasked();
                MotionEvent motionEvent2 = this.previousMotionEvent;
                boolean z = motionEvent2 != null && motionEvent2.getToolType(0) == 3;
                if (motionEvent2 != null) {
                    if ((motionEvent2.getSource() == motionEvent.getSource() && motionEvent2.getToolType(0) == motionEvent.getToolType(0)) ? false : true) {
                        if (motionEvent2.getButtonState() != 0 || (actionMasked = motionEvent2.getActionMasked()) == 0 || actionMasked == 2 || actionMasked == 6) {
                            PointerInputEventProcessor pointerInputEventProcessor = this.pointerInputEventProcessor;
                            if (!pointerInputEventProcessor.isProcessing) {
                                pointerInputEventProcessor.pointerInputChangeEventProducer.previousPointerInputData.clear();
                                pointerInputEventProcessor.hitPathTracker.processCancel();
                            }
                        } else if (motionEvent2.getActionMasked() != 10 && z) {
                            sendSimulatedEvent(motionEvent2, 10, motionEvent2.getEventTime(), true);
                        }
                    }
                }
                boolean z2 = motionEvent.getToolType(0) == 3;
                if (!z && z2 && actionMasked2 != 3 && actionMasked2 != 9 && isInBounds(motionEvent)) {
                    sendSimulatedEvent(motionEvent, 9, motionEvent.getEventTime(), true);
                }
                if (motionEvent2 != null) {
                    motionEvent2.recycle();
                }
                MotionEvent motionEvent3 = this.previousMotionEvent;
                if (motionEvent3 != null && motionEvent3.getAction() == 10) {
                    MotionEvent motionEvent4 = this.previousMotionEvent;
                    int pointerId = motionEvent4 != null ? motionEvent4.getPointerId(0) : -1;
                    if (motionEvent.getAction() == 9 && motionEvent.getHistorySize() == 0) {
                        if (pointerId >= 0) {
                            MotionEventAdapter motionEventAdapter = this.motionEventAdapter;
                            motionEventAdapter.activeHoverIds.delete(pointerId);
                            motionEventAdapter.motionEventToComposePointerIdMap.delete(pointerId);
                        }
                    } else if (motionEvent.getAction() == 0 && motionEvent.getHistorySize() == 0) {
                        MotionEvent motionEvent5 = this.previousMotionEvent;
                        float x = motionEvent5 != null ? motionEvent5.getX() : Float.NaN;
                        MotionEvent motionEvent6 = this.previousMotionEvent;
                        boolean z3 = (x == motionEvent.getX() && (motionEvent6 != null ? motionEvent6.getY() : Float.NaN) == motionEvent.getY()) ? false : true;
                        MotionEvent motionEvent7 = this.previousMotionEvent;
                        boolean z4 = (motionEvent7 != null ? motionEvent7.getEventTime() : -1L) != motionEvent.getEventTime();
                        if (z3 || z4) {
                            if (pointerId >= 0) {
                                MotionEventAdapter motionEventAdapter2 = this.motionEventAdapter;
                                motionEventAdapter2.activeHoverIds.delete(pointerId);
                                motionEventAdapter2.motionEventToComposePointerIdMap.delete(pointerId);
                            }
                            HitPathTracker hitPathTracker = this.pointerInputEventProcessor.hitPathTracker;
                            if (hitPathTracker.clearNodeCacheAfterDispatchedEvent) {
                                hitPathTracker.clearNodeCacheAfterDispatchedEvent = true;
                            } else {
                                hitPathTracker.root.children.clear();
                            }
                        }
                    }
                }
                this.previousMotionEvent = MotionEvent.obtainNoHistory(motionEvent);
                int iM632sendMotionEvent8iAsVTc = m632sendMotionEvent8iAsVTc(motionEvent);
                Trace.endSection();
                return iM632sendMotionEvent8iAsVTc;
            } catch (Throwable th) {
                Trace.endSection();
                throw th;
            }
        } finally {
            this.forceUseMatrixCache = false;
        }
    }

    public final void invalidateLayoutNodeMeasurement(LayoutNode layoutNode) {
        this.measureAndLayoutDelegate.requestRemeasure(layoutNode, false);
        MutableVector mutableVector = layoutNode.get_children$ui_release();
        Object[] objArr = mutableVector.content;
        int i = mutableVector.size;
        for (int i2 = 0; i2 < i; i2++) {
            invalidateLayoutNodeMeasurement((LayoutNode) objArr[i2]);
        }
    }

    public final boolean isInBounds(MotionEvent motionEvent) {
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        return 0.0f <= x && x <= ((float) getWidth()) && 0.0f <= y && y <= ((float) getHeight());
    }

    public final boolean isPositionChanged(MotionEvent motionEvent) {
        MotionEvent motionEvent2;
        return (motionEvent.getPointerCount() == 1 && (motionEvent2 = this.previousMotionEvent) != null && motionEvent2.getPointerCount() == motionEvent.getPointerCount() && motionEvent.getRawX() == motionEvent2.getRawX() && motionEvent.getRawY() == motionEvent2.getRawY()) ? false : true;
    }

    /* JADX INFO: renamed from: localToScreen-58bKbWc, reason: not valid java name */
    public final void m627localToScreen58bKbWc(float[] fArr) {
        recalculateWindowPosition();
        Matrix.m454timesAssign58bKbWc(fArr, this.viewToWindowMatrix);
        float fIntBitsToFloat = Float.intBitsToFloat((int) (this.windowPosition >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (this.windowPosition & 4294967295L));
        float[] fArr2 = this.tmpMatrix;
        Function1 function1 = AndroidComposeView_androidKt.platformTextInputServiceInterceptor;
        Matrix.m453resetimpl(fArr2);
        Matrix.m455translateimpl(fArr2, fIntBitsToFloat, fIntBitsToFloat2);
        float fM634dotp89u6pk = AndroidComposeView_androidKt.m634dotp89u6pk(fArr2, 0, fArr, 0);
        float fM634dotp89u6pk2 = AndroidComposeView_androidKt.m634dotp89u6pk(fArr2, 0, fArr, 1);
        float fM634dotp89u6pk3 = AndroidComposeView_androidKt.m634dotp89u6pk(fArr2, 0, fArr, 2);
        float fM634dotp89u6pk4 = AndroidComposeView_androidKt.m634dotp89u6pk(fArr2, 0, fArr, 3);
        float fM634dotp89u6pk5 = AndroidComposeView_androidKt.m634dotp89u6pk(fArr2, 1, fArr, 0);
        float fM634dotp89u6pk6 = AndroidComposeView_androidKt.m634dotp89u6pk(fArr2, 1, fArr, 1);
        float fM634dotp89u6pk7 = AndroidComposeView_androidKt.m634dotp89u6pk(fArr2, 1, fArr, 2);
        float fM634dotp89u6pk8 = AndroidComposeView_androidKt.m634dotp89u6pk(fArr2, 1, fArr, 3);
        float fM634dotp89u6pk9 = AndroidComposeView_androidKt.m634dotp89u6pk(fArr2, 2, fArr, 0);
        float fM634dotp89u6pk10 = AndroidComposeView_androidKt.m634dotp89u6pk(fArr2, 2, fArr, 1);
        float fM634dotp89u6pk11 = AndroidComposeView_androidKt.m634dotp89u6pk(fArr2, 2, fArr, 2);
        float fM634dotp89u6pk12 = AndroidComposeView_androidKt.m634dotp89u6pk(fArr2, 2, fArr, 3);
        float fM634dotp89u6pk13 = AndroidComposeView_androidKt.m634dotp89u6pk(fArr2, 3, fArr, 0);
        float fM634dotp89u6pk14 = AndroidComposeView_androidKt.m634dotp89u6pk(fArr2, 3, fArr, 1);
        float fM634dotp89u6pk15 = AndroidComposeView_androidKt.m634dotp89u6pk(fArr2, 3, fArr, 2);
        float fM634dotp89u6pk16 = AndroidComposeView_androidKt.m634dotp89u6pk(fArr2, 3, fArr, 3);
        fArr[0] = fM634dotp89u6pk;
        fArr[1] = fM634dotp89u6pk2;
        fArr[2] = fM634dotp89u6pk3;
        fArr[3] = fM634dotp89u6pk4;
        fArr[4] = fM634dotp89u6pk5;
        fArr[5] = fM634dotp89u6pk6;
        fArr[6] = fM634dotp89u6pk7;
        fArr[7] = fM634dotp89u6pk8;
        fArr[8] = fM634dotp89u6pk9;
        fArr[9] = fM634dotp89u6pk10;
        fArr[10] = fM634dotp89u6pk11;
        fArr[11] = fM634dotp89u6pk12;
        fArr[12] = fM634dotp89u6pk13;
        fArr[13] = fM634dotp89u6pk14;
        fArr[14] = fM634dotp89u6pk15;
        fArr[15] = fM634dotp89u6pk16;
    }

    /* JADX INFO: renamed from: localToScreen-MK-Hz9U, reason: not valid java name */
    public final long m628localToScreenMKHz9U(long j) {
        recalculateWindowPosition();
        long jM451mapMKHz9U = Matrix.m451mapMKHz9U(j, this.viewToWindowMatrix);
        float fIntBitsToFloat = Float.intBitsToFloat((int) (this.windowPosition >> 32)) + Float.intBitsToFloat((int) (jM451mapMKHz9U >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (this.windowPosition & 4294967295L)) + Float.intBitsToFloat((int) (jM451mapMKHz9U & 4294967295L));
        return (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & 4294967295L);
    }

    public final void measureAndLayout(boolean z) {
        Function0 function0;
        if (this.measureAndLayoutDelegate.relayoutNodes.isNotEmpty() || this.measureAndLayoutDelegate.onPositionedDispatcher.layoutNodes.size != 0) {
            Trace.beginSection("AndroidOwner:measureAndLayout");
            if (z) {
                try {
                    function0 = this.resendMotionEventOnLayout;
                } finally {
                    Trace.endSection();
                }
            } else {
                function0 = null;
            }
            if (this.measureAndLayoutDelegate.measureAndLayout(function0)) {
                requestLayout();
            }
            this.measureAndLayoutDelegate.dispatchOnPositionedCallbacks(false);
            if (this.isPendingInteropViewLayoutChangeDispatch) {
                getViewTreeObserver().dispatchOnGlobalLayout();
                this.isPendingInteropViewLayoutChangeDispatch = false;
            }
        }
    }

    /* JADX INFO: renamed from: measureAndLayout-0kLqBqw, reason: not valid java name */
    public final void m629measureAndLayout0kLqBqw(LayoutNode layoutNode, long j) {
        Trace.beginSection("AndroidOwner:measureAndLayout");
        try {
            this.measureAndLayoutDelegate.m600measureAndLayout0kLqBqw(layoutNode, j);
            if (!this.measureAndLayoutDelegate.relayoutNodes.isNotEmpty()) {
                this.measureAndLayoutDelegate.dispatchOnPositionedCallbacks(false);
                if (this.isPendingInteropViewLayoutChangeDispatch) {
                    getViewTreeObserver().dispatchOnGlobalLayout();
                    this.isPendingInteropViewLayoutChangeDispatch = false;
                }
            }
            this.rectManager.dispatchCallbacks();
        } finally {
            Trace.endSection();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        Lifecycle lifecycle;
        LifecycleOwner lifecycleOwner;
        super.onAttachedToWindow();
        this.insetsListener.onViewAttachedToWindow(this);
        if (systemPropertiesChangedRunnable == null) {
            AndroidComposeView$Companion$$ExternalSyntheticLambda0 androidComposeView$Companion$$ExternalSyntheticLambda0 = new AndroidComposeView$Companion$$ExternalSyntheticLambda0();
            systemPropertiesChangedRunnable = androidComposeView$Companion$$ExternalSyntheticLambda0;
            StrictMode.VmPolicy vmPolicy = StrictMode.getVmPolicy();
            try {
                if (systemPropertiesClass == null) {
                    systemPropertiesClass = Class.forName("android.os.SystemProperties");
                }
                if (addChangeCallbackMethod == null) {
                    StrictMode.setVmPolicy(StrictMode.VmPolicy.LAX);
                    Class cls = systemPropertiesClass;
                    addChangeCallbackMethod = cls != null ? cls.getDeclaredMethod("addChangeCallback", Runnable.class) : null;
                }
                Method method = addChangeCallbackMethod;
                if (method != null) {
                    method.invoke(null, androidComposeView$Companion$$ExternalSyntheticLambda0);
                }
            } catch (Throwable unused) {
            }
            StrictMode.setVmPolicy(vmPolicy);
        }
        MutableObjectList mutableObjectList = composeViews;
        synchronized (mutableObjectList) {
            mutableObjectList.add(this);
        }
        this._windowInfo.isWindowFocused$delegate.setValue(Boolean.valueOf(hasWindowFocus()));
        LazyWindowInfo lazyWindowInfo = this._windowInfo;
        Function0 function0 = new Function0() { // from class: androidx.compose.ui.platform.AndroidComposeView.onAttachedToWindow.1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return IntSize.m760boximpl(AndroidWindowInfo_androidKt.calculateWindowSize(AndroidComposeView.this));
            }
        };
        ParcelableSnapshotMutableState parcelableSnapshotMutableState = lazyWindowInfo._containerSize;
        if (parcelableSnapshotMutableState == null) {
            lazyWindowInfo.onInitializeContainerSize = function0;
        }
        if (parcelableSnapshotMutableState != null) {
            parcelableSnapshotMutableState.setValue(IntSize.m760boximpl(AndroidWindowInfo_androidKt.calculateWindowSize(this)));
        }
        invalidateLayoutNodeMeasurement(this.root);
        invalidateLayers(this.root);
        this.snapshotObserver.observer.start();
        AndroidAutofill androidAutofill = this._autofill;
        if (androidAutofill != null) {
            AutofillCallback autofillCallback = AutofillCallback.INSTANCE;
            autofillCallback.getClass();
            androidAutofill.autofillManager.registerCallback(autofillCallback);
        }
        LifecycleOwner lifecycleOwner2 = ViewTreeLifecycleOwner.get(this);
        SavedStateRegistryOwner savedStateRegistryOwner = ViewTreeSavedStateRegistryOwner.get(this);
        ViewTreeOwners viewTreeOwners = getViewTreeOwners();
        if (viewTreeOwners == null || (lifecycleOwner2 != null && savedStateRegistryOwner != null && (lifecycleOwner2 != (lifecycleOwner = viewTreeOwners.lifecycleOwner) || savedStateRegistryOwner != lifecycleOwner))) {
            if (lifecycleOwner2 == null) {
                throw new IllegalStateException("Composed into the View which doesn't propagate ViewTreeLifecycleOwner!");
            }
            if (savedStateRegistryOwner == null) {
                throw new IllegalStateException("Composed into the View which doesn't propagateViewTreeSavedStateRegistryOwner!");
            }
            if (viewTreeOwners != null && (lifecycle = viewTreeOwners.lifecycleOwner.getLifecycle()) != null) {
                lifecycle.removeObserver(this);
            }
            lifecycleOwner2.getLifecycle().addObserver(this);
            ViewTreeOwners viewTreeOwners2 = new ViewTreeOwners();
            viewTreeOwners2.lifecycleOwner = lifecycleOwner2;
            viewTreeOwners2.savedStateRegistryOwner = savedStateRegistryOwner;
            VarHandle.storeStoreFence();
            this._viewTreeOwners$delegate.setValue(viewTreeOwners2);
            Function1 function1 = this.onViewTreeOwnersAvailable;
            if (function1 != null) {
                ((WrappedComposition.AnonymousClass1) function1).invoke(viewTreeOwners2);
            }
            this.onViewTreeOwnersAvailable = null;
        }
        InputModeManagerImpl inputModeManagerImpl = this._inputModeManager;
        int i = isInTouchMode() ? 1 : 2;
        ParcelableSnapshotMutableState parcelableSnapshotMutableState2 = inputModeManagerImpl.inputMode$delegate;
        InputMode inputMode = new InputMode();
        inputMode.value = i;
        VarHandle.storeStoreFence();
        parcelableSnapshotMutableState2.setValue(inputMode);
        ViewTreeOwners viewTreeOwners3 = getViewTreeOwners();
        Lifecycle lifecycle2 = viewTreeOwners3 != null ? viewTreeOwners3.lifecycleOwner.getLifecycle() : null;
        if (lifecycle2 == null) {
            throw AndroidContentCaptureManager$$ExternalSyntheticOutline0.m("No lifecycle owner exists");
        }
        lifecycle2.addObserver(this);
        lifecycle2.addObserver(this.contentCaptureManager);
        getViewTreeObserver().addOnGlobalLayoutListener(this.globalLayoutListener);
        getViewTreeObserver().addOnScrollChangedListener(this.scrollChangedListener);
        getViewTreeObserver().addOnTouchModeChangeListener(this.touchModeChangeListener);
        AndroidComposeViewTranslationCallbackS.INSTANCE.setViewTranslationCallback(this);
        AndroidAutofillManager androidAutofillManager = this._autofillManager;
        if (androidAutofillManager != null) {
            this.focusOwner.listeners.add(androidAutofillManager);
            this.semanticsOwner.listeners.add(androidAutofillManager);
        }
    }

    @Override // android.view.View
    public final boolean onCheckIsTextEditor() {
        SessionMutex.Session session = (SessionMutex.Session) this.textInputSessionMutex.get();
        AndroidPlatformTextInputSession androidPlatformTextInputSession = (AndroidPlatformTextInputSession) (session != null ? session.value : null);
        if (androidPlatformTextInputSession == null) {
            return this.legacyTextInputServiceAndroid.editorHasFocus;
        }
        SessionMutex.Session session2 = (SessionMutex.Session) androidPlatformTextInputSession.methodSessionMutex.get();
        InputMethodSession inputMethodSession = (InputMethodSession) (session2 != null ? session2.value : null);
        return inputMethodSession != null && (inputMethodSession.disposed ^ true);
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.density$delegate.setValue(AndroidDensity_androidKt.Density(getContext()));
        ParcelableSnapshotMutableState parcelableSnapshotMutableState = this._windowInfo._containerSize;
        if (parcelableSnapshotMutableState != null) {
            parcelableSnapshotMutableState.setValue(IntSize.m760boximpl(AndroidWindowInfo_androidKt.calculateWindowSize(this)));
        }
        int i = configuration.fontWeightAdjustment;
        if (i != this.currentFontWeightAdjustment) {
            this.currentFontWeightAdjustment = i;
            this.fontFamilyResolver$delegate.setValue(FontFamilyResolver_androidKt.createFontFamilyResolver(getContext()));
        }
        this.configurationChangeObserver.invoke(configuration);
    }

    @Override // android.view.View
    public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        int i;
        SessionMutex.Session session = (SessionMutex.Session) this.textInputSessionMutex.get();
        AndroidPlatformTextInputSession androidPlatformTextInputSession = (AndroidPlatformTextInputSession) (session != null ? session.value : null);
        if (androidPlatformTextInputSession == null) {
            TextInputServiceAndroid textInputServiceAndroid = this.legacyTextInputServiceAndroid;
            if (textInputServiceAndroid.editorHasFocus) {
                ImeOptions imeOptions = textInputServiceAndroid.imeOptions;
                TextFieldValue textFieldValue = textInputServiceAndroid.state;
                int i2 = imeOptions.imeAction;
                boolean z = imeOptions.singleLine;
                if (i2 == 1) {
                    i = z ? 6 : 0;
                } else if (i2 == 0) {
                    i = 1;
                } else if (i2 == 2) {
                    i = 2;
                } else if (i2 == 6) {
                    i = 5;
                } else if (i2 == 5) {
                    i = 7;
                } else if (i2 == 3) {
                    i = 3;
                } else if (i2 == 4) {
                    i = 4;
                } else {
                    if (i2 != 7) {
                        throw new IllegalStateException("invalid ImeAction");
                    }
                }
                editorInfo.imeOptions = i;
                int i3 = imeOptions.keyboardType;
                if (i3 == 1) {
                    editorInfo.inputType = 1;
                } else if (i3 == 2) {
                    editorInfo.inputType = 1;
                    editorInfo.imeOptions = Integer.MIN_VALUE | i;
                } else if (i3 == 3) {
                    editorInfo.inputType = 2;
                } else if (i3 == 4) {
                    editorInfo.inputType = 3;
                } else if (i3 == 5) {
                    editorInfo.inputType = 17;
                } else if (i3 == 6) {
                    editorInfo.inputType = 33;
                } else if (i3 == 7) {
                    editorInfo.inputType = 129;
                } else if (i3 == 8) {
                    editorInfo.inputType = 18;
                } else {
                    if (i3 != 9) {
                        throw new IllegalStateException("Invalid Keyboard Type");
                    }
                    editorInfo.inputType = 8194;
                }
                if (!z) {
                    int i4 = editorInfo.inputType;
                    if ((i4 & 1) == 1) {
                        editorInfo.inputType = i4 | LineageHardwareManager.FEATURE_COLOR_BALANCE;
                        if (i2 == 1) {
                            editorInfo.imeOptions |= 1073741824;
                        }
                    }
                }
                int i5 = editorInfo.inputType;
                if ((i5 & 1) == 1) {
                    int i6 = imeOptions.capitalization;
                    if (i6 == 1) {
                        editorInfo.inputType = i5 | LineageHardwareManager.FEATURE_AUTO_CONTRAST;
                    } else if (i6 == 2) {
                        editorInfo.inputType = i5 | LineageHardwareManager.FEATURE_DISPLAY_MODES;
                    } else if (i6 == 3) {
                        editorInfo.inputType = i5 | LineageHardwareManager.FEATURE_READING_ENHANCEMENT;
                    }
                    if (imeOptions.autoCorrect) {
                        editorInfo.inputType |= 32768;
                    }
                }
                long j = textFieldValue.selection;
                int i7 = TextRange.$r8$clinit;
                editorInfo.initialSelStart = (int) (j >> 32);
                editorInfo.initialSelEnd = (int) (j & 4294967295L);
                editorInfo.setInitialSurroundingSubText(textFieldValue.annotatedString.text, 0);
                editorInfo.imeOptions |= 33554432;
                if (EmojiCompat.isConfigured()) {
                    EmojiCompat.get().updateEditorInfo(editorInfo);
                }
                TextFieldValue textFieldValue2 = textInputServiceAndroid.state;
                boolean z2 = textInputServiceAndroid.imeOptions.autoCorrect;
                TextInputServiceAndroid$createInputConnection$1 textInputServiceAndroid$createInputConnection$1 = new TextInputServiceAndroid$createInputConnection$1();
                textInputServiceAndroid$createInputConnection$1.this$0 = textInputServiceAndroid;
                VarHandle.storeStoreFence();
                RecordingInputConnection recordingInputConnection = new RecordingInputConnection();
                recordingInputConnection.eventCallback = textInputServiceAndroid$createInputConnection$1;
                recordingInputConnection.autoCorrect = z2;
                recordingInputConnection.mTextFieldValue = textFieldValue2;
                recordingInputConnection.editCommands = new ArrayList();
                recordingInputConnection.isActive = true;
                VarHandle.storeStoreFence();
                textInputServiceAndroid.ics.add(new WeakReference(recordingInputConnection));
                return recordingInputConnection;
            }
        } else {
            SessionMutex.Session session2 = (SessionMutex.Session) androidPlatformTextInputSession.methodSessionMutex.get();
            final InputMethodSession inputMethodSession = (InputMethodSession) (session2 != null ? session2.value : null);
            if (inputMethodSession != null) {
                synchronized (inputMethodSession.lock) {
                    if (inputMethodSession.disposed) {
                        return null;
                    }
                    InputConnection inputConnectionCreateInputConnection = inputMethodSession.request.createInputConnection(editorInfo);
                    Function1 function1 = new Function1() { // from class: androidx.compose.ui.platform.InputMethodSession$createInputConnection$1$1
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            NullableInputConnectionWrapperApi34 nullableInputConnectionWrapperApi34 = (NullableInputConnectionWrapperApi34) ((NullableInputConnectionWrapper) obj);
                            InputConnection inputConnection = nullableInputConnectionWrapperApi34.delegate;
                            if (inputConnection != null) {
                                inputConnection.closeConnection();
                                nullableInputConnectionWrapperApi34.delegate = null;
                            }
                            MutableVector mutableVector = inputMethodSession.connections;
                            Object[] objArr = mutableVector.content;
                            int i8 = mutableVector.size;
                            int i9 = 0;
                            while (true) {
                                if (i9 >= i8) {
                                    i9 = -1;
                                    break;
                                }
                                if (Intrinsics.areEqual((androidx.compose.ui.node.WeakReference) objArr[i9], nullableInputConnectionWrapperApi34)) {
                                    break;
                                }
                                i9++;
                            }
                            if (i9 >= 0) {
                                inputMethodSession.connections.removeAt(i9);
                            }
                            InputMethodSession inputMethodSession2 = inputMethodSession;
                            if (inputMethodSession2.connections.size == 0) {
                                ((AndroidPlatformTextInputSession.AnonymousClass2.AnonymousClass1) inputMethodSession2.onAllConnectionsClosed).invoke();
                            }
                            return Unit.INSTANCE;
                        }
                    };
                    NullableInputConnectionWrapperApi34 nullableInputConnectionWrapperApi34 = new NullableInputConnectionWrapperApi34();
                    nullableInputConnectionWrapperApi34.onConnectionClosed = function1;
                    nullableInputConnectionWrapperApi34.delegate = inputConnectionCreateInputConnection;
                    inputMethodSession.connections.add(new androidx.compose.ui.node.WeakReference(nullableInputConnectionWrapperApi34));
                    return nullableInputConnectionWrapperApi34;
                }
            }
        }
        return null;
    }

    @Override // android.view.View
    public final void onCreateVirtualViewTranslationRequests(long[] jArr, int[] iArr, Consumer consumer) {
        SemanticsNode semanticsNode;
        AndroidContentCaptureManager androidContentCaptureManager = this.contentCaptureManager;
        androidContentCaptureManager.getClass();
        for (long j : jArr) {
            SemanticsNodeWithAdjustedBounds semanticsNodeWithAdjustedBounds = (SemanticsNodeWithAdjustedBounds) androidContentCaptureManager.getCurrentSemanticsNodes$ui_release().get((int) j);
            if (semanticsNodeWithAdjustedBounds != null && (semanticsNode = semanticsNodeWithAdjustedBounds.semanticsNode) != null) {
                ViewTranslationRequest.Builder builder = new ViewTranslationRequest.Builder(androidContentCaptureManager.view.getAutofillId(), semanticsNode.id);
                List list = (List) SemanticsConfigurationKt.getOrNull(semanticsNode.unmergedConfig, SemanticsProperties.Text);
                if (list != null) {
                    builder.setValue("android:text", TranslationRequestValue.forText(new AnnotatedString(ListUtilsKt.fastJoinToString$default(list, "\n", null, 62))));
                    consumer.accept(builder.build());
                }
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.insetsListener.onViewDetachedFromWindow(this);
        if (this.isArrEnabled) {
            View view = this.frameRateCategoryView;
            if (view == null) {
                view = null;
            }
            removeView(view);
        }
        MutableObjectList mutableObjectList = composeViews;
        synchronized (mutableObjectList) {
            mutableObjectList.remove(this);
        }
        SnapshotStateObserver snapshotStateObserver = this.snapshotObserver.observer;
        Snapshot$Companion$$ExternalSyntheticLambda0 snapshot$Companion$$ExternalSyntheticLambda0 = snapshotStateObserver.applyUnsubscribe;
        if (snapshot$Companion$$ExternalSyntheticLambda0 != null) {
            snapshot$Companion$$ExternalSyntheticLambda0.dispose();
        }
        snapshotStateObserver.clear();
        LazyWindowInfo lazyWindowInfo = this._windowInfo;
        if (lazyWindowInfo._containerSize == null) {
            lazyWindowInfo.onInitializeContainerSize = null;
        }
        ViewTreeOwners viewTreeOwners = getViewTreeOwners();
        Lifecycle lifecycle = viewTreeOwners != null ? viewTreeOwners.lifecycleOwner.getLifecycle() : null;
        if (lifecycle == null) {
            throw AndroidContentCaptureManager$$ExternalSyntheticOutline0.m("No lifecycle owner exists");
        }
        lifecycle.removeObserver(this.contentCaptureManager);
        lifecycle.removeObserver(this);
        AndroidAutofill androidAutofill = this._autofill;
        if (androidAutofill != null) {
            AutofillCallback autofillCallback = AutofillCallback.INSTANCE;
            autofillCallback.getClass();
            androidAutofill.autofillManager.unregisterCallback(autofillCallback);
        }
        getViewTreeObserver().removeOnGlobalLayoutListener(this.globalLayoutListener);
        getViewTreeObserver().removeOnScrollChangedListener(this.scrollChangedListener);
        getViewTreeObserver().removeOnTouchModeChangeListener(this.touchModeChangeListener);
        AndroidComposeViewTranslationCallbackS.INSTANCE.clearViewTranslationCallback(this);
        AndroidAutofillManager androidAutofillManager = this._autofillManager;
        if (androidAutofillManager != null) {
            this.semanticsOwner.listeners.remove(androidAutofillManager);
            this.focusOwner.listeners.remove(androidAutofillManager);
        }
    }

    public final void onEndApplyChanges() {
        if (this.observationClearRequested) {
            this.snapshotObserver.clearInvalidObservations$ui_release();
            this.observationClearRequested = false;
        }
        AndroidViewsHandler androidViewsHandler = this._androidViewsHandler;
        if (androidViewsHandler != null) {
            clearChildInvalidObservations(androidViewsHandler);
        }
        AndroidAutofillManager androidAutofillManager = this._autofillManager;
        if (androidAutofillManager != null) {
            MutableIntSet mutableIntSet = androidAutofillManager.currentlyDisplayedIDs;
            if (mutableIntSet._size == 0 && androidAutofillManager.pendingAutofillCommit) {
                androidAutofillManager.platformAutofillManager.platformAndroidManager.commit();
                androidAutofillManager.pendingAutofillCommit = false;
            }
            if (mutableIntSet._size != 0) {
                androidAutofillManager.pendingAutofillCommit = true;
            }
        }
        while (this.endApplyChangesListeners.isNotEmpty() && this.endApplyChangesListeners.get(0) != null) {
            int i = this.endApplyChangesListeners._size;
            for (int i2 = 0; i2 < i; i2++) {
                Function0 function0 = (Function0) this.endApplyChangesListeners.get(i2);
                MutableObjectList mutableObjectList = this.endApplyChangesListeners;
                if (i2 < 0 || i2 >= mutableObjectList._size) {
                    mutableObjectList.throwIndexOutOfBoundsExclusiveException$collection(i2);
                    throw null;
                }
                Object[] objArr = mutableObjectList.content;
                Object obj = objArr[i2];
                objArr[i2] = null;
                if (function0 != null) {
                    function0.invoke();
                }
            }
            this.endApplyChangesListeners.removeRange(0, i);
        }
    }

    @Override // android.view.View
    public final void onFocusChanged(boolean z, int i, android.graphics.Rect rect) {
        super.onFocusChanged(z, i, rect);
        if (z || hasFocus()) {
            return;
        }
        FocusTransactionsKt.clearFocus(this.focusOwner.rootFocusNode, true);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        this.lastMatrixRecalculationAnimationTime = 0L;
        this.measureAndLayoutDelegate.measureAndLayout(this.resendMotionEventOnLayout);
        this.onMeasureConstraints = null;
        updatePositionCacheAndDispatch();
        if (this._androidViewsHandler != null) {
            getAndroidViewsHandler$ui_release().layout(0, 0, i3 - i, i4 - i2);
        }
    }

    public final void onLayoutChange(LayoutNode layoutNode) {
        AndroidComposeViewAccessibilityDelegateCompat androidComposeViewAccessibilityDelegateCompat = this.composeAccessibilityDelegate;
        androidComposeViewAccessibilityDelegateCompat.currentSemanticsNodesInvalidated = true;
        if (androidComposeViewAccessibilityDelegateCompat.isEnabled$ui_release()) {
            androidComposeViewAccessibilityDelegateCompat.notifySubtreeAccessibilityStateChangedIfNeeded(layoutNode);
        }
        AndroidContentCaptureManager androidContentCaptureManager = this.contentCaptureManager;
        androidContentCaptureManager.currentSemanticsNodesInvalidated = true;
        if (androidContentCaptureManager.isEnabled$ui_release()) {
            androidContentCaptureManager.boundsUpdateChannel.mo2676trySendJP2dKIU(Unit.INSTANCE);
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        Trace.beginSection("AndroidOwner:onMeasure");
        try {
            if (!isAttachedToWindow()) {
                invalidateLayoutNodeMeasurement(this.root);
            }
            long jM625convertMeasureSpecI7RO_PI = m625convertMeasureSpecI7RO_PI(i);
            long jM625convertMeasureSpecI7RO_PI2 = m625convertMeasureSpecI7RO_PI(i2);
            long jM730fitPrioritizingHeightZbe2FdA = Constraints.Companion.m730fitPrioritizingHeightZbe2FdA((int) (jM625convertMeasureSpecI7RO_PI >>> 32), (int) (jM625convertMeasureSpecI7RO_PI & 4294967295L), (int) (jM625convertMeasureSpecI7RO_PI2 >>> 32), (int) (4294967295L & jM625convertMeasureSpecI7RO_PI2));
            Constraints constraints = this.onMeasureConstraints;
            if (constraints == null) {
                this.onMeasureConstraints = Constraints.m717boximpl(jM730fitPrioritizingHeightZbe2FdA);
                this.wasMeasuredWithMultipleConstraints = false;
            } else if (!Constraints.m720equalsimpl0(constraints.value, jM730fitPrioritizingHeightZbe2FdA)) {
                this.wasMeasuredWithMultipleConstraints = true;
            }
            this.measureAndLayoutDelegate.m601updateRootConstraintsBRTryo0(jM730fitPrioritizingHeightZbe2FdA);
            this.measureAndLayoutDelegate.measureOnly();
            MeasurePassDelegate measurePassDelegate = this.root.layoutDelegate.measurePassDelegate;
            setMeasuredDimension(measurePassDelegate.width, measurePassDelegate.height);
            if (this._androidViewsHandler != null) {
                getAndroidViewsHandler$ui_release().measure(View.MeasureSpec.makeMeasureSpec(this.root.layoutDelegate.measurePassDelegate.width, 1073741824), View.MeasureSpec.makeMeasureSpec(this.root.layoutDelegate.measurePassDelegate.height, 1073741824));
            }
        } finally {
            Trace.endSection();
        }
    }

    @Override // android.view.View
    public final void onProvideAutofillVirtualStructure(ViewStructure viewStructure, int i) {
        if (viewStructure != null) {
            AndroidAutofillManager androidAutofillManager = this._autofillManager;
            if (androidAutofillManager != null) {
                LayoutNode layoutNode = androidAutofillManager.semanticsOwner.rootNode;
                AutofillId autofillId = androidAutofillManager.rootAutofillId;
                String str = androidAutofillManager.packageName;
                RectManager rectManager = androidAutofillManager.rectManager;
                PopulateViewStructure_androidKt.populate(viewStructure, layoutNode, autofillId, str, rectManager);
                Object[] objArr = ObjectListKt.EmptyArray;
                MutableObjectList mutableObjectList = new MutableObjectList(2);
                mutableObjectList.add(layoutNode);
                mutableObjectList.add(viewStructure);
                while (mutableObjectList.isNotEmpty()) {
                    ViewStructure viewStructure2 = (ViewStructure) mutableObjectList.removeAt(mutableObjectList._size - 1);
                    MutableVector.MutableVectorList mutableVectorList = (MutableVector.MutableVectorList) ((LayoutNode) ((SemanticsInfo) mutableObjectList.removeAt(mutableObjectList._size - 1))).getChildren$ui_release();
                    int i2 = mutableVectorList.vector.size;
                    for (int i3 = 0; i3 < i2; i3++) {
                        SemanticsInfo semanticsInfo = (SemanticsInfo) mutableVectorList.get(i3);
                        LayoutNode layoutNode2 = (LayoutNode) semanticsInfo;
                        if (!layoutNode2.isDeactivated && layoutNode2.isAttached() && layoutNode2.isPlaced()) {
                            SemanticsConfiguration semanticsConfiguration = layoutNode2.getSemanticsConfiguration();
                            if (semanticsConfiguration == null || !(semanticsConfiguration.props.contains(SemanticsActions.OnAutofillText) || semanticsConfiguration.props.contains(SemanticsProperties.ContentType) || semanticsConfiguration.props.contains(SemanticsProperties.ContentDataType))) {
                                mutableObjectList.add(semanticsInfo);
                                mutableObjectList.add(viewStructure2);
                            } else {
                                ViewStructure viewStructureNewChild = viewStructure2.newChild(viewStructure2.addChildCount(1));
                                PopulateViewStructure_androidKt.populate(viewStructureNewChild, semanticsInfo, androidAutofillManager.rootAutofillId, str, rectManager);
                                mutableObjectList.add(semanticsInfo);
                                mutableObjectList.add(viewStructureNewChild);
                            }
                        }
                    }
                }
            }
            AndroidAutofill androidAutofill = this._autofill;
            if (androidAutofill != null) {
                AutofillTree autofillTree = androidAutofill.autofillTree;
                if (autofillTree.children.isEmpty()) {
                    return;
                }
                int iAddChildCount = viewStructure.addChildCount(autofillTree.children.size());
                Iterator it = autofillTree.children.entrySet().iterator();
                if (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    int iIntValue = ((Number) entry.getKey()).intValue();
                    if (entry.getValue() != null) {
                        throw new ClassCastException();
                    }
                    ViewStructure viewStructureNewChild2 = viewStructure.newChild(iAddChildCount);
                    viewStructureNewChild2.setAutofillId(androidAutofill.rootAutofillId, iIntValue);
                    viewStructureNewChild2.setId(iIntValue, androidAutofill.view.getContext().getPackageName(), null, null);
                    ContentDataType.Companion.getClass();
                    viewStructureNewChild2.setAutofillType(ContentDataType.Companion.Text.androidAutofillType);
                    throw null;
                }
            }
        }
    }

    public final void onRequestMeasure(LayoutNode layoutNode, boolean z, boolean z2, boolean z3) {
        LayoutNode parent$ui_release;
        LayoutNode parent$ui_release2;
        if (!z) {
            if (this.measureAndLayoutDelegate.requestRemeasure(layoutNode, z2) && z3) {
                scheduleMeasureAndLayout(layoutNode);
                return;
            }
            return;
        }
        MeasureAndLayoutDelegate measureAndLayoutDelegate = this.measureAndLayoutDelegate;
        DepthSortedSetsForDifferentPasses depthSortedSetsForDifferentPasses = measureAndLayoutDelegate.relayoutNodes;
        LayoutNode layoutNode2 = layoutNode.lookaheadRoot;
        LayoutNodeLayoutDelegate layoutNodeLayoutDelegate = layoutNode.layoutDelegate;
        if (layoutNode2 == null) {
            InlineClassHelperKt.throwIllegalStateException("Error: requestLookaheadRemeasure cannot be called on a node outside LookaheadScope");
        }
        int iOrdinal = layoutNodeLayoutDelegate.layoutState.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                return;
            }
            if (iOrdinal != 2 && iOrdinal != 3) {
                if (iOrdinal != 4) {
                    throw new NoWhenBranchMatchedException();
                }
                if (!layoutNodeLayoutDelegate.lookaheadMeasurePending || z2) {
                    layoutNodeLayoutDelegate.lookaheadMeasurePending = true;
                    layoutNodeLayoutDelegate.measurePassDelegate.measurePending = true;
                    if (layoutNode.isDeactivated) {
                        return;
                    }
                    if ((Intrinsics.areEqual(layoutNode.isPlacedInLookahead(), Boolean.TRUE) || MeasureAndLayoutDelegate.getCanAffectParentInLookahead(layoutNode)) && ((parent$ui_release = layoutNode.getParent$ui_release()) == null || !parent$ui_release.layoutDelegate.lookaheadMeasurePending)) {
                        depthSortedSetsForDifferentPasses.add(layoutNode, Invalidation.LookaheadMeasurement);
                    } else if ((layoutNode.isPlaced() || MeasureAndLayoutDelegate.getCanAffectPlacedParent(layoutNode)) && ((parent$ui_release2 = layoutNode.getParent$ui_release()) == null || !parent$ui_release2.getMeasurePending$ui_release())) {
                        depthSortedSetsForDifferentPasses.add(layoutNode, Invalidation.Measurement);
                    }
                    if (measureAndLayoutDelegate.duringFullMeasureLayoutPass || !z3) {
                        return;
                    }
                    scheduleMeasureAndLayout(layoutNode);
                    return;
                }
                return;
            }
        }
        measureAndLayoutDelegate.postponedMeasureRequests.add(new MeasureAndLayoutDelegate.PostponedRequest(layoutNode, true, z2));
    }

    public final void onRequestRelayout(LayoutNode layoutNode, boolean z, boolean z2) {
        LayoutNodeLayoutDelegate layoutNodeLayoutDelegate = layoutNode.layoutDelegate;
        if (!z) {
            MeasureAndLayoutDelegate measureAndLayoutDelegate = this.measureAndLayoutDelegate;
            measureAndLayoutDelegate.getClass();
            int iOrdinal = layoutNodeLayoutDelegate.layoutState.ordinal();
            if (iOrdinal == 0 || iOrdinal == 1 || iOrdinal == 2 || iOrdinal == 3) {
                return;
            }
            if (iOrdinal != 4) {
                throw new NoWhenBranchMatchedException();
            }
            LayoutNode parent$ui_release = layoutNode.getParent$ui_release();
            boolean z3 = parent$ui_release == null || parent$ui_release.isPlaced();
            if (!z2) {
                if (layoutNode.getMeasurePending$ui_release()) {
                    return;
                }
                if (layoutNode.getLayoutPending$ui_release() && layoutNode.isPlaced() == z3 && layoutNode.isPlaced() == layoutNodeLayoutDelegate.measurePassDelegate.isPlacedByParent) {
                    return;
                }
            }
            MeasurePassDelegate measurePassDelegate = layoutNodeLayoutDelegate.measurePassDelegate;
            measurePassDelegate.layoutPending = true;
            measurePassDelegate.layoutPendingForAlignment = true;
            if (!layoutNode.isDeactivated && measurePassDelegate.isPlacedByParent && z3) {
                if ((parent$ui_release == null || !parent$ui_release.getLayoutPending$ui_release()) && (parent$ui_release == null || !parent$ui_release.getMeasurePending$ui_release())) {
                    measureAndLayoutDelegate.relayoutNodes.add(layoutNode, Invalidation.Placement);
                }
                if (measureAndLayoutDelegate.duringFullMeasureLayoutPass) {
                    return;
                }
                scheduleMeasureAndLayout(null);
                return;
            }
            return;
        }
        MeasureAndLayoutDelegate measureAndLayoutDelegate2 = this.measureAndLayoutDelegate;
        DepthSortedSetsForDifferentPasses depthSortedSetsForDifferentPasses = measureAndLayoutDelegate2.relayoutNodes;
        int iOrdinal2 = layoutNodeLayoutDelegate.layoutState.ordinal();
        if (iOrdinal2 != 0) {
            if (iOrdinal2 == 1) {
                return;
            }
            if (iOrdinal2 != 2) {
                if (iOrdinal2 == 3) {
                    return;
                }
                if (iOrdinal2 != 4) {
                    throw new NoWhenBranchMatchedException();
                }
            }
        }
        if ((layoutNodeLayoutDelegate.lookaheadMeasurePending || layoutNodeLayoutDelegate.lookaheadLayoutPending) && !z2) {
            return;
        }
        layoutNodeLayoutDelegate.lookaheadLayoutPending = true;
        layoutNodeLayoutDelegate.lookaheadLayoutPendingForAlignment = true;
        MeasurePassDelegate measurePassDelegate2 = layoutNodeLayoutDelegate.measurePassDelegate;
        measurePassDelegate2.layoutPending = true;
        measurePassDelegate2.layoutPendingForAlignment = true;
        if (layoutNode.isDeactivated) {
            return;
        }
        LayoutNode parent$ui_release2 = layoutNode.getParent$ui_release();
        if (Intrinsics.areEqual(layoutNode.isPlacedInLookahead(), Boolean.TRUE) && ((parent$ui_release2 == null || !parent$ui_release2.layoutDelegate.lookaheadMeasurePending) && (parent$ui_release2 == null || !parent$ui_release2.layoutDelegate.lookaheadLayoutPending))) {
            depthSortedSetsForDifferentPasses.add(layoutNode, Invalidation.LookaheadPlacement);
        } else if (layoutNode.isPlaced() && ((parent$ui_release2 == null || !parent$ui_release2.getLayoutPending$ui_release()) && (parent$ui_release2 == null || !parent$ui_release2.getMeasurePending$ui_release()))) {
            depthSortedSetsForDifferentPasses.add(layoutNode, Invalidation.Placement);
        }
        if (measureAndLayoutDelegate2.duringFullMeasureLayoutPass) {
            return;
        }
        scheduleMeasureAndLayout(null);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final PointerIcon onResolvePointerIcon(MotionEvent motionEvent, int i) {
        androidx.compose.ui.input.pointer.PointerIcon pointerIcon;
        int toolType = motionEvent.getToolType(i);
        if (motionEvent.isFromSource(8194) || !motionEvent.isFromSource(16386) || (!(toolType == 2 || toolType == 4) || (pointerIcon = this.pointerIconService.currentStylusHoverIcon) == null)) {
            return super.onResolvePointerIcon(motionEvent, i);
        }
        Context context = getContext();
        return pointerIcon instanceof AndroidPointerIcon ? ((AndroidPointerIcon) pointerIcon).pointerIcon : pointerIcon instanceof AndroidPointerIconType ? PointerIcon.getSystemIcon(context, ((AndroidPointerIconType) pointerIcon).type) : PointerIcon.getSystemIcon(context, 1000);
    }

    @Override // android.view.View
    public final void onRtlPropertiesChanged(int i) {
        if (this.superclassInitComplete) {
            LayoutDirection layoutDirection = i != 0 ? i != 1 ? null : LayoutDirection.Rtl : LayoutDirection.Ltr;
            if (layoutDirection == null) {
                layoutDirection = LayoutDirection.Ltr;
            }
            this.layoutDirection$delegate.setValue(layoutDirection);
        }
    }

    @Override // android.view.View
    public final void onScrollCaptureSearch(android.graphics.Rect rect, Point point, Consumer consumer) {
        ScrollCapture scrollCapture = this.scrollCapture;
        if (scrollCapture != null) {
            scrollCapture.onScrollCaptureSearch(this, this.semanticsOwner, this.coroutineContext, consumer);
        }
    }

    public final void onSemanticsChange() {
        AndroidComposeViewAccessibilityDelegateCompat androidComposeViewAccessibilityDelegateCompat = this.composeAccessibilityDelegate;
        androidComposeViewAccessibilityDelegateCompat.currentSemanticsNodesInvalidated = true;
        if (androidComposeViewAccessibilityDelegateCompat.isEnabled$ui_release() && !androidComposeViewAccessibilityDelegateCompat.checkingForSemanticsChanges) {
            androidComposeViewAccessibilityDelegateCompat.checkingForSemanticsChanges = true;
            androidComposeViewAccessibilityDelegateCompat.handler.post(androidComposeViewAccessibilityDelegateCompat.semanticsChangeChecker);
        }
        AndroidContentCaptureManager androidContentCaptureManager = this.contentCaptureManager;
        androidContentCaptureManager.currentSemanticsNodesInvalidated = true;
        if (!androidContentCaptureManager.isEnabled$ui_release() || androidContentCaptureManager.checkingForSemanticsChanges) {
            return;
        }
        androidContentCaptureManager.checkingForSemanticsChanges = true;
        androidContentCaptureManager.handler.post(androidContentCaptureManager.contentCaptureChangeChecker);
    }

    @Override // android.view.View
    public final void onVirtualViewTranslationResponses(LongSparseArray longSparseArray) {
        AndroidContentCaptureManager androidContentCaptureManager = this.contentCaptureManager;
        androidContentCaptureManager.getClass();
        if (Intrinsics.areEqual(Looper.getMainLooper().getThread(), Thread.currentThread())) {
            AndroidContentCaptureManager.ViewTranslationHelperMethods.doTranslation(androidContentCaptureManager, longSparseArray);
            return;
        }
        AndroidComposeView androidComposeView = androidContentCaptureManager.view;
        AndroidContentCaptureManager$ViewTranslationHelperMethods$$ExternalSyntheticLambda0 androidContentCaptureManager$ViewTranslationHelperMethods$$ExternalSyntheticLambda0 = new AndroidContentCaptureManager$ViewTranslationHelperMethods$$ExternalSyntheticLambda0();
        androidContentCaptureManager$ViewTranslationHelperMethods$$ExternalSyntheticLambda0.f$0 = androidContentCaptureManager;
        androidContentCaptureManager$ViewTranslationHelperMethods$$ExternalSyntheticLambda0.f$1 = longSparseArray;
        VarHandle.storeStoreFence();
        androidComposeView.post(androidContentCaptureManager$ViewTranslationHelperMethods$$ExternalSyntheticLambda0);
    }

    @Override // android.view.View
    public final void onWindowFocusChanged(boolean z) {
        this._windowInfo.isWindowFocused$delegate.setValue(Boolean.valueOf(z));
        this.keyboardModifiersRequireUpdate = true;
        super.onWindowFocusChanged(z);
    }

    public final void recalculateWindowPosition() {
        if (this.forceUseMatrixCache) {
            return;
        }
        long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        if (jCurrentAnimationTimeMillis != this.lastMatrixRecalculationAnimationTime) {
            this.lastMatrixRecalculationAnimationTime = jCurrentAnimationTimeMillis;
            this.matrixToWindow.m635calculateMatrixToWindowEL8BTi8(this, this.viewToWindowMatrix);
            InvertMatrixKt.m640invertToJiSxe2E(this.viewToWindowMatrix, this.windowToViewMatrix);
            ViewParent parent = getParent();
            View view = this;
            while (parent instanceof ViewGroup) {
                view = (View) parent;
                parent = ((ViewGroup) view).getParent();
            }
            view.getLocationOnScreen(this.tmpPositionArray);
            int[] iArr = this.tmpPositionArray;
            float f = iArr[0];
            float f2 = iArr[1];
            view.getLocationInWindow(iArr);
            this.windowPosition = (((long) Float.floatToRawIntBits(f - this.tmpPositionArray[0])) << 32) | (((long) Float.floatToRawIntBits(f2 - r0[1])) & 4294967295L);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean requestFocus(int i, android.graphics.Rect rect) {
        if (isFocused()) {
            return true;
        }
        if (this.focusOwner.rootFocusNode.getFocusState$1().getHasFocus()) {
            return super.requestFocus(i, rect);
        }
        FocusDirection focusDirection = FocusInteropUtils_androidKt.toFocusDirection(i);
        final int i2 = focusDirection != null ? focusDirection.value : 7;
        return Intrinsics.areEqual(this.focusOwner.m360focusSearchULY8qGw(i2, rect != null ? RectHelper_androidKt.toComposeRect(rect) : null, new Function1() { // from class: androidx.compose.ui.platform.AndroidComposeView.requestFocus.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(((FocusTargetNode) obj).m364requestFocus3ESFkO8(i2));
            }
        }), Boolean.TRUE);
    }

    /* JADX INFO: renamed from: requestOwnerFocus-7o62pno, reason: not valid java name */
    public final boolean m630requestOwnerFocus7o62pno() {
        if (isFocused() || hasFocus()) {
            return true;
        }
        return super.requestFocus(130, null);
    }

    public final void scheduleMeasureAndLayout(LayoutNode layoutNode) {
        if (isLayoutRequested() || !isAttachedToWindow()) {
            return;
        }
        if (layoutNode != null) {
            while (layoutNode != null && layoutNode.getMeasuredByParent$ui_release() == LayoutNode.UsageByParent.InMeasureBlock) {
                if (!this.wasMeasuredWithMultipleConstraints) {
                    LayoutNode parent$ui_release = layoutNode.getParent$ui_release();
                    if (parent$ui_release == null) {
                        break;
                    }
                    long j = parent$ui_release.nodes.innerCoordinator.measurementConstraints;
                    if (Constraints.m724getHasFixedWidthimpl(j) && Constraints.m723getHasFixedHeightimpl(j)) {
                        break;
                    }
                }
                layoutNode = layoutNode.getParent$ui_release();
            }
            if (layoutNode == this.root) {
                requestLayout();
                return;
            }
        }
        if (getWidth() == 0 || getHeight() == 0) {
            requestLayout();
        } else {
            invalidate();
        }
    }

    /* JADX INFO: renamed from: screenToLocal-MK-Hz9U, reason: not valid java name */
    public final long m631screenToLocalMKHz9U(long j) {
        recalculateWindowPosition();
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32)) - Float.intBitsToFloat((int) (this.windowPosition >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L)) - Float.intBitsToFloat((int) (this.windowPosition & 4294967295L));
        return Matrix.m451mapMKHz9U((((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat) << 32), this.windowToViewMatrix);
    }

    /* JADX INFO: renamed from: sendMotionEvent-8iAsVTc, reason: not valid java name */
    public final int m632sendMotionEvent8iAsVTc(MotionEvent motionEvent) {
        Object obj;
        if (this.keyboardModifiersRequireUpdate) {
            this.keyboardModifiersRequireUpdate = false;
            LazyWindowInfo lazyWindowInfo = this._windowInfo;
            int metaState = motionEvent.getMetaState();
            lazyWindowInfo.getClass();
            ParcelableSnapshotMutableState parcelableSnapshotMutableState = WindowInfoImpl.GlobalKeyboardModifiers;
            PointerKeyboardModifiers pointerKeyboardModifiers = new PointerKeyboardModifiers();
            pointerKeyboardModifiers.packedValue = metaState;
            VarHandle.storeStoreFence();
            parcelableSnapshotMutableState.setValue(pointerKeyboardModifiers);
        }
        PointerInputEvent pointerInputEventConvertToPointerInputEvent$ui_release = this.motionEventAdapter.convertToPointerInputEvent$ui_release(motionEvent, this);
        if (pointerInputEventConvertToPointerInputEvent$ui_release == null) {
            PointerInputEventProcessor pointerInputEventProcessor = this.pointerInputEventProcessor;
            if (!pointerInputEventProcessor.isProcessing) {
                pointerInputEventProcessor.pointerInputChangeEventProducer.previousPointerInputData.clear();
                pointerInputEventProcessor.hitPathTracker.processCancel();
            }
            return 0;
        }
        ArrayList arrayList = (ArrayList) pointerInputEventConvertToPointerInputEvent$ui_release.pointers;
        int size = arrayList.size() - 1;
        if (size >= 0) {
            while (true) {
                int i = size - 1;
                obj = arrayList.get(size);
                if (((PointerInputEventData) obj).down) {
                    break;
                }
                if (i < 0) {
                    break;
                }
                size = i;
            }
            obj = null;
        } else {
            obj = null;
        }
        PointerInputEventData pointerInputEventData = (PointerInputEventData) obj;
        if (pointerInputEventData != null) {
            this.lastDownPointerPosition = pointerInputEventData.position;
        }
        int iM535processBIzXfog = this.pointerInputEventProcessor.m535processBIzXfog(pointerInputEventConvertToPointerInputEvent$ui_release, this, isInBounds(motionEvent));
        pointerInputEventConvertToPointerInputEvent$ui_release.motionEvent = null;
        int actionMasked = motionEvent.getActionMasked();
        if ((actionMasked != 0 && actionMasked != 5) || (iM535processBIzXfog & 1) != 0) {
            return iM535processBIzXfog;
        }
        MotionEventAdapter motionEventAdapter = this.motionEventAdapter;
        int pointerId = motionEvent.getPointerId(motionEvent.getActionIndex());
        motionEventAdapter.activeHoverIds.delete(pointerId);
        motionEventAdapter.motionEventToComposePointerIdMap.delete(pointerId);
        return iM535processBIzXfog;
    }

    public final void sendSimulatedEvent(MotionEvent motionEvent, int i, long j, boolean z) {
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = -1;
        if (actionMasked != 1) {
            if (actionMasked == 6) {
                actionIndex = motionEvent.getActionIndex();
            }
        } else if (i != 9 && i != 10) {
            actionIndex = 0;
        }
        int pointerCount = motionEvent.getPointerCount() - (actionIndex >= 0 ? 1 : 0);
        if (pointerCount == 0) {
            return;
        }
        MotionEvent.PointerProperties[] pointerPropertiesArr = new MotionEvent.PointerProperties[pointerCount];
        for (int i2 = 0; i2 < pointerCount; i2++) {
            pointerPropertiesArr[i2] = new MotionEvent.PointerProperties();
        }
        MotionEvent.PointerCoords[] pointerCoordsArr = new MotionEvent.PointerCoords[pointerCount];
        for (int i3 = 0; i3 < pointerCount; i3++) {
            pointerCoordsArr[i3] = new MotionEvent.PointerCoords();
        }
        int i4 = 0;
        while (i4 < pointerCount) {
            int i5 = ((actionIndex < 0 || i4 < actionIndex) ? 0 : 1) + i4;
            motionEvent.getPointerProperties(i5, pointerPropertiesArr[i4]);
            MotionEvent.PointerCoords pointerCoords = pointerCoordsArr[i4];
            motionEvent.getPointerCoords(i5, pointerCoords);
            float f = pointerCoords.x;
            long jM628localToScreenMKHz9U = m628localToScreenMKHz9U((((long) Float.floatToRawIntBits(pointerCoords.y)) & 4294967295L) | (((long) Float.floatToRawIntBits(f)) << 32));
            pointerCoords.x = Float.intBitsToFloat((int) (jM628localToScreenMKHz9U >> 32));
            pointerCoords.y = Float.intBitsToFloat((int) (jM628localToScreenMKHz9U & 4294967295L));
            i4++;
        }
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent.getDownTime() == motionEvent.getEventTime() ? j : motionEvent.getDownTime(), j, i, pointerCount, pointerPropertiesArr, pointerCoordsArr, motionEvent.getMetaState(), z ? 0 : motionEvent.getButtonState(), motionEvent.getXPrecision(), motionEvent.getYPrecision(), motionEvent.getDeviceId(), motionEvent.getEdgeFlags(), motionEvent.getSource(), motionEvent.getFlags());
        PointerInputEvent pointerInputEventConvertToPointerInputEvent$ui_release = this.motionEventAdapter.convertToPointerInputEvent$ui_release(motionEventObtain, this);
        pointerInputEventConvertToPointerInputEvent$ui_release.getClass();
        this.pointerInputEventProcessor.m535processBIzXfog(pointerInputEventConvertToPointerInputEvent$ui_release, this, true);
        motionEventObtain.recycle();
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void textInputSession(kotlin.jvm.functions.Function2 r5, kotlin.coroutines.jvm.internal.ContinuationImpl r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof androidx.compose.ui.platform.AndroidComposeView.C05431
            if (r0 == 0) goto L13
            r0 = r6
            androidx.compose.ui.platform.AndroidComposeView$textInputSession$1 r0 = (androidx.compose.ui.platform.AndroidComposeView.C05431) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            androidx.compose.ui.platform.AndroidComposeView$textInputSession$1 r0 = new androidx.compose.ui.platform.AndroidComposeView$textInputSession$1
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 == r3) goto L2b
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L2b:
            kotlin.ResultKt.throwOnFailure(r6)
            goto L42
        L2f:
            kotlin.ResultKt.throwOnFailure(r6)
            java.util.concurrent.atomic.AtomicReference r6 = r4.textInputSessionMutex
            androidx.compose.ui.platform.AndroidComposeView$textInputSession$2 r2 = new androidx.compose.ui.platform.AndroidComposeView$textInputSession$2
            r2.<init>()
            r0.label = r3
            java.lang.Object r4 = androidx.compose.ui.SessionMutex.m343withSessionCancellingPreviousimpl(r6, r2, r5, r0)
            if (r4 != r1) goto L42
            return
        L42:
            kotlin.KotlinNothingValueException r4 = new kotlin.KotlinNothingValueException
            r4.<init>()
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.platform.AndroidComposeView.textInputSession(kotlin.jvm.functions.Function2, kotlin.coroutines.jvm.internal.ContinuationImpl):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0044  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void updatePositionCacheAndDispatch() {
        /*
            r19 = this;
            r0 = r19
            int[] r1 = r0.tmpPositionArray
            r0.getLocationOnScreen(r1)
            long r1 = r0.globalPosition
            r3 = 32
            long r4 = r1 >> r3
            int r4 = (int) r4
            r5 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r1 = r1 & r5
            int r1 = (int) r1
            int[] r2 = r0.tmpPositionArray
            r7 = 0
            r8 = r2[r7]
            r9 = 1
            if (r4 != r8) goto L29
            r10 = r2[r9]
            if (r1 != r10) goto L29
            long r10 = r0.lastMatrixRecalculationAnimationTime
            r12 = 0
            int r10 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r10 >= 0) goto L44
        L29:
            r2 = r2[r9]
            long r10 = (long) r8
            long r10 = r10 << r3
            long r12 = (long) r2
            long r12 = r12 & r5
            long r10 = r10 | r12
            r0.globalPosition = r10
            r2 = 2147483647(0x7fffffff, float:NaN)
            if (r4 == r2) goto L44
            if (r1 == r2) goto L44
            androidx.compose.ui.node.LayoutNode r1 = r0.root
            androidx.compose.ui.node.LayoutNodeLayoutDelegate r1 = r1.layoutDelegate
            androidx.compose.ui.node.MeasurePassDelegate r1 = r1.measurePassDelegate
            r1.notifyChildrenUsingCoordinatesWhilePlacing()
            r1 = r9
            goto L45
        L44:
            r1 = r7
        L45:
            r0.recalculateWindowPosition()
            android.view.View r2 = r0._rootView
            if (r2 != 0) goto L52
            android.view.View r2 = r0.getRootView()
            r0._rootView = r2
        L52:
            androidx.compose.ui.spatial.RectManager r4 = r0.rectManager
            long r10 = r0.globalPosition
            long r12 = r0.windowPosition
            long r12 = androidx.compose.ui.unit.IntOffsetKt.m755roundk4lQ0M(r12)
            float[] r8 = r0.viewToWindowMatrix
            int r14 = r2.getWidth()
            int r2 = r2.getHeight()
            r4.getClass()
            int r15 = androidx.compose.ui.spatial.RectManagerKt.m651access$analyzeComponents58bKbWc(r8)
            r16 = r3
            androidx.compose.ui.spatial.ThrottledCallbacks r3 = r4.throttledCallbacks
            r15 = r15 & 2
            if (r15 != 0) goto L78
        L75:
            r17 = r5
            goto L7a
        L78:
            r8 = 0
            goto L75
        L7a:
            long r5 = r3.windowOffset
            boolean r5 = androidx.compose.ui.unit.IntOffset.m750equalsimpl0(r12, r5)
            if (r5 != 0) goto L86
            r3.windowOffset = r12
            r5 = r9
            goto L87
        L86:
            r5 = r7
        L87:
            long r12 = r3.screenOffset
            boolean r6 = androidx.compose.ui.unit.IntOffset.m750equalsimpl0(r10, r12)
            if (r6 != 0) goto L92
            r3.screenOffset = r10
            r5 = r9
        L92:
            if (r8 == 0) goto L97
            r3.viewToWindowMatrix = r8
            r5 = r9
        L97:
            long r10 = (long) r14
            long r10 = r10 << r16
            long r12 = (long) r2
            long r12 = r12 & r17
            long r10 = r10 | r12
            long r12 = r3.windowSize
            int r2 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r2 == 0) goto La7
            r3.windowSize = r10
            r5 = r9
        La7:
            if (r5 != 0) goto Lad
            boolean r2 = r4.isScreenOrWindowDirty
            if (r2 == 0) goto Lae
        Lad:
            r7 = r9
        Lae:
            r4.isScreenOrWindowDirty = r7
            androidx.compose.ui.node.MeasureAndLayoutDelegate r2 = r0.measureAndLayoutDelegate
            r2.dispatchOnPositionedCallbacks(r1)
            androidx.compose.ui.spatial.RectManager r0 = r0.rectManager
            r0.dispatchCallbacks()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.platform.AndroidComposeView.updatePositionCacheAndDispatch():void");
    }

    public final void voteFrameRate(float f) {
        if (this.isArrEnabled) {
            if (f > 0.0f) {
                if (Float.isNaN(this.currentFrameRate) || f > this.currentFrameRate) {
                    this.currentFrameRate = f;
                    return;
                }
                return;
            }
            if (f < 0.0f) {
                if (Float.isNaN(this.currentFrameRateCategory) || f < this.currentFrameRateCategory) {
                    this.currentFrameRateCategory = f;
                }
            }
        }
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i) {
        view.getClass();
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = generateDefaultLayoutParams();
        }
        addViewInLayout(view, i, layoutParams, true);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, int i2) {
        ViewGroup.LayoutParams layoutParamsGenerateDefaultLayoutParams = generateDefaultLayoutParams();
        layoutParamsGenerateDefaultLayoutParams.width = i;
        layoutParamsGenerateDefaultLayoutParams.height = i2;
        addViewInLayout(view, -1, layoutParamsGenerateDefaultLayoutParams, true);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        addViewInLayout(view, i, layoutParams, true);
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void addView(View view, ViewGroup.LayoutParams layoutParams) {
        addViewInLayout(view, -1, layoutParams, true);
    }

    public final void recalculateWindowPosition(MotionEvent motionEvent) {
        this.lastMatrixRecalculationAnimationTime = AnimationUtils.currentAnimationTimeMillis();
        this.matrixToWindow.m635calculateMatrixToWindowEL8BTi8(this, this.viewToWindowMatrix);
        InvertMatrixKt.m640invertToJiSxe2E(this.viewToWindowMatrix, this.windowToViewMatrix);
        float[] fArr = this.viewToWindowMatrix;
        float x = motionEvent.getX();
        long jM451mapMKHz9U = Matrix.m451mapMKHz9U((((long) Float.floatToRawIntBits(motionEvent.getY())) & 4294967295L) | (Float.floatToRawIntBits(x) << 32), fArr);
        this.windowPosition = (((long) Float.floatToRawIntBits(motionEvent.getRawX() - Float.intBitsToFloat((int) (jM451mapMKHz9U >> 32)))) << 32) | (((long) Float.floatToRawIntBits(motionEvent.getRawY() - Float.intBitsToFloat((int) (jM451mapMKHz9U & 4294967295L)))) & 4294967295L);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onResume$1() {
    }
}
