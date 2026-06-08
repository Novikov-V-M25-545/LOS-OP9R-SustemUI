package androidx.fragment.app;

import android.content.Intent;
import android.os.Bundle;
import android.os.Looper;
import android.os.Parcelable;
import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.BackEventCompat;
import androidx.activity.ComponentActivity$activityResultRegistry$1;
import androidx.activity.OnBackPressedCallback;
import androidx.activity.OnBackPressedDispatcher;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultRegistry$register$3;
import androidx.activity.result.contract.ActivityResultContract;
import androidx.compose.foundation.content.MediaType$$ExternalSyntheticOutline0;
import androidx.compose.foundation.gestures.ContentInViewNode$Request$$ExternalSyntheticOutline0;
import androidx.compose.foundation.text.input.TextUndoManager$$ExternalSyntheticOutline0;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0;
import androidx.core.app.NotificationCompat$Builder$$ExternalSyntheticOutline0;
import androidx.core.view.MenuHostHelper;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.strictmode.FragmentStrictMode;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.ViewModelProvider;
import androidx.loader.app.LoaderManagerImpl;
import androidx.navigationevent.DirectNavigationEventInput;
import androidx.savedstate.SavedStateRegistry;
import com.android.systemui.plugins.keyguard.data.model.WeatherData;
import com.android.wm.shell.R;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class FragmentManagerImpl {
    public ArrayList mBackStack;
    public final ArrayList mBackStackChangeListeners;
    public final AtomicInteger mBackStackIndex;
    public final Map mBackStackStates;
    public FragmentContainer mContainer;
    public ArrayList mCreatedMenus;
    public int mCurState;
    public final FragmentManager$4 mDefaultSpecialEffectsControllerFactory;
    public boolean mDestroyed;
    public final FragmentManager$5 mExecCommit;
    public boolean mExecutingActions;
    public final FragmentStore mFragmentStore;
    public boolean mHandlingTransitioningOp;
    public boolean mHavePendingDeferredStart;
    public FragmentActivity.HostCallbacks mHost;
    public final FragmentManager$3 mHostFragmentFactory;
    public ArrayDeque mLaunchedFragments;
    public final FragmentLayoutInflaterFactory mLayoutInflaterFactory;
    public final FragmentLifecycleCallbacksDispatcher mLifecycleCallbacksDispatcher;
    public final FragmentManager$2 mMenuProvider;
    public boolean mNeedMenuInvalidate;
    public FragmentManagerViewModel mNonConfig;
    public final CopyOnWriteArrayList mOnAttachListeners;
    public final FragmentManager$1 mOnBackPressedCallback;
    public OnBackPressedDispatcher mOnBackPressedDispatcher;
    public final FragmentManager$$ExternalSyntheticLambda0 mOnConfigurationChangedListener;
    public final FragmentManager$$ExternalSyntheticLambda0 mOnMultiWindowModeChangedListener;
    public final FragmentManager$$ExternalSyntheticLambda0 mOnPictureInPictureModeChangedListener;
    public final FragmentManager$$ExternalSyntheticLambda0 mOnTrimMemoryListener;
    public Fragment mParent;
    public final ArrayList mPendingActions = new ArrayList();
    public Fragment mPrimaryNav;
    public ActivityResultRegistry$register$3 mRequestPermissions;
    public final Map mResults;
    public ActivityResultRegistry$register$3 mStartActivityForResult;
    public ActivityResultRegistry$register$3 mStartIntentSenderForResult;
    public boolean mStateSaved;
    public boolean mStopped;
    public ArrayList mTmpAddedFragments;
    public ArrayList mTmpIsPop;
    public ArrayList mTmpRecords;
    public BackStackRecord mTransitioningOp;

    /* JADX WARN: Type inference failed for: r1v3, types: [androidx.fragment.app.FragmentManager$1] */
    public FragmentManagerImpl() {
        FragmentStore fragmentStore = new FragmentStore();
        fragmentStore.mAdded = new ArrayList();
        fragmentStore.mActive = new HashMap();
        fragmentStore.mSavedState = new HashMap();
        VarHandle.storeStoreFence();
        this.mFragmentStore = fragmentStore;
        this.mBackStack = new ArrayList();
        FragmentLayoutInflaterFactory fragmentLayoutInflaterFactory = new FragmentLayoutInflaterFactory();
        fragmentLayoutInflaterFactory.mFragmentManager = this;
        VarHandle.storeStoreFence();
        this.mLayoutInflaterFactory = fragmentLayoutInflaterFactory;
        this.mTransitioningOp = null;
        this.mHandlingTransitioningOp = false;
        this.mOnBackPressedCallback = new OnBackPressedCallback() { // from class: androidx.fragment.app.FragmentManager$1
            {
                super(false);
            }

            @Override // androidx.activity.OnBackPressedCallback
            public final void handleOnBackCancelled() {
                boolean zIsLoggingEnabled = FragmentManagerImpl.isLoggingEnabled(3);
                FragmentManagerImpl fragmentManagerImpl = this.this$0;
                if (zIsLoggingEnabled) {
                    Log.d("FragmentManager", "handleOnBackCancelled. PREDICTIVE_BACK = true fragment manager " + fragmentManagerImpl);
                }
                if (FragmentManagerImpl.isLoggingEnabled(3)) {
                    Log.d("FragmentManager", "cancelBackStackTransition for transition " + fragmentManagerImpl.mTransitioningOp);
                }
                BackStackRecord backStackRecord = fragmentManagerImpl.mTransitioningOp;
                if (backStackRecord != null) {
                    backStackRecord.mCommitted = false;
                    backStackRecord.collapseOps();
                    BackStackRecord backStackRecord2 = fragmentManagerImpl.mTransitioningOp;
                    FragmentManager$$ExternalSyntheticLambda5 fragmentManager$$ExternalSyntheticLambda5 = new FragmentManager$$ExternalSyntheticLambda5();
                    fragmentManager$$ExternalSyntheticLambda5.f$0 = fragmentManagerImpl;
                    VarHandle.storeStoreFence();
                    if (backStackRecord2.mCommitRunnables == null) {
                        backStackRecord2.mCommitRunnables = new ArrayList();
                    }
                    backStackRecord2.mCommitRunnables.add(fragmentManager$$ExternalSyntheticLambda5);
                    fragmentManagerImpl.mTransitioningOp.commit();
                    fragmentManagerImpl.mHandlingTransitioningOp = true;
                    fragmentManagerImpl.execPendingActions(true);
                    fragmentManagerImpl.forcePostponedTransactions();
                    fragmentManagerImpl.mHandlingTransitioningOp = false;
                    fragmentManagerImpl.mTransitioningOp = null;
                }
            }

            @Override // androidx.activity.OnBackPressedCallback
            public final void handleOnBackPressed() {
                boolean zIsLoggingEnabled = FragmentManagerImpl.isLoggingEnabled(3);
                FragmentManagerImpl fragmentManagerImpl = this.this$0;
                if (zIsLoggingEnabled) {
                    Log.d("FragmentManager", "handleOnBackPressed. PREDICTIVE_BACK = true fragment manager " + fragmentManagerImpl);
                }
                FragmentManager$1 fragmentManager$1 = fragmentManagerImpl.mOnBackPressedCallback;
                fragmentManagerImpl.mHandlingTransitioningOp = true;
                fragmentManagerImpl.execPendingActions(true);
                int i = 0;
                fragmentManagerImpl.mHandlingTransitioningOp = false;
                if (fragmentManagerImpl.mTransitioningOp == null) {
                    if (fragmentManager$1.isEnabled) {
                        if (FragmentManagerImpl.isLoggingEnabled(3)) {
                            Log.d("FragmentManager", "Calling popBackStackImmediate via onBackPressed callback");
                        }
                        fragmentManagerImpl.popBackStackImmediate$1();
                        return;
                    } else {
                        if (FragmentManagerImpl.isLoggingEnabled(3)) {
                            Log.d("FragmentManager", "Calling onBackPressed via onBackPressed callback");
                        }
                        ((DirectNavigationEventInput) fragmentManagerImpl.mOnBackPressedDispatcher.directInput$delegate.getValue()).dispatchOnBackCompleted();
                        return;
                    }
                }
                if (!fragmentManagerImpl.mBackStackChangeListeners.isEmpty()) {
                    LinkedHashSet linkedHashSet = new LinkedHashSet(FragmentManagerImpl.fragmentsFromRecord(fragmentManagerImpl.mTransitioningOp));
                    ArrayList arrayList = fragmentManagerImpl.mBackStackChangeListeners;
                    int size = arrayList.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        if (obj != null) {
                            throw new ClassCastException();
                        }
                        Iterator it = linkedHashSet.iterator();
                        if (it.hasNext()) {
                            throw null;
                        }
                    }
                }
                ArrayList arrayList2 = fragmentManagerImpl.mTransitioningOp.mOps;
                int size2 = arrayList2.size();
                int i3 = 0;
                while (i3 < size2) {
                    Object obj2 = arrayList2.get(i3);
                    i3++;
                    Fragment fragment = ((FragmentTransaction$Op) obj2).mFragment;
                    if (fragment != null) {
                        fragment.mTransitioning = false;
                    }
                }
                for (DefaultSpecialEffectsController defaultSpecialEffectsController : (HashSet) fragmentManagerImpl.collectChangedControllers(new ArrayList(Collections.singletonList(fragmentManagerImpl.mTransitioningOp)), 0, 1)) {
                    if (FragmentManagerImpl.isLoggingEnabled(3)) {
                        defaultSpecialEffectsController.getClass();
                        Log.d("FragmentManager", "SpecialEffectsController: Completing Back ");
                    }
                    defaultSpecialEffectsController.processStart(defaultSpecialEffectsController.runningOperations);
                    defaultSpecialEffectsController.commitEffects$fragment_release(defaultSpecialEffectsController.runningOperations);
                }
                ArrayList arrayList3 = fragmentManagerImpl.mTransitioningOp.mOps;
                int size3 = arrayList3.size();
                while (i < size3) {
                    Object obj3 = arrayList3.get(i);
                    i++;
                    Fragment fragment2 = ((FragmentTransaction$Op) obj3).mFragment;
                    if (fragment2 != null && fragment2.mContainer == null) {
                        fragmentManagerImpl.createOrGetFragmentStateManager(fragment2).moveToExpectedState();
                    }
                }
                fragmentManagerImpl.mTransitioningOp = null;
                fragmentManagerImpl.updateOnBackPressedCallbackEnabled();
                if (FragmentManagerImpl.isLoggingEnabled(3)) {
                    Log.d("FragmentManager", "Op is being set to null");
                    Log.d("FragmentManager", "OnBackPressedCallback enabled=" + fragmentManager$1.isEnabled + " for  FragmentManager " + fragmentManagerImpl);
                }
            }

            @Override // androidx.activity.OnBackPressedCallback
            public final void handleOnBackProgressed(BackEventCompat backEventCompat) {
                boolean zIsLoggingEnabled = FragmentManagerImpl.isLoggingEnabled(2);
                FragmentManagerImpl fragmentManagerImpl = this.this$0;
                if (zIsLoggingEnabled) {
                    Objects.toString(fragmentManagerImpl);
                }
                if (fragmentManagerImpl.mTransitioningOp != null) {
                    for (DefaultSpecialEffectsController defaultSpecialEffectsController : (HashSet) fragmentManagerImpl.collectChangedControllers(new ArrayList(Collections.singletonList(fragmentManagerImpl.mTransitioningOp)), 0, 1)) {
                        if (FragmentManagerImpl.isLoggingEnabled(2)) {
                            defaultSpecialEffectsController.getClass();
                        }
                        List list = defaultSpecialEffectsController.runningOperations;
                        ArrayList arrayList = new ArrayList();
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            CollectionsKt__MutableCollectionsKt.addAll(((SpecialEffectsController$FragmentStateManagerOperation) it.next()).effects, arrayList);
                        }
                        List list2 = CollectionsKt.toList(CollectionsKt.toSet(arrayList));
                        int size = list2.size();
                        for (int i = 0; i < size; i++) {
                            ((SpecialEffectsController$Effect) list2.get(i)).onProgress(backEventCompat);
                        }
                    }
                    Iterator it2 = fragmentManagerImpl.mBackStackChangeListeners.iterator();
                    if (it2.hasNext()) {
                        throw NotificationCompat$Builder$$ExternalSyntheticOutline0.m(it2);
                    }
                }
            }

            @Override // androidx.activity.OnBackPressedCallback
            public final void handleOnBackStarted(BackEventCompat backEventCompat) {
                boolean zIsLoggingEnabled = FragmentManagerImpl.isLoggingEnabled(3);
                FragmentManagerImpl fragmentManagerImpl = this.this$0;
                if (zIsLoggingEnabled) {
                    Log.d("FragmentManager", "handleOnBackStarted. PREDICTIVE_BACK = true fragment manager " + fragmentManagerImpl);
                }
                fragmentManagerImpl.endAnimatingAwayFragments();
                fragmentManagerImpl.getClass();
                FragmentManager$PrepareBackStackTransitionState fragmentManager$PrepareBackStackTransitionState = new FragmentManager$PrepareBackStackTransitionState();
                fragmentManager$PrepareBackStackTransitionState.this$0 = fragmentManagerImpl;
                VarHandle.storeStoreFence();
                fragmentManagerImpl.enqueueAction(fragmentManager$PrepareBackStackTransitionState, false);
            }
        };
        this.mBackStackIndex = new AtomicInteger();
        this.mBackStackStates = Collections.synchronizedMap(new HashMap());
        this.mResults = Collections.synchronizedMap(new HashMap());
        Collections.synchronizedMap(new HashMap());
        this.mBackStackChangeListeners = new ArrayList();
        FragmentLifecycleCallbacksDispatcher fragmentLifecycleCallbacksDispatcher = new FragmentLifecycleCallbacksDispatcher();
        fragmentLifecycleCallbacksDispatcher.fragmentManager = this;
        fragmentLifecycleCallbacksDispatcher.lifecycleCallbacks = new CopyOnWriteArrayList();
        VarHandle.storeStoreFence();
        this.mLifecycleCallbacksDispatcher = fragmentLifecycleCallbacksDispatcher;
        this.mOnAttachListeners = new CopyOnWriteArrayList();
        FragmentManager$$ExternalSyntheticLambda0 fragmentManager$$ExternalSyntheticLambda0 = new FragmentManager$$ExternalSyntheticLambda0(0);
        fragmentManager$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.mOnConfigurationChangedListener = fragmentManager$$ExternalSyntheticLambda0;
        FragmentManager$$ExternalSyntheticLambda0 fragmentManager$$ExternalSyntheticLambda02 = new FragmentManager$$ExternalSyntheticLambda0(1);
        fragmentManager$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        this.mOnTrimMemoryListener = fragmentManager$$ExternalSyntheticLambda02;
        FragmentManager$$ExternalSyntheticLambda0 fragmentManager$$ExternalSyntheticLambda03 = new FragmentManager$$ExternalSyntheticLambda0(2);
        fragmentManager$$ExternalSyntheticLambda03.f$0 = this;
        VarHandle.storeStoreFence();
        this.mOnMultiWindowModeChangedListener = fragmentManager$$ExternalSyntheticLambda03;
        FragmentManager$$ExternalSyntheticLambda0 fragmentManager$$ExternalSyntheticLambda04 = new FragmentManager$$ExternalSyntheticLambda0(3);
        fragmentManager$$ExternalSyntheticLambda04.f$0 = this;
        VarHandle.storeStoreFence();
        this.mOnPictureInPictureModeChangedListener = fragmentManager$$ExternalSyntheticLambda04;
        FragmentManager$2 fragmentManager$2 = new FragmentManager$2();
        fragmentManager$2.this$0 = this;
        VarHandle.storeStoreFence();
        this.mMenuProvider = fragmentManager$2;
        this.mCurState = -1;
        FragmentManager$3 fragmentManager$3 = new FragmentManager$3();
        fragmentManager$3.this$0 = this;
        VarHandle.storeStoreFence();
        this.mHostFragmentFactory = fragmentManager$3;
        this.mDefaultSpecialEffectsControllerFactory = new FragmentManager$4();
        this.mLaunchedFragments = new ArrayDeque();
        FragmentManager$5 fragmentManager$5 = new FragmentManager$5();
        fragmentManager$5.this$0 = this;
        VarHandle.storeStoreFence();
        this.mExecCommit = fragmentManager$5;
    }

    public static Set fragmentsFromRecord(BackStackRecord backStackRecord) {
        HashSet hashSet = new HashSet();
        for (int i = 0; i < backStackRecord.mOps.size(); i++) {
            Fragment fragment = ((FragmentTransaction$Op) backStackRecord.mOps.get(i)).mFragment;
            if (fragment != null && backStackRecord.mAddToBackStack) {
                hashSet.add(fragment);
            }
        }
        return hashSet;
    }

    public static boolean isLoggingEnabled(int i) {
        return Log.isLoggable("FragmentManager", i);
    }

    public static boolean isMenuAvailable(Fragment fragment) {
        fragment.getClass();
        boolean zIsMenuAvailable = false;
        for (Fragment fragment2 : fragment.mChildFragmentManager.mFragmentStore.getActiveFragments()) {
            if (fragment2 != null) {
                zIsMenuAvailable = isMenuAvailable(fragment2);
            }
            if (zIsMenuAvailable) {
                return true;
            }
        }
        return false;
    }

    public static boolean isParentMenuVisible(Fragment fragment) {
        if (fragment == null) {
            return true;
        }
        if (fragment.mMenuVisible) {
            return fragment.mFragmentManager == null || isParentMenuVisible(fragment.mParentFragment);
        }
        return false;
    }

    public static boolean isPrimaryNavigation(Fragment fragment) {
        if (fragment == null) {
            return true;
        }
        FragmentManagerImpl fragmentManagerImpl = fragment.mFragmentManager;
        return fragment.equals(fragmentManagerImpl.mPrimaryNav) && isPrimaryNavigation(fragmentManagerImpl.mParent);
    }

    public final FragmentStateManager addFragment(Fragment fragment) {
        String str = fragment.mPreviousWho;
        if (str != null) {
            FragmentStrictMode.onFragmentReuse(fragment, str);
        }
        if (isLoggingEnabled(2)) {
            fragment.toString();
        }
        FragmentStateManager fragmentStateManagerCreateOrGetFragmentStateManager = createOrGetFragmentStateManager(fragment);
        fragment.mFragmentManager = this;
        FragmentStore fragmentStore = this.mFragmentStore;
        fragmentStore.makeActive(fragmentStateManagerCreateOrGetFragmentStateManager);
        if (!fragment.mDetached) {
            fragmentStore.addFragment(fragment);
            fragment.mRemoving = false;
            if (fragment.mView == null) {
                fragment.mHiddenChanged = false;
            }
            if (isMenuAvailable(fragment)) {
                this.mNeedMenuInvalidate = true;
            }
        }
        return fragmentStateManagerCreateOrGetFragmentStateManager;
    }

    public final void attachController(FragmentActivity.HostCallbacks hostCallbacks, FragmentContainer fragmentContainer, Fragment fragment) {
        if (this.mHost != null) {
            throw new IllegalStateException("Already attached");
        }
        this.mHost = hostCallbacks;
        this.mContainer = fragmentContainer;
        this.mParent = fragment;
        if (fragment != null) {
            FragmentManager$7 fragmentManager$7 = new FragmentManager$7();
            fragmentManager$7.val$parent = fragment;
            VarHandle.storeStoreFence();
            this.mOnAttachListeners.add(fragmentManager$7);
        } else if (hostCallbacks != null) {
            this.mOnAttachListeners.add(hostCallbacks);
        }
        if (this.mParent != null) {
            updateOnBackPressedCallbackEnabled();
        }
        if (hostCallbacks != null) {
            OnBackPressedDispatcher onBackPressedDispatcher = hostCallbacks.this$0.getOnBackPressedDispatcher();
            this.mOnBackPressedDispatcher = onBackPressedDispatcher;
            onBackPressedDispatcher.addCallback(fragment != null ? fragment : hostCallbacks, this.mOnBackPressedCallback);
        }
        final int i = 0;
        if (fragment != null) {
            FragmentManagerViewModel fragmentManagerViewModel = fragment.mFragmentManager.mNonConfig;
            FragmentManagerViewModel fragmentManagerViewModel2 = (FragmentManagerViewModel) fragmentManagerViewModel.mChildNonConfigs.get(fragment.mWho);
            if (fragmentManagerViewModel2 == null) {
                fragmentManagerViewModel2 = new FragmentManagerViewModel(fragmentManagerViewModel.mStateAutomaticallySaved);
                fragmentManagerViewModel.mChildNonConfigs.put(fragment.mWho, fragmentManagerViewModel2);
            }
            this.mNonConfig = fragmentManagerViewModel2;
        } else if (hostCallbacks != null) {
            this.mNonConfig = (FragmentManagerViewModel) new ViewModelProvider(hostCallbacks.this$0.getViewModelStore(), FragmentManagerViewModel.FACTORY).get(Reflection.getOrCreateKotlinClass(FragmentManagerViewModel.class));
        } else {
            this.mNonConfig = new FragmentManagerViewModel(false);
        }
        FragmentManagerViewModel fragmentManagerViewModel3 = this.mNonConfig;
        final int i2 = 1;
        fragmentManagerViewModel3.mIsStateSaved = this.mStateSaved || this.mStopped;
        this.mFragmentStore.mNonConfig = fragmentManagerViewModel3;
        FragmentActivity.HostCallbacks hostCallbacks2 = this.mHost;
        if (hostCallbacks2 != null && fragment == null) {
            SavedStateRegistry savedStateRegistry = hostCallbacks2.getSavedStateRegistry();
            FragmentManager$$ExternalSyntheticLambda4 fragmentManager$$ExternalSyntheticLambda4 = new FragmentManager$$ExternalSyntheticLambda4();
            fragmentManager$$ExternalSyntheticLambda4.f$0 = this;
            VarHandle.storeStoreFence();
            savedStateRegistry.registerSavedStateProvider("android:support:fragments", fragmentManager$$ExternalSyntheticLambda4);
            Bundle bundleConsumeRestoredStateForKey = savedStateRegistry.consumeRestoredStateForKey("android:support:fragments");
            if (bundleConsumeRestoredStateForKey != null) {
                restoreSaveStateInternal(bundleConsumeRestoredStateForKey);
            }
        }
        FragmentActivity.HostCallbacks hostCallbacks3 = this.mHost;
        if (hostCallbacks3 != null) {
            ComponentActivity$activityResultRegistry$1 componentActivity$activityResultRegistry$1 = hostCallbacks3.this$0.activityResultRegistry;
            String strConcat = "FragmentManager:".concat(fragment != null ? MediaType$$ExternalSyntheticOutline0.m(new StringBuilder(), fragment.mWho, ":") : "");
            String strConcat2 = strConcat.concat("StartActivityForResult");
            ActivityResultContract activityResultContract = new ActivityResultContract() { // from class: androidx.activity.result.contract.ActivityResultContracts$StartActivityForResult
                @Override // androidx.activity.result.contract.ActivityResultContract
                public final Object parseResult(Intent intent, int i3) {
                    switch (i) {
                        case 0:
                            return new ActivityResult(intent, i3);
                        default:
                            if (i3 != -1) {
                                return MapsKt.emptyMap();
                            }
                            if (intent == null) {
                                return MapsKt.emptyMap();
                            }
                            String[] stringArrayExtra = intent.getStringArrayExtra("androidx.activity.result.contract.extra.PERMISSIONS");
                            int[] intArrayExtra = intent.getIntArrayExtra("androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS");
                            if (intArrayExtra == null || stringArrayExtra == null) {
                                return MapsKt.emptyMap();
                            }
                            ArrayList arrayList = new ArrayList(intArrayExtra.length);
                            for (int i4 : intArrayExtra) {
                                arrayList.add(Boolean.valueOf(i4 == 0));
                            }
                            return MapsKt.toMap(CollectionsKt.zip(ArraysKt.filterNotNull(stringArrayExtra), arrayList));
                    }
                }
            };
            FragmentManager$8 fragmentManager$8 = new FragmentManager$8(i);
            fragmentManager$8.this$0 = this;
            VarHandle.storeStoreFence();
            this.mStartActivityForResult = componentActivity$activityResultRegistry$1.register(strConcat2, activityResultContract, fragmentManager$8);
            String strConcat3 = strConcat.concat("StartIntentSenderForResult");
            FragmentManager$FragmentIntentSenderContract fragmentManager$FragmentIntentSenderContract = new FragmentManager$FragmentIntentSenderContract();
            FragmentManager$8 fragmentManager$82 = new FragmentManager$8(2);
            fragmentManager$82.this$0 = this;
            VarHandle.storeStoreFence();
            this.mStartIntentSenderForResult = componentActivity$activityResultRegistry$1.register(strConcat3, fragmentManager$FragmentIntentSenderContract, fragmentManager$82);
            String strConcat4 = strConcat.concat("RequestPermissions");
            ActivityResultContract activityResultContract2 = new ActivityResultContract() { // from class: androidx.activity.result.contract.ActivityResultContracts$StartActivityForResult
                @Override // androidx.activity.result.contract.ActivityResultContract
                public final Object parseResult(Intent intent, int i3) {
                    switch (i2) {
                        case 0:
                            return new ActivityResult(intent, i3);
                        default:
                            if (i3 != -1) {
                                return MapsKt.emptyMap();
                            }
                            if (intent == null) {
                                return MapsKt.emptyMap();
                            }
                            String[] stringArrayExtra = intent.getStringArrayExtra("androidx.activity.result.contract.extra.PERMISSIONS");
                            int[] intArrayExtra = intent.getIntArrayExtra("androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS");
                            if (intArrayExtra == null || stringArrayExtra == null) {
                                return MapsKt.emptyMap();
                            }
                            ArrayList arrayList = new ArrayList(intArrayExtra.length);
                            for (int i4 : intArrayExtra) {
                                arrayList.add(Boolean.valueOf(i4 == 0));
                            }
                            return MapsKt.toMap(CollectionsKt.zip(ArraysKt.filterNotNull(stringArrayExtra), arrayList));
                    }
                }
            };
            FragmentManager$8 fragmentManager$83 = new FragmentManager$8(i2);
            fragmentManager$83.this$0 = this;
            VarHandle.storeStoreFence();
            this.mRequestPermissions = componentActivity$activityResultRegistry$1.register(strConcat4, activityResultContract2, fragmentManager$83);
        }
        FragmentActivity.HostCallbacks hostCallbacks4 = this.mHost;
        if (hostCallbacks4 != null) {
            hostCallbacks4.this$0.addOnConfigurationChangedListener(this.mOnConfigurationChangedListener);
        }
        FragmentActivity.HostCallbacks hostCallbacks5 = this.mHost;
        if (hostCallbacks5 != null) {
            hostCallbacks5.this$0.onTrimMemoryListeners.add(this.mOnTrimMemoryListener);
        }
        FragmentActivity.HostCallbacks hostCallbacks6 = this.mHost;
        if (hostCallbacks6 != null) {
            hostCallbacks6.this$0.onMultiWindowModeChangedListeners.add(this.mOnMultiWindowModeChangedListener);
        }
        FragmentActivity.HostCallbacks hostCallbacks7 = this.mHost;
        if (hostCallbacks7 != null) {
            hostCallbacks7.this$0.onPictureInPictureModeChangedListeners.add(this.mOnPictureInPictureModeChangedListener);
        }
        FragmentActivity.HostCallbacks hostCallbacks8 = this.mHost;
        if (hostCallbacks8 == null || fragment != null) {
            return;
        }
        MenuHostHelper menuHostHelper = hostCallbacks8.this$0.menuHostHelper;
        menuHostHelper.mMenuProviders.add(this.mMenuProvider);
        menuHostHelper.mOnInvalidateMenuCallback.run();
    }

    public final void attachFragment(Fragment fragment) {
        if (isLoggingEnabled(2)) {
            Objects.toString(fragment);
        }
        if (fragment.mDetached) {
            fragment.mDetached = false;
            if (fragment.mAdded) {
                return;
            }
            this.mFragmentStore.addFragment(fragment);
            if (isLoggingEnabled(2)) {
                fragment.toString();
            }
            if (isMenuAvailable(fragment)) {
                this.mNeedMenuInvalidate = true;
            }
        }
    }

    public final void cleanupExec() {
        this.mExecutingActions = false;
        this.mTmpIsPop.clear();
        this.mTmpRecords.clear();
    }

    public final Set collectAllSpecialEffectsController() {
        DefaultSpecialEffectsController defaultSpecialEffectsController;
        HashSet hashSet = new HashSet();
        Iterator it = this.mFragmentStore.getActiveFragmentStateManagers().iterator();
        while (it.hasNext()) {
            ViewGroup viewGroup = ((FragmentStateManager) it.next()).mFragment.mContainer;
            if (viewGroup != null) {
                FragmentManager$4 specialEffectsControllerFactory = getSpecialEffectsControllerFactory();
                Object tag = viewGroup.getTag(R.id.special_effects_controller_view_tag);
                if (tag instanceof DefaultSpecialEffectsController) {
                    defaultSpecialEffectsController = (DefaultSpecialEffectsController) tag;
                } else {
                    specialEffectsControllerFactory.getClass();
                    defaultSpecialEffectsController = new DefaultSpecialEffectsController();
                    defaultSpecialEffectsController.container = viewGroup;
                    defaultSpecialEffectsController.pendingOperations = new ArrayList();
                    defaultSpecialEffectsController.runningOperations = new ArrayList();
                    VarHandle.storeStoreFence();
                    viewGroup.setTag(R.id.special_effects_controller_view_tag, defaultSpecialEffectsController);
                }
                hashSet.add(defaultSpecialEffectsController);
            }
        }
        return hashSet;
    }

    public final Set collectChangedControllers(ArrayList arrayList, int i, int i2) {
        ViewGroup viewGroup;
        DefaultSpecialEffectsController defaultSpecialEffectsController;
        HashSet hashSet = new HashSet();
        while (i < i2) {
            ArrayList arrayList2 = ((BackStackRecord) arrayList.get(i)).mOps;
            int size = arrayList2.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList2.get(i3);
                i3++;
                Fragment fragment = ((FragmentTransaction$Op) obj).mFragment;
                if (fragment != null && (viewGroup = fragment.mContainer) != null) {
                    FragmentManager$4 specialEffectsControllerFactory = getSpecialEffectsControllerFactory();
                    Object tag = viewGroup.getTag(R.id.special_effects_controller_view_tag);
                    if (tag instanceof DefaultSpecialEffectsController) {
                        defaultSpecialEffectsController = (DefaultSpecialEffectsController) tag;
                    } else {
                        specialEffectsControllerFactory.getClass();
                        defaultSpecialEffectsController = new DefaultSpecialEffectsController();
                        defaultSpecialEffectsController.container = viewGroup;
                        defaultSpecialEffectsController.pendingOperations = new ArrayList();
                        defaultSpecialEffectsController.runningOperations = new ArrayList();
                        VarHandle.storeStoreFence();
                        viewGroup.setTag(R.id.special_effects_controller_view_tag, defaultSpecialEffectsController);
                    }
                    hashSet.add(defaultSpecialEffectsController);
                }
            }
            i++;
        }
        return hashSet;
    }

    public final FragmentStateManager createOrGetFragmentStateManager(Fragment fragment) {
        String str = fragment.mWho;
        FragmentStore fragmentStore = this.mFragmentStore;
        FragmentStateManager fragmentStateManager = (FragmentStateManager) fragmentStore.mActive.get(str);
        if (fragmentStateManager != null) {
            return fragmentStateManager;
        }
        FragmentStateManager fragmentStateManager2 = new FragmentStateManager(this.mLifecycleCallbacksDispatcher, fragmentStore, fragment);
        fragmentStateManager2.restoreState(this.mHost.context.getClassLoader());
        fragmentStateManager2.mFragmentManagerState = this.mCurState;
        return fragmentStateManager2;
    }

    public final void detachFragment(Fragment fragment) {
        if (isLoggingEnabled(2)) {
            Objects.toString(fragment);
        }
        if (fragment.mDetached) {
            return;
        }
        fragment.mDetached = true;
        if (fragment.mAdded) {
            if (isLoggingEnabled(2)) {
                fragment.toString();
            }
            FragmentStore fragmentStore = this.mFragmentStore;
            synchronized (fragmentStore.mAdded) {
                fragmentStore.mAdded.remove(fragment);
            }
            fragment.mAdded = false;
            if (isMenuAvailable(fragment)) {
                this.mNeedMenuInvalidate = true;
            }
            setVisibleRemovingFragment(fragment);
        }
    }

    public final void dispatchConfigurationChanged(boolean z) {
        if (z && this.mHost != null) {
            throwException(new IllegalStateException("Do not call dispatchConfigurationChanged() on host. Host implements OnConfigurationChangedProvider and automatically dispatches configuration changes to fragments."));
            throw null;
        }
        for (Fragment fragment : this.mFragmentStore.getFragments()) {
            if (fragment != null) {
                fragment.mCalled = true;
                if (z) {
                    fragment.mChildFragmentManager.dispatchConfigurationChanged(true);
                }
            }
        }
    }

    public final boolean dispatchContextItemSelected() {
        if (this.mCurState < 1) {
            return false;
        }
        for (Fragment fragment : this.mFragmentStore.getFragments()) {
            if (fragment != null) {
                if (!fragment.mHidden ? fragment.mChildFragmentManager.dispatchContextItemSelected() : false) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean dispatchCreateOptionsMenu() {
        if (this.mCurState < 1) {
            return false;
        }
        ArrayList arrayList = null;
        boolean z = false;
        for (Fragment fragment : this.mFragmentStore.getFragments()) {
            if (fragment != null && isParentMenuVisible(fragment)) {
                if (!fragment.mHidden ? fragment.mChildFragmentManager.dispatchCreateOptionsMenu() : false) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(fragment);
                    z = true;
                }
            }
        }
        if (this.mCreatedMenus != null) {
            for (int i = 0; i < this.mCreatedMenus.size(); i++) {
                Fragment fragment2 = (Fragment) this.mCreatedMenus.get(i);
                if (arrayList == null || !arrayList.contains(fragment2)) {
                    fragment2.getClass();
                }
            }
        }
        this.mCreatedMenus = arrayList;
        return z;
    }

    public final void dispatchDestroy() {
        boolean zIsChangingConfigurations = true;
        this.mDestroyed = true;
        execPendingActions(true);
        endAnimatingAwayFragments();
        FragmentActivity.HostCallbacks hostCallbacks = this.mHost;
        FragmentStore fragmentStore = this.mFragmentStore;
        if (hostCallbacks != null) {
            zIsChangingConfigurations = fragmentStore.mNonConfig.mHasBeenCleared;
        } else {
            FragmentActivity fragmentActivity = hostCallbacks.context;
            if (fragmentActivity != null) {
                zIsChangingConfigurations = true ^ fragmentActivity.isChangingConfigurations();
            }
        }
        if (zIsChangingConfigurations) {
            Iterator it = this.mBackStackStates.values().iterator();
            while (it.hasNext()) {
                Iterator it2 = ((BackStackState) it.next()).mFragments.iterator();
                while (it2.hasNext()) {
                    fragmentStore.mNonConfig.clearNonConfigState((String) it2.next(), false);
                }
            }
        }
        dispatchStateChange(-1);
        FragmentActivity.HostCallbacks hostCallbacks2 = this.mHost;
        if (hostCallbacks2 != null) {
            hostCallbacks2.this$0.onTrimMemoryListeners.remove(this.mOnTrimMemoryListener);
        }
        FragmentActivity.HostCallbacks hostCallbacks3 = this.mHost;
        if (hostCallbacks3 != null) {
            hostCallbacks3.this$0.onConfigurationChangedListeners.remove(this.mOnConfigurationChangedListener);
        }
        FragmentActivity.HostCallbacks hostCallbacks4 = this.mHost;
        if (hostCallbacks4 != null) {
            hostCallbacks4.this$0.onMultiWindowModeChangedListeners.remove(this.mOnMultiWindowModeChangedListener);
        }
        FragmentActivity.HostCallbacks hostCallbacks5 = this.mHost;
        if (hostCallbacks5 != null) {
            hostCallbacks5.this$0.onPictureInPictureModeChangedListeners.remove(this.mOnPictureInPictureModeChangedListener);
        }
        FragmentActivity.HostCallbacks hostCallbacks6 = this.mHost;
        if (hostCallbacks6 != null && this.mParent == null) {
            MenuHostHelper menuHostHelper = hostCallbacks6.this$0.menuHostHelper;
            CopyOnWriteArrayList copyOnWriteArrayList = menuHostHelper.mMenuProviders;
            FragmentManager$2 fragmentManager$2 = this.mMenuProvider;
            copyOnWriteArrayList.remove(fragmentManager$2);
            if (menuHostHelper.mProviderToLifecycleContainers.remove(fragmentManager$2) != null) {
                throw new ClassCastException();
            }
            menuHostHelper.mOnInvalidateMenuCallback.run();
        }
        this.mHost = null;
        this.mContainer = null;
        this.mParent = null;
        if (this.mOnBackPressedDispatcher != null) {
            remove();
            this.mOnBackPressedDispatcher = null;
        }
        ActivityResultRegistry$register$3 activityResultRegistry$register$3 = this.mStartActivityForResult;
        if (activityResultRegistry$register$3 != null) {
            activityResultRegistry$register$3.unregister();
            this.mStartIntentSenderForResult.unregister();
            this.mRequestPermissions.unregister();
        }
    }

    public final void dispatchLowMemory(boolean z) {
        if (z && this.mHost != null) {
            throwException(new IllegalStateException("Do not call dispatchLowMemory() on host. Host implements OnTrimMemoryProvider and automatically dispatches low memory callbacks to fragments."));
            throw null;
        }
        for (Fragment fragment : this.mFragmentStore.getFragments()) {
            if (fragment != null) {
                fragment.mCalled = true;
                if (z) {
                    fragment.mChildFragmentManager.dispatchLowMemory(true);
                }
            }
        }
    }

    public final void dispatchMultiWindowModeChanged(boolean z) {
        if (z && this.mHost != null) {
            throwException(new IllegalStateException("Do not call dispatchMultiWindowModeChanged() on host. Host implements OnMultiWindowModeChangedProvider and automatically dispatches multi-window mode changes to fragments."));
            throw null;
        }
        for (Fragment fragment : this.mFragmentStore.getFragments()) {
            if (fragment != null && z) {
                fragment.mChildFragmentManager.dispatchMultiWindowModeChanged(true);
            }
        }
    }

    public final void dispatchOnHiddenChanged() {
        for (Fragment fragment : this.mFragmentStore.getActiveFragments()) {
            if (fragment != null) {
                fragment.isHidden();
                fragment.mChildFragmentManager.dispatchOnHiddenChanged();
            }
        }
    }

    public final boolean dispatchOptionsItemSelected() {
        if (this.mCurState >= 1) {
            for (Fragment fragment : this.mFragmentStore.getFragments()) {
                if (fragment != null) {
                    if (!fragment.mHidden ? fragment.mChildFragmentManager.dispatchOptionsItemSelected() : false) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final void dispatchOptionsMenuClosed() {
        if (this.mCurState < 1) {
            return;
        }
        for (Fragment fragment : this.mFragmentStore.getFragments()) {
            if (fragment != null && !fragment.mHidden) {
                fragment.mChildFragmentManager.dispatchOptionsMenuClosed();
            }
        }
    }

    public final void dispatchParentPrimaryNavigationFragmentChanged(Fragment fragment) {
        if (fragment != null) {
            if (fragment.equals(this.mFragmentStore.findActiveFragment(fragment.mWho))) {
                fragment.mFragmentManager.getClass();
                boolean zIsPrimaryNavigation = isPrimaryNavigation(fragment);
                Boolean bool = fragment.mIsPrimaryNavigationFragment;
                if (bool == null || bool.booleanValue() != zIsPrimaryNavigation) {
                    fragment.mIsPrimaryNavigationFragment = Boolean.valueOf(zIsPrimaryNavigation);
                    FragmentManagerImpl fragmentManagerImpl = fragment.mChildFragmentManager;
                    fragmentManagerImpl.updateOnBackPressedCallbackEnabled();
                    fragmentManagerImpl.dispatchParentPrimaryNavigationFragmentChanged(fragmentManagerImpl.mPrimaryNav);
                }
            }
        }
    }

    public final void dispatchPictureInPictureModeChanged(boolean z) {
        if (z && this.mHost != null) {
            throwException(new IllegalStateException("Do not call dispatchPictureInPictureModeChanged() on host. Host implements OnPictureInPictureModeChangedProvider and automatically dispatches picture-in-picture mode changes to fragments."));
            throw null;
        }
        for (Fragment fragment : this.mFragmentStore.getFragments()) {
            if (fragment != null && z) {
                fragment.mChildFragmentManager.dispatchPictureInPictureModeChanged(true);
            }
        }
    }

    public final boolean dispatchPrepareOptionsMenu() {
        if (this.mCurState < 1) {
            return false;
        }
        boolean z = false;
        for (Fragment fragment : this.mFragmentStore.getFragments()) {
            if (fragment != null && isParentMenuVisible(fragment)) {
                if (!fragment.mHidden ? fragment.mChildFragmentManager.dispatchPrepareOptionsMenu() : false) {
                    z = true;
                }
            }
        }
        return z;
    }

    public final void dispatchStateChange(int i) {
        try {
            this.mExecutingActions = true;
            for (FragmentStateManager fragmentStateManager : this.mFragmentStore.mActive.values()) {
                if (fragmentStateManager != null) {
                    fragmentStateManager.mFragmentManagerState = i;
                }
            }
            moveToState(i, false);
            Iterator it = ((HashSet) collectAllSpecialEffectsController()).iterator();
            while (it.hasNext()) {
                ((DefaultSpecialEffectsController) it.next()).forceCompleteAllOperations();
            }
            this.mExecutingActions = false;
            execPendingActions(true);
        } catch (Throwable th) {
            this.mExecutingActions = false;
            throw th;
        }
    }

    public final void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        int size;
        String strM = TextUndoManager$$ExternalSyntheticOutline0.m(str, "    ");
        FragmentStore fragmentStore = this.mFragmentStore;
        fragmentStore.getClass();
        String str2 = str + "    ";
        if (!fragmentStore.mActive.isEmpty()) {
            printWriter.print(str);
            printWriter.println("Active Fragments:");
            for (FragmentStateManager fragmentStateManager : fragmentStore.mActive.values()) {
                printWriter.print(str);
                if (fragmentStateManager != null) {
                    Fragment fragment = fragmentStateManager.mFragment;
                    printWriter.println(fragment);
                    fragment.getClass();
                    printWriter.print(str2);
                    printWriter.print("mFragmentId=#");
                    printWriter.print(Integer.toHexString(fragment.mFragmentId));
                    printWriter.print(" mContainerId=#");
                    printWriter.print(Integer.toHexString(fragment.mContainerId));
                    printWriter.print(" mTag=");
                    printWriter.println(fragment.mTag);
                    printWriter.print(str2);
                    printWriter.print("mState=");
                    printWriter.print(fragment.mState);
                    printWriter.print(" mWho=");
                    printWriter.print(fragment.mWho);
                    printWriter.print(" mBackStackNesting=");
                    printWriter.println(fragment.mBackStackNesting);
                    printWriter.print(str2);
                    printWriter.print("mAdded=");
                    printWriter.print(fragment.mAdded);
                    printWriter.print(" mRemoving=");
                    printWriter.print(fragment.mRemoving);
                    printWriter.print(" mFromLayout=");
                    printWriter.print(fragment.mFromLayout);
                    printWriter.print(" mInLayout=");
                    printWriter.println(fragment.mInLayout);
                    printWriter.print(str2);
                    printWriter.print("mHidden=");
                    printWriter.print(fragment.mHidden);
                    printWriter.print(" mDetached=");
                    printWriter.print(fragment.mDetached);
                    printWriter.print(" mMenuVisible=");
                    printWriter.print(fragment.mMenuVisible);
                    printWriter.print(" mHasMenu=");
                    printWriter.println(false);
                    printWriter.print(str2);
                    printWriter.print("mRetainInstance=");
                    printWriter.print(fragment.mRetainInstance);
                    printWriter.print(" mUserVisibleHint=");
                    printWriter.println(fragment.mUserVisibleHint);
                    if (fragment.mFragmentManager != null) {
                        printWriter.print(str2);
                        printWriter.print("mFragmentManager=");
                        printWriter.println(fragment.mFragmentManager);
                    }
                    if (fragment.mHost != null) {
                        printWriter.print(str2);
                        printWriter.print("mHost=");
                        printWriter.println(fragment.mHost);
                    }
                    if (fragment.mParentFragment != null) {
                        printWriter.print(str2);
                        printWriter.print("mParentFragment=");
                        printWriter.println(fragment.mParentFragment);
                    }
                    if (fragment.mArguments != null) {
                        printWriter.print(str2);
                        printWriter.print("mArguments=");
                        printWriter.println(fragment.mArguments);
                    }
                    if (fragment.mSavedFragmentState != null) {
                        printWriter.print(str2);
                        printWriter.print("mSavedFragmentState=");
                        printWriter.println(fragment.mSavedFragmentState);
                    }
                    if (fragment.mSavedViewState != null) {
                        printWriter.print(str2);
                        printWriter.print("mSavedViewState=");
                        printWriter.println(fragment.mSavedViewState);
                    }
                    if (fragment.mSavedViewRegistryState != null) {
                        printWriter.print(str2);
                        printWriter.print("mSavedViewRegistryState=");
                        printWriter.println(fragment.mSavedViewRegistryState);
                    }
                    Object targetFragment = fragment.getTargetFragment(false);
                    if (targetFragment != null) {
                        printWriter.print(str2);
                        printWriter.print("mTarget=");
                        printWriter.print(targetFragment);
                        printWriter.print(" mTargetRequestCode=");
                        printWriter.println(fragment.mTargetRequestCode);
                    }
                    printWriter.print(str2);
                    printWriter.print("mPopDirection=");
                    Fragment.AnimationInfo animationInfo = fragment.mAnimationInfo;
                    printWriter.println(animationInfo == null ? false : animationInfo.mIsPop);
                    Fragment.AnimationInfo animationInfo2 = fragment.mAnimationInfo;
                    if ((animationInfo2 == null ? 0 : animationInfo2.mEnterAnim) != 0) {
                        printWriter.print(str2);
                        printWriter.print("getEnterAnim=");
                        Fragment.AnimationInfo animationInfo3 = fragment.mAnimationInfo;
                        printWriter.println(animationInfo3 == null ? 0 : animationInfo3.mEnterAnim);
                    }
                    Fragment.AnimationInfo animationInfo4 = fragment.mAnimationInfo;
                    if ((animationInfo4 == null ? 0 : animationInfo4.mExitAnim) != 0) {
                        printWriter.print(str2);
                        printWriter.print("getExitAnim=");
                        Fragment.AnimationInfo animationInfo5 = fragment.mAnimationInfo;
                        printWriter.println(animationInfo5 == null ? 0 : animationInfo5.mExitAnim);
                    }
                    Fragment.AnimationInfo animationInfo6 = fragment.mAnimationInfo;
                    if ((animationInfo6 == null ? 0 : animationInfo6.mPopEnterAnim) != 0) {
                        printWriter.print(str2);
                        printWriter.print("getPopEnterAnim=");
                        Fragment.AnimationInfo animationInfo7 = fragment.mAnimationInfo;
                        printWriter.println(animationInfo7 == null ? 0 : animationInfo7.mPopEnterAnim);
                    }
                    Fragment.AnimationInfo animationInfo8 = fragment.mAnimationInfo;
                    if ((animationInfo8 == null ? 0 : animationInfo8.mPopExitAnim) != 0) {
                        printWriter.print(str2);
                        printWriter.print("getPopExitAnim=");
                        Fragment.AnimationInfo animationInfo9 = fragment.mAnimationInfo;
                        printWriter.println(animationInfo9 == null ? 0 : animationInfo9.mPopExitAnim);
                    }
                    if (fragment.mContainer != null) {
                        printWriter.print(str2);
                        printWriter.print("mContainer=");
                        printWriter.println(fragment.mContainer);
                    }
                    if (fragment.mView != null) {
                        printWriter.print(str2);
                        printWriter.print("mView=");
                        printWriter.println(fragment.mView);
                    }
                    if (fragment.getContext() != null) {
                        LoaderManagerImpl.getInstance(fragment).dump(str2, printWriter);
                    }
                    printWriter.print(str2);
                    printWriter.println("Child " + fragment.mChildFragmentManager + ":");
                    fragment.mChildFragmentManager.dump(str2.concat("  "), fileDescriptor, printWriter, strArr);
                } else {
                    printWriter.println("null");
                }
            }
        }
        int size2 = fragmentStore.mAdded.size();
        if (size2 > 0) {
            printWriter.print(str);
            printWriter.println("Added Fragments:");
            for (int i = 0; i < size2; i++) {
                Fragment fragment2 = (Fragment) fragmentStore.mAdded.get(i);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i);
                printWriter.print(": ");
                printWriter.println(fragment2.toString());
            }
        }
        ArrayList arrayList = this.mCreatedMenus;
        if (arrayList != null && (size = arrayList.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Fragments Created Menus:");
            for (int i2 = 0; i2 < size; i2++) {
                Fragment fragment3 = (Fragment) this.mCreatedMenus.get(i2);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i2);
                printWriter.print(": ");
                printWriter.println(fragment3.toString());
            }
        }
        int size3 = this.mBackStack.size();
        if (size3 > 0) {
            printWriter.print(str);
            printWriter.println("Back Stack:");
            for (int i3 = 0; i3 < size3; i3++) {
                BackStackRecord backStackRecord = (BackStackRecord) this.mBackStack.get(i3);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i3);
                printWriter.print(": ");
                printWriter.println(backStackRecord.toString());
                backStackRecord.dump(printWriter, strM, true);
            }
        }
        printWriter.print(str);
        printWriter.println("Back Stack Index: " + this.mBackStackIndex.get());
        synchronized (this.mPendingActions) {
            try {
                int size4 = this.mPendingActions.size();
                if (size4 > 0) {
                    printWriter.print(str);
                    printWriter.println("Pending Actions:");
                    for (int i4 = 0; i4 < size4; i4++) {
                        Object obj = (FragmentManager$OpGenerator) this.mPendingActions.get(i4);
                        printWriter.print(str);
                        printWriter.print("  #");
                        printWriter.print(i4);
                        printWriter.print(": ");
                        printWriter.println(obj);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        printWriter.print(str);
        printWriter.println("FragmentManager misc state:");
        printWriter.print(str);
        printWriter.print("  mHost=");
        printWriter.println(this.mHost);
        printWriter.print(str);
        printWriter.print("  mContainer=");
        printWriter.println(this.mContainer);
        if (this.mParent != null) {
            printWriter.print(str);
            printWriter.print("  mParent=");
            printWriter.println(this.mParent);
        }
        printWriter.print(str);
        printWriter.print("  mCurState=");
        printWriter.print(this.mCurState);
        printWriter.print(" mStateSaved=");
        printWriter.print(this.mStateSaved);
        printWriter.print(" mStopped=");
        printWriter.print(this.mStopped);
        printWriter.print(" mDestroyed=");
        printWriter.println(this.mDestroyed);
        if (this.mNeedMenuInvalidate) {
            printWriter.print(str);
            printWriter.print("  mNeedMenuInvalidate=");
            printWriter.println(this.mNeedMenuInvalidate);
        }
    }

    public final void endAnimatingAwayFragments() {
        Iterator it = ((HashSet) collectAllSpecialEffectsController()).iterator();
        while (it.hasNext()) {
            ((DefaultSpecialEffectsController) it.next()).forceCompleteAllOperations();
        }
    }

    public final void enqueueAction(FragmentManager$OpGenerator fragmentManager$OpGenerator, boolean z) {
        if (!z) {
            if (this.mHost == null) {
                if (!this.mDestroyed) {
                    throw new IllegalStateException("FragmentManager has not been attached to a host.");
                }
                throw new IllegalStateException("FragmentManager has been destroyed");
            }
            if (this.mStateSaved || this.mStopped) {
                throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
            }
        }
        synchronized (this.mPendingActions) {
            try {
                if (this.mHost == null) {
                    if (!z) {
                        throw new IllegalStateException("Activity has been destroyed");
                    }
                } else {
                    this.mPendingActions.add(fragmentManager$OpGenerator);
                    scheduleCommit();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void ensureExecReady(boolean z) {
        if (this.mExecutingActions) {
            throw new IllegalStateException("FragmentManager is already executing transactions");
        }
        if (this.mHost == null) {
            if (!this.mDestroyed) {
                throw new IllegalStateException("FragmentManager has not been attached to a host.");
            }
            throw new IllegalStateException("FragmentManager has been destroyed");
        }
        if (Looper.myLooper() != this.mHost.handler.getLooper()) {
            throw new IllegalStateException("Must be called from main thread of fragment host");
        }
        if (!z && (this.mStateSaved || this.mStopped)) {
            throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
        }
        if (this.mTmpRecords == null) {
            this.mTmpRecords = new ArrayList();
            this.mTmpIsPop = new ArrayList();
        }
    }

    public final boolean execPendingActions(boolean z) {
        boolean zGenerateOps;
        BackStackRecord backStackRecord;
        ensureExecReady(z);
        if (!this.mHandlingTransitioningOp && (backStackRecord = this.mTransitioningOp) != null) {
            backStackRecord.mCommitted = false;
            backStackRecord.collapseOps();
            if (isLoggingEnabled(3)) {
                Log.d("FragmentManager", "Reversing mTransitioningOp " + this.mTransitioningOp + " as part of execPendingActions for actions " + this.mPendingActions);
            }
            this.mTransitioningOp.commitInternal(false, false);
            this.mPendingActions.add(0, this.mTransitioningOp);
            ArrayList arrayList = this.mTransitioningOp.mOps;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                Fragment fragment = ((FragmentTransaction$Op) obj).mFragment;
                if (fragment != null) {
                    fragment.mTransitioning = false;
                }
            }
            this.mTransitioningOp = null;
        }
        boolean z2 = false;
        while (true) {
            ArrayList arrayList2 = this.mTmpRecords;
            ArrayList arrayList3 = this.mTmpIsPop;
            synchronized (this.mPendingActions) {
                if (this.mPendingActions.isEmpty()) {
                    zGenerateOps = false;
                } else {
                    try {
                        int size2 = this.mPendingActions.size();
                        zGenerateOps = false;
                        for (int i2 = 0; i2 < size2; i2++) {
                            zGenerateOps |= ((FragmentManager$OpGenerator) this.mPendingActions.get(i2)).generateOps(arrayList2, arrayList3);
                        }
                    } finally {
                    }
                }
            }
            if (!zGenerateOps) {
                break;
            }
            z2 = true;
            this.mExecutingActions = true;
            try {
                removeRedundantOperationsAndExecute(this.mTmpRecords, this.mTmpIsPop);
            } finally {
                cleanupExec();
            }
        }
        updateOnBackPressedCallbackEnabled();
        if (this.mHavePendingDeferredStart) {
            this.mHavePendingDeferredStart = false;
            startPendingDeferredFragments();
        }
        this.mFragmentStore.mActive.values().removeAll(Collections.singleton(null));
        return z2;
    }

    /* JADX WARN: Removed duplicated region for block: B:111:0x0245 A[PHI: r14
  0x0245: PHI (r14v23 int) = (r14v22 int), (r14v24 int) binds: [B:104:0x0235, B:109:0x0241] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0196  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void executeOpsTogether(java.util.ArrayList r26, java.util.ArrayList r27, int r28, int r29) {
        /*
            Method dump skipped, instruction units count: 1548
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.FragmentManagerImpl.executeOpsTogether(java.util.ArrayList, java.util.ArrayList, int, int):void");
    }

    public final Fragment findFragmentById(int i) {
        FragmentStore fragmentStore = this.mFragmentStore;
        for (int size = fragmentStore.mAdded.size() - 1; size >= 0; size--) {
            Fragment fragment = (Fragment) fragmentStore.mAdded.get(size);
            if (fragment != null && fragment.mFragmentId == i) {
                return fragment;
            }
        }
        for (FragmentStateManager fragmentStateManager : fragmentStore.mActive.values()) {
            if (fragmentStateManager != null) {
                Fragment fragment2 = fragmentStateManager.mFragment;
                if (fragment2.mFragmentId == i) {
                    return fragment2;
                }
            }
        }
        return null;
    }

    public final Fragment findFragmentByTag(String str) {
        FragmentStore fragmentStore = this.mFragmentStore;
        for (int size = fragmentStore.mAdded.size() - 1; size >= 0; size--) {
            Fragment fragment = (Fragment) fragmentStore.mAdded.get(size);
            if (fragment != null && str.equals(fragment.mTag)) {
                return fragment;
            }
        }
        for (FragmentStateManager fragmentStateManager : fragmentStore.mActive.values()) {
            if (fragmentStateManager != null) {
                Fragment fragment2 = fragmentStateManager.mFragment;
                if (str.equals(fragment2.mTag)) {
                    return fragment2;
                }
            }
        }
        return null;
    }

    public final void forcePostponedTransactions() {
        for (DefaultSpecialEffectsController defaultSpecialEffectsController : (HashSet) collectAllSpecialEffectsController()) {
            if (defaultSpecialEffectsController.isContainerPostponed) {
                defaultSpecialEffectsController.isContainerPostponed = false;
                defaultSpecialEffectsController.executePendingOperations();
            }
        }
    }

    public final int getBackStackEntryCount() {
        return this.mBackStack.size() + (this.mTransitioningOp != null ? 1 : 0);
    }

    public final ViewGroup getFragmentContainer(Fragment fragment) {
        ViewGroup viewGroup = fragment.mContainer;
        if (viewGroup != null) {
            return viewGroup;
        }
        if (fragment.mContainerId <= 0 || !this.mContainer.onHasView()) {
            return null;
        }
        View viewOnFindViewById = this.mContainer.onFindViewById(fragment.mContainerId);
        if (viewOnFindViewById instanceof ViewGroup) {
            return (ViewGroup) viewOnFindViewById;
        }
        return null;
    }

    public final FragmentManager$3 getFragmentFactory() {
        Fragment fragment = this.mParent;
        return fragment != null ? fragment.mFragmentManager.getFragmentFactory() : this.mHostFragmentFactory;
    }

    public final FragmentManager$4 getSpecialEffectsControllerFactory() {
        Fragment fragment = this.mParent;
        return fragment != null ? fragment.mFragmentManager.getSpecialEffectsControllerFactory() : this.mDefaultSpecialEffectsControllerFactory;
    }

    public final boolean isParentAdded() {
        Fragment fragment = this.mParent;
        if (fragment == null) {
            return true;
        }
        return fragment.mHost != null && fragment.mAdded && fragment.getParentFragmentManager().isParentAdded();
    }

    public final void moveToState(int i, boolean z) {
        FragmentActivity.HostCallbacks hostCallbacks;
        if (this.mHost == null && i != -1) {
            throw new IllegalStateException("No activity");
        }
        if (z || i != this.mCurState) {
            this.mCurState = i;
            FragmentStore fragmentStore = this.mFragmentStore;
            ArrayList arrayList = fragmentStore.mAdded;
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                FragmentStateManager fragmentStateManager = (FragmentStateManager) fragmentStore.mActive.get(((Fragment) obj).mWho);
                if (fragmentStateManager != null) {
                    fragmentStateManager.moveToExpectedState();
                }
            }
            for (FragmentStateManager fragmentStateManager2 : fragmentStore.mActive.values()) {
                if (fragmentStateManager2 != null) {
                    fragmentStateManager2.moveToExpectedState();
                    Fragment fragment = fragmentStateManager2.mFragment;
                    if (fragment.mRemoving && !fragment.isInBackStack()) {
                        fragmentStore.makeInactive(fragmentStateManager2);
                    }
                }
            }
            startPendingDeferredFragments();
            if (this.mNeedMenuInvalidate && (hostCallbacks = this.mHost) != null && this.mCurState == 7) {
                hostCallbacks.this$0.invalidateOptionsMenu();
                this.mNeedMenuInvalidate = false;
            }
        }
    }

    public final void noteStateNotSaved() {
        if (this.mHost == null) {
            return;
        }
        this.mStateSaved = false;
        this.mStopped = false;
        this.mNonConfig.mIsStateSaved = false;
        for (Fragment fragment : this.mFragmentStore.getFragments()) {
            if (fragment != null) {
                fragment.mChildFragmentManager.noteStateNotSaved();
            }
        }
    }

    public final boolean popBackStackImmediate$1() {
        execPendingActions(false);
        ensureExecReady(true);
        Fragment fragment = this.mPrimaryNav;
        if (fragment != null && fragment.getChildFragmentManager().popBackStackImmediate$1()) {
            return true;
        }
        boolean zPopBackStackState = popBackStackState(this.mTmpRecords, this.mTmpIsPop, -1, 0);
        if (zPopBackStackState) {
            this.mExecutingActions = true;
            try {
                removeRedundantOperationsAndExecute(this.mTmpRecords, this.mTmpIsPop);
            } finally {
                cleanupExec();
            }
        }
        updateOnBackPressedCallbackEnabled();
        if (this.mHavePendingDeferredStart) {
            this.mHavePendingDeferredStart = false;
            startPendingDeferredFragments();
        }
        this.mFragmentStore.mActive.values().removeAll(Collections.singleton(null));
        return zPopBackStackState;
    }

    public final boolean popBackStackState(ArrayList arrayList, ArrayList arrayList2, int i, int i2) {
        boolean z = (i2 & 1) != 0;
        int size = -1;
        if (!this.mBackStack.isEmpty()) {
            if (i < 0) {
                size = z ? 0 : this.mBackStack.size() - 1;
            } else {
                int size2 = this.mBackStack.size() - 1;
                while (size2 >= 0) {
                    BackStackRecord backStackRecord = (BackStackRecord) this.mBackStack.get(size2);
                    if (i >= 0 && i == backStackRecord.mIndex) {
                        break;
                    }
                    size2--;
                }
                if (size2 < 0) {
                    size = size2;
                } else if (z) {
                    size = size2;
                    while (size > 0) {
                        BackStackRecord backStackRecord2 = (BackStackRecord) this.mBackStack.get(size - 1);
                        if (i < 0 || i != backStackRecord2.mIndex) {
                            break;
                        }
                        size--;
                    }
                } else if (size2 != this.mBackStack.size() - 1) {
                    size = size2 + 1;
                }
            }
        }
        if (size < 0) {
            return false;
        }
        for (int size3 = this.mBackStack.size() - 1; size3 >= size; size3--) {
            arrayList.add((BackStackRecord) this.mBackStack.remove(size3));
            arrayList2.add(Boolean.TRUE);
        }
        return true;
    }

    public final void removeFragment(Fragment fragment) {
        if (isLoggingEnabled(2)) {
            Objects.toString(fragment);
        }
        boolean zIsInBackStack = fragment.isInBackStack();
        if (fragment.mDetached && zIsInBackStack) {
            return;
        }
        FragmentStore fragmentStore = this.mFragmentStore;
        synchronized (fragmentStore.mAdded) {
            fragmentStore.mAdded.remove(fragment);
        }
        fragment.mAdded = false;
        if (isMenuAvailable(fragment)) {
            this.mNeedMenuInvalidate = true;
        }
        fragment.mRemoving = true;
        setVisibleRemovingFragment(fragment);
    }

    public final void removeRedundantOperationsAndExecute(ArrayList arrayList, ArrayList arrayList2) {
        if (arrayList.isEmpty()) {
            return;
        }
        if (arrayList.size() != arrayList2.size()) {
            throw new IllegalStateException("Internal error with the back stack records");
        }
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i < size) {
            if (!((BackStackRecord) arrayList.get(i)).mReorderingAllowed) {
                if (i2 != i) {
                    executeOpsTogether(arrayList, arrayList2, i2, i);
                }
                i2 = i + 1;
                if (((Boolean) arrayList2.get(i)).booleanValue()) {
                    while (i2 < size && ((Boolean) arrayList2.get(i2)).booleanValue() && !((BackStackRecord) arrayList.get(i2)).mReorderingAllowed) {
                        i2++;
                    }
                }
                executeOpsTogether(arrayList, arrayList2, i, i2);
                i = i2 - 1;
            }
            i++;
        }
        if (i2 != size) {
            executeOpsTogether(arrayList, arrayList2, i2, size);
        }
    }

    public final void restoreSaveStateInternal(Parcelable parcelable) {
        FragmentLifecycleCallbacksDispatcher fragmentLifecycleCallbacksDispatcher;
        int i;
        FragmentStateManager fragmentStateManager;
        Bundle bundle;
        Bundle bundle2;
        Bundle bundle3 = (Bundle) parcelable;
        for (String str : bundle3.keySet()) {
            if (str.startsWith("result_") && (bundle2 = bundle3.getBundle(str)) != null) {
                bundle2.setClassLoader(this.mHost.context.getClassLoader());
                this.mResults.put(str.substring(7), bundle2);
            }
        }
        HashMap map = new HashMap();
        for (String str2 : bundle3.keySet()) {
            if (str2.startsWith("fragment_") && (bundle = bundle3.getBundle(str2)) != null) {
                bundle.setClassLoader(this.mHost.context.getClassLoader());
                map.put(str2.substring(9), bundle);
            }
        }
        FragmentStore fragmentStore = this.mFragmentStore;
        fragmentStore.mSavedState.clear();
        fragmentStore.mSavedState.putAll(map);
        FragmentManagerState fragmentManagerState = (FragmentManagerState) bundle3.getParcelable(WeatherData.STATE_KEY);
        if (fragmentManagerState == null) {
            return;
        }
        fragmentStore.mActive.clear();
        ArrayList arrayList = fragmentManagerState.mActive;
        int size = arrayList.size();
        int i2 = 0;
        while (true) {
            fragmentLifecycleCallbacksDispatcher = this.mLifecycleCallbacksDispatcher;
            if (i2 >= size) {
                break;
            }
            Object obj = arrayList.get(i2);
            i2++;
            Bundle savedState = fragmentStore.setSavedState(null, (String) obj);
            if (savedState != null) {
                Fragment fragment = (Fragment) this.mNonConfig.mRetainedFragments.get(((FragmentState) savedState.getParcelable(WeatherData.STATE_KEY)).mWho);
                if (fragment != null) {
                    if (isLoggingEnabled(2)) {
                        fragment.toString();
                    }
                    fragmentStateManager = new FragmentStateManager();
                    fragmentStateManager.mMovingToState = false;
                    fragmentStateManager.mFragmentManagerState = -1;
                    fragmentStateManager.mDispatcher = fragmentLifecycleCallbacksDispatcher;
                    fragmentStateManager.mFragmentStore = fragmentStore;
                    fragmentStateManager.mFragment = fragment;
                    fragment.mSavedViewState = null;
                    fragment.mSavedViewRegistryState = null;
                    fragment.mBackStackNesting = 0;
                    fragment.mInLayout = false;
                    fragment.mAdded = false;
                    Fragment fragment2 = fragment.mTarget;
                    fragment.mTargetWho = fragment2 != null ? fragment2.mWho : null;
                    fragment.mTarget = null;
                    fragment.mSavedFragmentState = savedState;
                    fragment.mArguments = savedState.getBundle("arguments");
                    VarHandle.storeStoreFence();
                    i = 2;
                } else {
                    ClassLoader classLoader = this.mHost.context.getClassLoader();
                    i = 2;
                    FragmentManager$3 fragmentFactory = getFragmentFactory();
                    FragmentStateManager fragmentStateManager2 = new FragmentStateManager();
                    fragmentStateManager2.mMovingToState = false;
                    fragmentStateManager2.mFragmentManagerState = -1;
                    fragmentStateManager2.mDispatcher = fragmentLifecycleCallbacksDispatcher;
                    fragmentStateManager2.mFragmentStore = fragmentStore;
                    FragmentState fragmentState = (FragmentState) savedState.getParcelable(WeatherData.STATE_KEY);
                    Fragment fragmentInstantiate = fragmentFactory.instantiate(fragmentState.mClassName);
                    fragmentInstantiate.mWho = fragmentState.mWho;
                    fragmentInstantiate.mFromLayout = fragmentState.mFromLayout;
                    fragmentInstantiate.mInDynamicContainer = fragmentState.mInDynamicContainer;
                    fragmentInstantiate.mRestored = true;
                    fragmentInstantiate.mFragmentId = fragmentState.mFragmentId;
                    fragmentInstantiate.mContainerId = fragmentState.mContainerId;
                    fragmentInstantiate.mTag = fragmentState.mTag;
                    fragmentInstantiate.mRetainInstance = fragmentState.mRetainInstance;
                    fragmentInstantiate.mRemoving = fragmentState.mRemoving;
                    fragmentInstantiate.mDetached = fragmentState.mDetached;
                    fragmentInstantiate.mHidden = fragmentState.mHidden;
                    fragmentInstantiate.mMaxState = Lifecycle.State.values()[fragmentState.mMaxLifecycleState];
                    fragmentInstantiate.mTargetWho = fragmentState.mTargetWho;
                    fragmentInstantiate.mTargetRequestCode = fragmentState.mTargetRequestCode;
                    fragmentInstantiate.mUserVisibleHint = fragmentState.mUserVisibleHint;
                    fragmentStateManager2.mFragment = fragmentInstantiate;
                    fragmentInstantiate.mSavedFragmentState = savedState;
                    Bundle bundle4 = savedState.getBundle("arguments");
                    if (bundle4 != null) {
                        bundle4.setClassLoader(classLoader);
                    }
                    fragmentInstantiate.setArguments(bundle4);
                    if (isLoggingEnabled(2)) {
                        Objects.toString(fragmentInstantiate);
                    }
                    VarHandle.storeStoreFence();
                    fragmentStateManager = fragmentStateManager2;
                }
                Fragment fragment3 = fragmentStateManager.mFragment;
                fragment3.mSavedFragmentState = savedState;
                fragment3.mFragmentManager = this;
                if (isLoggingEnabled(i)) {
                    fragment3.toString();
                }
                fragmentStateManager.restoreState(this.mHost.context.getClassLoader());
                fragmentStore.makeActive(fragmentStateManager);
                fragmentStateManager.mFragmentManagerState = this.mCurState;
            }
        }
        FragmentManagerViewModel fragmentManagerViewModel = this.mNonConfig;
        fragmentManagerViewModel.getClass();
        ArrayList arrayList2 = new ArrayList(fragmentManagerViewModel.mRetainedFragments.values());
        int size2 = arrayList2.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj2 = arrayList2.get(i3);
            i3++;
            Fragment fragment4 = (Fragment) obj2;
            if (fragmentStore.mActive.get(fragment4.mWho) == null) {
                if (isLoggingEnabled(2)) {
                    fragment4.toString();
                    Objects.toString(fragmentManagerState.mActive);
                }
                this.mNonConfig.removeRetainedFragment(fragment4);
                fragment4.mFragmentManager = this;
                FragmentStateManager fragmentStateManager3 = new FragmentStateManager(fragmentLifecycleCallbacksDispatcher, fragmentStore, fragment4);
                fragmentStateManager3.mFragmentManagerState = 1;
                fragmentStateManager3.moveToExpectedState();
                fragment4.mRemoving = true;
                fragmentStateManager3.moveToExpectedState();
            }
        }
        ArrayList arrayList3 = fragmentManagerState.mAdded;
        fragmentStore.mAdded.clear();
        if (arrayList3 != null) {
            int size3 = arrayList3.size();
            int i4 = 0;
            while (i4 < size3) {
                Object obj3 = arrayList3.get(i4);
                i4++;
                String str3 = (String) obj3;
                Fragment fragmentFindActiveFragment = fragmentStore.findActiveFragment(str3);
                if (fragmentFindActiveFragment == null) {
                    throw new IllegalStateException(ContentInViewNode$Request$$ExternalSyntheticOutline0.m("No instantiated fragment for (", str3, ")"));
                }
                if (isLoggingEnabled(2)) {
                    fragmentFindActiveFragment.toString();
                }
                fragmentStore.addFragment(fragmentFindActiveFragment);
            }
        }
        if (fragmentManagerState.mBackStack != null) {
            this.mBackStack = new ArrayList(fragmentManagerState.mBackStack.length);
            int i5 = 0;
            while (true) {
                BackStackRecordState[] backStackRecordStateArr = fragmentManagerState.mBackStack;
                if (i5 >= backStackRecordStateArr.length) {
                    break;
                }
                BackStackRecordState backStackRecordState = backStackRecordStateArr[i5];
                backStackRecordState.getClass();
                BackStackRecord backStackRecord = new BackStackRecord(this);
                int i6 = 0;
                int i7 = 0;
                while (true) {
                    int[] iArr = backStackRecordState.mOps;
                    if (i6 >= iArr.length) {
                        break;
                    }
                    FragmentTransaction$Op fragmentTransaction$Op = new FragmentTransaction$Op();
                    int i8 = i6 + 1;
                    fragmentTransaction$Op.mCmd = iArr[i6];
                    if (isLoggingEnabled(2)) {
                        Objects.toString(backStackRecord);
                        int i9 = backStackRecordState.mOps[i8];
                    }
                    fragmentTransaction$Op.mOldMaxState = Lifecycle.State.values()[backStackRecordState.mOldMaxLifecycleStates[i7]];
                    fragmentTransaction$Op.mCurrentMaxState = Lifecycle.State.values()[backStackRecordState.mCurrentMaxLifecycleStates[i7]];
                    int[] iArr2 = backStackRecordState.mOps;
                    int i10 = i6 + 2;
                    fragmentTransaction$Op.mFromExpandedOp = iArr2[i8] != 0;
                    int i11 = iArr2[i10];
                    fragmentTransaction$Op.mEnterAnim = i11;
                    int i12 = iArr2[i6 + 3];
                    fragmentTransaction$Op.mExitAnim = i12;
                    int i13 = i6 + 5;
                    int i14 = iArr2[i6 + 4];
                    fragmentTransaction$Op.mPopEnterAnim = i14;
                    i6 += 6;
                    int i15 = iArr2[i13];
                    fragmentTransaction$Op.mPopExitAnim = i15;
                    backStackRecord.mEnterAnim = i11;
                    backStackRecord.mExitAnim = i12;
                    backStackRecord.mPopEnterAnim = i14;
                    backStackRecord.mPopExitAnim = i15;
                    backStackRecord.addOp(fragmentTransaction$Op);
                    i7++;
                }
                backStackRecord.mTransition = backStackRecordState.mTransition;
                backStackRecord.mName = backStackRecordState.mName;
                backStackRecord.mAddToBackStack = true;
                backStackRecord.mBreadCrumbTitleRes = backStackRecordState.mBreadCrumbTitleRes;
                backStackRecord.mBreadCrumbTitleText = backStackRecordState.mBreadCrumbTitleText;
                backStackRecord.mBreadCrumbShortTitleRes = backStackRecordState.mBreadCrumbShortTitleRes;
                backStackRecord.mBreadCrumbShortTitleText = backStackRecordState.mBreadCrumbShortTitleText;
                backStackRecord.mSharedElementSourceNames = backStackRecordState.mSharedElementSourceNames;
                backStackRecord.mSharedElementTargetNames = backStackRecordState.mSharedElementTargetNames;
                backStackRecord.mReorderingAllowed = backStackRecordState.mReorderingAllowed;
                backStackRecord.mIndex = backStackRecordState.mIndex;
                for (int i16 = 0; i16 < backStackRecordState.mFragmentWhos.size(); i16++) {
                    String str4 = (String) backStackRecordState.mFragmentWhos.get(i16);
                    if (str4 != null) {
                        ((FragmentTransaction$Op) backStackRecord.mOps.get(i16)).mFragment = fragmentStore.findActiveFragment(str4);
                    }
                }
                backStackRecord.bumpBackStackNesting(1);
                if (isLoggingEnabled(2)) {
                    backStackRecord.toString();
                    PrintWriter printWriter = new PrintWriter(new LogWriter());
                    backStackRecord.dump(printWriter, "  ", false);
                    printWriter.close();
                }
                this.mBackStack.add(backStackRecord);
                i5++;
            }
        } else {
            this.mBackStack = new ArrayList();
        }
        this.mBackStackIndex.set(fragmentManagerState.mBackStackIndex);
        String str5 = fragmentManagerState.mPrimaryNavActiveWho;
        if (str5 != null) {
            Fragment fragmentFindActiveFragment2 = fragmentStore.findActiveFragment(str5);
            this.mPrimaryNav = fragmentFindActiveFragment2;
            dispatchParentPrimaryNavigationFragmentChanged(fragmentFindActiveFragment2);
        }
        ArrayList arrayList4 = fragmentManagerState.mBackStackStateKeys;
        if (arrayList4 != null) {
            for (int i17 = 0; i17 < arrayList4.size(); i17++) {
                this.mBackStackStates.put((String) arrayList4.get(i17), (BackStackState) fragmentManagerState.mBackStackStates.get(i17));
            }
        }
        this.mLaunchedFragments = new ArrayDeque(fragmentManagerState.mLaunchedFragments);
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
    public final Bundle saveAllStateInternal() {
        int i;
        ArrayList arrayList;
        BackStackRecordState[] backStackRecordStateArr;
        Bundle bundle;
        Bundle bundle2 = new Bundle();
        forcePostponedTransactions();
        endAnimatingAwayFragments();
        execPendingActions(true);
        this.mStateSaved = true;
        this.mNonConfig.mIsStateSaved = true;
        FragmentStore fragmentStore = this.mFragmentStore;
        fragmentStore.getClass();
        ArrayList arrayList2 = new ArrayList(fragmentStore.mActive.size());
        Iterator it = fragmentStore.mActive.values().iterator();
        while (true) {
            i = 2;
            if (!it.hasNext()) {
                break;
            }
            FragmentStateManager fragmentStateManager = (FragmentStateManager) it.next();
            if (fragmentStateManager != null) {
                Fragment fragment = fragmentStateManager.mFragment;
                String str = fragment.mWho;
                fragmentStateManager.getClass();
                Bundle bundle3 = new Bundle();
                Fragment fragment2 = fragmentStateManager.mFragment;
                if (fragment2.mState == -1 && (bundle = fragment2.mSavedFragmentState) != null) {
                    bundle3.putAll(bundle);
                }
                FragmentState fragmentState = new FragmentState();
                fragmentState.mClassName = fragment2.getClass().getName();
                fragmentState.mWho = fragment2.mWho;
                fragmentState.mFromLayout = fragment2.mFromLayout;
                fragmentState.mInDynamicContainer = fragment2.mInDynamicContainer;
                fragmentState.mFragmentId = fragment2.mFragmentId;
                fragmentState.mContainerId = fragment2.mContainerId;
                fragmentState.mTag = fragment2.mTag;
                fragmentState.mRetainInstance = fragment2.mRetainInstance;
                fragmentState.mRemoving = fragment2.mRemoving;
                fragmentState.mDetached = fragment2.mDetached;
                fragmentState.mHidden = fragment2.mHidden;
                fragmentState.mMaxLifecycleState = fragment2.mMaxState.ordinal();
                fragmentState.mTargetWho = fragment2.mTargetWho;
                fragmentState.mTargetRequestCode = fragment2.mTargetRequestCode;
                fragmentState.mUserVisibleHint = fragment2.mUserVisibleHint;
                bundle3.putParcelable(WeatherData.STATE_KEY, fragmentState);
                if (fragment2.mState > 0) {
                    Bundle bundle4 = new Bundle();
                    fragment2.onSaveInstanceState(bundle4);
                    if (!bundle4.isEmpty()) {
                        bundle3.putBundle("savedInstanceState", bundle4);
                    }
                    fragmentStateManager.mDispatcher.dispatchOnFragmentSaveInstanceState(false);
                    Bundle bundle5 = new Bundle();
                    fragment2.mSavedStateRegistryController.performSave(bundle5);
                    if (!bundle5.isEmpty()) {
                        bundle3.putBundle("registryState", bundle5);
                    }
                    Bundle bundleSaveAllStateInternal = fragment2.mChildFragmentManager.saveAllStateInternal();
                    if (!bundleSaveAllStateInternal.isEmpty()) {
                        bundle3.putBundle("childFragmentManager", bundleSaveAllStateInternal);
                    }
                    if (fragment2.mView != null) {
                        fragmentStateManager.saveViewState();
                    }
                    SparseArray<? extends Parcelable> sparseArray = fragment2.mSavedViewState;
                    if (sparseArray != null) {
                        bundle3.putSparseParcelableArray("viewState", sparseArray);
                    }
                    Bundle bundle6 = fragment2.mSavedViewRegistryState;
                    if (bundle6 != null) {
                        bundle3.putBundle("viewRegistryState", bundle6);
                    }
                }
                Bundle bundle7 = fragment2.mArguments;
                if (bundle7 != null) {
                    bundle3.putBundle("arguments", bundle7);
                }
                fragmentStore.setSavedState(bundle3, str);
                arrayList2.add(fragment.mWho);
                if (isLoggingEnabled(2)) {
                    fragment.toString();
                    Objects.toString(fragment.mSavedFragmentState);
                }
            }
        }
        HashMap map = this.mFragmentStore.mSavedState;
        if (!map.isEmpty()) {
            FragmentStore fragmentStore2 = this.mFragmentStore;
            synchronized (fragmentStore2.mAdded) {
                try {
                    if (fragmentStore2.mAdded.isEmpty()) {
                        arrayList = null;
                    } else {
                        arrayList = new ArrayList(fragmentStore2.mAdded.size());
                        ArrayList arrayList3 = fragmentStore2.mAdded;
                        int size = arrayList3.size();
                        int i2 = 0;
                        while (i2 < size) {
                            Object obj = arrayList3.get(i2);
                            i2++;
                            Fragment fragment3 = (Fragment) obj;
                            arrayList.add(fragment3.mWho);
                            if (isLoggingEnabled(2)) {
                                fragment3.toString();
                            }
                        }
                    }
                } finally {
                }
            }
            int size2 = this.mBackStack.size();
            if (size2 > 0) {
                backStackRecordStateArr = new BackStackRecordState[size2];
                int i3 = 0;
                while (i3 < size2) {
                    BackStackRecord backStackRecord = (BackStackRecord) this.mBackStack.get(i3);
                    BackStackRecordState backStackRecordState = new BackStackRecordState();
                    int size3 = backStackRecord.mOps.size();
                    backStackRecordState.mOps = new int[size3 * 6];
                    if (!backStackRecord.mAddToBackStack) {
                        throw new IllegalStateException("Not on back stack");
                    }
                    backStackRecordState.mFragmentWhos = new ArrayList(size3);
                    backStackRecordState.mOldMaxLifecycleStates = new int[size3];
                    backStackRecordState.mCurrentMaxLifecycleStates = new int[size3];
                    int i4 = 0;
                    int i5 = 0;
                    while (i4 < size3) {
                        int i6 = i;
                        FragmentTransaction$Op fragmentTransaction$Op = (FragmentTransaction$Op) backStackRecord.mOps.get(i4);
                        int i7 = i5 + 1;
                        backStackRecordState.mOps[i5] = fragmentTransaction$Op.mCmd;
                        ArrayList arrayList4 = backStackRecordState.mFragmentWhos;
                        Fragment fragment4 = fragmentTransaction$Op.mFragment;
                        arrayList4.add(fragment4 != null ? fragment4.mWho : null);
                        int[] iArr = backStackRecordState.mOps;
                        iArr[i7] = fragmentTransaction$Op.mFromExpandedOp ? 1 : 0;
                        iArr[i5 + 2] = fragmentTransaction$Op.mEnterAnim;
                        iArr[i5 + 3] = fragmentTransaction$Op.mExitAnim;
                        int i8 = i5 + 5;
                        iArr[i5 + 4] = fragmentTransaction$Op.mPopEnterAnim;
                        i5 += 6;
                        iArr[i8] = fragmentTransaction$Op.mPopExitAnim;
                        backStackRecordState.mOldMaxLifecycleStates[i4] = fragmentTransaction$Op.mOldMaxState.ordinal();
                        backStackRecordState.mCurrentMaxLifecycleStates[i4] = fragmentTransaction$Op.mCurrentMaxState.ordinal();
                        i4++;
                        i = i6;
                        size2 = size2;
                    }
                    int i9 = size2;
                    int i10 = i;
                    backStackRecordState.mTransition = backStackRecord.mTransition;
                    backStackRecordState.mName = backStackRecord.mName;
                    backStackRecordState.mIndex = backStackRecord.mIndex;
                    backStackRecordState.mBreadCrumbTitleRes = backStackRecord.mBreadCrumbTitleRes;
                    backStackRecordState.mBreadCrumbTitleText = backStackRecord.mBreadCrumbTitleText;
                    backStackRecordState.mBreadCrumbShortTitleRes = backStackRecord.mBreadCrumbShortTitleRes;
                    backStackRecordState.mBreadCrumbShortTitleText = backStackRecord.mBreadCrumbShortTitleText;
                    backStackRecordState.mSharedElementSourceNames = backStackRecord.mSharedElementSourceNames;
                    backStackRecordState.mSharedElementTargetNames = backStackRecord.mSharedElementTargetNames;
                    backStackRecordState.mReorderingAllowed = backStackRecord.mReorderingAllowed;
                    backStackRecordStateArr[i3] = backStackRecordState;
                    if (isLoggingEnabled(i10)) {
                        Objects.toString(this.mBackStack.get(i3));
                    }
                    i3++;
                    i = i10;
                    size2 = i9;
                }
            } else {
                backStackRecordStateArr = null;
            }
            FragmentManagerState fragmentManagerState = new FragmentManagerState();
            fragmentManagerState.mPrimaryNavActiveWho = null;
            ArrayList arrayList5 = new ArrayList();
            fragmentManagerState.mBackStackStateKeys = arrayList5;
            ArrayList arrayList6 = new ArrayList();
            fragmentManagerState.mBackStackStates = arrayList6;
            fragmentManagerState.mActive = arrayList2;
            fragmentManagerState.mAdded = arrayList;
            fragmentManagerState.mBackStack = backStackRecordStateArr;
            fragmentManagerState.mBackStackIndex = this.mBackStackIndex.get();
            Fragment fragment5 = this.mPrimaryNav;
            if (fragment5 != null) {
                fragmentManagerState.mPrimaryNavActiveWho = fragment5.mWho;
            }
            arrayList5.addAll(this.mBackStackStates.keySet());
            arrayList6.addAll(this.mBackStackStates.values());
            fragmentManagerState.mLaunchedFragments = new ArrayList(this.mLaunchedFragments);
            bundle2.putParcelable(WeatherData.STATE_KEY, fragmentManagerState);
            for (String str2 : this.mResults.keySet()) {
                bundle2.putBundle(AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0.m("result_", str2), (Bundle) this.mResults.get(str2));
            }
            for (String str3 : map.keySet()) {
                bundle2.putBundle(AndroidCompositionLocals_androidKt$$ExternalSyntheticOutline0.m("fragment_", str3), (Bundle) map.get(str3));
            }
        }
        return bundle2;
    }

    public final void scheduleCommit() {
        synchronized (this.mPendingActions) {
            try {
                if (this.mPendingActions.size() == 1) {
                    this.mHost.handler.removeCallbacks(this.mExecCommit);
                    this.mHost.handler.post(this.mExecCommit);
                    updateOnBackPressedCallbackEnabled();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void setExitAnimationOrder(Fragment fragment, boolean z) {
        ViewGroup fragmentContainer = getFragmentContainer(fragment);
        if (fragmentContainer == null || !(fragmentContainer instanceof FragmentContainerView)) {
            return;
        }
        ((FragmentContainerView) fragmentContainer).drawDisappearingViewsFirst = !z;
    }

    public final void setMaxLifecycle(Fragment fragment, Lifecycle.State state) {
        if (fragment.equals(this.mFragmentStore.findActiveFragment(fragment.mWho)) && (fragment.mHost == null || fragment.mFragmentManager == this)) {
            fragment.mMaxState = state;
            return;
        }
        throw new IllegalArgumentException("Fragment " + fragment + " is not an active fragment of FragmentManager " + this);
    }

    public final void setPrimaryNavigationFragment(Fragment fragment) {
        if (fragment != null) {
            if (!fragment.equals(this.mFragmentStore.findActiveFragment(fragment.mWho)) || (fragment.mHost != null && fragment.mFragmentManager != this)) {
                throw new IllegalArgumentException("Fragment " + fragment + " is not an active fragment of FragmentManager " + this);
            }
        }
        Fragment fragment2 = this.mPrimaryNav;
        this.mPrimaryNav = fragment;
        dispatchParentPrimaryNavigationFragmentChanged(fragment2);
        dispatchParentPrimaryNavigationFragmentChanged(this.mPrimaryNav);
    }

    public final void setVisibleRemovingFragment(Fragment fragment) {
        ViewGroup fragmentContainer = getFragmentContainer(fragment);
        if (fragmentContainer != null) {
            Fragment.AnimationInfo animationInfo = fragment.mAnimationInfo;
            if ((animationInfo == null ? 0 : animationInfo.mPopExitAnim) + (animationInfo == null ? 0 : animationInfo.mPopEnterAnim) + (animationInfo == null ? 0 : animationInfo.mExitAnim) + (animationInfo == null ? 0 : animationInfo.mEnterAnim) > 0) {
                if (fragmentContainer.getTag(R.id.visible_removing_fragment_view_tag) == null) {
                    fragmentContainer.setTag(R.id.visible_removing_fragment_view_tag, fragment);
                }
                Fragment fragment2 = (Fragment) fragmentContainer.getTag(R.id.visible_removing_fragment_view_tag);
                Fragment.AnimationInfo animationInfo2 = fragment.mAnimationInfo;
                boolean z = animationInfo2 != null ? animationInfo2.mIsPop : false;
                if (fragment2.mAnimationInfo == null) {
                    return;
                }
                fragment2.ensureAnimationInfo().mIsPop = z;
            }
        }
    }

    public final void startPendingDeferredFragments() {
        for (FragmentStateManager fragmentStateManager : this.mFragmentStore.getActiveFragmentStateManagers()) {
            Fragment fragment = fragmentStateManager.mFragment;
            if (fragment.mDeferStart) {
                if (this.mExecutingActions) {
                    this.mHavePendingDeferredStart = true;
                } else {
                    fragment.mDeferStart = false;
                    fragmentStateManager.moveToExpectedState();
                }
            }
        }
    }

    public final void throwException(RuntimeException runtimeException) {
        Log.e("FragmentManager", runtimeException.getMessage());
        Log.e("FragmentManager", "Activity state:");
        PrintWriter printWriter = new PrintWriter(new LogWriter());
        FragmentActivity.HostCallbacks hostCallbacks = this.mHost;
        if (hostCallbacks == null) {
            try {
                dump("  ", null, printWriter, new String[0]);
                throw runtimeException;
            } catch (Exception e) {
                Log.e("FragmentManager", "Failed dumping state", e);
                throw runtimeException;
            }
        }
        try {
            hostCallbacks.this$0.dump("  ", null, printWriter, new String[0]);
            throw runtimeException;
        } catch (Exception e2) {
            Log.e("FragmentManager", "Failed dumping state", e2);
            throw runtimeException;
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("FragmentManager{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" in ");
        Fragment fragment = this.mParent;
        if (fragment != null) {
            sb.append(fragment.getClass().getSimpleName());
            sb.append("{");
            sb.append(Integer.toHexString(System.identityHashCode(this.mParent)));
            sb.append("}");
        } else {
            FragmentActivity.HostCallbacks hostCallbacks = this.mHost;
            if (hostCallbacks != null) {
                sb.append(hostCallbacks.getClass().getSimpleName());
                sb.append("{");
                sb.append(Integer.toHexString(System.identityHashCode(this.mHost)));
                sb.append("}");
            } else {
                sb.append("null");
            }
        }
        sb.append("}}");
        return sb.toString();
    }

    public final void updateOnBackPressedCallbackEnabled() {
        synchronized (this.mPendingActions) {
            try {
                if (!this.mPendingActions.isEmpty()) {
                    setEnabled(true);
                    if (isLoggingEnabled(3)) {
                        Log.d("FragmentManager", "FragmentManager " + this + " enabling OnBackPressedCallback, caused by non-empty pending actions");
                    }
                    return;
                }
                boolean z = getBackStackEntryCount() > 0 && isPrimaryNavigation(this.mParent);
                if (isLoggingEnabled(3)) {
                    Log.d("FragmentManager", "OnBackPressedCallback for FragmentManager " + this + " enabled state is " + z);
                }
                setEnabled(z);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
