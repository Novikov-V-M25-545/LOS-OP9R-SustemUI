package com.android.systemui.qs.composefragment;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Path;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import androidx.compose.foundation.DarkThemeKt;
import androidx.compose.foundation.ScrollState;
import androidx.compose.foundation.text.input.internal.AndroidLegacyPlatformTextInputServiceAdapter$startInput$2$1$1$$ExternalSyntheticOutline0;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ParcelableSnapshotMutableIntState;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.ComposeView;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.unit.IntRect;
import androidx.lifecycle.LifecycleKt;
import com.android.compose.theme.PlatformThemeKt;
import com.android.systemui.Dumpable;
import com.android.systemui.dagger.DaggerReferenceGlobalRootComponent;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.lifecycle.RepeatWhenAttachedKt;
import com.android.systemui.log.table.TableLogBuffer;
import com.android.systemui.media.controls.ui.controller.MediaViewLogger;
import com.android.systemui.plugins.qs.QS;
import com.android.systemui.plugins.qs.QSContainerController;
import com.android.systemui.qs.composefragment.FrameLayoutTouchPassthrough.AnonymousClass1;
import com.android.systemui.qs.composefragment.ui.NotificationScrimClipParams;
import com.android.systemui.qs.composefragment.viewmodel.QSFragmentComposeViewModel;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.android.systemui.util.DumpUtilsKt;
import com.android.systemui.util.LifecycleFragment;
import com.android.wm.shell.R;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.function.Consumer;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class QSFragmentCompose extends LifecycleFragment implements QS, Dumpable {
    public static final /* synthetic */ int $r8$clinit = 0;
    public final CoroutineDispatcher backgroundDispatcher;
    public IntRect bottomBarPositionInRoot;
    public final ConfigurationController configurationController;
    public final QSFragmentCompose$configurationListener$1 configurationListener;
    public final DumpManager dumpManager;
    public final MediaViewLogger mediaLogger;
    public final TableLogBuffer qsClippingTableLogBuffer;
    public final DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass179 qsFragmentComposeViewModelFactory;
    public QSFragmentComposeViewModel viewModel;
    public final StateFlowImpl scrollListener = StateFlowKt.MutableStateFlow(null);
    public final StateFlowImpl collapsedMediaVisibilityChangedListener = StateFlowKt.MutableStateFlow(null);
    public final StateFlowImpl heightListener = StateFlowKt.MutableStateFlow(null);
    public final StateFlowImpl qqsHeightListener = StateFlowKt.MutableStateFlow(null);
    public final StateFlowImpl qsContainerController = StateFlowKt.MutableStateFlow(null);
    public final StateFlowImpl qqsVisible = StateFlowKt.MutableStateFlow(Boolean.FALSE);
    public final Rect qqsPositionOnRoot = new Rect();
    public final Rect composeViewPositionOnScreen = new Rect();
    public final ScrollState scrollState = new ScrollState(0);
    public final int[] locationTemp = new int[2];
    public final ParcelableSnapshotMutableIntState bottomContentPadding$delegate = new ParcelableSnapshotMutableIntState(0);

    /* JADX INFO: renamed from: com.android.systemui.qs.composefragment.QSFragmentCompose$onCreate$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return QSFragmentCompose.this.new AnonymousClass1(continuation);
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
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                throw AndroidLegacyPlatformTextInputServiceAdapter$startInput$2$1$1$$ExternalSyntheticOutline0.m(obj);
            }
            ResultKt.throwOnFailure(obj);
            QSFragmentComposeViewModel qSFragmentComposeViewModel = QSFragmentCompose.this.viewModel;
            if (qSFragmentComposeViewModel == null) {
                qSFragmentComposeViewModel = null;
            }
            this.label = 1;
            qSFragmentComposeViewModel.activate(this);
            return coroutineSingletons;
        }
    }

    public QSFragmentCompose(DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass179 anonymousClass179, TableLogBuffer tableLogBuffer, DumpManager dumpManager, CoroutineDispatcher coroutineDispatcher, MediaViewLogger mediaViewLogger, ConfigurationController configurationController) {
        this.qsFragmentComposeViewModelFactory = anonymousClass179;
        this.qsClippingTableLogBuffer = tableLogBuffer;
        this.dumpManager = dumpManager;
        this.backgroundDispatcher = coroutineDispatcher;
        this.mediaLogger = mediaViewLogger;
        this.configurationController = configurationController;
        long j = 0;
        long j2 = (j & 4294967295L) | (j << 32);
        int i = (int) (j2 >> 32);
        int i2 = (int) (j2 & 4294967295L);
        this.bottomBarPositionInRoot = new IntRect(i, i2, i, i2);
        QSFragmentCompose$configurationListener$1 qSFragmentCompose$configurationListener$1 = new QSFragmentCompose$configurationListener$1();
        qSFragmentCompose$configurationListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.configurationListener = qSFragmentCompose$configurationListener$1;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0058  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void BrightnessSlider(com.android.systemui.qs.composefragment.viewmodel.QSFragmentComposeViewModel r8, com.android.compose.animation.scene.SceneTransitionLayoutState r9, androidx.compose.runtime.Composer r10, int r11) {
        /*
            Method dump skipped, instruction units count: 326
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.composefragment.QSFragmentCompose.BrightnessSlider(com.android.systemui.qs.composefragment.viewmodel.QSFragmentComposeViewModel, com.android.compose.animation.scene.SceneTransitionLayoutState, androidx.compose.runtime.Composer, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0134  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void CollapsableQuickSettingsSTL(androidx.compose.runtime.Composer r14, int r15) {
        /*
            Method dump skipped, instruction units count: 371
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.composefragment.QSFragmentCompose.CollapsableQuickSettingsSTL(androidx.compose.runtime.Composer, int):void");
    }

    public final void Content(Modifier modifier, Composer composer, int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(-155386605);
        int i2 = i | (composerStartRestartGroup.changedInstance(this) ? 32 : 16);
        int i3 = 0;
        int i4 = 1;
        if (composerStartRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.qs.composefragment.QSFragmentCompose.Content (QSFragmentCompose.kt:286)");
            }
            composerStartRestartGroup.startReplaceGroup(997332264);
            boolean zIsSystemInDarkTheme = DarkThemeKt.isSystemInDarkTheme(composerStartRestartGroup);
            composerStartRestartGroup.endReplaceGroup();
            QSFragmentCompose$$ExternalSyntheticLambda23 qSFragmentCompose$$ExternalSyntheticLambda23 = new QSFragmentCompose$$ExternalSyntheticLambda23(i3);
            qSFragmentCompose$$ExternalSyntheticLambda23.f$0 = modifier;
            qSFragmentCompose$$ExternalSyntheticLambda23.f$1 = this;
            VarHandle.storeStoreFence();
            PlatformThemeKt.PlatformTheme(zIsSystemInDarkTheme, ComposableLambdaKt.rememberComposableLambda(-834130851, true, qSFragmentCompose$$ExternalSyntheticLambda23, composerStartRestartGroup, 54), composerStartRestartGroup, 48, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            QSFragmentCompose$$ExternalSyntheticLambda23 qSFragmentCompose$$ExternalSyntheticLambda232 = new QSFragmentCompose$$ExternalSyntheticLambda23(i4);
            qSFragmentCompose$$ExternalSyntheticLambda232.f$1 = this;
            qSFragmentCompose$$ExternalSyntheticLambda232.f$0 = modifier;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(qSFragmentCompose$$ExternalSyntheticLambda232);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x006e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void EditModeElement(androidx.compose.ui.Modifier r8, androidx.compose.runtime.Composer r9, int r10) {
        /*
            r7 = this;
            r0 = 168832265(0xa102d09, float:6.941818E-33)
            androidx.compose.runtime.Composer r9 = r9.startRestartGroup(r0)
            r10 = r10 | 6
            boolean r0 = r9.changedInstance(r7)
            if (r0 == 0) goto L12
            r0 = 32
            goto L14
        L12:
            r0 = 16
        L14:
            r10 = r10 | r0
            r0 = r10 & 19
            r1 = 18
            r2 = 0
            r3 = 1
            if (r0 == r1) goto L1f
            r0 = r3
            goto L20
        L1f:
            r0 = r2
        L20:
            r10 = r10 & r3
            boolean r10 = r9.shouldExecute(r0, r10)
            if (r10 == 0) goto L92
            androidx.compose.ui.Modifier$Companion r8 = androidx.compose.ui.Modifier.Companion
            boolean r10 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r10 == 0) goto L34
            java.lang.String r10 = "com.android.systemui.qs.composefragment.QSFragmentCompose.EditModeElement (QSFragmentCompose.kt:994)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r10)
        L34:
            com.android.systemui.qs.composefragment.viewmodel.QSFragmentComposeViewModel r10 = r7.viewModel
            r0 = 0
            if (r10 != 0) goto L3a
            r10 = r0
        L3a:
            com.android.systemui.qs.ui.viewmodel.QuickSettingsContainerViewModel r10 = r10.containerViewModel
            com.android.systemui.qs.panels.ui.viewmodel.EditModeViewModel r10 = r10.editModeViewModel
            r1 = 0
            androidx.compose.ui.Modifier r1 = androidx.compose.foundation.layout.SizeKt.fillMaxWidth$default(r8, r1, r3, r0)
            java.lang.Object r4 = r9.rememberedValue()
            androidx.compose.runtime.Composer$Companion r5 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r6 = r5.getEmpty()
            if (r4 != r6) goto L57
            com.android.systemui.qs.composefragment.QSFragmentCompose$$ExternalSyntheticLambda38 r4 = new com.android.systemui.qs.composefragment.QSFragmentCompose$$ExternalSyntheticLambda38
            r4.<init>(r3)
            r9.updateRememberedValue(r4)
        L57:
            kotlin.jvm.functions.Function1 r4 = (kotlin.jvm.functions.Function1) r4
            r3 = 2
            androidx.compose.ui.Modifier r1 = com.android.compose.modifiers.PaddingKt.padding$default$1(r1, r4, r0, r3)
            boolean r3 = r9.changedInstance(r7)
            java.lang.Object r4 = r9.rememberedValue()
            if (r3 != 0) goto L6e
            java.lang.Object r3 = r5.getEmpty()
            if (r4 != r3) goto L7d
        L6e:
            com.android.systemui.qs.composefragment.QSFragmentCompose$$ExternalSyntheticLambda2 r4 = new com.android.systemui.qs.composefragment.QSFragmentCompose$$ExternalSyntheticLambda2
            r3 = 8
            r4.<init>(r3)
            r4.f$0 = r7
            java.lang.invoke.VarHandle.storeStoreFence()
            r9.updateRememberedValue(r4)
        L7d:
            kotlin.jvm.functions.Function1 r4 = (kotlin.jvm.functions.Function1) r4
            r3 = 13
            androidx.compose.ui.Modifier r0 = com.android.compose.modifiers.PaddingKt.padding$default(r1, r4, r0, r3)
            com.android.systemui.qs.panels.ui.compose.EditModeKt.EditMode(r10, r0, r9, r2)
            boolean r10 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r10 == 0) goto L95
            androidx.compose.runtime.ComposerKt.traceEventEnd()
            goto L95
        L92:
            r9.skipToGroupEnd()
        L95:
            androidx.compose.runtime.ScopeUpdateScope r9 = r9.endRestartGroup()
            if (r9 == 0) goto Lab
            com.android.systemui.qs.composefragment.QSFragmentCompose$$ExternalSyntheticLambda23 r10 = new com.android.systemui.qs.composefragment.QSFragmentCompose$$ExternalSyntheticLambda23
            r0 = 3
            r10.<init>(r0)
            r10.f$1 = r7
            r10.f$0 = r8
            java.lang.invoke.VarHandle.storeStoreFence()
            r9.updateScope(r10)
        Lab:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.composefragment.QSFragmentCompose.EditModeElement(androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01ad  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void QuickQuickSettingsElement(com.android.compose.animation.scene.ContentScope r18, androidx.compose.ui.Modifier r19, androidx.compose.runtime.Composer r20, int r21) {
        /*
            Method dump skipped, instruction units count: 836
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.composefragment.QSFragmentCompose.QuickQuickSettingsElement(com.android.compose.animation.scene.ContentScope, androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x0147  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void QuickSettingsElement(com.android.compose.animation.scene.ContentScope r18, androidx.compose.ui.Modifier r19, androidx.compose.runtime.Composer r20, int r21) {
        /*
            Method dump skipped, instruction units count: 404
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.composefragment.QSFragmentCompose.QuickSettingsElement(com.android.compose.animation.scene.ContentScope, androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, int):void");
    }

    @Override // com.android.systemui.plugins.qs.QS
    public final void closeCustomizer() {
        QSFragmentComposeViewModel qSFragmentComposeViewModel = this.viewModel;
        if (qSFragmentComposeViewModel == null) {
            qSFragmentComposeViewModel = null;
        }
        qSFragmentComposeViewModel.containerViewModel.editModeViewModel.stopEditing();
    }

    @Override // com.android.systemui.plugins.qs.QS
    public final void closeDetail() {
        closeCustomizer();
    }

    public final Modifier collapseExpandSemanticAction(Modifier modifier, String str) {
        QSFragmentComposeViewModel qSFragmentComposeViewModel = this.viewModel;
        if (qSFragmentComposeViewModel == null) {
            qSFragmentComposeViewModel = null;
        }
        Runnable runnable = qSFragmentComposeViewModel.collapseExpandAccessibilityAction;
        if (runnable != null) {
            QSFragmentCompose$$ExternalSyntheticLambda13 qSFragmentCompose$$ExternalSyntheticLambda13 = new QSFragmentCompose$$ExternalSyntheticLambda13(0);
            qSFragmentCompose$$ExternalSyntheticLambda13.f$0 = str;
            qSFragmentCompose$$ExternalSyntheticLambda13.f$1 = runnable;
            VarHandle.storeStoreFence();
            Modifier modifierSemantics = SemanticsModifierKt.semantics(modifier, false, qSFragmentCompose$$ExternalSyntheticLambda13);
            if (modifierSemantics != null) {
                return modifierSemantics;
            }
        }
        return modifier;
    }

    @Override // com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        PrintWriter printWriterAsIndenting = DumpUtilsKt.asIndenting(printWriter);
        printWriterAsIndenting.append("NotificationScrimClippingParams").println(":");
        printWriterAsIndenting.increaseIndent();
        try {
            View view = getView();
            QSFragmentComposeViewModel qSFragmentComposeViewModel = null;
            FrameLayoutTouchPassthrough frameLayoutTouchPassthrough = view instanceof FrameLayoutTouchPassthrough ? (FrameLayoutTouchPassthrough) view : null;
            Pair pair = frameLayoutTouchPassthrough != null ? (Pair) frameLayoutTouchPassthrough._clipData.getValue() : null;
            DumpUtilsKt.println(printWriterAsIndenting, "isEnabled", pair != null ? (Boolean) pair.getFirst() : null);
            View view2 = getView();
            FrameLayoutTouchPassthrough frameLayoutTouchPassthrough2 = view2 instanceof FrameLayoutTouchPassthrough ? (FrameLayoutTouchPassthrough) view2 : null;
            Pair pair2 = frameLayoutTouchPassthrough2 != null ? (Pair) frameLayoutTouchPassthrough2._clipData.getValue() : null;
            DumpUtilsKt.println(printWriterAsIndenting, "params", pair2 != null ? (NotificationScrimClipParams) pair2.getSecond() : null);
            printWriterAsIndenting.decreaseIndent();
            printWriterAsIndenting.append("QQS positioning").println(":");
            printWriterAsIndenting.increaseIndent();
            try {
                DumpUtilsKt.println(printWriterAsIndenting, "qqsHeight", getHeaderHeight() + "px");
                DumpUtilsKt.println(printWriterAsIndenting, "qqsTop", this.qqsPositionOnRoot.top + "px");
                DumpUtilsKt.println(printWriterAsIndenting, "qqsBottom", this.qqsPositionOnRoot.bottom + "px");
                DumpUtilsKt.println(printWriterAsIndenting, "qqsLeft", this.qqsPositionOnRoot.left + "px");
                DumpUtilsKt.println(printWriterAsIndenting, "qqsPositionOnRoot", this.qqsPositionOnRoot);
                Rect rect = new Rect();
                getHeaderBoundsOnScreen(rect);
                DumpUtilsKt.println(printWriterAsIndenting, "qqsPositionOnScreen", rect);
                printWriterAsIndenting.decreaseIndent();
                DumpUtilsKt.println(printWriterAsIndenting, "QQS visible", this.qqsVisible.getValue());
                DumpUtilsKt.println(printWriterAsIndenting, "bottom QS padding", Integer.valueOf(this.bottomContentPadding$delegate.getIntValue()));
                if (this.viewModel != null) {
                    printWriterAsIndenting.append("View Model").println(":");
                    printWriterAsIndenting.increaseIndent();
                    try {
                        QSFragmentComposeViewModel qSFragmentComposeViewModel2 = this.viewModel;
                        if (qSFragmentComposeViewModel2 != null) {
                            qSFragmentComposeViewModel = qSFragmentComposeViewModel2;
                        }
                        qSFragmentComposeViewModel.dump(printWriterAsIndenting, strArr);
                    } finally {
                    }
                }
            } finally {
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.android.systemui.plugins.qs.QS
    public final int getDesiredHeight() {
        View view = getView();
        if (view != null) {
            return view.getHeight();
        }
        return 0;
    }

    @Override // com.android.systemui.plugins.qs.QS
    public final View getHeader() {
        return null;
    }

    @Override // com.android.systemui.plugins.qs.QS
    public final int getHeaderBottom() {
        return this.qqsPositionOnRoot.bottom;
    }

    @Override // com.android.systemui.plugins.qs.QS
    public final void getHeaderBoundsOnScreen(Rect rect) {
        rect.set(this.qqsPositionOnRoot);
        View view = getView();
        if (view != null) {
            view.getBoundsOnScreen(this.composeViewPositionOnScreen);
        } else {
            this.composeViewPositionOnScreen.setEmpty();
        }
        Rect rect2 = this.composeViewPositionOnScreen;
        rect.offset(rect2.left, rect2.top);
    }

    @Override // com.android.systemui.plugins.qs.QS
    public final int getHeaderLeft() {
        return this.qqsPositionOnRoot.left;
    }

    @Override // com.android.systemui.plugins.qs.QS
    public final int getHeaderTop() {
        return this.qqsPositionOnRoot.top;
    }

    @Override // com.android.systemui.plugins.qs.QS
    public final int getHeightDiff() {
        QSFragmentComposeViewModel qSFragmentComposeViewModel = this.viewModel;
        if (qSFragmentComposeViewModel == null) {
            qSFragmentComposeViewModel = null;
        }
        return ((Number) qSFragmentComposeViewModel.qqsBottomPadding$delegate.getValue()).intValue() + (((Number) qSFragmentComposeViewModel.qsScrollHeight$delegate.getValue()).intValue() - qSFragmentComposeViewModel.getQqsHeight());
    }

    @Override // com.android.systemui.plugins.qs.QS
    public final int getQsMinExpansionHeight() {
        QSFragmentComposeViewModel qSFragmentComposeViewModel = this.viewModel;
        if (qSFragmentComposeViewModel == null) {
            qSFragmentComposeViewModel = null;
        }
        if (!qSFragmentComposeViewModel.isInSplitShade()) {
            QSFragmentComposeViewModel qSFragmentComposeViewModel2 = this.viewModel;
            return (qSFragmentComposeViewModel2 != null ? qSFragmentComposeViewModel2 : null).getQqsHeight();
        }
        View view = getView();
        if (view != null) {
            view.getLocationOnScreen(this.locationTemp);
        }
        float f = this.locationTemp[1];
        View view2 = getView();
        int translationY = (int) (f - (view2 != null ? view2.getTranslationY() : 0.0f));
        View view3 = getView();
        return translationY + (view3 != null ? view3.getHeight() : 0);
    }

    @Override // com.android.systemui.plugins.qs.QS
    public final boolean isCustomizing() {
        QSFragmentComposeViewModel qSFragmentComposeViewModel = this.viewModel;
        if (qSFragmentComposeViewModel == null) {
            qSFragmentComposeViewModel = null;
        }
        return qSFragmentComposeViewModel.isEditing();
    }

    @Override // com.android.systemui.plugins.qs.QS
    public final boolean isFullyCollapsed() {
        QSFragmentComposeViewModel qSFragmentComposeViewModel = this.viewModel;
        if (qSFragmentComposeViewModel == null) {
            qSFragmentComposeViewModel = null;
        }
        return ((Boolean) qSFragmentComposeViewModel.isQsFullyCollapsed$delegate.getValue()).booleanValue();
    }

    @Override // com.android.systemui.plugins.qs.QS
    public final boolean isHeaderShown() {
        return ((Boolean) this.qqsVisible.getValue()).booleanValue();
    }

    @Override // com.android.systemui.plugins.qs.QS
    public final boolean isShowingDetail() {
        return isCustomizing();
    }

    @Override // com.android.systemui.util.LifecycleFragment, android.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.viewModel = this.qsFragmentComposeViewModelFactory.create(LifecycleKt.getCoroutineScope(this.mLifecycle));
        BuildersKt.launch$default(LifecycleKt.getCoroutineScope(this.mLifecycle), null, null, new QSFragmentCompose$setListenerCollections$1(this, null), 3);
        BuildersKt.launch$default(LifecycleKt.getCoroutineScope(this.mLifecycle), null, null, new AnonymousClass1(null), 3);
    }

    @Override // android.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Context context = layoutInflater.getContext();
        context.getClass();
        ComposeView composeView = new ComposeView(context, null, 0, 6, null);
        composeView.setId(R.id.quick_settings_container);
        RepeatWhenAttachedKt.repeatWhenAttached$default(composeView, null, new QSFragmentCompose$onCreateView$composeView$1$1(composeView, this, null), 3);
        QSFragmentCompose$onCreateView$canScrollQs$1 qSFragmentCompose$onCreateView$canScrollQs$1 = new QSFragmentCompose$onCreateView$canScrollQs$1();
        qSFragmentCompose$onCreateView$canScrollQs$1.this$0 = this;
        VarHandle.storeStoreFence();
        QSFragmentComposeViewModel qSFragmentComposeViewModel = this.viewModel;
        QSFragmentCompose$onCreateView$frame$1 qSFragmentCompose$onCreateView$frame$1 = new QSFragmentCompose$onCreateView$frame$1(0, qSFragmentComposeViewModel == null ? null : qSFragmentComposeViewModel, QSFragmentComposeViewModel.class, "emitMotionEventForFalsingSwipeNested", "emitMotionEventForFalsingSwipeNested()V", 0);
        TableLogBuffer tableLogBuffer = this.qsClippingTableLogBuffer;
        CoroutineDispatcher coroutineDispatcher = this.backgroundDispatcher;
        QSFragmentCompose$$ExternalSyntheticLambda0 qSFragmentCompose$$ExternalSyntheticLambda0 = new QSFragmentCompose$$ExternalSyntheticLambda0(0);
        qSFragmentCompose$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        FrameLayoutTouchPassthrough frameLayoutTouchPassthrough = new FrameLayoutTouchPassthrough(context);
        frameLayoutTouchPassthrough.canScrollQs = qSFragmentCompose$onCreateView$canScrollQs$1;
        frameLayoutTouchPassthrough.emitMotionEventForFalsing = qSFragmentCompose$onCreateView$frame$1;
        frameLayoutTouchPassthrough.logBuffer = tableLogBuffer;
        frameLayoutTouchPassthrough.backgroundDispatcher = coroutineDispatcher;
        frameLayoutTouchPassthrough.isInBottomReservedArea = qSFragmentCompose$$ExternalSyntheticLambda0;
        frameLayoutTouchPassthrough.lastConfig = new Configuration(context.getResources().getConfiguration());
        RepeatWhenAttachedKt.repeatWhenAttached$default(frameLayoutTouchPassthrough, null, frameLayoutTouchPassthrough.new AnonymousClass1(null), 3);
        frameLayoutTouchPassthrough.currentClippingPath = new Path();
        frameLayoutTouchPassthrough._clipData = StateFlowKt.MutableStateFlow(new Pair(Boolean.FALSE, new NotificationScrimClipParams()));
        frameLayoutTouchPassthrough.touchSlop = ViewConfiguration.get(context).getScaledTouchSlop();
        VarHandle.storeStoreFence();
        frameLayoutTouchPassthrough.addView(composeView, -1, -1);
        return frameLayoutTouchPassthrough;
    }

    @Override // com.android.systemui.util.LifecycleFragment, android.app.Fragment
    public final void onStart() {
        super.onStart();
        QSFragmentComposeKt$instanceProvider$1 qSFragmentComposeKt$instanceProvider$1 = QSFragmentComposeKt.instanceProvider;
        int i = qSFragmentComposeKt$instanceProvider$1.currentId;
        qSFragmentComposeKt$instanceProvider$1.currentId = i + 1;
        BuildersKt.launch$default(LifecycleKt.getCoroutineScope(this.mLifecycle), null, null, new QSFragmentCompose$registerDumpable$1(this, i + "-QSFragmentCompose", null), 3);
    }

    @Override // com.android.systemui.plugins.qs.QS
    public final void setCollapseExpandAction(Runnable runnable) {
        QSFragmentComposeViewModel qSFragmentComposeViewModel = this.viewModel;
        if (qSFragmentComposeViewModel == null) {
            qSFragmentComposeViewModel = null;
        }
        qSFragmentComposeViewModel.collapseExpandAccessibilityAction = runnable;
    }

    @Override // com.android.systemui.plugins.qs.QS
    public final void setCollapsedMediaVisibilityChangedListener(Consumer consumer) {
        this.collapsedMediaVisibilityChangedListener.setValue(consumer);
    }

    @Override // com.android.systemui.plugins.qs.QS
    public final void setContainerController(QSContainerController qSContainerController) {
        this.qsContainerController.setValue(qSContainerController);
    }

    @Override // com.android.systemui.plugins.qs.QS
    public final void setExpanded(boolean z) {
        QSFragmentComposeViewModel qSFragmentComposeViewModel = this.viewModel;
        if (qSFragmentComposeViewModel == null) {
            qSFragmentComposeViewModel = null;
        }
        qSFragmentComposeViewModel.isQsExpanded$delegate.setValue(Boolean.valueOf(z));
    }

    @Override // com.android.systemui.plugins.qs.QS
    public final void setFancyClipping(int i, int i2, int i3, int i4, int i5, boolean z, boolean z2) {
        View view = getView();
        FrameLayoutTouchPassthrough frameLayoutTouchPassthrough = view instanceof FrameLayoutTouchPassthrough ? (FrameLayoutTouchPassthrough) view : null;
        if (frameLayoutTouchPassthrough != null) {
            Pair pair = new Pair(Boolean.valueOf(z), new NotificationScrimClipParams(i2, i4, z2 ? 0 : i, z2 ? 0 : i3, i5));
            if (Intrinsics.areEqual(frameLayoutTouchPassthrough._clipData.getValue(), pair)) {
                return;
            }
            StateFlowImpl stateFlowImpl = frameLayoutTouchPassthrough._clipData;
            stateFlowImpl.getClass();
            stateFlowImpl.updateState(null, pair);
            frameLayoutTouchPassthrough.dirtyClipData = true;
            frameLayoutTouchPassthrough.invalidate();
        }
    }

    @Override // com.android.systemui.plugins.qs.QS
    public final void setHeightOverride(int i) {
        QSFragmentComposeViewModel qSFragmentComposeViewModel = this.viewModel;
        if (qSFragmentComposeViewModel == null) {
            qSFragmentComposeViewModel = null;
        }
        qSFragmentComposeViewModel.heightOverride$delegate.setValue(Integer.valueOf(i));
    }

    @Override // com.android.systemui.plugins.qs.QS
    public final void setInSplitShade(boolean z) {
        QSFragmentComposeViewModel qSFragmentComposeViewModel = this.viewModel;
        if (qSFragmentComposeViewModel == null) {
            qSFragmentComposeViewModel = null;
        }
        qSFragmentComposeViewModel.isInSplitShade$delegate.setValue(Boolean.valueOf(z));
    }

    @Override // com.android.systemui.plugins.qs.QS
    public final void setIsNotificationPanelFullWidth(boolean z) {
        QSFragmentComposeViewModel qSFragmentComposeViewModel = this.viewModel;
        if (qSFragmentComposeViewModel == null) {
            qSFragmentComposeViewModel = null;
        }
        qSFragmentComposeViewModel.isSmallScreen$delegate.setValue(Boolean.valueOf(z));
    }

    @Override // com.android.systemui.plugins.qs.QS
    public final void setOverScrollAmount(int i) {
        QSFragmentComposeViewModel qSFragmentComposeViewModel = this.viewModel;
        if (qSFragmentComposeViewModel == null) {
            qSFragmentComposeViewModel = null;
        }
        qSFragmentComposeViewModel.overScrollAmount$delegate.setValue(Integer.valueOf(i));
    }

    @Override // com.android.systemui.plugins.qs.QS
    public final void setOverscrolling(boolean z) {
        QSFragmentComposeViewModel qSFragmentComposeViewModel = this.viewModel;
        if (qSFragmentComposeViewModel == null) {
            qSFragmentComposeViewModel = null;
        }
        qSFragmentComposeViewModel.isStackScrollerOverscrolling$delegate.setValue(Boolean.valueOf(z));
    }

    @Override // com.android.systemui.plugins.qs.QS
    public final void setPanelExpanded(boolean z) {
        QSFragmentComposeViewModel qSFragmentComposeViewModel = this.viewModel;
        if (qSFragmentComposeViewModel == null) {
            qSFragmentComposeViewModel = null;
        }
        qSFragmentComposeViewModel.isPanelExpanded$delegate.setValue(Boolean.valueOf(z));
    }

    @Override // com.android.systemui.plugins.qs.QS
    public final void setPanelView(QS.HeightListener heightListener) {
        this.heightListener.setValue(heightListener);
    }

    @Override // com.android.systemui.plugins.qs.QS
    public final void setQSContentPaddingBottom(int i) {
        this.bottomContentPadding$delegate.setIntValue(i);
    }

    @Override // com.android.systemui.plugins.qs.QS
    public final void setQqsHeightListener(QS.QqsHeightListener qqsHeightListener) {
        this.qqsHeightListener.setValue(qqsHeightListener);
    }

    @Override // com.android.systemui.plugins.qs.QS
    public final void setQsExpansion(float f, float f2, float f3, float f4) {
        QSFragmentComposeViewModel qSFragmentComposeViewModel = this.viewModel;
        if (qSFragmentComposeViewModel == null) {
            qSFragmentComposeViewModel = null;
        }
        if (f < 0.0f) {
            qSFragmentComposeViewModel.qsExpansion$delegate.setValue(Float.valueOf(-1.0f));
        } else {
            qSFragmentComposeViewModel.getClass();
            qSFragmentComposeViewModel.qsExpansion$delegate.setValue(Float.valueOf(RangesKt.coerceIn(f, 0.0f, 1.0f)));
        }
        QSFragmentComposeViewModel qSFragmentComposeViewModel2 = this.viewModel;
        if (qSFragmentComposeViewModel2 == null) {
            qSFragmentComposeViewModel2 = null;
        }
        qSFragmentComposeViewModel2.panelExpansionFraction$delegate.setValue(Float.valueOf(f2));
        QSFragmentComposeViewModel qSFragmentComposeViewModel3 = this.viewModel;
        if (qSFragmentComposeViewModel3 == null) {
            qSFragmentComposeViewModel3 = null;
        }
        qSFragmentComposeViewModel3.squishinessFraction$delegate.setValue(Float.valueOf(f4));
        QSFragmentComposeViewModel qSFragmentComposeViewModel4 = this.viewModel;
        (qSFragmentComposeViewModel4 != null ? qSFragmentComposeViewModel4 : null).proposedTranslation$delegate.setValue(Float.valueOf(f3));
    }

    @Override // com.android.systemui.plugins.qs.QS
    public final void setQsVisible(boolean z) {
        View view = getView();
        FrameLayoutTouchPassthrough frameLayoutTouchPassthrough = view instanceof FrameLayoutTouchPassthrough ? (FrameLayoutTouchPassthrough) view : null;
        if (frameLayoutTouchPassthrough != null && z != frameLayoutTouchPassthrough.qsVisible) {
            frameLayoutTouchPassthrough.qsVisible = z;
            frameLayoutTouchPassthrough.invalidate();
        }
        QSFragmentComposeViewModel qSFragmentComposeViewModel = this.viewModel;
        (qSFragmentComposeViewModel != null ? qSFragmentComposeViewModel : null).isQsVisible$delegate.setValue(Boolean.valueOf(z));
    }

    @Override // com.android.systemui.plugins.qs.QS
    public final void setScrollListener(QS.ScrollListener scrollListener) {
        this.scrollListener.setValue(scrollListener);
    }

    @Override // com.android.systemui.plugins.qs.QS
    public final void setShouldUpdateSquishinessOnMedia(boolean z) {
        QSFragmentComposeViewModel qSFragmentComposeViewModel = this.viewModel;
        if (qSFragmentComposeViewModel == null) {
            qSFragmentComposeViewModel = null;
        }
        qSFragmentComposeViewModel.shouldUpdateSquishinessOnMedia$delegate.setValue(Boolean.valueOf(z));
    }

    @Override // com.android.systemui.plugins.qs.QS
    public final void setTransitionToFullShadeProgress(boolean z, float f, float f2) {
        QSFragmentComposeViewModel qSFragmentComposeViewModel = this.viewModel;
        if (qSFragmentComposeViewModel == null) {
            qSFragmentComposeViewModel = null;
        }
        qSFragmentComposeViewModel.isTransitioningToFullShade$delegate.setValue(Boolean.valueOf(z));
        QSFragmentComposeViewModel qSFragmentComposeViewModel2 = this.viewModel;
        if (qSFragmentComposeViewModel2 == null) {
            qSFragmentComposeViewModel2 = null;
        }
        qSFragmentComposeViewModel2.lockscreenToShadeProgress$delegate.setValue(Float.valueOf(f));
        if (z) {
            QSFragmentComposeViewModel qSFragmentComposeViewModel3 = this.viewModel;
            (qSFragmentComposeViewModel3 != null ? qSFragmentComposeViewModel3 : null).squishinessFraction$delegate.setValue(Float.valueOf(f2));
        }
    }

    @Override // com.android.systemui.plugins.qs.QS
    public final void animateHeaderSlidingOut() {
    }

    @Override // com.android.systemui.plugins.qs.QS
    public final void hideImmediately() {
    }

    @Override // com.android.systemui.plugins.qs.QS
    public final void notifyCustomizeChanged() {
    }

    @Override // com.android.systemui.plugins.qs.QS
    public final void setHeaderClickable(boolean z) {
    }

    @Override // com.android.systemui.plugins.qs.QS
    public final void setHeaderListening(boolean z) {
    }

    @Override // com.android.systemui.plugins.qs.QS
    public final void setListening(boolean z) {
    }
}
