package com.android.systemui.statusbar;

import android.app.KeyguardManager;
import android.app.PendingIntent;
import android.app.RemoteInput;
import android.content.Context;
import android.content.pm.UserInfo;
import android.os.RemoteException;
import android.os.ServiceManager;
import android.os.SystemProperties;
import android.os.UserManager;
import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.RemoteViews;
import androidx.core.animation.AnimatorSet;
import androidx.core.animation.LinearInterpolator;
import androidx.core.animation.ObjectAnimator;
import androidx.core.animation.ValueAnimator;
import com.android.app.animation.InterpolatorsAndroidX;
import com.android.internal.statusbar.IStatusBarService;
import com.android.settingslib.bluetooth.BluetoothUtils$$ExternalSyntheticOutline0;
import com.android.systemui.CoreStartable;
import com.android.systemui.bouncer.domain.interactor.AlternateBouncerInteractor;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.power.domain.interactor.PowerInteractor;
import com.android.systemui.shade.domain.interactor.ShadeInteractor;
import com.android.systemui.shade.domain.interactor.ShadeInteractorImpl;
import com.android.systemui.statusbar.RemoteInputController;
import com.android.systemui.statusbar.notification.RemoteInputControllerLogger;
import com.android.systemui.statusbar.notification.collection.EntryAdapter;
import com.android.systemui.statusbar.notification.collection.NotifCollection$$ExternalSyntheticLambda12;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.RemoteInputEntryAdapter;
import com.android.systemui.statusbar.notification.collection.coordinator.RemoteInputCoordinator;
import com.android.systemui.statusbar.notification.collection.coordinator.RemoteInputCoordinatorKt;
import com.android.systemui.statusbar.notification.collection.render.GroupExpansionManagerImpl;
import com.android.systemui.statusbar.notification.collection.render.NotificationVisibilityProvider;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.notification.row.NotificationContentView;
import com.android.systemui.statusbar.notification.stack.shared.NotificationLocationHelperKt;
import com.android.systemui.statusbar.phone.StatusBarKeyguardViewManager;
import com.android.systemui.statusbar.phone.StatusBarRemoteInputCallback;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.android.systemui.statusbar.policy.RemoteInputUriController;
import com.android.systemui.statusbar.policy.RemoteInputView;
import com.android.systemui.statusbar.policy.RemoteInputView$$ExternalSyntheticLambda1;
import com.android.systemui.statusbar.policy.RemoteInputViewControllerImpl;
import com.android.systemui.util.DumpUtilsKt;
import com.android.systemui.util.kotlin.JavaAdapter;
import com.android.wm.shell.R;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.collections.CollectionsKt;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class NotificationRemoteInputManager implements CoreStartable {
    public static final boolean ENABLE_REMOTE_INPUT = SystemProperties.getBoolean("debug.enable_remote_input", true);
    public static final boolean FORCE_REMOTE_INPUT_HISTORY = SystemProperties.getBoolean("debug.force_remoteinput_history", true);
    public final IStatusBarService mBarService;
    public StatusBarRemoteInputCallback mCallback;
    public final NotificationClickNotifier mClickNotifier;
    public final List mControllerCallbacks = new ArrayList();
    public final AnonymousClass1 mInteractionHandler;
    public final JavaAdapter mJavaAdapter;
    public final KeyguardManager mKeyguardManager;
    public final NotificationLockscreenUserManager mLockscreenUserManager;
    public final ActionClickLogger mLogger;
    public final PowerInteractor mPowerInteractor;
    public RemoteInputController mRemoteInputController;
    public final RemoteInputControllerLogger mRemoteInputControllerLogger;
    public RemoteInputCoordinator mRemoteInputListener;
    public final RemoteInputUriController mRemoteInputUriController;
    public final ShadeInteractor mShadeInteractor;
    public final SmartReplyController mSmartReplyController;
    public final StatusBarStateController mStatusBarStateController;
    public final UserManager mUserManager;
    public final NotificationVisibilityProvider mVisibilityProvider;

    /* JADX INFO: renamed from: com.android.systemui.statusbar.NotificationRemoteInputManager$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements RemoteViews.InteractionHandler {
        public /* synthetic */ NotificationRemoteInputManager this$0;

        /* JADX WARN: Removed duplicated region for block: B:25:0x007f  */
        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final boolean onInteraction(android.view.View r17, android.app.PendingIntent r18, android.widget.RemoteViews.RemoteResponse r19) {
            /*
                Method dump skipped, instruction units count: 486
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.NotificationRemoteInputManager.AnonymousClass1.onInteraction(android.view.View, android.app.PendingIntent, android.widget.RemoteViews$RemoteResponse):boolean");
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.statusbar.NotificationRemoteInputManager$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements RemoteInputController.Callback {
        public /* synthetic */ NotificationRemoteInputManager this$0;

        @Override // com.android.systemui.statusbar.RemoteInputController.Callback
        public final void onRemoteInputSent(NotificationEntry notificationEntry) {
            String str = notificationEntry.key;
            NotificationRemoteInputManager notificationRemoteInputManager = this.this$0;
            RemoteInputCoordinator remoteInputCoordinator = notificationRemoteInputManager.mRemoteInputListener;
            if (remoteInputCoordinator != null) {
                if (((Boolean) RemoteInputCoordinatorKt.DEBUG$delegate.getValue()).booleanValue()) {
                    BluetoothUtils$$ExternalSyntheticOutline0.m("onRemoteInputSent(entry=", str, ")", "RemoteInputCoordinator");
                }
                remoteInputCoordinator.mRemoteInputActiveExtender.endLifetimeExtensionAfterDelay(str, 500L);
            }
            try {
                notificationRemoteInputManager.mBarService.onNotificationDirectReplied(notificationEntry.mSbn.getKey());
                NotificationEntry.EditedSuggestionInfo editedSuggestionInfo = notificationEntry.editedSuggestionInfo;
                if (editedSuggestionInfo != null) {
                    boolean z = !TextUtils.equals(notificationEntry.remoteInputText, editedSuggestionInfo.originalText);
                    IStatusBarService iStatusBarService = notificationRemoteInputManager.mBarService;
                    String key = notificationEntry.mSbn.getKey();
                    NotificationEntry.EditedSuggestionInfo editedSuggestionInfo2 = notificationEntry.editedSuggestionInfo;
                    iStatusBarService.onNotificationSmartReplySent(key, editedSuggestionInfo2.index, editedSuggestionInfo2.originalText, NotificationLocationHelperKt.getNotificationLocation(notificationEntry).toMetricsEventEnum(), z);
                }
            } catch (RemoteException unused) {
            }
        }
    }

    public NotificationRemoteInputManager(Context context, NotificationLockscreenUserManager notificationLockscreenUserManager, SmartReplyController smartReplyController, NotificationVisibilityProvider notificationVisibilityProvider, PowerInteractor powerInteractor, StatusBarStateController statusBarStateController, RemoteInputUriController remoteInputUriController, RemoteInputControllerLogger remoteInputControllerLogger, NotificationClickNotifier notificationClickNotifier, ActionClickLogger actionClickLogger, JavaAdapter javaAdapter, ShadeInteractor shadeInteractor) {
        new CopyOnWriteArrayList();
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mInteractionHandler = anonymousClass1;
        this.mLockscreenUserManager = notificationLockscreenUserManager;
        this.mSmartReplyController = smartReplyController;
        this.mVisibilityProvider = notificationVisibilityProvider;
        this.mPowerInteractor = powerInteractor;
        this.mLogger = actionClickLogger;
        this.mJavaAdapter = javaAdapter;
        this.mShadeInteractor = shadeInteractor;
        this.mBarService = IStatusBarService.Stub.asInterface(ServiceManager.getService("statusbar"));
        this.mUserManager = (UserManager) context.getSystemService("user");
        this.mKeyguardManager = (KeyguardManager) context.getSystemService(KeyguardManager.class);
        this.mStatusBarStateController = statusBarStateController;
        this.mRemoteInputUriController = remoteInputUriController;
        this.mRemoteInputControllerLogger = remoteInputControllerLogger;
        this.mClickNotifier = notificationClickNotifier;
    }

    public final boolean activateRemoteInputOnExpanded(View view, RemoteInput[] remoteInputArr, RemoteInput remoteInput, PendingIntent pendingIntent, NotificationEntry.EditedSuggestionInfo editedSuggestionInfo) {
        ExpandableNotificationRow expandableNotificationRow;
        boolean z;
        boolean z2;
        UserInfo profileParent;
        ViewParent parent = view.getParent();
        while (true) {
            if (parent == null) {
                expandableNotificationRow = null;
                break;
            }
            if (parent instanceof View) {
                View view2 = (View) parent;
                if (view2.getId() == 16909654) {
                    expandableNotificationRow = (ExpandableNotificationRow) view2.getTag(R.id.row_tag_for_content_view);
                    break;
                }
            }
            parent = parent.getParent();
        }
        if (expandableNotificationRow == null) {
            return false;
        }
        int identifier = pendingIntent.getCreatorUserHandle().getIdentifier();
        boolean z3 = this.mUserManager.getUserInfo(identifier).isManagedProfile() && this.mKeyguardManager.isDeviceLocked(identifier);
        boolean z4 = z3 && (profileParent = this.mUserManager.getProfileParent(identifier)) != null && this.mKeyguardManager.isDeviceLocked(profileParent.id);
        if (((NotificationLockscreenUserManagerImpl) this.mLockscreenUserManager).isLockscreenPublicMode(identifier) || this.mStatusBarStateController.getState() == 1) {
            if (z3 && !z4) {
                StatusBarRemoteInputCallback statusBarRemoteInputCallback = this.mCallback;
                statusBarRemoteInputCallback.mCommandQueue.animateCollapsePanels();
                statusBarRemoteInputCallback.startWorkChallengeIfNecessary(identifier, null, null);
                statusBarRemoteInputCallback.mPendingWorkRemoteInputView = view;
                return true;
            }
            StatusBarRemoteInputCallback statusBarRemoteInputCallback2 = this.mCallback;
            statusBarRemoteInputCallback2.getClass();
            if (!expandableNotificationRow.mPinnedStatus.isPinned()) {
                statusBarRemoteInputCallback2.mStatusBarStateController.mLeaveOpenOnKeyguardHide = true;
            }
            StatusBarKeyguardViewManager statusBarKeyguardViewManager = statusBarRemoteInputCallback2.mStatusBarKeyguardViewManager;
            AlternateBouncerInteractor alternateBouncerInteractor = statusBarKeyguardViewManager.mAlternateBouncerInteractor;
            if (((Boolean) alternateBouncerInteractor.canShowAlternateBouncer.$$delegate_0.getValue()).booleanValue()) {
                Log.d("StatusBarKeyguardViewManager", "showBouncer:alternateBouncer.forceShow()");
                alternateBouncerInteractor.bouncerRepository.setAlternateVisible(true);
                statusBarKeyguardViewManager.updateAlternateBouncerShowing(alternateBouncerInteractor.isVisibleState());
            } else {
                statusBarKeyguardViewManager.showPrimaryBouncer("StatusBarRemoteInputCallback#onLockedRemoteInput", true);
            }
            statusBarRemoteInputCallback2.mPendingRemoteInputView = view;
            return true;
        }
        if (z3) {
            StatusBarRemoteInputCallback statusBarRemoteInputCallback3 = this.mCallback;
            statusBarRemoteInputCallback3.mCommandQueue.animateCollapsePanels();
            statusBarRemoteInputCallback3.startWorkChallengeIfNecessary(identifier, null, null);
            statusBarRemoteInputCallback3.mPendingWorkRemoteInputView = view;
            return true;
        }
        if (!expandableNotificationRow.mPrivateLayout.mExpandedChild.isShown()) {
            StatusBarRemoteInputCallback statusBarRemoteInputCallback4 = this.mCallback;
            NotificationRemoteInputManager$$ExternalSyntheticLambda1 notificationRemoteInputManager$$ExternalSyntheticLambda1 = new NotificationRemoteInputManager$$ExternalSyntheticLambda1();
            notificationRemoteInputManager$$ExternalSyntheticLambda1.f$0 = this;
            notificationRemoteInputManager$$ExternalSyntheticLambda1.f$1 = view;
            notificationRemoteInputManager$$ExternalSyntheticLambda1.f$2 = remoteInputArr;
            notificationRemoteInputManager$$ExternalSyntheticLambda1.f$3 = remoteInput;
            notificationRemoteInputManager$$ExternalSyntheticLambda1.f$4 = pendingIntent;
            notificationRemoteInputManager$$ExternalSyntheticLambda1.f$5 = editedSuggestionInfo;
            VarHandle.storeStoreFence();
            if (((KeyguardStateControllerImpl) statusBarRemoteInputCallback4.mKeyguardStateController).mShowing) {
                if (!expandableNotificationRow.mPinnedStatus.isPinned()) {
                    statusBarRemoteInputCallback4.mStatusBarStateController.mLeaveOpenOnKeyguardHide = true;
                }
                StatusBarKeyguardViewManager statusBarKeyguardViewManager2 = statusBarRemoteInputCallback4.mStatusBarKeyguardViewManager;
                AlternateBouncerInteractor alternateBouncerInteractor2 = statusBarKeyguardViewManager2.mAlternateBouncerInteractor;
                if (((Boolean) alternateBouncerInteractor2.canShowAlternateBouncer.$$delegate_0.getValue()).booleanValue()) {
                    Log.d("StatusBarKeyguardViewManager", "showBouncer:alternateBouncer.forceShow()");
                    alternateBouncerInteractor2.bouncerRepository.setAlternateVisible(true);
                    statusBarKeyguardViewManager2.updateAlternateBouncerShowing(alternateBouncerInteractor2.isVisibleState());
                } else {
                    statusBarKeyguardViewManager2.showPrimaryBouncer("StatusBarRemoteInputCallback#onLockedRemoteInput", true);
                }
                statusBarRemoteInputCallback4.mPendingRemoteInputView = view;
                return true;
            }
            if (expandableNotificationRow.isChildInGroup() && !expandableNotificationRow.mChildrenExpanded) {
                GroupExpansionManagerImpl groupExpansionManagerImpl = statusBarRemoteInputCallback4.mGroupExpansionManager;
                EntryAdapter entryAdapter = expandableNotificationRow.mEntryAdapter;
                groupExpansionManagerImpl.setGroupExpanded(entryAdapter, !groupExpansionManagerImpl.isGroupExpanded(entryAdapter));
                groupExpansionManagerImpl.isGroupExpanded(entryAdapter);
            } else if (!expandableNotificationRow.isChildInGroup()) {
                if (expandableNotificationRow.mPinnedStatus.isPinned()) {
                    z2 = !(!expandableNotificationRow.mPinnedStatus.isPinned() ? false : expandableNotificationRow.mExpandedWhenPinned);
                    z = false;
                } else {
                    z = false;
                    z2 = !expandableNotificationRow.isExpanded(false);
                }
                if (z2) {
                    expandableNotificationRow.toggleExpansionState(expandableNotificationRow, z);
                }
            }
            NotificationContentView notificationContentView = expandableNotificationRow.mPrivateLayout;
            notificationContentView.mExpandedVisibleListener = notificationRemoteInputManager$$ExternalSyntheticLambda1;
            notificationContentView.fireExpandedVisibleListenerIfVisible();
            return true;
        }
        View view3 = expandableNotificationRow.mPrivateLayout.mExpandedChild;
        RemoteInputView remoteInputView = view3 == null ? null : (RemoteInputView) view3.findViewWithTag(RemoteInputView.VIEW_TAG);
        if (remoteInputView == null || !remoteInputView.isAttachedToWindow()) {
            return false;
        }
        RemoteInputViewControllerImpl remoteInputViewControllerImpl = remoteInputView.mViewController;
        remoteInputViewControllerImpl.pendingIntent = pendingIntent;
        remoteInputViewControllerImpl.setRemoteInput(remoteInput);
        RemoteInputViewControllerImpl remoteInputViewControllerImpl2 = remoteInputView.mViewController;
        remoteInputViewControllerImpl2.remoteInputs = remoteInputArr;
        NotificationEntry notificationEntry = remoteInputViewControllerImpl2.entry;
        notificationEntry.editedSuggestionInfo = editedSuggestionInfo;
        if (editedSuggestionInfo != null) {
            notificationEntry.remoteInputText = editedSuggestionInfo.originalText;
            notificationEntry.remoteInputAttachment = null;
        }
        if (remoteInputView.getVisibility() != 0) {
            remoteInputView.setAlpha(0.0f);
            ViewGroup viewGroup = (ViewGroup) remoteInputView.getParent();
            View viewFindViewById = viewGroup != null ? viewGroup.findViewById(android.R.id.action_mode_bar_stub) : null;
            AnimatorSet animatorSet = new AnimatorSet();
            Property property = View.ALPHA;
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(remoteInputView, property, 0.0f, 1.0f);
            objectAnimatorOfFloat.setStartDelay(33L);
            objectAnimatorOfFloat.setDuration(83L);
            LinearInterpolator linearInterpolator = InterpolatorsAndroidX.LINEAR;
            objectAnimatorOfFloat.setInterpolator(linearInterpolator);
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.5f, 1.0f);
            RemoteInputView$$ExternalSyntheticLambda1 remoteInputView$$ExternalSyntheticLambda1 = new RemoteInputView$$ExternalSyntheticLambda1(0);
            remoteInputView$$ExternalSyntheticLambda1.f$0 = remoteInputView;
            remoteInputView$$ExternalSyntheticLambda1.f$1 = valueAnimatorOfFloat;
            VarHandle.storeStoreFence();
            valueAnimatorOfFloat.addUpdateListener(remoteInputView$$ExternalSyntheticLambda1);
            valueAnimatorOfFloat.setDuration(360L);
            valueAnimatorOfFloat.setInterpolator(InterpolatorsAndroidX.FAST_OUT_SLOW_IN);
            if (viewFindViewById == null) {
                animatorSet.playTogether(objectAnimatorOfFloat, valueAnimatorOfFloat);
            } else {
                ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(viewFindViewById, property, 1.0f, 0.0f);
                objectAnimatorOfFloat2.setDuration(50L);
                objectAnimatorOfFloat2.setInterpolator(linearInterpolator);
                animatorSet.playTogether(objectAnimatorOfFloat, valueAnimatorOfFloat, objectAnimatorOfFloat2);
            }
            RemoteInputView.AnonymousClass3 anonymousClass3 = new RemoteInputView.AnonymousClass3(0);
            anonymousClass3.this$0 = remoteInputView;
            VarHandle.storeStoreFence();
            animatorSet.addListener(anonymousClass3);
            animatorSet.start();
        }
        remoteInputView.focus();
        return true;
    }

    public final void closeRemoteInputs() {
        ExpandableNotificationRow expandableNotificationRow;
        RemoteInputController remoteInputController = this.mRemoteInputController;
        if (remoteInputController == null || remoteInputController.mOpen.size() == 0) {
            return;
        }
        ArrayList arrayList = new ArrayList(remoteInputController.mOpen.size());
        for (int size = remoteInputController.mOpen.size() - 1; size >= 0; size--) {
            RemoteInputEntryAdapter remoteInputEntryAdapter = (RemoteInputEntryAdapter) ((WeakReference) ((Pair) remoteInputController.mOpen.get(size)).first).get();
            if (remoteInputEntryAdapter != null && remoteInputEntryAdapter.entry.rowExists()) {
                arrayList.add(remoteInputEntryAdapter);
            }
        }
        for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
            RemoteInputEntryAdapter remoteInputEntryAdapter2 = (RemoteInputEntryAdapter) arrayList.get(size2);
            if (remoteInputEntryAdapter2.entry.rowExists() && (expandableNotificationRow = remoteInputEntryAdapter2.entry.row) != null) {
                for (NotificationContentView notificationContentView : expandableNotificationRow.mLayouts) {
                    notificationContentView.getClass();
                    RemoteInputView remoteInputView = notificationContentView.mExpandedRemoteInput;
                    if (remoteInputView != null) {
                        RemoteInputView.RemoteEditText remoteEditText = remoteInputView.mEditText;
                        int i = RemoteInputView.RemoteEditText.$r8$clinit;
                        remoteEditText.defocusIfNeeded(false);
                    }
                }
            }
        }
    }

    @Override // com.android.systemui.CoreStartable, com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        PrintWriter printWriterAsIndenting = DumpUtilsKt.asIndenting(printWriter);
        if (this.mRemoteInputController != null) {
            printWriterAsIndenting.println("mRemoteInputController: " + this.mRemoteInputController);
            printWriterAsIndenting.increaseIndent();
            RemoteInputController remoteInputController = this.mRemoteInputController;
            remoteInputController.getClass();
            printWriterAsIndenting.print("mLastAppliedRemoteInputActive: ");
            printWriterAsIndenting.println(remoteInputController.mLastAppliedRemoteInputActive);
            printWriterAsIndenting.print("isRemoteInputActive: ");
            printWriterAsIndenting.println(remoteInputController.isRemoteInputActive$2());
            printWriterAsIndenting.println("mOpen: " + remoteInputController.mOpen.size());
            RemoteInputController$$ExternalSyntheticLambda0 remoteInputController$$ExternalSyntheticLambda0 = new RemoteInputController$$ExternalSyntheticLambda0(0);
            remoteInputController$$ExternalSyntheticLambda0.f$0 = remoteInputController;
            remoteInputController$$ExternalSyntheticLambda0.f$1 = printWriterAsIndenting;
            VarHandle.storeStoreFence();
            DumpUtilsKt.withIncreasedIndent(printWriterAsIndenting, remoteInputController$$ExternalSyntheticLambda0);
            printWriterAsIndenting.println("mSpinning: " + remoteInputController.mSpinning.size());
            RemoteInputController$$ExternalSyntheticLambda0 remoteInputController$$ExternalSyntheticLambda02 = new RemoteInputController$$ExternalSyntheticLambda0(1);
            remoteInputController$$ExternalSyntheticLambda02.f$0 = remoteInputController;
            remoteInputController$$ExternalSyntheticLambda02.f$1 = printWriterAsIndenting;
            VarHandle.storeStoreFence();
            DumpUtilsKt.withIncreasedIndent(printWriterAsIndenting, remoteInputController$$ExternalSyntheticLambda02);
            printWriterAsIndenting.println(remoteInputController.mSpinning);
            printWriterAsIndenting.print("mDelegate: ");
            printWriterAsIndenting.println(remoteInputController.mDelegate);
            printWriterAsIndenting.decreaseIndent();
        }
        RemoteInputCoordinator remoteInputCoordinator = this.mRemoteInputListener;
        if (remoteInputCoordinator != null) {
            printWriterAsIndenting.println("mRemoteInputListener: ".concat(remoteInputCoordinator.getClass().getSimpleName()));
            printWriterAsIndenting.increaseIndent();
            this.mRemoteInputListener.dump(printWriterAsIndenting, strArr);
            printWriterAsIndenting.decreaseIndent();
        }
    }

    public final boolean isRemoteInputActive() {
        RemoteInputController remoteInputController = this.mRemoteInputController;
        return remoteInputController != null && remoteInputController.isRemoteInputActive$2();
    }

    public final void onPanelCollapsed() {
        RemoteInputCoordinator remoteInputCoordinator = this.mRemoteInputListener;
        if (remoteInputCoordinator != null) {
            RemoteInputCoordinator.RemoteInputActiveExtender remoteInputActiveExtender = remoteInputCoordinator.mRemoteInputActiveExtender;
            List<NotificationEntry> list = CollectionsKt.toList(remoteInputActiveExtender.mEntriesExtended.values());
            if (remoteInputActiveExtender.debug) {
                Log.d("RemoteInputCoordinator", remoteInputActiveExtender.name + ".endAllLifetimeExtensions() entries=" + list);
            }
            remoteInputActiveExtender.mEntriesExtended.clear();
            remoteInputActiveExtender.warnIfEnding();
            remoteInputActiveExtender.mEnding = true;
            for (NotificationEntry notificationEntry : list) {
                NotifCollection$$ExternalSyntheticLambda12 notifCollection$$ExternalSyntheticLambda12 = remoteInputActiveExtender.mCallback;
                if (notifCollection$$ExternalSyntheticLambda12 == null) {
                    notifCollection$$ExternalSyntheticLambda12 = null;
                }
                notifCollection$$ExternalSyntheticLambda12.onEndLifetimeExtension(remoteInputActiveExtender, notificationEntry);
            }
            remoteInputActiveExtender.mEnding = false;
        }
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        StateFlow stateFlowIsAnyExpanded = ((ShadeInteractorImpl) this.mShadeInteractor).baseShadeInteractor.isAnyExpanded();
        NotificationRemoteInputManager$$ExternalSyntheticLambda0 notificationRemoteInputManager$$ExternalSyntheticLambda0 = new NotificationRemoteInputManager$$ExternalSyntheticLambda0();
        notificationRemoteInputManager$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.mJavaAdapter.alwaysCollectFlow(stateFlowIsAnyExpanded, notificationRemoteInputManager$$ExternalSyntheticLambda0);
    }
}
