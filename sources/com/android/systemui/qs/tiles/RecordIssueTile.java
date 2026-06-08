package com.android.systemui.qs.tiles;

import android.app.BroadcastOptions;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Messenger;
import android.text.TextUtils;
import android.widget.Switch;
import com.android.internal.logging.MetricsLogger;
import com.android.systemui.animation.DialogTransitionAnimator;
import com.android.systemui.animation.Expandable;
import com.android.systemui.dagger.DaggerReferenceGlobalRootComponent;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.plugins.FalsingManager;
import com.android.systemui.plugins.qs.QSTile;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.qs.QSHostAdapter;
import com.android.systemui.qs.QsEventLoggerImpl;
import com.android.systemui.qs.logging.QSLogger;
import com.android.systemui.qs.pipeline.domain.interactor.PanelInteractor;
import com.android.systemui.qs.tileimpl.QSTileImpl;
import com.android.systemui.recordissue.IssueRecordingService;
import com.android.systemui.recordissue.IssueRecordingServiceConnection;
import com.android.systemui.recordissue.IssueRecordingState;
import com.android.systemui.recordissue.TagsHandler;
import com.android.systemui.recordissue.TraceurConnection;
import com.android.systemui.screenrecord.ScreenRecordUxController;
import com.android.systemui.settings.UserContextProvider;
import com.android.systemui.settings.UserTrackerImpl;
import com.android.systemui.statusbar.phone.KeyguardDismissUtil;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class RecordIssueTile extends QSTileImpl {
    public final Executor bgExecutor;
    public final DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass54 delegateFactory;
    public final DialogTransitionAnimator dialogTransitionAnimator;
    public final IssueRecordingServiceConnection irsConnection;
    public final IssueRecordingState issueRecordingState;
    public final KeyguardDismissUtil keyguardDismissUtil;
    public final KeyguardStateController keyguardStateController;
    public final RecordIssueTile$showPrompt$1 onRecordingChangeListener;
    public final PanelInteractor panelInteractor;
    public final ScreenRecordUxController screenRecordUxController;
    public final TraceurConnection traceurConnection;
    public final UserContextProvider userContextProvider;

    /* JADX INFO: renamed from: com.android.systemui.qs.tiles.RecordIssueTile$handleClick$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ Object $expandable;
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ RecordIssueTile this$0;

        public /* synthetic */ AnonymousClass1(int i) {
            this.$r8$classId = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            int i = 3;
            switch (this.$r8$classId) {
                case 0:
                    RecordIssueTile recordIssueTile = this.this$0;
                    Expandable expandable = (Expandable) this.$expandable;
                    Executor executor = recordIssueTile.bgExecutor;
                    RecordIssueTile$showPrompt$1 recordIssueTile$showPrompt$1 = new RecordIssueTile$showPrompt$1(0);
                    recordIssueTile$showPrompt$1.this$0 = recordIssueTile;
                    VarHandle.storeStoreFence();
                    executor.execute(recordIssueTile$showPrompt$1);
                    DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass54 anonymousClass54 = recordIssueTile.delegateFactory;
                    RecordIssueTile$showPrompt$1 recordIssueTile$showPrompt$12 = new RecordIssueTile$showPrompt$1(i);
                    recordIssueTile$showPrompt$12.this$0 = recordIssueTile;
                    VarHandle.storeStoreFence();
                    SystemUIDialog systemUIDialogCreateDialog = anonymousClass54.create(recordIssueTile$showPrompt$12).createDialog();
                    RecordIssueTile$showPrompt$dismissAction$1 recordIssueTile$showPrompt$dismissAction$1 = new RecordIssueTile$showPrompt$dismissAction$1();
                    recordIssueTile$showPrompt$dismissAction$1.$expandable = expandable;
                    recordIssueTile$showPrompt$dismissAction$1.this$0 = recordIssueTile;
                    recordIssueTile$showPrompt$dismissAction$1.$dialog = systemUIDialogCreateDialog;
                    VarHandle.storeStoreFence();
                    recordIssueTile.keyguardDismissUtil.executeWhenUnlocked(recordIssueTile$showPrompt$dismissAction$1, false, true);
                    break;
                default:
                    TraceurConnection traceurConnection = (TraceurConnection) this.$expandable;
                    IssueRecordingState issueRecordingState = this.this$0.issueRecordingState;
                    TagsHandler tagsHandler = new TagsHandler(traceurConnection.bgLooper);
                    tagsHandler.state = issueRecordingState;
                    VarHandle.storeStoreFence();
                    TraceurConnection.sendMessage$default(traceurConnection, 3, null, new Messenger(tagsHandler), 2);
                    ((TraceurConnection) this.$expandable).doUnBind();
                    break;
            }
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.qs.tiles.RecordIssueTile$handleSetListening$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class RunnableC07381 implements Runnable {
        public /* synthetic */ boolean $listening;
        public /* synthetic */ RecordIssueTile this$0;

        @Override // java.lang.Runnable
        public final void run() {
            if (this.$listening) {
                RecordIssueTile recordIssueTile = this.this$0;
                recordIssueTile.issueRecordingState.addListener(recordIssueTile.onRecordingChangeListener);
                return;
            }
            RecordIssueTile recordIssueTile2 = this.this$0;
            IssueRecordingState issueRecordingState = recordIssueTile2.issueRecordingState;
            issueRecordingState.listeners.remove(recordIssueTile2.onRecordingChangeListener);
            if (issueRecordingState.listeners.isEmpty()) {
                issueRecordingState.resolver.unregisterContentObserver(issueRecordingState.onRecordingChangeListener);
            }
        }
    }

    public RecordIssueTile(QSHostAdapter qSHostAdapter, QsEventLoggerImpl qsEventLoggerImpl, Looper looper, Handler handler, FalsingManager falsingManager, MetricsLogger metricsLogger, StatusBarStateController statusBarStateController, ActivityStarter activityStarter, QSLogger qSLogger, KeyguardDismissUtil keyguardDismissUtil, KeyguardStateController keyguardStateController, DialogTransitionAnimator dialogTransitionAnimator, PanelInteractor panelInteractor, UserContextProvider userContextProvider, IssueRecordingServiceConnection.Provider provider, TraceurConnection.Provider provider2, Executor executor, IssueRecordingState issueRecordingState, DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass54 anonymousClass54, ScreenRecordUxController screenRecordUxController) {
        super(qSHostAdapter, qsEventLoggerImpl, looper, handler, falsingManager, metricsLogger, statusBarStateController, activityStarter, qSLogger);
        this.keyguardDismissUtil = keyguardDismissUtil;
        this.keyguardStateController = keyguardStateController;
        this.dialogTransitionAnimator = dialogTransitionAnimator;
        this.panelInteractor = panelInteractor;
        this.userContextProvider = userContextProvider;
        this.bgExecutor = executor;
        this.issueRecordingState = issueRecordingState;
        this.delegateFactory = anonymousClass54;
        this.screenRecordUxController = screenRecordUxController;
        RecordIssueTile$showPrompt$1 recordIssueTile$showPrompt$1 = new RecordIssueTile$showPrompt$1(2);
        recordIssueTile$showPrompt$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.onRecordingChangeListener = recordIssueTile$showPrompt$1;
        provider.getClass();
        this.irsConnection = new IssueRecordingServiceConnection(provider.userContextProvider, new Intent().setClassName("com.android.systemui", IssueRecordingService.class.getName()));
        TraceurConnection traceurConnectionCreate = provider2.create();
        List list = traceurConnectionCreate.onBound;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(1);
        anonymousClass1.$expandable = traceurConnectionCreate;
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        ((CopyOnWriteArrayList) list).add(anonymousClass1);
        this.traceurConnection = traceurConnectionCreate;
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public final Intent getLongClickIntent() {
        return null;
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl, com.android.systemui.plugins.qs.QSTile
    public final CharSequence getTileLabel() {
        return this.mContext.getString(R.string.qs_record_issue_label);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public void handleClick(Expandable expandable) throws PendingIntent.CanceledException {
        if (this.issueRecordingState.isRecording) {
            sendStopIssueRecordingServiceIntent();
            return;
        }
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(0);
        anonymousClass1.this$0 = this;
        anonymousClass1.$expandable = expandable;
        VarHandle.storeStoreFence();
        this.mUiHandler.post(anonymousClass1);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public final void handleDestroy() {
        super.handleDestroy();
        Executor executor = this.bgExecutor;
        RecordIssueTile$showPrompt$1 recordIssueTile$showPrompt$1 = new RecordIssueTile$showPrompt$1(1);
        recordIssueTile$showPrompt$1.this$0 = this;
        VarHandle.storeStoreFence();
        executor.execute(recordIssueTile$showPrompt$1);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public final void handleSetListening(boolean z) {
        super.handleSetListening(z);
        Executor executor = this.bgExecutor;
        RunnableC07381 runnableC07381 = new RunnableC07381();
        runnableC07381.$listening = z;
        runnableC07381.this$0 = this;
        VarHandle.storeStoreFence();
        executor.execute(runnableC07381);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl, com.android.systemui.plugins.qs.QSTile
    public final boolean isAvailable() {
        return Build.IS_DEBUGGABLE;
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public final QSTile.State newTileState() {
        QSTile.BooleanState booleanState = new QSTile.BooleanState();
        booleanState.label = getTileLabel();
        booleanState.handlesLongClick = false;
        return booleanState;
    }

    public final void sendStopIssueRecordingServiceIntent() throws PendingIntent.CanceledException {
        int i = IssueRecordingService.$r8$clinit;
        UserContextProvider userContextProvider = this.userContextProvider;
        Context userContext = ((UserTrackerImpl) userContextProvider).getUserContext();
        PendingIntent service = PendingIntent.getService(((UserTrackerImpl) userContextProvider).getUserContext(), 2, new Intent(userContext, (Class<?>) IssueRecordingService.class).setAction("com.android.systemui.screenrecord.STOP").putExtra("android.intent.extra.user_handle", userContext.getUserId()), 201326592);
        BroadcastOptions broadcastOptionsMakeBasic = BroadcastOptions.makeBasic();
        broadcastOptionsMakeBasic.setInteractive(true);
        service.send(broadcastOptionsMakeBasic.toBundle());
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public void handleUpdateState(QSTile.BooleanState booleanState, Object obj) {
        CharSequence charSequence;
        if (this.issueRecordingState.isRecording) {
            booleanState.value = true;
            booleanState.state = 2;
            booleanState.forceExpandIcon = false;
            booleanState.secondaryLabel = this.mContext.getString(R.string.qs_record_issue_stop);
            booleanState.icon = QSTileImpl.maybeLoadResourceIcon(R.drawable.qs_record_issue_icon_on, this.mContext);
        } else {
            booleanState.value = false;
            booleanState.state = 1;
            booleanState.forceExpandIcon = true;
            booleanState.secondaryLabel = this.mContext.getString(R.string.qs_record_issue_start);
            booleanState.icon = QSTileImpl.maybeLoadResourceIcon(R.drawable.qs_record_issue_icon_off, this.mContext);
        }
        booleanState.label = getTileLabel();
        if (TextUtils.isEmpty(booleanState.secondaryLabel)) {
            charSequence = booleanState.label;
        } else {
            charSequence = ((Object) booleanState.label) + ", " + ((Object) booleanState.secondaryLabel);
        }
        booleanState.contentDescription = charSequence;
        booleanState.expandedAccessibilityClassName = Switch.class.getName();
    }
}
