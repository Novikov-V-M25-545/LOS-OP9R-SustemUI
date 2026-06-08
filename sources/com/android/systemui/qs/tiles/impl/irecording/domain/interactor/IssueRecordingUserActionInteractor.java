package com.android.systemui.qs.tiles.impl.irecording.domain.interactor;

import android.app.BroadcastOptions;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import com.android.systemui.animation.DialogTransitionAnimator;
import com.android.systemui.animation.Expandable;
import com.android.systemui.dagger.DaggerReferenceGlobalRootComponent;
import com.android.systemui.qs.pipeline.domain.interactor.PanelInteractor;
import com.android.systemui.qs.tiles.base.domain.interactor.QSTileUserActionInteractor;
import com.android.systemui.qs.tiles.base.domain.model.QSTileInput;
import com.android.systemui.qs.tiles.base.shared.model.QSTileUserAction;
import com.android.systemui.qs.tiles.impl.irecording.data.model.IssueRecordingModel;
import com.android.systemui.recordissue.IssueRecordingService;
import com.android.systemui.recordissue.IssueRecordingState;
import com.android.systemui.screenrecord.ScreenRecordUxController;
import com.android.systemui.settings.UserContextProvider;
import com.android.systemui.settings.UserTrackerImpl;
import com.android.systemui.statusbar.phone.KeyguardDismissUtil;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import java.lang.invoke.VarHandle;
import java.util.Objects;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class IssueRecordingUserActionInteractor implements QSTileUserActionInteractor {
    public DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass54 delegateFactory;
    public DialogTransitionAnimator dialogTransitionAnimator;
    public KeyguardDismissUtil keyguardDismissUtil;
    public KeyguardStateController keyguardStateController;
    public CoroutineContext mainCoroutineContext;
    public PanelInteractor panelInteractor;
    public ScreenRecordUxController screenRecordUxController;
    public IssueRecordingState state;
    public UserContextProvider userContextProvider;

    /* JADX INFO: renamed from: com.android.systemui.qs.tiles.impl.irecording.domain.interactor.IssueRecordingUserActionInteractor$handleInput$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ QSTileInput $input;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(QSTileInput qSTileInput, Continuation continuation) {
            super(2, continuation);
            this.$input = qSTileInput;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return IssueRecordingUserActionInteractor.this.new AnonymousClass2(this.$input, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            AnonymousClass2 anonymousClass2 = (AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2);
            Unit unit = Unit.INSTANCE;
            anonymousClass2.invokeSuspend(unit);
            return unit;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            IssueRecordingUserActionInteractor issueRecordingUserActionInteractor = IssueRecordingUserActionInteractor.this;
            Expandable expandable = ((QSTileUserAction.Click) this.$input.action).expandable;
            DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass54 anonymousClass54 = issueRecordingUserActionInteractor.delegateFactory;
            IssueRecordingUserActionInteractor$showPrompt$dialog$1 issueRecordingUserActionInteractor$showPrompt$dialog$1 = new IssueRecordingUserActionInteractor$showPrompt$dialog$1(0);
            issueRecordingUserActionInteractor$showPrompt$dialog$1.this$0 = issueRecordingUserActionInteractor;
            VarHandle.storeStoreFence();
            SystemUIDialog systemUIDialogCreateDialog = anonymousClass54.create(issueRecordingUserActionInteractor$showPrompt$dialog$1).createDialog();
            IssueRecordingUserActionInteractor$showPrompt$dismissAction$1 issueRecordingUserActionInteractor$showPrompt$dismissAction$1 = new IssueRecordingUserActionInteractor$showPrompt$dismissAction$1();
            issueRecordingUserActionInteractor$showPrompt$dismissAction$1.$expandable = expandable;
            issueRecordingUserActionInteractor$showPrompt$dismissAction$1.this$0 = issueRecordingUserActionInteractor;
            issueRecordingUserActionInteractor$showPrompt$dismissAction$1.$dialog = systemUIDialogCreateDialog;
            VarHandle.storeStoreFence();
            issueRecordingUserActionInteractor.keyguardDismissUtil.executeWhenUnlocked(issueRecordingUserActionInteractor$showPrompt$dismissAction$1, false, true);
            return Unit.INSTANCE;
        }
    }

    @Override // com.android.systemui.qs.tiles.base.domain.interactor.QSTileUserActionInteractor
    public final Object handleInput(QSTileInput qSTileInput, Continuation continuation) throws Throwable {
        QSTileUserAction qSTileUserAction = qSTileInput.action;
        boolean z = qSTileUserAction instanceof QSTileUserAction.Click;
        Unit unit = Unit.INSTANCE;
        if (!z) {
            Objects.toString(qSTileUserAction);
            Boxing.boxInt(0);
            return unit;
        }
        if (((IssueRecordingModel) qSTileInput.data).isRecording) {
            sendStopIntent();
            return unit;
        }
        Object objWithContext = BuildersKt.withContext(this.mainCoroutineContext, new AnonymousClass2(qSTileInput, null), continuation);
        return objWithContext == CoroutineSingletons.COROUTINE_SUSPENDED ? objWithContext : unit;
    }

    public final void sendStopIntent() throws PendingIntent.CanceledException {
        int i = IssueRecordingService.$r8$clinit;
        UserContextProvider userContextProvider = this.userContextProvider;
        Context userContext = ((UserTrackerImpl) userContextProvider).getUserContext();
        PendingIntent service = PendingIntent.getService(((UserTrackerImpl) userContextProvider).getUserContext(), 2, new Intent(userContext, (Class<?>) IssueRecordingService.class).setAction("com.android.systemui.screenrecord.STOP").putExtra("android.intent.extra.user_handle", userContext.getUserId()), 201326592);
        BroadcastOptions broadcastOptionsMakeBasic = BroadcastOptions.makeBasic();
        broadcastOptionsMakeBasic.setInteractive(true);
        service.send(broadcastOptionsMakeBasic.toBundle());
    }
}
