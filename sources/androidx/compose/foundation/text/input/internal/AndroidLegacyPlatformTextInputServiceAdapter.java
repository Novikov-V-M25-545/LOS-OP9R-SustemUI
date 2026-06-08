package androidx.compose.foundation.text.input.internal;

import android.view.View;
import android.view.inputmethod.CursorAnchorInfo;
import androidx.compose.foundation.MagnifierNode$onAttach$1$$ExternalSyntheticLambda0;
import androidx.compose.foundation.internal.InlineClassHelperKt;
import androidx.compose.foundation.text.LegacyTextFieldState$$ExternalSyntheticLambda1;
import androidx.compose.foundation.text.TextFieldDelegate$Companion$$ExternalSyntheticLambda0;
import androidx.compose.foundation.text.TextFieldDelegate$Companion$updateTextLayoutResult$1$1$1;
import androidx.compose.runtime.MonotonicFrameClockKt;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.graphics.Matrix;
import androidx.compose.ui.node.CompositionLocalConsumerModifierNodeKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.DelegatingSoftwareKeyboardController;
import androidx.compose.ui.platform.PlatformTextInputSession;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.input.ImeOptions;
import androidx.compose.ui.text.input.OffsetMapping;
import androidx.compose.ui.text.input.PlatformTextInputService;
import androidx.compose.ui.text.input.TextFieldValue;
import java.lang.invoke.VarHandle;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import kotlin.KotlinNothingValueException;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.StandaloneCoroutine;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.SharedFlowImpl;
import kotlinx.coroutines.flow.SharedFlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class AndroidLegacyPlatformTextInputServiceAdapter implements PlatformTextInputService {
    public SharedFlowImpl backingStylusHandwritingTrigger;
    public LegacyTextInputMethodRequest currentRequest;
    public StandaloneCoroutine job;
    public LegacyPlatformTextInputServiceAdapter$LegacyPlatformTextInputNode textInputModifierNode;

    /* JADX INFO: renamed from: androidx.compose.foundation.text.input.internal.AndroidLegacyPlatformTextInputServiceAdapter$startInput$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ Function1 $initializeRequest;
        final /* synthetic */ LegacyPlatformTextInputServiceAdapter$LegacyPlatformTextInputNode $node;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ AndroidLegacyPlatformTextInputServiceAdapter this$0;

        /* JADX INFO: renamed from: androidx.compose.foundation.text.input.internal.AndroidLegacyPlatformTextInputServiceAdapter$startInput$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class AnonymousClass1 extends SuspendLambda implements Function2 {
            final /* synthetic */ PlatformTextInputSession $$this$launchTextInputSession;
            final /* synthetic */ Function1 $initializeRequest;
            final /* synthetic */ LegacyPlatformTextInputServiceAdapter$LegacyPlatformTextInputNode $node;
            private /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ AndroidLegacyPlatformTextInputServiceAdapter this$0;

            /* JADX INFO: renamed from: androidx.compose.foundation.text.input.internal.AndroidLegacyPlatformTextInputServiceAdapter$startInput$2$1$1, reason: invalid class name and collision with other inner class name */
            /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
            final class C00151 extends SuspendLambda implements Function2 {
                final /* synthetic */ InputMethodManager $inputMethodManager;
                int label;
                final /* synthetic */ AndroidLegacyPlatformTextInputServiceAdapter this$0;

                /* JADX INFO: renamed from: androidx.compose.foundation.text.input.internal.AndroidLegacyPlatformTextInputServiceAdapter$startInput$2$1$1$2, reason: invalid class name and collision with other inner class name */
                /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
                public final class C00162 implements FlowCollector {
                    public /* synthetic */ InputMethodManager $inputMethodManager;

                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj, Continuation continuation) {
                        InputMethodManagerImpl inputMethodManagerImpl = (InputMethodManagerImpl) this.$inputMethodManager;
                        inputMethodManagerImpl.getImm().startStylusHandwriting(inputMethodManagerImpl.view);
                        return Unit.INSTANCE;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C00151(AndroidLegacyPlatformTextInputServiceAdapter androidLegacyPlatformTextInputServiceAdapter, InputMethodManager inputMethodManager, Continuation continuation) {
                    super(2, continuation);
                    this.this$0 = androidLegacyPlatformTextInputServiceAdapter;
                    this.$inputMethodManager = inputMethodManager;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new C00151(this.this$0, this.$inputMethodManager, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) throws Throwable {
                    ((C00151) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                    return CoroutineSingletons.COROUTINE_SUSPENDED;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) throws Throwable {
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        MagnifierNode$onAttach$1$$ExternalSyntheticLambda0 magnifierNode$onAttach$1$$ExternalSyntheticLambda0 = new MagnifierNode$onAttach$1$$ExternalSyntheticLambda0();
                        this.label = 1;
                        if (MonotonicFrameClockKt.withFrameMillis(magnifierNode$onAttach$1$$ExternalSyntheticLambda0, this) == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    } else {
                        if (i != 1) {
                            if (i != 2) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            throw AndroidLegacyPlatformTextInputServiceAdapter$startInput$2$1$1$$ExternalSyntheticOutline0.m(obj);
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    AndroidLegacyPlatformTextInputServiceAdapter androidLegacyPlatformTextInputServiceAdapter = this.this$0;
                    SharedFlowImpl sharedFlowImplMutableSharedFlow$default = androidLegacyPlatformTextInputServiceAdapter.backingStylusHandwritingTrigger;
                    if (sharedFlowImplMutableSharedFlow$default == null) {
                        sharedFlowImplMutableSharedFlow$default = SharedFlowKt.MutableSharedFlow$default(1, 0, BufferOverflow.DROP_LATEST, 2);
                        androidLegacyPlatformTextInputServiceAdapter.backingStylusHandwritingTrigger = sharedFlowImplMutableSharedFlow$default;
                    }
                    InputMethodManager inputMethodManager = this.$inputMethodManager;
                    C00162 c00162 = new C00162();
                    c00162.$inputMethodManager = inputMethodManager;
                    VarHandle.storeStoreFence();
                    this.label = 2;
                    SharedFlowImpl.collect$suspendImpl(sharedFlowImplMutableSharedFlow$default, c00162, this);
                    return coroutineSingletons;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(PlatformTextInputSession platformTextInputSession, Function1 function1, AndroidLegacyPlatformTextInputServiceAdapter androidLegacyPlatformTextInputServiceAdapter, LegacyPlatformTextInputServiceAdapter$LegacyPlatformTextInputNode legacyPlatformTextInputServiceAdapter$LegacyPlatformTextInputNode, Continuation continuation) {
                super(2, continuation);
                this.$$this$launchTextInputSession = platformTextInputSession;
                this.$initializeRequest = function1;
                this.this$0 = androidLegacyPlatformTextInputServiceAdapter;
                this.$node = legacyPlatformTextInputServiceAdapter$LegacyPlatformTextInputNode;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$$this$launchTextInputSession, this.$initializeRequest, this.this$0, this.$node, continuation);
                anonymousClass1.L$0 = obj;
                return anonymousClass1;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                return CoroutineSingletons.COROUTINE_SUSPENDED;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i = this.label;
                final int i2 = 1;
                try {
                    if (i != 0) {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                        throw new KotlinNothingValueException();
                    }
                    ResultKt.throwOnFailure(obj);
                    CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                    InputMethodManager inputMethodManager = (InputMethodManager) ((LegacyPlatformTextInputServiceAdapter_androidKt$inputMethodManagerFactory$1) LegacyPlatformTextInputServiceAdapter_androidKt.inputMethodManagerFactory).invoke(this.$$this$launchTextInputSession.getView());
                    View view = this.$$this$launchTextInputSession.getView();
                    AndroidLegacyPlatformTextInputServiceAdapter$startInput$2$1$request$1 androidLegacyPlatformTextInputServiceAdapter$startInput$2$1$request$1 = new AndroidLegacyPlatformTextInputServiceAdapter$startInput$2$1$request$1(this.$node);
                    LegacyTextInputMethodRequest legacyTextInputMethodRequest = new LegacyTextInputMethodRequest();
                    legacyTextInputMethodRequest.view = view;
                    legacyTextInputMethodRequest.inputMethodManager = inputMethodManager;
                    final int i3 = 0;
                    legacyTextInputMethodRequest.onEditCommand = new Function1() { // from class: androidx.compose.foundation.text.input.internal.LegacyTextInputMethodRequest$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            switch (i3) {
                                case 0:
                                    break;
                                default:
                                    break;
                            }
                            return Unit.INSTANCE;
                        }
                    };
                    legacyTextInputMethodRequest.onImeActionPerformed = new Function1() { // from class: androidx.compose.foundation.text.input.internal.LegacyTextInputMethodRequest$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            switch (i2) {
                                case 0:
                                    break;
                                default:
                                    break;
                            }
                            return Unit.INSTANCE;
                        }
                    };
                    legacyTextInputMethodRequest.state = new TextFieldValue(4, TextRange.Zero, "");
                    legacyTextInputMethodRequest.imeOptions = ImeOptions.Default;
                    legacyTextInputMethodRequest.ics = new ArrayList();
                    LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
                    LegacyTextInputMethodRequest$$ExternalSyntheticLambda2 legacyTextInputMethodRequest$$ExternalSyntheticLambda2 = new LegacyTextInputMethodRequest$$ExternalSyntheticLambda2();
                    legacyTextInputMethodRequest$$ExternalSyntheticLambda2.f$0 = legacyTextInputMethodRequest;
                    VarHandle.storeStoreFence();
                    legacyTextInputMethodRequest.baseInputConnection$delegate = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, legacyTextInputMethodRequest$$ExternalSyntheticLambda2);
                    LegacyCursorAnchorInfoController legacyCursorAnchorInfoController = new LegacyCursorAnchorInfoController();
                    legacyCursorAnchorInfoController.localToScreen = androidLegacyPlatformTextInputServiceAdapter$startInput$2$1$request$1;
                    legacyCursorAnchorInfoController.inputMethodManager = inputMethodManager;
                    legacyCursorAnchorInfoController.lock = new Object();
                    legacyCursorAnchorInfoController.builder = new CursorAnchorInfo.Builder();
                    legacyCursorAnchorInfoController.matrix = Matrix.m450constructorimpl$default();
                    legacyCursorAnchorInfoController.androidMatrix = new android.graphics.Matrix();
                    VarHandle.storeStoreFence();
                    legacyTextInputMethodRequest.cursorAnchorInfoController = legacyCursorAnchorInfoController;
                    VarHandle.storeStoreFence();
                    BuildersKt.launch$default(coroutineScope, null, null, new C00151(this.this$0, inputMethodManager, null), 3);
                    Function1 function1 = this.$initializeRequest;
                    if (function1 != null) {
                        function1.invoke(legacyTextInputMethodRequest);
                    }
                    this.this$0.currentRequest = legacyTextInputMethodRequest;
                    PlatformTextInputSession platformTextInputSession = this.$$this$launchTextInputSession;
                    this.label = 1;
                    platformTextInputSession.startInputMethod(legacyTextInputMethodRequest, this);
                    return coroutineSingletons;
                } catch (Throwable th) {
                    this.this$0.currentRequest = null;
                    throw th;
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(Function1 function1, AndroidLegacyPlatformTextInputServiceAdapter androidLegacyPlatformTextInputServiceAdapter, LegacyPlatformTextInputServiceAdapter$LegacyPlatformTextInputNode legacyPlatformTextInputServiceAdapter$LegacyPlatformTextInputNode, Continuation continuation) {
            super(2, continuation);
            this.$initializeRequest = function1;
            this.this$0 = androidLegacyPlatformTextInputServiceAdapter;
            this.$node = legacyPlatformTextInputServiceAdapter$LegacyPlatformTextInputNode;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$initializeRequest, this.this$0, this.$node, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            ((AnonymousClass2) create((PlatformTextInputSession) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            return CoroutineSingletons.COROUTINE_SUSPENDED;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                AnonymousClass1 anonymousClass1 = new AnonymousClass1((PlatformTextInputSession) this.L$0, this.$initializeRequest, this.this$0, this.$node, null);
                this.label = 1;
                if (CoroutineScopeKt.coroutineScope(this, anonymousClass1) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            throw new KotlinNothingValueException();
        }
    }

    @Override // androidx.compose.ui.text.input.PlatformTextInputService
    public final void hideSoftwareKeyboard() {
        DelegatingSoftwareKeyboardController delegatingSoftwareKeyboardController;
        LegacyPlatformTextInputServiceAdapter$LegacyPlatformTextInputNode legacyPlatformTextInputServiceAdapter$LegacyPlatformTextInputNode = this.textInputModifierNode;
        if (legacyPlatformTextInputServiceAdapter$LegacyPlatformTextInputNode == null || (delegatingSoftwareKeyboardController = (DelegatingSoftwareKeyboardController) CompositionLocalConsumerModifierNodeKt.currentValueOf((LegacyAdaptingPlatformTextInputModifierNode) legacyPlatformTextInputServiceAdapter$LegacyPlatformTextInputNode, CompositionLocalsKt.LocalSoftwareKeyboardController)) == null) {
            return;
        }
        delegatingSoftwareKeyboardController.hide();
    }

    @Override // androidx.compose.ui.text.input.PlatformTextInputService
    public final void notifyFocusedRect(Rect rect) {
        android.graphics.Rect rect2;
        LegacyTextInputMethodRequest legacyTextInputMethodRequest = this.currentRequest;
        if (legacyTextInputMethodRequest != null) {
            legacyTextInputMethodRequest.focusedRect = new android.graphics.Rect(MathKt.roundToInt(rect.left), MathKt.roundToInt(rect.top), MathKt.roundToInt(rect.right), MathKt.roundToInt(rect.bottom));
            if (!legacyTextInputMethodRequest.ics.isEmpty() || (rect2 = legacyTextInputMethodRequest.focusedRect) == null) {
                return;
            }
            legacyTextInputMethodRequest.view.requestRectangleOnScreen(new android.graphics.Rect(rect2));
        }
    }

    @Override // androidx.compose.ui.text.input.PlatformTextInputService
    public final void showSoftwareKeyboard() {
        DelegatingSoftwareKeyboardController delegatingSoftwareKeyboardController;
        LegacyPlatformTextInputServiceAdapter$LegacyPlatformTextInputNode legacyPlatformTextInputServiceAdapter$LegacyPlatformTextInputNode = this.textInputModifierNode;
        if (legacyPlatformTextInputServiceAdapter$LegacyPlatformTextInputNode == null || (delegatingSoftwareKeyboardController = (DelegatingSoftwareKeyboardController) CompositionLocalConsumerModifierNodeKt.currentValueOf((LegacyAdaptingPlatformTextInputModifierNode) legacyPlatformTextInputServiceAdapter$LegacyPlatformTextInputNode, CompositionLocalsKt.LocalSoftwareKeyboardController)) == null) {
            return;
        }
        delegatingSoftwareKeyboardController.show();
    }

    public final void startInput(AndroidLegacyPlatformTextInputServiceAdapter$$ExternalSyntheticLambda0 androidLegacyPlatformTextInputServiceAdapter$$ExternalSyntheticLambda0) {
        LegacyPlatformTextInputServiceAdapter$LegacyPlatformTextInputNode legacyPlatformTextInputServiceAdapter$LegacyPlatformTextInputNode = this.textInputModifierNode;
        if (legacyPlatformTextInputServiceAdapter$LegacyPlatformTextInputNode == null) {
            return;
        }
        AnonymousClass2 anonymousClass2 = new AnonymousClass2(androidLegacyPlatformTextInputServiceAdapter$$ExternalSyntheticLambda0, this, legacyPlatformTextInputServiceAdapter$LegacyPlatformTextInputNode, null);
        LegacyAdaptingPlatformTextInputModifierNode legacyAdaptingPlatformTextInputModifierNode = (LegacyAdaptingPlatformTextInputModifierNode) legacyPlatformTextInputServiceAdapter$LegacyPlatformTextInputNode;
        this.job = legacyAdaptingPlatformTextInputModifierNode.isAttached ? BuildersKt.launch$default(legacyAdaptingPlatformTextInputModifierNode.getCoroutineScope(), null, CoroutineStart.UNDISPATCHED, new LegacyAdaptingPlatformTextInputModifierNode$launchTextInputSession$1(legacyAdaptingPlatformTextInputModifierNode, anonymousClass2, null), 1) : null;
    }

    @Override // androidx.compose.ui.text.input.PlatformTextInputService
    public final void stopInput() throws Throwable {
        StandaloneCoroutine standaloneCoroutine = this.job;
        if (standaloneCoroutine != null) {
            standaloneCoroutine.cancel(null);
        }
        this.job = null;
        SharedFlowImpl sharedFlowImplMutableSharedFlow$default = this.backingStylusHandwritingTrigger;
        if (sharedFlowImplMutableSharedFlow$default == null) {
            sharedFlowImplMutableSharedFlow$default = SharedFlowKt.MutableSharedFlow$default(1, 0, BufferOverflow.DROP_LATEST, 2);
            this.backingStylusHandwritingTrigger = sharedFlowImplMutableSharedFlow$default;
        }
        sharedFlowImplMutableSharedFlow$default.resetReplayCache();
    }

    public final void unregisterModifier(LegacyAdaptingPlatformTextInputModifierNode legacyAdaptingPlatformTextInputModifierNode) {
        if (this.textInputModifierNode != legacyAdaptingPlatformTextInputModifierNode) {
            InlineClassHelperKt.throwIllegalStateException("Expected textInputModifierNode to be " + legacyAdaptingPlatformTextInputModifierNode + " but was " + this.textInputModifierNode);
        }
        this.textInputModifierNode = null;
    }

    @Override // androidx.compose.ui.text.input.PlatformTextInputService
    public final void updateState(TextFieldValue textFieldValue, TextFieldValue textFieldValue2) {
        LegacyTextInputMethodRequest legacyTextInputMethodRequest = this.currentRequest;
        if (legacyTextInputMethodRequest != null) {
            boolean z = (TextRange.m675equalsimpl0(legacyTextInputMethodRequest.state.selection, textFieldValue2.selection) && Intrinsics.areEqual(legacyTextInputMethodRequest.state.composition, textFieldValue2.composition)) ? false : true;
            legacyTextInputMethodRequest.state = textFieldValue2;
            int size = ((ArrayList) legacyTextInputMethodRequest.ics).size();
            for (int i = 0; i < size; i++) {
                RecordingInputConnection recordingInputConnection = (RecordingInputConnection) ((WeakReference) ((ArrayList) legacyTextInputMethodRequest.ics).get(i)).get();
                if (recordingInputConnection != null) {
                    recordingInputConnection.textFieldValue = textFieldValue2;
                }
            }
            LegacyCursorAnchorInfoController legacyCursorAnchorInfoController = legacyTextInputMethodRequest.cursorAnchorInfoController;
            synchronized (legacyCursorAnchorInfoController.lock) {
                legacyCursorAnchorInfoController.textFieldValue = null;
                legacyCursorAnchorInfoController.offsetMapping = null;
                legacyCursorAnchorInfoController.textLayoutResult = null;
                legacyCursorAnchorInfoController.innerTextFieldBounds = null;
                legacyCursorAnchorInfoController.decorationBoxBounds = null;
            }
            if (Intrinsics.areEqual(textFieldValue, textFieldValue2)) {
                if (z) {
                    InputMethodManager inputMethodManager = legacyTextInputMethodRequest.inputMethodManager;
                    int iM679getMinimpl = TextRange.m679getMinimpl(textFieldValue2.selection);
                    int iM678getMaximpl = TextRange.m678getMaximpl(textFieldValue2.selection);
                    TextRange textRange = legacyTextInputMethodRequest.state.composition;
                    int iM679getMinimpl2 = textRange != null ? TextRange.m679getMinimpl(textRange.packedValue) : -1;
                    TextRange textRange2 = legacyTextInputMethodRequest.state.composition;
                    InputMethodManagerImpl inputMethodManagerImpl = (InputMethodManagerImpl) inputMethodManager;
                    inputMethodManagerImpl.getImm().updateSelection(inputMethodManagerImpl.view, iM679getMinimpl, iM678getMaximpl, iM679getMinimpl2, textRange2 != null ? TextRange.m678getMaximpl(textRange2.packedValue) : -1);
                    return;
                }
                return;
            }
            if (textFieldValue != null && (!Intrinsics.areEqual(textFieldValue.annotatedString.text, textFieldValue2.annotatedString.text) || (TextRange.m675equalsimpl0(textFieldValue.selection, textFieldValue2.selection) && !Intrinsics.areEqual(textFieldValue.composition, textFieldValue2.composition)))) {
                InputMethodManagerImpl inputMethodManagerImpl2 = (InputMethodManagerImpl) legacyTextInputMethodRequest.inputMethodManager;
                inputMethodManagerImpl2.getImm().restartInput(inputMethodManagerImpl2.view);
                return;
            }
            int size2 = ((ArrayList) legacyTextInputMethodRequest.ics).size();
            for (int i2 = 0; i2 < size2; i2++) {
                RecordingInputConnection recordingInputConnection2 = (RecordingInputConnection) ((WeakReference) ((ArrayList) legacyTextInputMethodRequest.ics).get(i2)).get();
                if (recordingInputConnection2 != null) {
                    TextFieldValue textFieldValue3 = legacyTextInputMethodRequest.state;
                    InputMethodManager inputMethodManager2 = legacyTextInputMethodRequest.inputMethodManager;
                    if (recordingInputConnection2.isActive) {
                        recordingInputConnection2.textFieldValue = textFieldValue3;
                        if (recordingInputConnection2.extractedTextMonitorMode) {
                            InputMethodManagerImpl inputMethodManagerImpl3 = (InputMethodManagerImpl) inputMethodManager2;
                            inputMethodManagerImpl3.getImm().updateExtractedText(inputMethodManagerImpl3.view, recordingInputConnection2.currentExtractedTextRequestToken, RecordingInputConnection_androidKt.access$toExtractedText(textFieldValue3));
                        }
                        TextRange textRange3 = textFieldValue3.composition;
                        long j = textFieldValue3.selection;
                        int iM679getMinimpl3 = textRange3 != null ? TextRange.m679getMinimpl(textRange3.packedValue) : -1;
                        TextRange textRange4 = textFieldValue3.composition;
                        InputMethodManagerImpl inputMethodManagerImpl4 = (InputMethodManagerImpl) inputMethodManager2;
                        inputMethodManagerImpl4.getImm().updateSelection(inputMethodManagerImpl4.view, TextRange.m679getMinimpl(j), TextRange.m678getMaximpl(j), iM679getMinimpl3, textRange4 != null ? TextRange.m678getMaximpl(textRange4.packedValue) : -1);
                    }
                }
            }
        }
    }

    @Override // androidx.compose.ui.text.input.PlatformTextInputService
    public final void updateTextLayoutResult(TextFieldValue textFieldValue, OffsetMapping offsetMapping, TextLayoutResult textLayoutResult, TextFieldDelegate$Companion$updateTextLayoutResult$1$1$1 textFieldDelegate$Companion$updateTextLayoutResult$1$1$1, Rect rect, Rect rect2) {
        LegacyTextInputMethodRequest legacyTextInputMethodRequest = this.currentRequest;
        if (legacyTextInputMethodRequest != null) {
            LegacyCursorAnchorInfoController legacyCursorAnchorInfoController = legacyTextInputMethodRequest.cursorAnchorInfoController;
            synchronized (legacyCursorAnchorInfoController.lock) {
                try {
                    legacyCursorAnchorInfoController.textFieldValue = textFieldValue;
                    legacyCursorAnchorInfoController.offsetMapping = offsetMapping;
                    legacyCursorAnchorInfoController.textLayoutResult = textLayoutResult;
                    legacyCursorAnchorInfoController.innerTextFieldBounds = rect;
                    legacyCursorAnchorInfoController.decorationBoxBounds = rect2;
                    if (legacyCursorAnchorInfoController.hasPendingImmediateRequest || legacyCursorAnchorInfoController.monitorEnabled) {
                        legacyCursorAnchorInfoController.updateCursorAnchorInfo();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @Override // androidx.compose.ui.text.input.PlatformTextInputService
    public final void startInput(TextFieldValue textFieldValue, ImeOptions imeOptions, TextFieldDelegate$Companion$$ExternalSyntheticLambda0 textFieldDelegate$Companion$$ExternalSyntheticLambda0, LegacyTextFieldState$$ExternalSyntheticLambda1 legacyTextFieldState$$ExternalSyntheticLambda1) {
        AndroidLegacyPlatformTextInputServiceAdapter$$ExternalSyntheticLambda0 androidLegacyPlatformTextInputServiceAdapter$$ExternalSyntheticLambda0 = new AndroidLegacyPlatformTextInputServiceAdapter$$ExternalSyntheticLambda0();
        androidLegacyPlatformTextInputServiceAdapter$$ExternalSyntheticLambda0.f$0 = textFieldValue;
        androidLegacyPlatformTextInputServiceAdapter$$ExternalSyntheticLambda0.f$1 = this;
        androidLegacyPlatformTextInputServiceAdapter$$ExternalSyntheticLambda0.f$2 = imeOptions;
        androidLegacyPlatformTextInputServiceAdapter$$ExternalSyntheticLambda0.f$3 = textFieldDelegate$Companion$$ExternalSyntheticLambda0;
        androidLegacyPlatformTextInputServiceAdapter$$ExternalSyntheticLambda0.f$4 = legacyTextFieldState$$ExternalSyntheticLambda1;
        VarHandle.storeStoreFence();
        startInput(androidLegacyPlatformTextInputServiceAdapter$$ExternalSyntheticLambda0);
    }

    @Override // androidx.compose.ui.text.input.PlatformTextInputService
    public final void startInput() {
        startInput(null);
    }
}
