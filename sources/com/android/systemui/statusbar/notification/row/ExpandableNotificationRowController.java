package com.android.systemui.statusbar.notification.row;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Handler;
import android.os.Trace;
import android.provider.Settings;
import android.service.notification.StatusBarNotification;
import android.view.View;
import com.android.internal.logging.MetricsLogger;
import com.android.internal.logging.UiEventLogger;
import com.android.internal.statusbar.IStatusBarService;
import com.android.systemui.dagger.DaggerReferenceGlobalRootComponent;
import com.android.systemui.flags.FeatureFlagsClassicDebug;
import com.android.systemui.flags.Flags;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.plugins.FalsingManager;
import com.android.systemui.plugins.PluginManager;
import com.android.systemui.plugins.statusbar.NotificationMenuRowPlugin;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.statusbar.NotificationRemoteInputManager;
import com.android.systemui.statusbar.SmartReplyController;
import com.android.systemui.statusbar.notification.BundleInteractionLogger;
import com.android.systemui.statusbar.notification.ColorUpdateLogger;
import com.android.systemui.statusbar.notification.NotificationActivityStarter;
import com.android.systemui.statusbar.notification.collection.BundleEntry;
import com.android.systemui.statusbar.notification.collection.BundleEntryAdapter;
import com.android.systemui.statusbar.notification.collection.EntryAdapter;
import com.android.systemui.statusbar.notification.collection.EntryAdapterFactoryImpl;
import com.android.systemui.statusbar.notification.collection.NotifPipeline;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.NotificationEntryAdapter;
import com.android.systemui.statusbar.notification.collection.PipelineEntry;
import com.android.systemui.statusbar.notification.collection.coordinator.VisualStabilityCoordinator;
import com.android.systemui.statusbar.notification.collection.inflation.OnUserInteractionCallbackImpl;
import com.android.systemui.statusbar.notification.collection.provider.HighPriorityProvider;
import com.android.systemui.statusbar.notification.collection.provider.NotificationDismissibilityProviderImpl;
import com.android.systemui.statusbar.notification.collection.render.GroupExpansionManagerImpl;
import com.android.systemui.statusbar.notification.collection.render.GroupMembershipManagerImpl;
import com.android.systemui.statusbar.notification.collection.render.NodeController;
import com.android.systemui.statusbar.notification.headsup.HeadsUpManager;
import com.android.systemui.statusbar.notification.people.PeopleNotificationIdentifierImpl;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.statusbar.notification.row.NotificationSettingsController;
import com.android.systemui.statusbar.notification.stack.NotificationChildrenContainer;
import com.android.systemui.statusbar.notification.stack.NotificationChildrenContainerLogger;
import com.android.systemui.statusbar.notification.stack.NotificationListContainer;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayoutController;
import com.android.systemui.statusbar.notification.stack.ui.view.NotificationStatsLogger;
import com.android.systemui.statusbar.phone.CentralSurfaces;
import com.android.systemui.statusbar.phone.KeyguardBypassController;
import com.android.systemui.statusbar.policy.SmartReplyConstants;
import com.android.systemui.util.kotlin.JavaAdapterKt;
import com.android.systemui.util.time.SystemClock;
import com.android.systemui.util.time.impl.SystemClockImpl;
import com.android.systemui.window.domain.interactor.WindowRootViewBlurInteractor;
import com.google.android.msdl.domain.MSDLPlayer;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import kotlinx.coroutines.flow.StateFlow;
import lineageos.hardware.LineageHardwareManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ExpandableNotificationRowController implements NodeController {
    public static final Uri BUBBLES_SETTING_URI = Settings.Secure.getUriFor("notification_bubbles");
    public final ActivatableNotificationViewController mActivatableNotificationViewController;
    public final boolean mAllowLongPress;
    public final BundleInteractionLogger mBundleInteractionLogger;
    public final NotificationChildrenContainerLogger mChildrenContainerLogger;
    public final SystemClock mClock;
    public final ColorUpdateLogger mColorUpdateLogger;
    public final Context mContext;
    public final NotificationDismissibilityProviderImpl mDismissibilityProvider;
    public final ExpandableNotificationRowDragController mDragController;
    public final EntryAdapterFactoryImpl mEntryAdapterFactory;
    public final FalsingManager mFalsingManager;
    public final FeatureFlagsClassicDebug mFeatureFlags;
    public final GroupExpansionManagerImpl mGroupExpansionManager;
    public final GroupMembershipManagerImpl mGroupMembershipManager;
    public final HeadsUpManager mHeadsUpManager;
    public final KeyguardBypassController mKeyguardBypassController;
    public final NotificationListContainer mListContainer;
    public final NotificationRowLogger mLogBufferLogger;
    public final AnonymousClass2 mLoggerCallback;
    public final MSDLPlayer mMSDLPlayer;
    public final MetricsLogger mMetricsLogger;
    public final NotificationActivityStarter mNotificationActivityStarter;
    public final NotificationGutsManager mNotificationGutsManager;
    public final NotificationRebindingTracker mNotificationRebindingTracker;
    public final ExpandableNotificationRow.OnExpandClickListener mOnExpandClickListener;
    public final ExpandableNotificationRowController$$ExternalSyntheticLambda0 mOnFeedbackClickListener;
    public final OnUserInteractionCallbackImpl mOnUserInteractionCallback;
    public final PeopleNotificationIdentifierImpl mPeopleNotificationIdentifier;
    public final PluginManager mPluginManager;
    public final DaggerReferenceGlobalRootComponent.RemoteInputViewSubcomponentFactory mRemoteInputViewSubcomponentFactory;
    public final RowContentBindStage mRowContentBindStage;
    public final NotificationSettingsController mSettingsController;
    final NotificationSettingsController.Listener mSettingsListener;
    public final SmartReplyConstants mSmartReplyConstants;
    public final SmartReplyController mSmartReplyController;
    public final NotificationStatsLogger mStatsLogger;
    public final IStatusBarService mStatusBarService;
    public final StatusBarStateController mStatusBarStateController;
    public final AnonymousClass4 mStatusBarStateListener;
    public final UiEventLogger mUiEventLogger;
    public final ExpandableNotificationRow mView;
    public final WindowRootViewBlurInteractor mWindowRootViewBlurInteractor;

    /* JADX INFO: renamed from: com.android.systemui.statusbar.notification.row.ExpandableNotificationRowController$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements NotificationSettingsController.Listener {
        public /* synthetic */ ExpandableNotificationRowController this$0;

        public final void onSettingChanged(Uri uri, int i, String str) {
            ExpandableNotificationRow expandableNotificationRow = this.this$0.mView;
            if (!ExpandableNotificationRowController.BUBBLES_SETTING_URI.equals(uri) || expandableNotificationRow.mEntryAdapter.getSbn() == null) {
                return;
            }
            int userId = expandableNotificationRow.mEntryAdapter.getSbn().getUserId();
            if (userId == -1 || userId == i) {
                NotificationContentView notificationContentView = expandableNotificationRow.mPrivateLayout;
                notificationContentView.mBubblesEnabledForUser = "1".equals(str);
                notificationContentView.applyBubbleAction(notificationContentView.mExpandedChild);
                notificationContentView.applyBubbleAction(notificationContentView.mHeadsUpChild);
            }
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.statusbar.notification.row.ExpandableNotificationRowController$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 {
        public /* synthetic */ ExpandableNotificationRowController this$0;

        public final void logStartAppearAnimation(String str, boolean z) {
            LogBuffer logBuffer = this.this$0.mLogBufferLogger.notificationRenderBuffer;
            LogMessage logMessageObtain = logBuffer.obtain("NotifRow", LogLevel.DEBUG, new NotificationRowLogger$$ExternalSyntheticLambda0(1), null);
            LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
            logMessageImpl.str1 = str;
            logMessageImpl.bool1 = z;
            logBuffer.commit(logMessageObtain);
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.statusbar.notification.row.ExpandableNotificationRowController$3, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass3 implements View.OnAttachStateChangeListener {
        public /* synthetic */ ExpandableNotificationRowController this$0;

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewAttachedToWindow(View view) {
            ExpandableNotificationRowController expandableNotificationRowController = this.this$0;
            ExpandableNotificationRow expandableNotificationRow = expandableNotificationRowController.mView;
            ((SystemClockImpl) expandableNotificationRowController.mClock).getClass();
            long jElapsedRealtime = android.os.SystemClock.elapsedRealtime();
            if (expandableNotificationRow.initializationTime == -1) {
                expandableNotificationRow.initializationTime = jElapsedRealtime;
            }
            if (this.this$0.mView.mEntryAdapter.getSbn() != null) {
                ExpandableNotificationRowController expandableNotificationRowController2 = this.this$0;
                NotificationSettingsController notificationSettingsController = expandableNotificationRowController2.mSettingsController;
                Uri uri = ExpandableNotificationRowController.BUBBLES_SETTING_URI;
                NotificationSettingsController.Listener listener = expandableNotificationRowController2.mSettingsListener;
                notificationSettingsController.getClass();
                if (uri != null && listener != null) {
                    Trace.traceBegin(4096L, "NotificationSettingsController.addCallback");
                    synchronized (notificationSettingsController.mListeners) {
                        try {
                            ArrayList arrayList = (ArrayList) notificationSettingsController.mListeners.get(uri);
                            if (arrayList == null) {
                                arrayList = new ArrayList();
                            }
                            if (!arrayList.contains(listener)) {
                                arrayList.add(listener);
                            }
                            notificationSettingsController.mListeners.put(uri, arrayList);
                            if (arrayList.size() == 1) {
                                Handler handler = notificationSettingsController.mBackgroundHandler;
                                NotificationSettingsController$$ExternalSyntheticLambda0 notificationSettingsController$$ExternalSyntheticLambda0 = new NotificationSettingsController$$ExternalSyntheticLambda0();
                                notificationSettingsController$$ExternalSyntheticLambda0.f$0 = notificationSettingsController;
                                notificationSettingsController$$ExternalSyntheticLambda0.f$1 = uri;
                                VarHandle.storeStoreFence();
                                handler.post(notificationSettingsController$$ExternalSyntheticLambda0);
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    Handler handler2 = notificationSettingsController.mBackgroundHandler;
                    NotificationSettingsController$$ExternalSyntheticLambda1 notificationSettingsController$$ExternalSyntheticLambda1 = new NotificationSettingsController$$ExternalSyntheticLambda1();
                    notificationSettingsController$$ExternalSyntheticLambda1.f$0 = notificationSettingsController;
                    notificationSettingsController$$ExternalSyntheticLambda1.f$1 = uri;
                    notificationSettingsController$$ExternalSyntheticLambda1.f$2 = listener;
                    VarHandle.storeStoreFence();
                    handler2.post(notificationSettingsController$$ExternalSyntheticLambda1);
                    Trace.traceEnd(4096L);
                }
            }
            ExpandableNotificationRowController expandableNotificationRowController3 = this.this$0;
            expandableNotificationRowController3.mPluginManager.addPluginListener(expandableNotificationRowController3.mView, NotificationMenuRowPlugin.class, false);
            ExpandableNotificationRowController expandableNotificationRowController4 = this.this$0;
            expandableNotificationRowController4.mView.setOnKeyguard(expandableNotificationRowController4.mStatusBarStateController.getState() == 1);
            ExpandableNotificationRowController expandableNotificationRowController5 = this.this$0;
            expandableNotificationRowController5.mStatusBarStateController.addCallback(expandableNotificationRowController5.mStatusBarStateListener);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewDetachedFromWindow(View view) {
            ExpandableNotificationRowController expandableNotificationRowController = this.this$0;
            expandableNotificationRowController.mPluginManager.removePluginListener(expandableNotificationRowController.mView);
            ExpandableNotificationRowController expandableNotificationRowController2 = this.this$0;
            expandableNotificationRowController2.mStatusBarStateController.removeCallback(expandableNotificationRowController2.mStatusBarStateListener);
            ExpandableNotificationRowController expandableNotificationRowController3 = this.this$0;
            NotificationSettingsController notificationSettingsController = expandableNotificationRowController3.mSettingsController;
            Uri uri = ExpandableNotificationRowController.BUBBLES_SETTING_URI;
            NotificationSettingsController.Listener listener = expandableNotificationRowController3.mSettingsListener;
            notificationSettingsController.getClass();
            Trace.traceBegin(4096L, "NotificationSettingsController.removeCallback");
            synchronized (notificationSettingsController.mListeners) {
                try {
                    ArrayList arrayList = (ArrayList) notificationSettingsController.mListeners.get(uri);
                    if (arrayList != null) {
                        arrayList.remove(listener);
                    }
                    if (arrayList == null || arrayList.size() == 0) {
                        notificationSettingsController.mListeners.remove(uri);
                    }
                    if (notificationSettingsController.mListeners.size() == 0) {
                        Handler handler = notificationSettingsController.mBackgroundHandler;
                        NotificationSettingsController$$ExternalSyntheticLambda2 notificationSettingsController$$ExternalSyntheticLambda2 = new NotificationSettingsController$$ExternalSyntheticLambda2();
                        notificationSettingsController$$ExternalSyntheticLambda2.f$0 = notificationSettingsController;
                        VarHandle.storeStoreFence();
                        handler.post(notificationSettingsController$$ExternalSyntheticLambda2);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            Trace.traceEnd(4096L);
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.statusbar.notification.row.ExpandableNotificationRowController$4, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass4 implements StatusBarStateController.StateListener {
        public /* synthetic */ ExpandableNotificationRowController this$0;

        @Override // com.android.systemui.plugins.statusbar.StatusBarStateController.StateListener
        public final void onStateChanged(int i) {
            this.this$0.mView.setOnKeyguard(i == 1);
        }
    }

    public ExpandableNotificationRowController(ExpandableNotificationRow expandableNotificationRow, ActivatableNotificationViewController activatableNotificationViewController, DaggerReferenceGlobalRootComponent.RemoteInputViewSubcomponentFactory remoteInputViewSubcomponentFactory, MetricsLogger metricsLogger, ColorUpdateLogger colorUpdateLogger, NotificationRowLogger notificationRowLogger, NotificationChildrenContainerLogger notificationChildrenContainerLogger, NotificationListContainer notificationListContainer, SmartReplyConstants smartReplyConstants, SmartReplyController smartReplyController, PluginManager pluginManager, SystemClock systemClock, Context context, KeyguardBypassController keyguardBypassController, GroupMembershipManagerImpl groupMembershipManagerImpl, GroupExpansionManagerImpl groupExpansionManagerImpl, RowContentBindStage rowContentBindStage, NotificationStatsLogger notificationStatsLogger, HeadsUpManager headsUpManager, ExpandableNotificationRow.OnExpandClickListener onExpandClickListener, StatusBarStateController statusBarStateController, NotificationGutsManager notificationGutsManager, boolean z, OnUserInteractionCallbackImpl onUserInteractionCallbackImpl, FalsingManager falsingManager, FeatureFlagsClassicDebug featureFlagsClassicDebug, PeopleNotificationIdentifierImpl peopleNotificationIdentifierImpl, NotificationSettingsController notificationSettingsController, ExpandableNotificationRowDragController expandableNotificationRowDragController, NotificationDismissibilityProviderImpl notificationDismissibilityProviderImpl, IStatusBarService iStatusBarService, UiEventLogger uiEventLogger, MSDLPlayer mSDLPlayer, NotificationRebindingTracker notificationRebindingTracker, EntryAdapterFactoryImpl entryAdapterFactoryImpl, WindowRootViewBlurInteractor windowRootViewBlurInteractor, BundleInteractionLogger bundleInteractionLogger, NotificationActivityStarter notificationActivityStarter) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mSettingsListener = anonymousClass1;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        this.mLoggerCallback = anonymousClass2;
        AnonymousClass4 anonymousClass4 = new AnonymousClass4();
        anonymousClass4.this$0 = this;
        VarHandle.storeStoreFence();
        this.mStatusBarStateListener = anonymousClass4;
        this.mView = expandableNotificationRow;
        this.mContext = context;
        this.mListContainer = notificationListContainer;
        this.mRemoteInputViewSubcomponentFactory = remoteInputViewSubcomponentFactory;
        this.mActivatableNotificationViewController = activatableNotificationViewController;
        this.mPluginManager = pluginManager;
        this.mClock = systemClock;
        this.mKeyguardBypassController = keyguardBypassController;
        this.mGroupMembershipManager = groupMembershipManagerImpl;
        this.mGroupExpansionManager = groupExpansionManagerImpl;
        this.mRowContentBindStage = rowContentBindStage;
        this.mStatsLogger = notificationStatsLogger;
        this.mHeadsUpManager = headsUpManager;
        this.mOnExpandClickListener = onExpandClickListener;
        this.mStatusBarStateController = statusBarStateController;
        this.mNotificationGutsManager = notificationGutsManager;
        this.mOnUserInteractionCallback = onUserInteractionCallbackImpl;
        this.mFalsingManager = falsingManager;
        this.mNotificationRebindingTracker = notificationRebindingTracker;
        Objects.requireNonNull(notificationGutsManager);
        ExpandableNotificationRowController$$ExternalSyntheticLambda0 expandableNotificationRowController$$ExternalSyntheticLambda0 = new ExpandableNotificationRowController$$ExternalSyntheticLambda0();
        expandableNotificationRowController$$ExternalSyntheticLambda0.f$0 = notificationGutsManager;
        VarHandle.storeStoreFence();
        this.mOnFeedbackClickListener = expandableNotificationRowController$$ExternalSyntheticLambda0;
        this.mAllowLongPress = z;
        this.mFeatureFlags = featureFlagsClassicDebug;
        this.mPeopleNotificationIdentifier = peopleNotificationIdentifierImpl;
        this.mSettingsController = notificationSettingsController;
        this.mDragController = expandableNotificationRowDragController;
        this.mMetricsLogger = metricsLogger;
        this.mChildrenContainerLogger = notificationChildrenContainerLogger;
        this.mColorUpdateLogger = colorUpdateLogger;
        this.mLogBufferLogger = notificationRowLogger;
        this.mSmartReplyConstants = smartReplyConstants;
        this.mSmartReplyController = smartReplyController;
        this.mDismissibilityProvider = notificationDismissibilityProviderImpl;
        this.mStatusBarService = iStatusBarService;
        this.mUiEventLogger = uiEventLogger;
        this.mMSDLPlayer = mSDLPlayer;
        this.mEntryAdapterFactory = entryAdapterFactoryImpl;
        this.mWindowRootViewBlurInteractor = windowRootViewBlurInteractor;
        this.mBundleInteractionLogger = bundleInteractionLogger;
        this.mNotificationActivityStarter = notificationActivityStarter;
    }

    @Override // com.android.systemui.statusbar.notification.collection.render.NodeController
    public final void addChildAt(NodeController nodeController, int i) {
        ExpandableNotificationRow expandableNotificationRow = (ExpandableNotificationRow) nodeController.getView();
        this.mView.addChildNotification((ExpandableNotificationRow) nodeController.getView(), i);
        ((NotificationStackScrollLayoutController.NotificationListContainerImpl) this.mListContainer).this$0.mView.onViewAddedInternal(expandableNotificationRow);
        expandableNotificationRow.mChangingPosition = false;
    }

    @Override // com.android.systemui.statusbar.notification.collection.render.NodeController
    public final View getChildAt(int i) {
        ExpandableNotificationRow expandableNotificationRow = this.mView;
        NotificationChildrenContainer notificationChildrenContainer = expandableNotificationRow.mChildrenContainer;
        if (notificationChildrenContainer == null || ((ArrayList) notificationChildrenContainer.mAttachedChildren).size() <= i) {
            return null;
        }
        return (ExpandableNotificationRow) ((ArrayList) expandableNotificationRow.mChildrenContainer.mAttachedChildren).get(i);
    }

    @Override // com.android.systemui.statusbar.notification.collection.render.NodeController
    public final int getChildCount() {
        List attachedChildren = this.mView.getAttachedChildren();
        if (attachedChildren != null) {
            return ((ArrayList) attachedChildren).size();
        }
        return 0;
    }

    @Override // com.android.systemui.statusbar.notification.collection.render.NodeController
    public final String getNodeLabel() {
        return this.mView.mLoggingKey;
    }

    @Override // com.android.systemui.statusbar.notification.collection.render.NodeController
    public final View getView() {
        return this.mView;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void init(PipelineEntry pipelineEntry) {
        EntryAdapter entryAdapter;
        StatusBarNotification statusBarNotification;
        ExpandableNotificationRow expandableNotificationRow = this.mView;
        this.mActivatableNotificationViewController.init();
        ExpandableNotificationRow expandableNotificationRow2 = this.mView;
        EntryAdapterFactoryImpl entryAdapterFactoryImpl = this.mEntryAdapterFactory;
        OnUserInteractionCallbackImpl onUserInteractionCallbackImpl = entryAdapterFactoryImpl.onUserInteractionCallback;
        HighPriorityProvider highPriorityProvider = entryAdapterFactoryImpl.highPriorityProvider;
        boolean z = pipelineEntry instanceof NotificationEntry;
        if (z) {
            NotificationActivityStarter notificationActivityStarter = entryAdapterFactoryImpl.notificationActivityStarter;
            PeopleNotificationIdentifierImpl peopleNotificationIdentifierImpl = entryAdapterFactoryImpl.peopleNotificationIdentifier;
            VisualStabilityCoordinator visualStabilityCoordinator = entryAdapterFactoryImpl.visualStabilityCoordinator;
            NotificationActionClickManager notificationActionClickManager = entryAdapterFactoryImpl.notificationActionClickManager;
            HeadsUpManager headsUpManager = entryAdapterFactoryImpl.headsUpManager;
            NotifPipeline notifPipeline = entryAdapterFactoryImpl.notifPipeline;
            NotificationEntryAdapter notificationEntryAdapter = new NotificationEntryAdapter();
            notificationEntryAdapter.notificationActivityStarter = notificationActivityStarter;
            notificationEntryAdapter.peopleNotificationIdentifier = peopleNotificationIdentifierImpl;
            notificationEntryAdapter.visualStabilityCoordinator = visualStabilityCoordinator;
            notificationEntryAdapter.notificationActionClickManager = notificationActionClickManager;
            notificationEntryAdapter.highPriorityProvider = highPriorityProvider;
            notificationEntryAdapter.headsUpManager = headsUpManager;
            notificationEntryAdapter.onUserInteractionCallback = onUserInteractionCallbackImpl;
            notificationEntryAdapter.entry = (NotificationEntry) pipelineEntry;
            notificationEntryAdapter.notifPipeline = notifPipeline;
            VarHandle.storeStoreFence();
            entryAdapter = notificationEntryAdapter;
        } else {
            if (!(pipelineEntry instanceof BundleEntry)) {
                throw new IllegalStateException(("Cannot create entry adapter for " + pipelineEntry).toString());
            }
            BundleEntryAdapter bundleEntryAdapter = new BundleEntryAdapter();
            bundleEntryAdapter.highPriorityProvider = highPriorityProvider;
            bundleEntryAdapter.onUserInteractionCallback = onUserInteractionCallbackImpl;
            bundleEntryAdapter.entry = (BundleEntry) pipelineEntry;
            VarHandle.storeStoreFence();
            entryAdapter = bundleEntryAdapter;
        }
        EntryAdapter entryAdapter2 = entryAdapter;
        Context context = this.mContext;
        String packageName = "";
        if (z && (statusBarNotification = ((NotificationEntry) pipelineEntry).mSbn) != null) {
            PackageManager packageManagerForUser = CentralSurfaces.getPackageManagerForUser(statusBarNotification.getUser().getIdentifier(), context);
            packageName = statusBarNotification.getPackageName();
            try {
                ApplicationInfo applicationInfo = packageManagerForUser.getApplicationInfo(packageName, 8704);
                if (applicationInfo != null) {
                    packageName = String.valueOf(packageManagerForUser.getApplicationLabel(applicationInfo));
                }
            } catch (PackageManager.NameNotFoundException unused) {
            }
        }
        expandableNotificationRow2.initialize(entryAdapter2, this.mRemoteInputViewSubcomponentFactory, packageName, pipelineEntry.key, this.mLoggerCallback, this.mKeyguardBypassController, this.mGroupMembershipManager, this.mGroupExpansionManager, this.mHeadsUpManager, this.mRowContentBindStage, this.mOnExpandClickListener, this.mOnFeedbackClickListener, this.mFalsingManager, this.mStatusBarStateController, this.mPeopleNotificationIdentifier, this.mOnUserInteractionCallback, this.mNotificationGutsManager, this.mDismissibilityProvider, this.mMetricsLogger, this.mChildrenContainerLogger, this.mColorUpdateLogger, this.mSmartReplyConstants, this.mSmartReplyController, this.mStatusBarService, this.mUiEventLogger, this.mNotificationRebindingTracker, this.mBundleInteractionLogger, this.mNotificationActivityStarter);
        expandableNotificationRow.setDescendantFocusability(393216);
        if (this.mAllowLongPress) {
            if (this.mFeatureFlags.isEnabled(Flags.NOTIFICATION_DRAG_TO_CONTENTS)) {
                expandableNotificationRow.mDragController = this.mDragController;
            }
            ExpandableNotificationRowController$$ExternalSyntheticLambda0 expandableNotificationRowController$$ExternalSyntheticLambda0 = new ExpandableNotificationRowController$$ExternalSyntheticLambda0();
            expandableNotificationRowController$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            expandableNotificationRow.mLongPressListener = expandableNotificationRowController$$ExternalSyntheticLambda0;
        }
        if (NotificationRemoteInputManager.ENABLE_REMOTE_INPUT) {
            expandableNotificationRow.setDescendantFocusability(LineageHardwareManager.FEATURE_COLOR_BALANCE);
        }
        AnonymousClass3 anonymousClass3 = new AnonymousClass3();
        anonymousClass3.this$0 = this;
        VarHandle.storeStoreFence();
        expandableNotificationRow.addOnAttachStateChangeListener(anonymousClass3);
        StateFlow stateFlow = this.mWindowRootViewBlurInteractor.isBlurCurrentlySupported;
        ExpandableNotificationRowController$$ExternalSyntheticLambda2 expandableNotificationRowController$$ExternalSyntheticLambda2 = new ExpandableNotificationRowController$$ExternalSyntheticLambda2();
        expandableNotificationRowController$$ExternalSyntheticLambda2.f$0 = expandableNotificationRow;
        VarHandle.storeStoreFence();
        JavaAdapterKt.collectFlow(expandableNotificationRow, stateFlow, expandableNotificationRowController$$ExternalSyntheticLambda2);
    }

    @Override // com.android.systemui.statusbar.notification.collection.render.NodeController
    public final void moveChildTo(NodeController nodeController, int i) {
        ExpandableNotificationRow expandableNotificationRow = (ExpandableNotificationRow) nodeController.getView();
        expandableNotificationRow.mChangingPosition = true;
        ExpandableNotificationRow expandableNotificationRow2 = this.mView;
        expandableNotificationRow2.removeChildNotification(expandableNotificationRow);
        expandableNotificationRow2.addChildNotification(expandableNotificationRow, i);
        expandableNotificationRow.mChangingPosition = false;
    }

    @Override // com.android.systemui.statusbar.notification.collection.render.NodeController
    public final boolean offerToKeepInParentForAnimation() {
        ExpandableNotificationRow expandableNotificationRow = this.mView;
        if (!expandableNotificationRow.mEntryAdapter.isParentDismissed()) {
            return false;
        }
        expandableNotificationRow.mKeepInParentForDismissAnimation = true;
        return true;
    }

    @Override // com.android.systemui.statusbar.notification.collection.render.NodeController
    public final void removeChild(NodeController nodeController, boolean z) {
        ExpandableNotificationRow expandableNotificationRow = this.mView;
        ExpandableNotificationRow expandableNotificationRow2 = (ExpandableNotificationRow) nodeController.getView();
        if (z) {
            expandableNotificationRow2.mChangingPosition = true;
        }
        expandableNotificationRow.removeChildNotification(expandableNotificationRow2);
        if (z) {
            return;
        }
        ((NotificationStackScrollLayoutController.NotificationListContainerImpl) this.mListContainer).this$0.mView.onViewRemovedInternal(expandableNotificationRow2, expandableNotificationRow.mChildrenContainer);
    }

    @Override // com.android.systemui.statusbar.notification.collection.render.NodeController
    public final boolean removeFromParentIfKeptForAnimation() {
        ExpandableNotificationRow expandableNotificationRow = this.mView;
        ExpandableNotificationRow expandableNotificationRow2 = expandableNotificationRow.mNotificationParent;
        if (!expandableNotificationRow.mKeepInParentForDismissAnimation || expandableNotificationRow2 == null) {
            return false;
        }
        expandableNotificationRow2.removeChildNotification(expandableNotificationRow);
        return true;
    }

    @Override // com.android.systemui.statusbar.notification.collection.render.NodeController
    public final void resetKeepInParentForAnimation() {
        this.mView.mKeepInParentForDismissAnimation = false;
    }

    public final void setSystemExpanded(boolean z) {
        ExpandableNotificationRow expandableNotificationRow = this.mView;
        if (z != expandableNotificationRow.mIsSystemExpanded) {
            boolean zIsExpanded = expandableNotificationRow.isExpanded(false);
            expandableNotificationRow.mIsSystemExpanded = z;
            if (expandableNotificationRow.mIsBundle) {
                zIsExpanded = expandableNotificationRow.mGroupExpansionManager.isGroupExpanded(expandableNotificationRow.mEntryAdapter);
                expandableNotificationRow.mGroupExpansionManager.setGroupExpanded(expandableNotificationRow.mEntryAdapter, z);
            }
            expandableNotificationRow.notifyHeightChanged(false);
            expandableNotificationRow.onExpansionChanged(false, zIsExpanded);
            if (expandableNotificationRow.mIsSummaryWithChildren) {
                expandableNotificationRow.mChildrenContainer.updateGroupOverflow();
                if (expandableNotificationRow.mIsSummaryWithChildren) {
                    expandableNotificationRow.mChildrenContainer.updateExpansionStates();
                }
            }
        }
    }

    @Override // com.android.systemui.statusbar.notification.collection.render.NodeController
    public final void onViewAdded() {
    }
}
