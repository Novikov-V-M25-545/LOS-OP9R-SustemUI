package com.android.wm.shell.bubbles;

import android.content.LocusId;
import android.content.pm.LauncherApps;
import android.content.pm.ShortcutInfo;
import android.content.pm.UserInfo;
import android.os.UserHandle;
import android.util.SparseArray;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.bubbles.BubbleController;
import com.android.wm.shell.bubbles.BubbleController.BubblesImeListener;
import com.android.wm.shell.bubbles.storage.BubbleVolatileRepository;
import com.android.wm.shell.bubbles.storage.BubbleVolatileRepository$removeBubbles$1$1;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.common.TaskStackListenerImpl;
import com.android.wm.shell.draganddrop.DragAndDropController;
import com.android.wm.shell.sysui.ShellCommandHandler;
import com.android.wm.shell.sysui.ShellController;
import com.android.wm.shell.taskview.TaskViewTransitions;
import com.android.wm.shell.transition.Transitions;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;
import kotlin.collections.CollectionsKt__IterablesKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class BubbleController$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ BubbleController f$0;

    public /* synthetic */ BubbleController$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean zRemoveIf;
        int i = this.$r8$classId;
        final BubbleController bubbleController = this.f$0;
        switch (i) {
            case 0:
                bubbleController.mBubbleViewCallback = bubbleController.mBubbleStackViewCallback;
                BubbleData bubbleData = bubbleController.mBubbleData;
                bubbleData.mListener = bubbleController.mBubbleDataListener;
                BubbleController$$ExternalSyntheticLambda3 bubbleController$$ExternalSyntheticLambda3 = new BubbleController$$ExternalSyntheticLambda3();
                bubbleController$$ExternalSyntheticLambda3.f$0 = bubbleController;
                VarHandle.storeStoreFence();
                bubbleData.mBubbleMetadataFlagListener = bubbleController$$ExternalSyntheticLambda3;
                BubbleDataRepository bubbleDataRepository = bubbleController.mDataRepository;
                BubbleController$$ExternalSyntheticLambda3 bubbleController$$ExternalSyntheticLambda32 = new BubbleController$$ExternalSyntheticLambda3();
                bubbleController$$ExternalSyntheticLambda32.f$0 = bubbleController;
                VarHandle.storeStoreFence();
                bubbleDataRepository.bubbleMetadataFlagListener = bubbleController$$ExternalSyntheticLambda32;
                BubbleController$$ExternalSyntheticLambda3 bubbleController$$ExternalSyntheticLambda33 = new BubbleController$$ExternalSyntheticLambda3();
                bubbleController$$ExternalSyntheticLambda33.f$0 = bubbleController;
                VarHandle.storeStoreFence();
                bubbleData.mCancelledListener = bubbleController$$ExternalSyntheticLambda33;
                BubbleController.BubblesImeListener bubblesImeListener = bubbleController.new BubblesImeListener(bubbleController.mDisplayController, bubbleController.mContext.getDisplayId());
                bubbleController.mDisplayInsetsController.addInsetsChangedListener(bubbleController.mContext.getDisplayId(), bubblesImeListener);
                bubbleController.mDisplayImeController.addPositionProcessor(bubblesImeListener);
                bubbleController.mBubbleData.mCurrentUserId = bubbleController.mCurrentUserId;
                ShellTaskOrganizer shellTaskOrganizer = bubbleController.mTaskOrganizer;
                BubbleController$$ExternalSyntheticLambda9 bubbleController$$ExternalSyntheticLambda9 = new BubbleController$$ExternalSyntheticLambda9();
                bubbleController$$ExternalSyntheticLambda9.f$0 = bubbleController;
                VarHandle.storeStoreFence();
                synchronized (shellTaskOrganizer.mLock) {
                    try {
                        shellTaskOrganizer.mLocusIdListeners.add(bubbleController$$ExternalSyntheticLambda9);
                        zRemoveIf = false;
                        for (int i2 = 0; i2 < shellTaskOrganizer.mVisibleTasksWithLocusId.size(); i2++) {
                            bubbleController$$ExternalSyntheticLambda9.onVisibilityChanged(shellTaskOrganizer.mVisibleTasksWithLocusId.keyAt(i2), (LocusId) shellTaskOrganizer.mVisibleTasksWithLocusId.valueAt(i2), true);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                    break;
                }
                bubbleController.mLauncherApps.registerCallback(new LauncherApps.Callback() { // from class: com.android.wm.shell.bubbles.BubbleController.3
                    public AnonymousClass3() {
                    }

                    @Override // android.content.pm.LauncherApps.Callback
                    public final void onPackageRemoved(String str, UserHandle userHandle) {
                        BubbleController.this.mBubbleData.removeBubblesWithPackageName(str);
                    }

                    @Override // android.content.pm.LauncherApps.Callback
                    public final void onPackagesUnavailable(String[] strArr, UserHandle userHandle, boolean z) {
                        for (String str : strArr) {
                            BubbleController.this.mBubbleData.removeBubblesWithPackageName(str);
                        }
                    }

                    @Override // android.content.pm.LauncherApps.Callback
                    public final void onShortcutsChanged(String str, List list, UserHandle userHandle) {
                        super.onShortcutsChanged(str, list, userHandle);
                        BubbleData bubbleData2 = BubbleController.this.mBubbleData;
                        bubbleData2.getClass();
                        HashSet hashSet = new HashSet();
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            hashSet.add(((ShortcutInfo) it.next()).getId());
                        }
                        BubbleData$$ExternalSyntheticLambda14 bubbleData$$ExternalSyntheticLambda14 = new BubbleData$$ExternalSyntheticLambda14();
                        bubbleData$$ExternalSyntheticLambda14.f$0 = str;
                        bubbleData$$ExternalSyntheticLambda14.f$1 = hashSet;
                        VarHandle.storeStoreFence();
                        BubbleData$$ExternalSyntheticLambda9 bubbleData$$ExternalSyntheticLambda9 = new BubbleData$$ExternalSyntheticLambda9(2);
                        bubbleData$$ExternalSyntheticLambda9.f$0 = bubbleData2;
                        VarHandle.storeStoreFence();
                        BubbleData.performActionOnBubblesMatching(Collections.unmodifiableList(bubbleData2.mBubbles), bubbleData$$ExternalSyntheticLambda14, bubbleData$$ExternalSyntheticLambda9);
                        BubbleData.performActionOnBubblesMatching(bubbleData2.getOverflowBubbles(), bubbleData$$ExternalSyntheticLambda14, bubbleData$$ExternalSyntheticLambda9);
                    }

                    @Override // android.content.pm.LauncherApps.Callback
                    public final void onPackageAdded(String str, UserHandle userHandle) {
                    }

                    @Override // android.content.pm.LauncherApps.Callback
                    public final void onPackageChanged(String str, UserHandle userHandle) {
                    }

                    @Override // android.content.pm.LauncherApps.Callback
                    public final void onPackagesAvailable(String[] strArr, UserHandle userHandle, boolean z) {
                    }
                }, bubbleController.mMainHandler);
                Transitions transitions = bubbleController.mTransitions;
                BubbleData bubbleData2 = bubbleController.mBubbleData;
                TaskViewTransitions taskViewTransitions = bubbleController.mBubbleTransitions.mTaskViewTransitions;
                BubblesTransitionObserver bubblesTransitionObserver = new BubblesTransitionObserver();
                bubblesTransitionObserver.mBubbleController = bubbleController;
                bubblesTransitionObserver.mBubbleData = bubbleData2;
                VarHandle.storeStoreFence();
                transitions.registerObserver(bubblesTransitionObserver);
                TaskStackListenerImpl taskStackListenerImpl = bubbleController.mTaskStackListener;
                BubbleData bubbleData3 = bubbleController.mBubbleData;
                Lazy lazy = bubbleController.mSplitScreenController;
                BubbleTaskStackListener bubbleTaskStackListener = new BubbleTaskStackListener();
                bubbleTaskStackListener.bubbleController = bubbleController;
                bubbleTaskStackListener.bubbleData = bubbleData3;
                bubbleTaskStackListener.splitScreenController = lazy;
                VarHandle.storeStoreFence();
                taskStackListenerImpl.addListener(bubbleTaskStackListener);
                DisplayController displayController = bubbleController.mDisplayController;
                BubbleController$$ExternalSyntheticLambda10 bubbleController$$ExternalSyntheticLambda10 = new BubbleController$$ExternalSyntheticLambda10();
                bubbleController$$ExternalSyntheticLambda10.f$0 = bubbleController;
                VarHandle.storeStoreFence();
                displayController.addDisplayChangingController(bubbleController$$ExternalSyntheticLambda10);
                Optional optional = bubbleController.mOneHandedOptional;
                BubbleController$$ExternalSyntheticLambda11 bubbleController$$ExternalSyntheticLambda11 = new BubbleController$$ExternalSyntheticLambda11(0);
                bubbleController$$ExternalSyntheticLambda11.f$0 = bubbleController;
                VarHandle.storeStoreFence();
                optional.ifPresent(bubbleController$$ExternalSyntheticLambda11);
                DragAndDropController dragAndDropController = bubbleController.mDragAndDropController;
                BubbleController.AnonymousClass4 anonymousClass4 = new BubbleController.AnonymousClass4();
                anonymousClass4.this$0 = bubbleController;
                VarHandle.storeStoreFence();
                dragAndDropController.mListeners.add(anonymousClass4);
                List aliveUsers = bubbleController.mUserManager.getAliveUsers();
                BubbleDataRepository bubbleDataRepository2 = bubbleController.mDataRepository;
                bubbleDataRepository2.getClass();
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(aliveUsers, 10));
                Iterator it = aliveUsers.iterator();
                while (it.hasNext()) {
                    arrayList.add(Integer.valueOf(((UserInfo) it.next()).id));
                }
                BubbleVolatileRepository bubbleVolatileRepository = bubbleDataRepository2.volatileRepository;
                synchronized (bubbleVolatileRepository) {
                    int size = bubbleVolatileRepository.entitiesByUser.size();
                    int i3 = 0;
                    while (true) {
                        if (i3 < size) {
                            int iKeyAt = bubbleVolatileRepository.entitiesByUser.keyAt(i3);
                            if (!arrayList.contains(Integer.valueOf(iKeyAt))) {
                                bubbleVolatileRepository.entitiesByUser.remove(iKeyAt);
                                zRemoveIf = true;
                            } else if (bubbleVolatileRepository.entitiesByUser.get(iKeyAt) != null) {
                                List list = (List) bubbleVolatileRepository.entitiesByUser.get(iKeyAt);
                                BubbleVolatileRepository$removeBubbles$1$1 bubbleVolatileRepository$removeBubbles$1$1 = new BubbleVolatileRepository$removeBubbles$1$1(2);
                                bubbleVolatileRepository$removeBubbles$1$1.$b = arrayList;
                                VarHandle.storeStoreFence();
                                zRemoveIf = list.removeIf(bubbleVolatileRepository$removeBubbles$1$1);
                            } else {
                                i3++;
                            }
                        }
                    }
                }
                if (zRemoveIf) {
                    BubbleDataRepository.persistToDisk$default(bubbleDataRepository2);
                }
                SparseArray sparseArray = new SparseArray();
                for (UserInfo userInfo : bubbleController.mUserManager.getProfiles(bubbleController.mCurrentUserId)) {
                    sparseArray.put(userInfo.id, userInfo);
                }
                bubbleController.mCurrentProfiles = sparseArray;
                bubbleController.mShellController.addConfigurationChangeListener(bubbleController);
                ShellController shellController = bubbleController.mShellController;
                BubbleController$$ExternalSyntheticLambda12 bubbleController$$ExternalSyntheticLambda12 = new BubbleController$$ExternalSyntheticLambda12();
                bubbleController$$ExternalSyntheticLambda12.f$0 = bubbleController;
                VarHandle.storeStoreFence();
                shellController.addExternalInterface("com.android.wm.shell.bubbles.IBubbles", bubbleController$$ExternalSyntheticLambda12, bubbleController);
                ShellCommandHandler shellCommandHandler = bubbleController.mShellCommandHandler;
                BubbleController$$ExternalSyntheticLambda13 bubbleController$$ExternalSyntheticLambda13 = new BubbleController$$ExternalSyntheticLambda13();
                bubbleController$$ExternalSyntheticLambda13.f$0 = bubbleController;
                VarHandle.storeStoreFence();
                shellCommandHandler.addDumpCallback(bubbleController$$ExternalSyntheticLambda13, bubbleController);
                return;
            case 1:
                try {
                    bubbleController.mContext.unregisterReceiver(bubbleController.mBroadcastReceiver);
                    return;
                } catch (IllegalArgumentException e) {
                    e.printStackTrace();
                    return;
                }
            default:
                bubbleController.collapseStack();
                return;
        }
    }
}
