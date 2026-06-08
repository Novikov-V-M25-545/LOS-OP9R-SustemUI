package androidx.compose.foundation.text.selection;

import androidx.compose.foundation.text.HandleState;
import androidx.compose.foundation.text.LegacyTextFieldState;
import androidx.compose.foundation.text.TextDelegate;
import androidx.compose.foundation.text.TextLayoutResultProxy;
import androidx.compose.foundation.text.UndoManager;
import androidx.compose.foundation.text.contextmenu.modifier.TextContextMenuGesturesModifierKt;
import androidx.compose.foundation.text.contextmenu.modifier.TextContextMenuToolbarHandlerModifierKt;
import androidx.compose.foundation.text.contextmenu.modifier.TextContextMenuToolbarHandlerNode;
import androidx.compose.foundation.text.contextmenu.modifier.ToolbarRequesterImpl;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.focus.FocusRequester;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.hapticfeedback.HapticFeedback;
import androidx.compose.ui.platform.AndroidClipboard;
import androidx.compose.ui.platform.AndroidTextToolbar;
import androidx.compose.ui.text.AndroidParagraph;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.MultiParagraph;
import androidx.compose.ui.text.MultiParagraphKt;
import androidx.compose.ui.text.ParagraphInfo;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.TextRangeKt;
import androidx.compose.ui.text.android.TextLayout;
import androidx.compose.ui.text.input.OffsetMapping;
import androidx.compose.ui.text.input.TextFieldValue;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.StandaloneCoroutine;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class TextFieldSelectionManager {
    public ParcelableSnapshotMutableState clipEntry$delegate;
    public AndroidClipboard clipboard;
    public CoroutineScope coroutineScope;
    public ParcelableSnapshotMutableState currentDragPosition$delegate;
    public long dragBeginPosition;
    public TextRange dragBeginSelection;
    public long dragTotalDistance;
    public ParcelableSnapshotMutableState draggingHandle$delegate;
    public ParcelableSnapshotMutableState editable$delegate;
    public ParcelableSnapshotMutableState enabled$delegate;
    public FocusRequester focusRequester;
    public HapticFeedback hapticFeedBack;
    public TextRange latestSelection;
    public TextFieldSelectionManager$mouseSelectionObserver$1 mouseSelectionObserver;
    public OffsetMapping offsetMapping;
    public TextFieldValue oldValue;
    public Function1 onValueChange;
    public PlatformSelectionBehaviors platformSelectionBehaviors;
    public int previousRawDragOffset;
    public SingleSelectionLayout previousSelectionLayout;
    public Function0 requestAutofillAction;
    public LegacyTextFieldState state;
    public AndroidTextToolbar textToolbar;
    public boolean textToolbarShownViaProvider;
    public ToolbarRequesterImpl toolbarRequester;
    public TextFieldSelectionManager$handleDragObserver$1 touchSelectionObserver;
    public UndoManager undoManager;
    public ParcelableSnapshotMutableState valueState;

    /* JADX INFO: renamed from: access$maybeSuggestSelection-OEnZFl4, reason: not valid java name */
    public static final void m233access$maybeSuggestSelectionOEnZFl4(TextFieldSelectionManager textFieldSelectionManager, TextRange textRange) {
        AnnotatedString transformedText$foundation;
        String str;
        CoroutineScope coroutineScope;
        if (textRange == null) {
            return;
        }
        long j = textRange.packedValue;
        PlatformSelectionBehaviors platformSelectionBehaviors = textFieldSelectionManager.platformSelectionBehaviors;
        if (platformSelectionBehaviors == null || (transformedText$foundation = textFieldSelectionManager.getTransformedText$foundation()) == null || (str = transformedText$foundation.text) == null) {
            return;
        }
        OffsetMapping offsetMapping = textFieldSelectionManager.offsetMapping;
        long jTextRange = TextRangeKt.TextRange(offsetMapping.originalToTransformed((int) (j >> 32)), offsetMapping.originalToTransformed((int) (j & 4294967295L)));
        if (str.length() <= 0 || TextRange.m676getCollapsedimpl(jTextRange) || (coroutineScope = textFieldSelectionManager.coroutineScope) == null) {
            return;
        }
        BuildersKt.launch$default(coroutineScope, null, null, new TextFieldSelectionManager$maybeSuggestSelection$1(platformSelectionBehaviors, str, jTextRange, textRange, textFieldSelectionManager, offsetMapping, null), 3);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object access$notifyPlatformSelectionBehaviorsOnShowContextMenu(androidx.compose.foundation.text.selection.TextFieldSelectionManager r10, kotlin.coroutines.jvm.internal.ContinuationImpl r11) {
        /*
            r10.getClass()
            boolean r0 = r11 instanceof androidx.compose.foundation.text.selection.TextFieldSelectionManager$notifyPlatformSelectionBehaviorsOnShowContextMenu$1
            if (r0 == 0) goto L16
            r0 = r11
            androidx.compose.foundation.text.selection.TextFieldSelectionManager$notifyPlatformSelectionBehaviorsOnShowContextMenu$1 r0 = (androidx.compose.foundation.text.selection.TextFieldSelectionManager$notifyPlatformSelectionBehaviorsOnShowContextMenu$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.label = r1
            goto L1b
        L16:
            androidx.compose.foundation.text.selection.TextFieldSelectionManager$notifyPlatformSelectionBehaviorsOnShowContextMenu$1 r0 = new androidx.compose.foundation.text.selection.TextFieldSelectionManager$notifyPlatformSelectionBehaviorsOnShowContextMenu$1
            r0.<init>(r10, r11)
        L1b:
            java.lang.Object r11 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L32
            if (r2 != r3) goto L2a
            kotlin.ResultKt.throwOnFailure(r11)
            goto L92
        L2a:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L32:
            kotlin.ResultKt.throwOnFailure(r11)
            androidx.compose.ui.text.AnnotatedString r11 = r10.getTransformedText$foundation()
            if (r11 == 0) goto L92
            java.lang.String r8 = r11.text
            if (r8 == 0) goto L92
            androidx.compose.ui.text.TextRange r11 = r10.latestSelection
            if (r11 == 0) goto L92
            long r4 = r11.packedValue
            androidx.compose.foundation.text.selection.PlatformSelectionBehaviors r11 = r10.platformSelectionBehaviors
            if (r11 == 0) goto L92
            androidx.compose.ui.text.input.OffsetMapping r2 = r10.offsetMapping
            r6 = 32
            long r6 = r4 >> r6
            int r6 = (int) r6
            int r2 = r2.originalToTransformed(r6)
            androidx.compose.ui.text.input.OffsetMapping r10 = r10.offsetMapping
            r6 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r4 = r4 & r6
            int r4 = (int) r4
            int r10 = r10.originalToTransformed(r4)
            long r5 = androidx.compose.ui.text.TextRangeKt.TextRange(r2, r10)
            r0.label = r3
            r7 = r11
            androidx.compose.foundation.text.selection.PlatformSelectionBehaviorsImpl r7 = (androidx.compose.foundation.text.selection.PlatformSelectionBehaviorsImpl) r7
            r7.getClass()
            int r10 = r8.length()
            if (r10 != 0) goto L74
            goto L7a
        L74:
            boolean r10 = androidx.compose.ui.text.TextRange.m676getCollapsedimpl(r5)
            if (r10 == 0) goto L7d
        L7a:
            kotlin.Unit r10 = kotlin.Unit.INSTANCE
            goto L8f
        L7d:
            androidx.compose.foundation.text.selection.PlatformSelectionBehaviorsImpl$onShowContextMenu$2 r4 = new androidx.compose.foundation.text.selection.PlatformSelectionBehaviorsImpl$onShowContextMenu$2
            r9 = 0
            r4.<init>(r5, r7, r8, r9)
            kotlin.coroutines.CoroutineContext r10 = r7.coroutineContext
            androidx.compose.foundation.text.selection.PlatformSelectionBehaviorsImpl$requireTextClassificationSession$2 r11 = new androidx.compose.foundation.text.selection.PlatformSelectionBehaviorsImpl$requireTextClassificationSession$2
            r2 = 0
            r11.<init>(r7, r4, r2)
            java.lang.Object r10 = kotlinx.coroutines.BuildersKt.withContext(r10, r11, r0)
        L8f:
            if (r10 != r1) goto L92
            return r1
        L92:
            kotlin.Unit r10 = kotlin.Unit.INSTANCE
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.selection.TextFieldSelectionManager.access$notifyPlatformSelectionBehaviorsOnShowContextMenu(androidx.compose.foundation.text.selection.TextFieldSelectionManager, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00d7  */
    /* JADX INFO: renamed from: access$updateSelection-8UEBfa8, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final long m234access$updateSelection8UEBfa8(androidx.compose.foundation.text.selection.TextFieldSelectionManager r22, androidx.compose.ui.text.input.TextFieldValue r23, long r24, boolean r26, boolean r27, androidx.compose.foundation.text.selection.SelectionAdjustment$Companion$$ExternalSyntheticLambda0 r28, boolean r29) {
        /*
            Method dump skipped, instruction units count: 636
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.selection.TextFieldSelectionManager.m234access$updateSelection8UEBfa8(androidx.compose.foundation.text.selection.TextFieldSelectionManager, androidx.compose.ui.text.input.TextFieldValue, long, boolean, boolean, androidx.compose.foundation.text.selection.SelectionAdjustment$Companion$$ExternalSyntheticLambda0, boolean):long");
    }

    /* JADX INFO: renamed from: createTextFieldValue-FDrldGo, reason: not valid java name */
    public static TextFieldValue m235createTextFieldValueFDrldGo(AnnotatedString annotatedString, long j) {
        return new TextFieldValue(annotatedString, j, (TextRange) null);
    }

    public final StandaloneCoroutine copy$foundation(boolean z) {
        CoroutineScope coroutineScope = this.coroutineScope;
        if (coroutineScope != null) {
            return BuildersKt.launch$default(coroutineScope, null, CoroutineStart.UNDISPATCHED, new TextFieldSelectionManager$copy$1(this, z, null), 1);
        }
        return null;
    }

    public final void cut$foundation() {
        CoroutineScope coroutineScope = this.coroutineScope;
        if (coroutineScope != null) {
            BuildersKt.launch$default(coroutineScope, null, CoroutineStart.UNDISPATCHED, new TextFieldSelectionManager$cut$1(this, null), 1);
        }
    }

    /* JADX INFO: renamed from: deselect-_kEHs6E$foundation, reason: not valid java name */
    public final void m236deselect_kEHs6E$foundation(Offset offset) {
        if (!TextRange.m676getCollapsedimpl(getValue$foundation().selection)) {
            LegacyTextFieldState legacyTextFieldState = this.state;
            TextLayoutResultProxy layoutResult = legacyTextFieldState != null ? legacyTextFieldState.getLayoutResult() : null;
            int iM678getMaximpl = (offset == null || layoutResult == null) ? TextRange.m678getMaximpl(getValue$foundation().selection) : this.offsetMapping.transformedToOriginal(layoutResult.m199getOffsetForPosition3MmeM6k(offset.packedValue, true));
            TextFieldValue textFieldValueM699copy3r_uNRQ$default = TextFieldValue.m699copy3r_uNRQ$default(getValue$foundation(), null, TextRangeKt.TextRange(iM678getMaximpl, iM678getMaximpl), 5);
            this.onValueChange.invoke(textFieldValueM699copy3r_uNRQ$default);
            this.latestSelection = TextRange.m672boximpl(textFieldValueM699copy3r_uNRQ$default.selection);
        }
        setHandleState((offset == null || getValue$foundation().annotatedString.text.length() <= 0) ? HandleState.None : HandleState.Cursor);
        updateFloatingToolbar(false);
    }

    public final void enterSelectionMode$foundation(boolean z) {
        FocusRequester focusRequester;
        LegacyTextFieldState legacyTextFieldState = this.state;
        if (legacyTextFieldState != null && !legacyTextFieldState.getHasFocus() && (focusRequester = this.focusRequester) != null) {
            FocusRequester.m362requestFocus3ESFkO8$default(focusRequester);
        }
        this.oldValue = getValue$foundation();
        updateFloatingToolbar(z);
        setHandleState(HandleState.Selection);
    }

    public final Modifier getContextMenuAreaModifier() {
        if (!getEnabled()) {
            return Modifier.Companion;
        }
        Modifier modifierTextContextMenuGestures = TextContextMenuGesturesModifierKt.textContextMenuGestures(Modifier.Companion, new TextFieldSelectionManager$contextMenuAreaModifier$1(this, null));
        ToolbarRequesterImpl toolbarRequesterImpl = this.toolbarRequester;
        TextFieldSelectionManager$contextMenuAreaModifier$2 textFieldSelectionManager$contextMenuAreaModifier$2 = new TextFieldSelectionManager$contextMenuAreaModifier$2(this, null);
        TextFieldSelectionManager$contextMenuAreaModifier$3 textFieldSelectionManager$contextMenuAreaModifier$3 = new TextFieldSelectionManager$contextMenuAreaModifier$3(this, null);
        TextFieldSelectionManager$$ExternalSyntheticLambda0 textFieldSelectionManager$$ExternalSyntheticLambda0 = new TextFieldSelectionManager$$ExternalSyntheticLambda0();
        textFieldSelectionManager$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        return TextContextMenuToolbarHandlerModifierKt.textContextMenuToolbarHandler(modifierTextContextMenuGestures, toolbarRequesterImpl, textFieldSelectionManager$contextMenuAreaModifier$2, textFieldSelectionManager$contextMenuAreaModifier$3, textFieldSelectionManager$$ExternalSyntheticLambda0);
    }

    /* JADX INFO: renamed from: getCurrentDragPosition-_m7T9-E, reason: not valid java name */
    public final Offset m237getCurrentDragPosition_m7T9E() {
        return (Offset) this.currentDragPosition$delegate.getValue();
    }

    public final boolean getEnabled() {
        return ((Boolean) this.enabled$delegate.getValue()).booleanValue();
    }

    /* JADX INFO: renamed from: getHandlePosition-tuRUvjQ$foundation, reason: not valid java name */
    public final long m238getHandlePositiontuRUvjQ$foundation(boolean z) {
        TextLayoutResultProxy layoutResult;
        TextLayoutResult textLayoutResult;
        AnnotatedString transformedText$foundation;
        long j;
        LegacyTextFieldState legacyTextFieldState = this.state;
        if (legacyTextFieldState == null || (layoutResult = legacyTextFieldState.getLayoutResult()) == null || (textLayoutResult = layoutResult.value) == null || (transformedText$foundation = getTransformedText$foundation()) == null) {
            return 9205357640488583168L;
        }
        if (!Intrinsics.areEqual(transformedText$foundation.text, textLayoutResult.layoutInput.text.text)) {
            return 9205357640488583168L;
        }
        TextFieldValue value$foundation = getValue$foundation();
        if (z) {
            long j2 = value$foundation.selection;
            int i = TextRange.$r8$clinit;
            j = j2 >> 32;
        } else {
            long j3 = value$foundation.selection;
            int i2 = TextRange.$r8$clinit;
            j = j3 & 4294967295L;
        }
        int iOriginalToTransformed = this.offsetMapping.originalToTransformed((int) j);
        boolean zM680getReversedimpl = TextRange.m680getReversedimpl(getValue$foundation().selection);
        MultiParagraph multiParagraph = textLayoutResult.multiParagraph;
        long j4 = textLayoutResult.size;
        int lineForOffset = multiParagraph.getLineForOffset(iOriginalToTransformed);
        MultiParagraph multiParagraph2 = textLayoutResult.multiParagraph;
        if (lineForOffset >= multiParagraph2.lineCount) {
            return 9205357640488583168L;
        }
        boolean z2 = textLayoutResult.getBidiRunDirection(((!z || zM680getReversedimpl) && (z || !zM680getReversedimpl)) ? Math.max(iOriginalToTransformed + (-1), 0) : iOriginalToTransformed) == textLayoutResult.getParagraphDirection(iOriginalToTransformed);
        multiParagraph2.requireIndexInRangeInclusiveEnd(iOriginalToTransformed);
        ParagraphInfo paragraphInfo = (ParagraphInfo) ((ArrayList) multiParagraph2.paragraphInfoList).get(iOriginalToTransformed == multiParagraph2.intrinsics.annotatedString.text.length() ? CollectionsKt__CollectionsKt.getLastIndex(multiParagraph2.paragraphInfoList) : MultiParagraphKt.findParagraphByIndex(iOriginalToTransformed, multiParagraph2.paragraphInfoList));
        AndroidParagraph androidParagraph = paragraphInfo.paragraph;
        int localIndex = paragraphInfo.toLocalIndex(iOriginalToTransformed);
        TextLayout textLayout = androidParagraph.layout;
        return (((long) Float.floatToRawIntBits(RangesKt.coerceIn(z2 ? textLayout.getPrimaryHorizontal(localIndex, false) : textLayout.getSecondaryHorizontal(localIndex, false), 0.0f, (int) (j4 >> 32)))) << 32) | (((long) Float.floatToRawIntBits(RangesKt.coerceIn(multiParagraph2.getLineBottom(lineForOffset), 0.0f, (int) (j4 & 4294967295L)))) & 4294967295L);
    }

    public final AnnotatedString getTransformedText$foundation() {
        TextDelegate textDelegate;
        LegacyTextFieldState legacyTextFieldState = this.state;
        if (legacyTextFieldState == null || (textDelegate = legacyTextFieldState.textDelegate) == null) {
            return null;
        }
        return textDelegate.text;
    }

    public final TextFieldValue getValue$foundation() {
        return (TextFieldValue) this.valueState.getValue();
    }

    public final void hideSelectionToolbar$foundation() {
        StandaloneCoroutine standaloneCoroutine;
        TextContextMenuToolbarHandlerNode textContextMenuToolbarHandlerNode = this.toolbarRequester.toolbarHandlerNode;
        if (textContextMenuToolbarHandlerNode == null || (standaloneCoroutine = textContextMenuToolbarHandlerNode.textToolbarJob) == null) {
            return;
        }
        standaloneCoroutine.cancel(null);
        textContextMenuToolbarHandlerNode.textToolbarJob = null;
    }

    public final void paste$foundation() {
        CoroutineScope coroutineScope = this.coroutineScope;
        if (coroutineScope != null) {
            BuildersKt.launch$default(coroutineScope, null, CoroutineStart.UNDISPATCHED, new TextFieldSelectionManager$paste$1(this, null), 1);
        }
    }

    public final void setHandleState(HandleState handleState) {
        LegacyTextFieldState legacyTextFieldState = this.state;
        if (legacyTextFieldState != null) {
            if (legacyTextFieldState.getHandleState() == handleState) {
                legacyTextFieldState = null;
            }
            if (legacyTextFieldState != null) {
                legacyTextFieldState.handleState$delegate.setValue(handleState);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0026, code lost:
    
        if (((java.lang.Boolean) r3.isInTouchMode$delegate.getValue()).booleanValue() == false) goto L18;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void showSelectionToolbar$foundation() {
        /*
            r4 = this;
            androidx.compose.runtime.snapshots.Snapshot r0 = androidx.compose.runtime.snapshots.Snapshot.Companion.getCurrentThreadSnapshot()
            if (r0 == 0) goto Lb
            kotlin.jvm.functions.Function1 r1 = r0.getReadObserver()
            goto Lc
        Lb:
            r1 = 0
        Lc:
            androidx.compose.runtime.snapshots.Snapshot r2 = androidx.compose.runtime.snapshots.Snapshot.Companion.makeCurrentNonObservable(r0)
            boolean r3 = r4.getEnabled()     // Catch: java.lang.Throwable -> L32
            if (r3 == 0) goto L34
            androidx.compose.foundation.text.LegacyTextFieldState r3 = r4.state     // Catch: java.lang.Throwable -> L32
            if (r3 == 0) goto L29
            androidx.compose.runtime.ParcelableSnapshotMutableState r3 = r3.isInTouchMode$delegate     // Catch: java.lang.Throwable -> L32
            java.lang.Object r3 = r3.getValue()     // Catch: java.lang.Throwable -> L32
            java.lang.Boolean r3 = (java.lang.Boolean) r3     // Catch: java.lang.Throwable -> L32
            boolean r3 = r3.booleanValue()     // Catch: java.lang.Throwable -> L32
            if (r3 != 0) goto L29
            goto L34
        L29:
            androidx.compose.runtime.snapshots.Snapshot.Companion.restoreNonObservable(r0, r2, r1)
            androidx.compose.foundation.text.contextmenu.modifier.ToolbarRequesterImpl r4 = r4.toolbarRequester
            r4.show()
            return
        L32:
            r4 = move-exception
            goto L38
        L34:
            androidx.compose.runtime.snapshots.Snapshot.Companion.restoreNonObservable(r0, r2, r1)
            return
        L38:
            androidx.compose.runtime.snapshots.Snapshot.Companion.restoreNonObservable(r0, r2, r1)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.selection.TextFieldSelectionManager.showSelectionToolbar$foundation():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object updateClipboardEntry$foundation(kotlin.coroutines.jvm.internal.ContinuationImpl r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof androidx.compose.foundation.text.selection.TextFieldSelectionManager$updateClipboardEntry$1
            if (r0 == 0) goto L13
            r0 = r5
            androidx.compose.foundation.text.selection.TextFieldSelectionManager$updateClipboardEntry$1 r0 = (androidx.compose.foundation.text.selection.TextFieldSelectionManager$updateClipboardEntry$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            androidx.compose.foundation.text.selection.TextFieldSelectionManager$updateClipboardEntry$1 r0 = new androidx.compose.foundation.text.selection.TextFieldSelectionManager$updateClipboardEntry$1
            r0.<init>(r4, r5)
        L18:
            java.lang.Object r5 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            java.lang.Object r4 = r0.L$0
            androidx.compose.foundation.text.selection.TextFieldSelectionManager r4 = (androidx.compose.foundation.text.selection.TextFieldSelectionManager) r4
            kotlin.ResultKt.throwOnFailure(r5)
            goto L54
        L2b:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L33:
            kotlin.ResultKt.throwOnFailure(r5)
            androidx.compose.ui.platform.AndroidClipboard r5 = r4.clipboard
            r2 = 0
            if (r5 == 0) goto L57
            r0.L$0 = r4
            r0.label = r3
            androidx.compose.ui.platform.AndroidClipboardManager r5 = r5.androidClipboardManager
            android.content.ClipboardManager r5 = r5.clipboardManager
            android.content.ClipData r5 = r5.getPrimaryClip()
            if (r5 == 0) goto L50
            androidx.compose.ui.platform.ClipEntry r0 = new androidx.compose.ui.platform.ClipEntry
            r0.<init>(r5)
            r5 = r0
            goto L51
        L50:
            r5 = r2
        L51:
            if (r5 != r1) goto L54
            return r1
        L54:
            r2 = r5
            androidx.compose.ui.platform.ClipEntry r2 = (androidx.compose.ui.platform.ClipEntry) r2
        L57:
            androidx.compose.runtime.ParcelableSnapshotMutableState r4 = r4.clipEntry$delegate
            r4.setValue(r2)
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.selection.TextFieldSelectionManager.updateClipboardEntry$foundation(kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public final void updateFloatingToolbar(boolean z) {
        LegacyTextFieldState legacyTextFieldState = this.state;
        if (legacyTextFieldState != null) {
            legacyTextFieldState.showFloatingToolbar$delegate.setValue(Boolean.valueOf(z));
        }
        if (z) {
            showSelectionToolbar$foundation();
        } else {
            hideSelectionToolbar$foundation();
        }
    }
}
