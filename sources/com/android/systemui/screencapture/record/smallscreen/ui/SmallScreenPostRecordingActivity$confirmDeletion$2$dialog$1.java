package com.android.systemui.screencapture.record.smallscreen.ui;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import com.android.systemui.dialog.ui.composable.AlertDialogContentKt;
import com.android.systemui.screencapture.common.ui.viewmodel.DrawableLoaderViewModel;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.CancellableContinuationImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class SmallScreenPostRecordingActivity$confirmDeletion$2$dialog$1 implements Function3 {
    public /* synthetic */ CancellableContinuationImpl $continuation;
    public /* synthetic */ DrawableLoaderViewModel $viewModel;

    /* JADX INFO: renamed from: com.android.systemui.screencapture.record.smallscreen.ui.SmallScreenPostRecordingActivity$confirmDeletion$2$dialog$1$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements Function2 {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ Object $viewModel;

        public /* synthetic */ AnonymousClass2(int i) {
            this.$r8$classId = i;
        }

        /* JADX WARN: Removed duplicated region for block: B:16:0x0040  */
        @Override // kotlin.jvm.functions.Function2
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invoke(java.lang.Object r13, java.lang.Object r14) {
            /*
                r12 = this;
                int r0 = r12.$r8$classId
                kotlin.Unit r1 = kotlin.Unit.INSTANCE
                r2 = 0
                r3 = 2
                r4 = 1
                switch(r0) {
                    case 0: goto L68;
                    default: goto La;
                }
            La:
                r10 = r13
                androidx.compose.runtime.Composer r10 = (androidx.compose.runtime.Composer) r10
                java.lang.Number r14 = (java.lang.Number) r14
                int r13 = r14.intValue()
                java.lang.Object r12 = r12.$viewModel
                com.android.systemui.statusbar.phone.SystemUIDialog r12 = (com.android.systemui.statusbar.phone.SystemUIDialog) r12
                r14 = r13 & 3
                if (r14 == r3) goto L1c
                r2 = r4
            L1c:
                r13 = r13 & r4
                boolean r13 = r10.shouldExecute(r2, r13)
                if (r13 == 0) goto L64
                boolean r13 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
                if (r13 == 0) goto L2e
                java.lang.String r13 = "com.android.systemui.screencapture.record.smallscreen.ui.SmallScreenPostRecordingActivity.confirmDeletion.<anonymous>.<anonymous>.<anonymous> (SmallScreenPostRecordingActivity.kt:237)"
                androidx.compose.runtime.ComposerKt.traceEventStart(r13)
            L2e:
                boolean r13 = r10.changedInstance(r12)
                java.lang.Object r14 = r10.rememberedValue()
                if (r13 != 0) goto L40
                androidx.compose.runtime.Composer$Companion r13 = androidx.compose.runtime.Composer.Companion
                java.lang.Object r13 = r13.getEmpty()
                if (r14 != r13) goto L4d
            L40:
                com.android.systemui.screencapture.record.smallscreen.ui.SmallScreenPostRecordingActivity$confirmDeletion$2$dialog$1$4$1$1 r14 = new com.android.systemui.screencapture.record.smallscreen.ui.SmallScreenPostRecordingActivity$confirmDeletion$2$dialog$1$4$1$1
                r14.<init>()
                r14.$dialog = r12
                java.lang.invoke.VarHandle.storeStoreFence()
                r10.updateRememberedValue(r14)
            L4d:
                r5 = r14
                kotlin.jvm.functions.Function0 r5 = (kotlin.jvm.functions.Function0) r5
                androidx.compose.runtime.internal.ComposableLambda r9 = com.android.systemui.screencapture.record.smallscreen.ui.ComposableSingletons$SmallScreenPostRecordingActivityKt.lambda$622580588
                r11 = 24576(0x6000, float:3.4438E-41)
                r6 = 0
                r7 = 0
                r8 = 0
                com.android.compose.PlatformButtonsKt.PlatformTextButton(r5, r6, r7, r8, r9, r10, r11)
                boolean r12 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
                if (r12 == 0) goto L67
                androidx.compose.runtime.ComposerKt.traceEventEnd()
                goto L67
            L64:
                r10.skipToGroupEnd()
            L67:
                return r1
            L68:
                r6 = r13
                androidx.compose.runtime.Composer r6 = (androidx.compose.runtime.Composer) r6
                java.lang.Number r14 = (java.lang.Number) r14
                int r13 = r14.intValue()
                r14 = r13 & 3
                if (r14 == r3) goto L76
                r2 = r4
            L76:
                r13 = r13 & r4
                boolean r13 = r6.shouldExecute(r2, r13)
                if (r13 == 0) goto Laf
                boolean r13 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
                if (r13 == 0) goto L88
                java.lang.String r13 = "com.android.systemui.screencapture.record.smallscreen.ui.SmallScreenPostRecordingActivity.confirmDeletion.<anonymous>.<anonymous>.<anonymous> (SmallScreenPostRecordingActivity.kt:217)"
                androidx.compose.runtime.ComposerKt.traceEventStart(r13)
            L88:
                java.lang.Object r12 = r12.$viewModel
                com.android.systemui.screencapture.common.ui.viewmodel.DrawableLoaderViewModel r12 = (com.android.systemui.screencapture.common.ui.viewmodel.DrawableLoaderViewModel) r12
                r13 = 0
                r14 = 384(0x180, float:5.38E-43)
                r0 = 2131233077(0x7f080935, float:1.8082281E38)
                androidx.compose.runtime.MutableState r12 = com.android.systemui.screencapture.common.ui.compose.LoadIconKt.loadIcon(r12, r0, r13, r6, r14)
                java.lang.Object r12 = r12.getValue()
                r2 = r12
                com.android.systemui.common.shared.model.Icon r2 = (com.android.systemui.common.shared.model.Icon) r2
                r7 = 0
                r8 = 6
                r3 = 0
                r4 = 0
                com.android.systemui.screencapture.common.ui.compose.LoadingIconKt.m2543LoadingIconFNF3uiM(r2, r3, r4, r6, r7, r8)
                boolean r12 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
                if (r12 == 0) goto Lb2
                androidx.compose.runtime.ComposerKt.traceEventEnd()
                goto Lb2
            Laf:
                r6.skipToGroupEnd()
            Lb2:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.screencapture.record.smallscreen.ui.SmallScreenPostRecordingActivity$confirmDeletion$2$dialog$1.AnonymousClass2.invoke(java.lang.Object, java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.screencapture.record.smallscreen.ui.SmallScreenPostRecordingActivity$confirmDeletion$2$dialog$1$3, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass3 implements Function2 {
        public /* synthetic */ CancellableContinuationImpl $continuation;
        public /* synthetic */ SystemUIDialog $dialog;

        /* JADX WARN: Removed duplicated region for block: B:15:0x003f  */
        @Override // kotlin.jvm.functions.Function2
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invoke(java.lang.Object r11, java.lang.Object r12) {
            /*
                r10 = this;
                r7 = r11
                androidx.compose.runtime.Composer r7 = (androidx.compose.runtime.Composer) r7
                java.lang.Number r12 = (java.lang.Number) r12
                int r11 = r12.intValue()
                com.android.systemui.statusbar.phone.SystemUIDialog r12 = r10.$dialog
                kotlinx.coroutines.CancellableContinuationImpl r10 = r10.$continuation
                r0 = r11 & 3
                r1 = 2
                r2 = 1
                if (r0 == r1) goto L15
                r0 = r2
                goto L16
            L15:
                r0 = 0
            L16:
                r11 = r11 & r2
                boolean r11 = r7.shouldExecute(r0, r11)
                if (r11 == 0) goto L68
                boolean r11 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
                if (r11 == 0) goto L28
                java.lang.String r11 = "com.android.systemui.screencapture.record.smallscreen.ui.SmallScreenPostRecordingActivity.confirmDeletion.<anonymous>.<anonymous>.<anonymous> (SmallScreenPostRecordingActivity.kt:227)"
                androidx.compose.runtime.ComposerKt.traceEventStart(r11)
            L28:
                boolean r11 = r7.changedInstance(r10)
                boolean r0 = r7.changedInstance(r12)
                r11 = r11 | r0
                java.lang.Object r0 = r7.rememberedValue()
                if (r11 != 0) goto L3f
                androidx.compose.runtime.Composer$Companion r11 = androidx.compose.runtime.Composer.Companion
                java.lang.Object r11 = r11.getEmpty()
                if (r0 != r11) goto L4e
            L3f:
                com.android.systemui.screencapture.record.smallscreen.ui.SmallScreenPostRecordingActivity$confirmDeletion$2$dialog$1$3$1$1 r0 = new com.android.systemui.screencapture.record.smallscreen.ui.SmallScreenPostRecordingActivity$confirmDeletion$2$dialog$1$3$1$1
                r0.<init>()
                r0.$continuation = r10
                r0.$dialog = r12
                java.lang.invoke.VarHandle.storeStoreFence()
                r7.updateRememberedValue(r0)
            L4e:
                kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
                androidx.compose.runtime.internal.ComposableLambda r6 = com.android.systemui.screencapture.record.smallscreen.ui.ComposableSingletons$SmallScreenPostRecordingActivityKt.lambda$956124128
                r8 = 1572864(0x180000, float:2.204052E-39)
                r9 = 62
                r1 = 0
                r2 = 0
                r3 = 0
                r4 = 0
                r5 = 0
                com.android.compose.PlatformButtonsKt.PlatformButton(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9)
                boolean r10 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
                if (r10 == 0) goto L6b
                androidx.compose.runtime.ComposerKt.traceEventEnd()
                goto L6b
            L68:
                r7.skipToGroupEnd()
            L6b:
                kotlin.Unit r10 = kotlin.Unit.INSTANCE
                return r10
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.screencapture.record.smallscreen.ui.SmallScreenPostRecordingActivity$confirmDeletion$2$dialog$1.AnonymousClass3.invoke(java.lang.Object, java.lang.Object):java.lang.Object");
        }
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        SystemUIDialog systemUIDialog = (SystemUIDialog) obj;
        Composer composer = (Composer) obj2;
        ((Number) obj3).intValue();
        CancellableContinuationImpl cancellableContinuationImpl = this.$continuation;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart("com.android.systemui.screencapture.record.smallscreen.ui.SmallScreenPostRecordingActivity.confirmDeletion.<anonymous>.<anonymous> (SmallScreenPostRecordingActivity.kt:204)");
        }
        boolean zChangedInstance = composer.changedInstance(systemUIDialog) | composer.changedInstance(cancellableContinuationImpl);
        Object objRememberedValue = composer.rememberedValue();
        if (zChangedInstance || objRememberedValue == Composer.Companion.getEmpty()) {
            objRememberedValue = new SmallScreenPostRecordingActivity$confirmDeletion$2$dialog$1$1$1(systemUIDialog, cancellableContinuationImpl, null);
            composer.updateRememberedValue(objRememberedValue);
        }
        EffectsKt.LaunchedEffect(composer, systemUIDialog, (Function2) objRememberedValue);
        ComposableLambda composableLambda = ComposableSingletons$SmallScreenPostRecordingActivityKt.f55lambda$344704484;
        ComposableLambda composableLambda2 = ComposableSingletons$SmallScreenPostRecordingActivityKt.f54lambda$1835943843;
        DrawableLoaderViewModel drawableLoaderViewModel = this.$viewModel;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2(0);
        anonymousClass2.$viewModel = drawableLoaderViewModel;
        VarHandle.storeStoreFence();
        ComposableLambda composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-523455265, true, anonymousClass2, composer, 54);
        AnonymousClass3 anonymousClass3 = new AnonymousClass3();
        anonymousClass3.$continuation = cancellableContinuationImpl;
        anonymousClass3.$dialog = systemUIDialog;
        VarHandle.storeStoreFence();
        ComposableLambda composableLambdaRememberComposableLambda2 = ComposableLambdaKt.rememberComposableLambda(-2014694624, true, anonymousClass3, composer, 54);
        AnonymousClass2 anonymousClass22 = new AnonymousClass2(1);
        anonymousClass22.$viewModel = systemUIDialog;
        VarHandle.storeStoreFence();
        AlertDialogContentKt.m2287AlertDialogContentegy_3UM(composableLambda, composableLambda2, null, composableLambdaRememberComposableLambda, composableLambdaRememberComposableLambda2, ComposableLambdaKt.rememberComposableLambda(789033313, true, anonymousClass22, composer, 54), null, 0.0f, composer, 224310, 196);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }
}
