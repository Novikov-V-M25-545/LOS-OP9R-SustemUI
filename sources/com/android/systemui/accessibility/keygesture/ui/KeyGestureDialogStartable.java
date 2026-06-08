package com.android.systemui.accessibility.keygesture.ui;

import android.text.Annotation;
import android.text.Spanned;
import androidx.compose.foundation.text.InlineTextContent;
import androidx.compose.foundation.text.InlineTextContentKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.Placeholder;
import androidx.compose.ui.unit.TextUnitKt;
import com.android.internal.accessibility.util.FrameworkObjectProvider;
import com.android.internal.accessibility.util.TtsPrompt;
import com.android.systemui.CoreStartable;
import com.android.systemui.accessibility.keygesture.domain.KeyGestureDialogInteractor;
import com.android.systemui.accessibility.keygesture.domain.KeyGestureDialogInteractor$special$$inlined$map$1;
import com.android.systemui.accessibility.keygesture.shared.model.KeyGestureConfirmInfo;
import com.android.systemui.statusbar.phone.ComponentSystemUIDialog;
import com.android.systemui.statusbar.phone.SystemUIDialogFactory;
import com.android.systemui.statusbar.phone.SystemUIDialogFactoryExtKt;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import java.util.Collections;
import java.util.Map;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ArrayIterator;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import lineageos.hardware.LineageHardwareManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class KeyGestureDialogStartable implements CoreStartable {
    public ComponentSystemUIDialog currentDialog;
    public final SystemUIDialogFactory dialogFactory;
    public final KeyGestureDialogInteractor interactor;
    public final CoroutineScope mainScope;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class DefaultDialogDelegate extends BaseDialogDelegate {
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class ScreenReaderDialogDelegate extends BaseDialogDelegate {
        public TtsPrompt ttsPrompt;

        @Override // com.android.systemui.accessibility.keygesture.ui.KeyGestureDialogStartable.BaseDialogDelegate
        public final void onDialogCreated(KeyGestureConfirmInfo keyGestureConfirmInfo) {
            CharSequence charSequence = keyGestureConfirmInfo.contentText;
            KeyGestureDialogInteractor keyGestureDialogInteractor = this.interactor;
            keyGestureDialogInteractor.getClass();
            this.ttsPrompt = new TtsPrompt(keyGestureDialogInteractor.context, keyGestureDialogInteractor.handler, new FrameworkObjectProvider(), charSequence);
        }

        @Override // com.android.systemui.accessibility.keygesture.ui.KeyGestureDialogStartable.BaseDialogDelegate
        public final void onDialogDismissed() {
            TtsPrompt ttsPrompt = this.ttsPrompt;
            if (ttsPrompt != null) {
                ttsPrompt.dismiss();
            }
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.accessibility.keygesture.ui.KeyGestureDialogStartable$start$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        /* JADX INFO: renamed from: com.android.systemui.accessibility.keygesture.ui.KeyGestureDialogStartable$start$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class C00391 extends SuspendLambda implements Function2 {
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ KeyGestureDialogStartable this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C00391(KeyGestureDialogStartable keyGestureDialogStartable, Continuation continuation) {
                super(2, continuation);
                this.this$0 = keyGestureDialogStartable;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                C00391 c00391 = new C00391(this.this$0, continuation);
                c00391.L$0 = obj;
                return c00391;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                C00391 c00391 = (C00391) create((KeyGestureConfirmInfo) obj, (Continuation) obj2);
                Unit unit = Unit.INSTANCE;
                c00391.invokeSuspend(unit);
                return unit;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                BaseDialogDelegate screenReaderDialogDelegate;
                KeyGestureConfirmInfo keyGestureConfirmInfo = (KeyGestureConfirmInfo) this.L$0;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                KeyGestureDialogStartable keyGestureDialogStartable = this.this$0;
                if (keyGestureDialogStartable.currentDialog == null && keyGestureConfirmInfo != null) {
                    int i = keyGestureConfirmInfo.keyGestureType;
                    KeyGestureDialogInteractor keyGestureDialogInteractor = keyGestureDialogStartable.interactor;
                    int i2 = 1;
                    if (i == 63) {
                        screenReaderDialogDelegate = new ScreenReaderDialogDelegate(keyGestureDialogInteractor);
                    } else if (i == 72) {
                        VoiceAccessDialogDelegate voiceAccessDialogDelegate = new VoiceAccessDialogDelegate(keyGestureDialogInteractor, i2);
                        voiceAccessDialogDelegate.negativeButtonTextId = R.string.accessibility_key_gesture_magnification_dialog_negative_button_text;
                        voiceAccessDialogDelegate.positiveButtonTextId = R.string.accessibility_key_gesture_magnification_dialog_positive_button_text;
                        VarHandle.storeStoreFence();
                        screenReaderDialogDelegate = voiceAccessDialogDelegate;
                    } else if (i != 76) {
                        screenReaderDialogDelegate = new DefaultDialogDelegate(keyGestureDialogInteractor);
                    } else {
                        VoiceAccessDialogDelegate voiceAccessDialogDelegate2 = new VoiceAccessDialogDelegate(keyGestureDialogInteractor, 0);
                        voiceAccessDialogDelegate2.negativeButtonTextId = R.string.accessibility_key_gesture_shortcut_not_yet_enabled_negative_button_text;
                        voiceAccessDialogDelegate2.positiveButtonTextId = R.string.accessibility_key_gesture_shortcut_not_yet_enabled_positive_button_text;
                        VarHandle.storeStoreFence();
                        screenReaderDialogDelegate = voiceAccessDialogDelegate2;
                    }
                    SystemUIDialogFactory systemUIDialogFactory = keyGestureDialogStartable.dialogFactory;
                    KeyGestureDialogStartable$$ExternalSyntheticLambda0 keyGestureDialogStartable$$ExternalSyntheticLambda0 = new KeyGestureDialogStartable$$ExternalSyntheticLambda0();
                    keyGestureDialogStartable$$ExternalSyntheticLambda0.f$0 = keyGestureConfirmInfo;
                    keyGestureDialogStartable$$ExternalSyntheticLambda0.f$1 = keyGestureDialogStartable;
                    keyGestureDialogStartable$$ExternalSyntheticLambda0.f$2 = screenReaderDialogDelegate;
                    VarHandle.storeStoreFence();
                    ComponentSystemUIDialog componentSystemUIDialogCreate$default = SystemUIDialogFactoryExtKt.create$default(systemUIDialogFactory, null, 0, null, null, ComposableLambdaKt.composableLambdaInstance(-2031388020, true, keyGestureDialogStartable$$ExternalSyntheticLambda0), 31);
                    keyGestureDialogStartable.currentDialog = componentSystemUIDialogCreate$default;
                    screenReaderDialogDelegate.onDialogCreated(keyGestureConfirmInfo);
                    KeyGestureDialogStartable$createDialog$2$1 keyGestureDialogStartable$createDialog$2$1 = new KeyGestureDialogStartable$createDialog$2$1();
                    keyGestureDialogStartable$createDialog$2$1.$delegate = screenReaderDialogDelegate;
                    keyGestureDialogStartable$createDialog$2$1.$keyGestureConfirmInfo = keyGestureConfirmInfo;
                    VarHandle.storeStoreFence();
                    componentSystemUIDialogCreate$default.setOnCancelListener(keyGestureDialogStartable$createDialog$2$1);
                    KeyGestureDialogStartable$createDialog$2$2 keyGestureDialogStartable$createDialog$2$2 = new KeyGestureDialogStartable$createDialog$2$2();
                    keyGestureDialogStartable$createDialog$2$2.$delegate = screenReaderDialogDelegate;
                    keyGestureDialogStartable$createDialog$2$2.$keyGestureConfirmInfo = keyGestureConfirmInfo;
                    keyGestureDialogStartable$createDialog$2$2.this$0 = keyGestureDialogStartable;
                    VarHandle.storeStoreFence();
                    componentSystemUIDialogCreate$default.setOnDismissListener(keyGestureDialogStartable$createDialog$2$2);
                    componentSystemUIDialogCreate$default.show();
                }
                return Unit.INSTANCE;
            }
        }

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return KeyGestureDialogStartable.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                KeyGestureDialogStartable keyGestureDialogStartable = KeyGestureDialogStartable.this;
                KeyGestureDialogInteractor$special$$inlined$map$1 keyGestureDialogInteractor$special$$inlined$map$1 = keyGestureDialogStartable.interactor.keyGestureConfirmDialogRequest;
                C00391 c00391 = new C00391(keyGestureDialogStartable, null);
                this.label = 1;
                if (FlowKt.collectLatest(keyGestureDialogInteractor$special$$inlined$map$1, c00391, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    public KeyGestureDialogStartable(KeyGestureDialogInteractor keyGestureDialogInteractor, SystemUIDialogFactory systemUIDialogFactory, CoroutineScope coroutineScope) {
        this.interactor = keyGestureDialogInteractor;
        this.dialogFactory = systemUIDialogFactory;
        this.mainScope = coroutineScope;
    }

    public final void TextWithIcon(CharSequence charSequence, Composer composer, int i) {
        Composer composer2;
        int i2;
        AnnotatedString annotatedString;
        Composer composerStartRestartGroup = composer.startRestartGroup(285295757);
        int i3 = i | (composerStartRestartGroup.changedInstance(charSequence) ? 4 : 2) | (composerStartRestartGroup.changed(R.drawable.ic_ksh_key_meta) ? 32 : 16) | (composerStartRestartGroup.changedInstance(this) ? LineageHardwareManager.FEATURE_SUNLIGHT_ENHANCEMENT : 128);
        int i4 = 0;
        if (composerStartRestartGroup.shouldExecute((i3 & 147) != 146, i3 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.accessibility.keygesture.ui.KeyGestureDialogStartable.TextWithIcon (KeyGestureDialogStartable.kt:298)");
            }
            Placeholder placeholder = new Placeholder(7, TextUnitKt.getSp(20), TextUnitKt.getSp(20));
            KeyGestureDialogStartable$$ExternalSyntheticLambda6 keyGestureDialogStartable$$ExternalSyntheticLambda6 = new KeyGestureDialogStartable$$ExternalSyntheticLambda6();
            VarHandle.storeStoreFence();
            Pair pair = new Pair("iconInlineContentId", new InlineTextContent(placeholder, ComposableLambdaKt.rememberComposableLambda(-1066319763, true, keyGestureDialogStartable$$ExternalSyntheticLambda6, composerStartRestartGroup, 54)));
            Map mapSingletonMap = Collections.singletonMap(pair.getFirst(), pair.getSecond());
            Spanned spanned = charSequence instanceof Spanned ? (Spanned) charSequence : null;
            if (spanned == null) {
                annotatedString = new AnnotatedString(charSequence.toString());
            } else {
                Annotation[] annotationArr = (Annotation[]) spanned.getSpans(0, spanned.length(), Annotation.class);
                AnnotatedString.Builder builder = new AnnotatedString.Builder();
                ArrayIterator it = ArrayIteratorKt.iterator(annotationArr);
                while (it.hasNext()) {
                    Annotation annotation = (Annotation) it.next();
                    if (Intrinsics.areEqual(annotation.getKey(), "id") && Intrinsics.areEqual(annotation.getValue(), "action_key_icon")) {
                        int spanStart = spanned.getSpanStart(annotation);
                        int spanEnd = spanned.getSpanEnd(annotation);
                        builder.append(spanned.subSequence(i4, spanStart).toString());
                        InlineTextContentKt.appendInlineContent$default(builder, "iconInlineContentId");
                        i4 = spanEnd;
                    }
                }
                if (i4 < spanned.length()) {
                    builder.append(spanned.subSequence(i4, spanned.length()).toString());
                }
                annotatedString = builder.toAnnotatedString();
            }
            composer2 = composerStartRestartGroup;
            i2 = 2;
            TextKt.m311TextZ58ophY(annotatedString, null, 0L, 0L, 0L, null, 0L, 0, false, 0, 0, mapSingletonMap, null, null, composer2, 0, 0, 458750);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer2 = composerStartRestartGroup;
            i2 = 2;
            composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            KeyGestureDialogStartable$$ExternalSyntheticLambda3 keyGestureDialogStartable$$ExternalSyntheticLambda3 = new KeyGestureDialogStartable$$ExternalSyntheticLambda3(i2);
            keyGestureDialogStartable$$ExternalSyntheticLambda3.f$0 = this;
            keyGestureDialogStartable$$ExternalSyntheticLambda3.f$1 = charSequence;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(keyGestureDialogStartable$$ExternalSyntheticLambda3);
        }
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        BuildersKt.launch$default(this.mainScope, null, null, new AnonymousClass1(null), 3);
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public abstract class BaseDialogDelegate {
        public final KeyGestureDialogInteractor interactor;

        public BaseDialogDelegate(KeyGestureDialogInteractor keyGestureDialogInteractor) {
            this.interactor = keyGestureDialogInteractor;
        }

        public int getNegativeButtonTextId() {
            return android.R.string.cancel;
        }

        public int getPositiveButtonTextId() {
            return R.string.accessibility_key_gesture_dialog_positive_button_text;
        }

        public void onPositiveButtonClick(KeyGestureConfirmInfo keyGestureConfirmInfo) {
            this.interactor.enableShortcutsForTargets(keyGestureConfirmInfo.targetName, true);
        }

        public void onDialogCanceled(KeyGestureConfirmInfo keyGestureConfirmInfo) {
        }

        public void onDialogCreated(KeyGestureConfirmInfo keyGestureConfirmInfo) {
        }

        public void onDialogDismissed() {
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class VoiceAccessDialogDelegate extends BaseDialogDelegate {
        public final /* synthetic */ int $r8$classId;
        public int negativeButtonTextId;
        public int positiveButtonTextId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public /* synthetic */ VoiceAccessDialogDelegate(KeyGestureDialogInteractor keyGestureDialogInteractor, int i) {
            super(keyGestureDialogInteractor);
            this.$r8$classId = i;
        }

        @Override // com.android.systemui.accessibility.keygesture.ui.KeyGestureDialogStartable.BaseDialogDelegate
        public final int getNegativeButtonTextId() {
            switch (this.$r8$classId) {
            }
            return this.negativeButtonTextId;
        }

        @Override // com.android.systemui.accessibility.keygesture.ui.KeyGestureDialogStartable.BaseDialogDelegate
        public final int getPositiveButtonTextId() {
            switch (this.$r8$classId) {
            }
            return this.positiveButtonTextId;
        }

        @Override // com.android.systemui.accessibility.keygesture.ui.KeyGestureDialogStartable.BaseDialogDelegate
        public void onDialogCanceled(KeyGestureConfirmInfo keyGestureConfirmInfo) {
            switch (this.$r8$classId) {
                case 1:
                    this.interactor.enableShortcutsForTargets(keyGestureConfirmInfo.targetName, false);
                    break;
            }
        }

        @Override // com.android.systemui.accessibility.keygesture.ui.KeyGestureDialogStartable.BaseDialogDelegate
        public void onDialogCreated(KeyGestureConfirmInfo keyGestureConfirmInfo) {
            switch (this.$r8$classId) {
                case 1:
                    String str = keyGestureConfirmInfo.targetName;
                    KeyGestureDialogInteractor keyGestureDialogInteractor = this.interactor;
                    keyGestureDialogInteractor.enableShortcutsForTargets(str, true);
                    int i = keyGestureConfirmInfo.displayId;
                    if (i == -1) {
                        keyGestureDialogInteractor.getClass();
                    } else {
                        keyGestureDialogInteractor.repository.accessibilityManager.enableMagnificationAndZoomIn(i);
                    }
                    break;
            }
        }

        @Override // com.android.systemui.accessibility.keygesture.ui.KeyGestureDialogStartable.BaseDialogDelegate
        public void onPositiveButtonClick(KeyGestureConfirmInfo keyGestureConfirmInfo) {
            switch (this.$r8$classId) {
                case 1:
                    break;
                default:
                    super.onPositiveButtonClick(keyGestureConfirmInfo);
                    break;
            }
        }

        private final void onPositiveButtonClick$com$android$systemui$accessibility$keygesture$ui$KeyGestureDialogStartable$MagnifyMagnificationDialogDelegate(KeyGestureConfirmInfo keyGestureConfirmInfo) {
        }
    }

    public static /* synthetic */ void getCurrentDialog$annotations() {
    }

    public static /* synthetic */ void getDialogType$annotations() {
    }
}
