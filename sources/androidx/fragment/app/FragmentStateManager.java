package androidx.fragment.app;

import android.content.res.Resources;
import android.os.BadParcelableException;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.collection.SparseArrayCompat;
import androidx.compose.foundation.content.MediaType$$ExternalSyntheticOutline0;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.SpecialEffectsController$Operation$State;
import androidx.fragment.app.strictmode.FragmentStrictMode;
import androidx.fragment.app.strictmode.WrongFragmentContainerViolation;
import androidx.fragment.app.strictmode.WrongNestedHierarchyViolation;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleRegistry;
import androidx.lifecycle.SavedStateHandleSupport;
import androidx.loader.app.LoaderManagerImpl;
import com.android.systemui.plugins.keyguard.data.model.WeatherData;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Objects;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class FragmentStateManager {
    public FragmentLifecycleCallbacksDispatcher mDispatcher;
    public Fragment mFragment;
    public FragmentStore mFragmentStore;
    public boolean mMovingToState = false;
    public int mFragmentManagerState = -1;

    public FragmentStateManager(FragmentLifecycleCallbacksDispatcher fragmentLifecycleCallbacksDispatcher, FragmentStore fragmentStore, Fragment fragment) {
        this.mDispatcher = fragmentLifecycleCallbacksDispatcher;
        this.mFragmentStore = fragmentStore;
        this.mFragment = fragment;
    }

    public final void activityCreated() {
        Fragment fragment = this.mFragment;
        if (FragmentManagerImpl.isLoggingEnabled(3)) {
            Log.d("FragmentManager", "moveto ACTIVITY_CREATED: " + fragment);
        }
        Bundle bundle = fragment.mSavedFragmentState;
        Bundle bundle2 = bundle != null ? bundle.getBundle("savedInstanceState") : null;
        fragment.mChildFragmentManager.noteStateNotSaved();
        fragment.mState = 3;
        fragment.mCalled = false;
        fragment.onActivityCreated(bundle2);
        if (!fragment.mCalled) {
            throw new SuperNotCalledException("Fragment " + fragment + " did not call through to super.onActivityCreated()");
        }
        if (FragmentManagerImpl.isLoggingEnabled(3)) {
            Log.d("FragmentManager", "moveto RESTORE_VIEW_STATE: " + fragment);
        }
        if (fragment.mView != null) {
            Bundle bundle3 = fragment.mSavedFragmentState;
            Bundle bundle4 = bundle3 != null ? bundle3.getBundle("savedInstanceState") : null;
            SparseArray<Parcelable> sparseArray = fragment.mSavedViewState;
            if (sparseArray != null) {
                fragment.mView.restoreHierarchyState(sparseArray);
                fragment.mSavedViewState = null;
            }
            fragment.mCalled = false;
            fragment.onViewStateRestored(bundle4);
            if (!fragment.mCalled) {
                throw new SuperNotCalledException("Fragment " + fragment + " did not call through to super.onViewStateRestored()");
            }
            if (fragment.mView != null) {
                fragment.mViewLifecycleOwner.handleLifecycleEvent(Lifecycle.Event.ON_CREATE);
            }
        }
        fragment.mSavedFragmentState = null;
        FragmentManagerImpl fragmentManagerImpl = fragment.mChildFragmentManager;
        fragmentManagerImpl.mStateSaved = false;
        fragmentManagerImpl.mStopped = false;
        fragmentManagerImpl.mNonConfig.mIsStateSaved = false;
        fragmentManagerImpl.dispatchStateChange(4);
        this.mDispatcher.dispatchOnFragmentActivityCreated(false);
    }

    public final void addViewToContainer() {
        Fragment fragment;
        View view;
        View view2;
        Fragment fragment2 = this.mFragment;
        View view3 = fragment2.mContainer;
        while (true) {
            fragment = null;
            if (view3 == null) {
                break;
            }
            Object tag = view3.getTag(R.id.fragment_container_view_tag);
            Fragment fragment3 = tag instanceof Fragment ? (Fragment) tag : null;
            if (fragment3 != null) {
                fragment = fragment3;
                break;
            } else {
                Object parent = view3.getParent();
                view3 = parent instanceof View ? (View) parent : null;
            }
        }
        Fragment fragment4 = fragment2.mParentFragment;
        if (fragment != null && !fragment.equals(fragment4)) {
            int i = fragment2.mContainerId;
            FragmentStrictMode.Policy policy = FragmentStrictMode.defaultPolicy;
            WrongNestedHierarchyViolation wrongNestedHierarchyViolation = new WrongNestedHierarchyViolation(fragment2, fragment, i);
            FragmentStrictMode.logIfDebuggingEnabled(wrongNestedHierarchyViolation);
            FragmentStrictMode.Policy nearestPolicy = FragmentStrictMode.getNearestPolicy(fragment2);
            if (nearestPolicy.flags.contains(FragmentStrictMode.Flag.DETECT_WRONG_NESTED_HIERARCHY) && FragmentStrictMode.shouldHandlePolicyViolation(nearestPolicy, fragment2.getClass(), WrongNestedHierarchyViolation.class)) {
                FragmentStrictMode.handlePolicyViolation(nearestPolicy, wrongNestedHierarchyViolation);
            }
        }
        FragmentStore fragmentStore = this.mFragmentStore;
        fragmentStore.getClass();
        ViewGroup viewGroup = fragment2.mContainer;
        int iIndexOfChild = -1;
        if (viewGroup != null) {
            int iIndexOf = fragmentStore.mAdded.indexOf(fragment2);
            int i2 = iIndexOf - 1;
            while (true) {
                if (i2 < 0) {
                    while (true) {
                        iIndexOf++;
                        if (iIndexOf >= fragmentStore.mAdded.size()) {
                            break;
                        }
                        Fragment fragment5 = (Fragment) fragmentStore.mAdded.get(iIndexOf);
                        if (fragment5.mContainer == viewGroup && (view = fragment5.mView) != null) {
                            iIndexOfChild = viewGroup.indexOfChild(view);
                            break;
                        }
                    }
                } else {
                    Fragment fragment6 = (Fragment) fragmentStore.mAdded.get(i2);
                    if (fragment6.mContainer == viewGroup && (view2 = fragment6.mView) != null) {
                        iIndexOfChild = viewGroup.indexOfChild(view2) + 1;
                        break;
                    }
                    i2--;
                }
            }
        }
        fragment2.mContainer.addView(fragment2.mView, iIndexOfChild);
    }

    public final void attach() {
        FragmentStateManager fragmentStateManager;
        FragmentLifecycleCallbacksDispatcher fragmentLifecycleCallbacksDispatcher = this.mDispatcher;
        FragmentStore fragmentStore = this.mFragmentStore;
        Fragment fragment = this.mFragment;
        if (FragmentManagerImpl.isLoggingEnabled(3)) {
            Log.d("FragmentManager", "moveto ATTACHED: " + fragment);
        }
        Fragment fragment2 = fragment.mTarget;
        if (fragment2 != null) {
            fragmentStateManager = (FragmentStateManager) fragmentStore.mActive.get(fragment2.mWho);
            if (fragmentStateManager == null) {
                throw new IllegalStateException("Fragment " + fragment + " declared target fragment " + fragment.mTarget + " that does not belong to this FragmentManager!");
            }
            fragment.mTargetWho = fragment.mTarget.mWho;
            fragment.mTarget = null;
        } else {
            String str = fragment.mTargetWho;
            if (str != null) {
                fragmentStateManager = (FragmentStateManager) fragmentStore.mActive.get(str);
                if (fragmentStateManager == null) {
                    StringBuilder sb = new StringBuilder("Fragment ");
                    sb.append(fragment);
                    sb.append(" declared target fragment ");
                    throw new IllegalStateException(MediaType$$ExternalSyntheticOutline0.m(sb, fragment.mTargetWho, " that does not belong to this FragmentManager!"));
                }
            } else {
                fragmentStateManager = null;
            }
        }
        if (fragmentStateManager != null) {
            fragmentStateManager.moveToExpectedState();
        }
        FragmentManagerImpl fragmentManagerImpl = fragment.mFragmentManager;
        fragment.mHost = fragmentManagerImpl.mHost;
        fragment.mParentFragment = fragmentManagerImpl.mParent;
        fragmentLifecycleCallbacksDispatcher.dispatchOnFragmentPreAttached(false);
        ArrayList arrayList = fragment.mOnPreAttachedListeners;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            Fragment fragment3 = ((Fragment.AnonymousClass2) obj).this$0;
            fragment3.mSavedStateRegistryController.impl.performAttach();
            SavedStateHandleSupport.enableSavedStateHandles(fragment3);
            Bundle bundle = fragment3.mSavedFragmentState;
            fragment3.mSavedStateRegistryController.performRestore(bundle != null ? bundle.getBundle("registryState") : null);
        }
        fragment.mOnPreAttachedListeners.clear();
        fragment.mChildFragmentManager.attachController(fragment.mHost, fragment.createFragmentContainer(), fragment);
        fragment.mState = 0;
        fragment.mCalled = false;
        fragment.onAttach(fragment.mHost.context);
        if (!fragment.mCalled) {
            throw new SuperNotCalledException("Fragment " + fragment + " did not call through to super.onAttach()");
        }
        Iterator it = fragment.mFragmentManager.mOnAttachListeners.iterator();
        while (it.hasNext()) {
            ((FragmentOnAttachListener) it.next()).onAttachFragment$1();
        }
        FragmentManagerImpl fragmentManagerImpl2 = fragment.mChildFragmentManager;
        fragmentManagerImpl2.mStateSaved = false;
        fragmentManagerImpl2.mStopped = false;
        fragmentManagerImpl2.mNonConfig.mIsStateSaved = false;
        fragmentManagerImpl2.dispatchStateChange(0);
        fragmentLifecycleCallbacksDispatcher.dispatchOnFragmentAttached(false);
    }

    public final int computeExpectedState() {
        DefaultSpecialEffectsController defaultSpecialEffectsController;
        Fragment fragment = this.mFragment;
        if (fragment.mFragmentManager == null) {
            return fragment.mState;
        }
        int iMin = this.mFragmentManagerState;
        int iOrdinal = fragment.mMaxState.ordinal();
        if (iOrdinal == 1) {
            iMin = Math.min(iMin, 0);
        } else if (iOrdinal == 2) {
            iMin = Math.min(iMin, 1);
        } else if (iOrdinal == 3) {
            iMin = Math.min(iMin, 5);
        } else if (iOrdinal != 4) {
            iMin = Math.min(iMin, -1);
        }
        if (fragment.mFromLayout) {
            if (fragment.mInLayout) {
                iMin = Math.max(this.mFragmentManagerState, 2);
                View view = fragment.mView;
                if (view != null && view.getParent() == null) {
                    iMin = Math.min(iMin, 2);
                }
            } else {
                iMin = this.mFragmentManagerState < 4 ? Math.min(iMin, fragment.mState) : Math.min(iMin, 1);
            }
        }
        if (fragment.mInDynamicContainer && fragment.mContainer == null) {
            iMin = Math.min(iMin, 4);
        }
        if (!fragment.mAdded) {
            iMin = Math.min(iMin, 1);
        }
        ViewGroup viewGroup = fragment.mContainer;
        if (viewGroup != null) {
            FragmentManager$4 specialEffectsControllerFactory = fragment.getParentFragmentManager().getSpecialEffectsControllerFactory();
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
            SpecialEffectsController$FragmentStateManagerOperation specialEffectsController$FragmentStateManagerOperationFindPendingOperation = defaultSpecialEffectsController.findPendingOperation(fragment);
            SpecialEffectsController$Operation$LifecycleImpact specialEffectsController$Operation$LifecycleImpact = specialEffectsController$FragmentStateManagerOperationFindPendingOperation != null ? specialEffectsController$FragmentStateManagerOperationFindPendingOperation.lifecycleImpact : null;
            SpecialEffectsController$FragmentStateManagerOperation specialEffectsController$FragmentStateManagerOperationFindRunningOperation = defaultSpecialEffectsController.findRunningOperation(fragment);
            specialEffectsController$Operation$LifecycleImpact = specialEffectsController$FragmentStateManagerOperationFindRunningOperation != null ? specialEffectsController$FragmentStateManagerOperationFindRunningOperation.lifecycleImpact : null;
            int i = specialEffectsController$Operation$LifecycleImpact == null ? -1 : SpecialEffectsController$WhenMappings.$EnumSwitchMapping$0[specialEffectsController$Operation$LifecycleImpact.ordinal()];
            if (i != -1 && i != 1) {
                specialEffectsController$Operation$LifecycleImpact = specialEffectsController$Operation$LifecycleImpact;
            }
        }
        if (specialEffectsController$Operation$LifecycleImpact == SpecialEffectsController$Operation$LifecycleImpact.ADDING) {
            iMin = Math.min(iMin, 6);
        } else if (specialEffectsController$Operation$LifecycleImpact == SpecialEffectsController$Operation$LifecycleImpact.REMOVING) {
            iMin = Math.max(iMin, 3);
        } else if (fragment.mRemoving) {
            iMin = fragment.isInBackStack() ? Math.min(iMin, 1) : Math.min(iMin, -1);
        }
        if (fragment.mDeferStart && fragment.mState < 5) {
            iMin = Math.min(iMin, 4);
        }
        if (fragment.mTransitioning) {
            iMin = Math.max(iMin, 3);
        }
        if (FragmentManagerImpl.isLoggingEnabled(2)) {
            Objects.toString(fragment);
        }
        return iMin;
    }

    public final void create() {
        FragmentLifecycleCallbacksDispatcher fragmentLifecycleCallbacksDispatcher = this.mDispatcher;
        Fragment fragment = this.mFragment;
        if (FragmentManagerImpl.isLoggingEnabled(3)) {
            Log.d("FragmentManager", "moveto CREATED: " + fragment);
        }
        Bundle bundle = fragment.mSavedFragmentState;
        Bundle bundle2 = bundle != null ? bundle.getBundle("savedInstanceState") : null;
        if (fragment.mIsCreated) {
            fragment.mState = 1;
            fragment.restoreChildFragmentState();
            return;
        }
        fragmentLifecycleCallbacksDispatcher.dispatchOnFragmentPreCreated(false);
        fragment.mChildFragmentManager.noteStateNotSaved();
        fragment.mState = 1;
        fragment.mCalled = false;
        LifecycleRegistry lifecycleRegistry = fragment.mLifecycleRegistry;
        Fragment.AnonymousClass6 anonymousClass6 = new Fragment.AnonymousClass6();
        anonymousClass6.this$0 = fragment;
        VarHandle.storeStoreFence();
        lifecycleRegistry.addObserver(anonymousClass6);
        fragment.onCreate(bundle2);
        fragment.mIsCreated = true;
        if (fragment.mCalled) {
            fragment.mLifecycleRegistry.handleLifecycleEvent(Lifecycle.Event.ON_CREATE);
            fragmentLifecycleCallbacksDispatcher.dispatchOnFragmentCreated(false);
        } else {
            throw new SuperNotCalledException("Fragment " + fragment + " did not call through to super.onCreate()");
        }
    }

    public final void createView() {
        String resourceName;
        Fragment fragment = this.mFragment;
        if (fragment.mFromLayout) {
            return;
        }
        if (FragmentManagerImpl.isLoggingEnabled(3)) {
            Log.d("FragmentManager", "moveto CREATE_VIEW: " + fragment);
        }
        Bundle bundle = fragment.mSavedFragmentState;
        Bundle bundle2 = bundle != null ? bundle.getBundle("savedInstanceState") : null;
        LayoutInflater layoutInflaterOnGetLayoutInflater = fragment.onGetLayoutInflater(bundle2);
        fragment.mLayoutInflater = layoutInflaterOnGetLayoutInflater;
        ViewGroup viewGroup = fragment.mContainer;
        if (viewGroup == null) {
            int i = fragment.mContainerId;
            if (i == 0) {
                viewGroup = null;
            } else {
                if (i == -1) {
                    throw new IllegalArgumentException("Cannot create fragment " + fragment + " for a container view with no id");
                }
                viewGroup = (ViewGroup) fragment.mFragmentManager.mContainer.onFindViewById(i);
                if (viewGroup == null) {
                    if (!fragment.mRestored && !fragment.mInDynamicContainer) {
                        try {
                            resourceName = fragment.requireContext().getResources().getResourceName(fragment.mContainerId);
                        } catch (Resources.NotFoundException unused) {
                            resourceName = "unknown";
                        }
                        throw new IllegalArgumentException("No view found for id 0x" + Integer.toHexString(fragment.mContainerId) + " (" + resourceName + ") for fragment " + fragment);
                    }
                } else if (!(viewGroup instanceof FragmentContainerView)) {
                    FragmentStrictMode.Policy policy = FragmentStrictMode.defaultPolicy;
                    WrongFragmentContainerViolation wrongFragmentContainerViolation = new WrongFragmentContainerViolation(fragment, viewGroup);
                    FragmentStrictMode.logIfDebuggingEnabled(wrongFragmentContainerViolation);
                    FragmentStrictMode.Policy nearestPolicy = FragmentStrictMode.getNearestPolicy(fragment);
                    if (nearestPolicy.flags.contains(FragmentStrictMode.Flag.DETECT_WRONG_FRAGMENT_CONTAINER) && FragmentStrictMode.shouldHandlePolicyViolation(nearestPolicy, fragment.getClass(), WrongFragmentContainerViolation.class)) {
                        FragmentStrictMode.handlePolicyViolation(nearestPolicy, wrongFragmentContainerViolation);
                    }
                }
            }
        }
        fragment.mContainer = viewGroup;
        fragment.performCreateView(layoutInflaterOnGetLayoutInflater, viewGroup, bundle2);
        if (fragment.mView != null) {
            if (FragmentManagerImpl.isLoggingEnabled(3)) {
                Log.d("FragmentManager", "moveto VIEW_CREATED: " + fragment);
            }
            fragment.mView.setSaveFromParentEnabled(false);
            fragment.mView.setTag(R.id.fragment_container_view_tag, fragment);
            if (viewGroup != null) {
                addViewToContainer();
            }
            if (fragment.mHidden) {
                fragment.mView.setVisibility(8);
            }
            if (fragment.mView.isAttachedToWindow()) {
                View view = fragment.mView;
                WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
                view.requestApplyInsets();
            } else {
                View view2 = fragment.mView;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1();
                anonymousClass1.val$fragmentView = view2;
                VarHandle.storeStoreFence();
                view2.addOnAttachStateChangeListener(anonymousClass1);
            }
            Bundle bundle3 = fragment.mSavedFragmentState;
            fragment.onViewCreated(fragment.mView, bundle3 != null ? bundle3.getBundle("savedInstanceState") : null);
            fragment.mChildFragmentManager.dispatchStateChange(2);
            this.mDispatcher.dispatchOnFragmentViewCreated(false);
            int visibility = fragment.mView.getVisibility();
            fragment.ensureAnimationInfo().mPostOnViewCreatedAlpha = fragment.mView.getAlpha();
            if (fragment.mContainer != null && visibility == 0) {
                View viewFindFocus = fragment.mView.findFocus();
                if (viewFindFocus != null) {
                    fragment.ensureAnimationInfo().mFocusedView = viewFindFocus;
                    if (FragmentManagerImpl.isLoggingEnabled(2)) {
                        viewFindFocus.toString();
                        Objects.toString(fragment);
                    }
                }
                fragment.mView.setAlpha(0.0f);
            }
        }
        fragment.mState = 2;
    }

    public final void destroy() {
        Fragment fragmentFindActiveFragment;
        FragmentStore fragmentStore = this.mFragmentStore;
        Fragment fragment = this.mFragment;
        if (FragmentManagerImpl.isLoggingEnabled(3)) {
            Log.d("FragmentManager", "movefrom CREATED: " + fragment);
        }
        boolean zIsChangingConfigurations = true;
        boolean z = fragment.mRemoving && !fragment.isInBackStack();
        if (z) {
            fragmentStore.setSavedState(null, fragment.mWho);
        }
        if (!z) {
            FragmentManagerViewModel fragmentManagerViewModel = fragmentStore.mNonConfig;
            if (!((fragmentManagerViewModel.mRetainedFragments.containsKey(fragment.mWho) && fragmentManagerViewModel.mStateAutomaticallySaved) ? fragmentManagerViewModel.mHasBeenCleared : true)) {
                String str = fragment.mTargetWho;
                if (str != null && (fragmentFindActiveFragment = fragmentStore.findActiveFragment(str)) != null && fragmentFindActiveFragment.mRetainInstance) {
                    fragment.mTarget = fragmentFindActiveFragment;
                }
                fragment.mState = 0;
                return;
            }
        }
        FragmentActivity.HostCallbacks hostCallbacks = fragment.mHost;
        if (hostCallbacks != null) {
            zIsChangingConfigurations = fragmentStore.mNonConfig.mHasBeenCleared;
        } else {
            FragmentActivity fragmentActivity = hostCallbacks.context;
            if (fragmentActivity != null) {
                zIsChangingConfigurations = true ^ fragmentActivity.isChangingConfigurations();
            }
        }
        if (z || zIsChangingConfigurations) {
            fragmentStore.mNonConfig.clearNonConfigState(fragment, false);
        }
        fragment.mChildFragmentManager.dispatchDestroy();
        fragment.mLifecycleRegistry.handleLifecycleEvent(Lifecycle.Event.ON_DESTROY);
        fragment.mState = 0;
        fragment.mCalled = false;
        fragment.mIsCreated = false;
        fragment.onDestroy();
        if (!fragment.mCalled) {
            throw new SuperNotCalledException("Fragment " + fragment + " did not call through to super.onDestroy()");
        }
        this.mDispatcher.dispatchOnFragmentDestroyed(false);
        for (FragmentStateManager fragmentStateManager : fragmentStore.getActiveFragmentStateManagers()) {
            if (fragmentStateManager != null) {
                Fragment fragment2 = fragmentStateManager.mFragment;
                if (fragment.mWho.equals(fragment2.mTargetWho)) {
                    fragment2.mTarget = fragment;
                    fragment2.mTargetWho = null;
                }
            }
        }
        String str2 = fragment.mTargetWho;
        if (str2 != null) {
            fragment.mTarget = fragmentStore.findActiveFragment(str2);
        }
        fragmentStore.makeInactive(this);
    }

    public final void destroyFragmentView() {
        View view;
        Fragment fragment = this.mFragment;
        if (FragmentManagerImpl.isLoggingEnabled(3)) {
            Log.d("FragmentManager", "movefrom CREATE_VIEW: " + fragment);
        }
        ViewGroup viewGroup = fragment.mContainer;
        if (viewGroup != null && (view = fragment.mView) != null) {
            viewGroup.removeView(view);
        }
        fragment.mChildFragmentManager.dispatchStateChange(1);
        if (fragment.mView != null) {
            FragmentViewLifecycleOwner fragmentViewLifecycleOwner = fragment.mViewLifecycleOwner;
            fragmentViewLifecycleOwner.initialize();
            if (fragmentViewLifecycleOwner.mLifecycleRegistry.state.isAtLeast(Lifecycle.State.CREATED)) {
                fragment.mViewLifecycleOwner.handleLifecycleEvent(Lifecycle.Event.ON_DESTROY);
            }
        }
        fragment.mState = 1;
        fragment.mCalled = false;
        fragment.onDestroyView();
        if (!fragment.mCalled) {
            throw new SuperNotCalledException("Fragment " + fragment + " did not call through to super.onDestroyView()");
        }
        SparseArrayCompat sparseArrayCompat = LoaderManagerImpl.getInstance(fragment).mLoaderViewModel.mLoaders;
        if (sparseArrayCompat.size > 0) {
            sparseArrayCompat.valueAt(0).getClass();
            throw new ClassCastException();
        }
        fragment.mPerformedCreateView = false;
        this.mDispatcher.dispatchOnFragmentViewDestroyed(false);
        fragment.mContainer = null;
        fragment.mView = null;
        fragment.mViewLifecycleOwner = null;
        fragment.mViewLifecycleOwnerLiveData.setValue(null);
        fragment.mInLayout = false;
    }

    public final void detach() {
        Fragment fragment = this.mFragment;
        if (FragmentManagerImpl.isLoggingEnabled(3)) {
            Log.d("FragmentManager", "movefrom ATTACHED: " + fragment);
        }
        fragment.mState = -1;
        fragment.mCalled = false;
        fragment.onDetach();
        fragment.mLayoutInflater = null;
        if (!fragment.mCalled) {
            throw new SuperNotCalledException("Fragment " + fragment + " did not call through to super.onDetach()");
        }
        FragmentManagerImpl fragmentManagerImpl = fragment.mChildFragmentManager;
        if (!fragmentManagerImpl.mDestroyed) {
            fragmentManagerImpl.dispatchDestroy();
            fragment.mChildFragmentManager = new FragmentManagerImpl();
        }
        this.mDispatcher.dispatchOnFragmentDetached(false);
        fragment.mState = -1;
        fragment.mHost = null;
        fragment.mParentFragment = null;
        fragment.mFragmentManager = null;
        if (!fragment.mRemoving || fragment.isInBackStack()) {
            FragmentManagerViewModel fragmentManagerViewModel = this.mFragmentStore.mNonConfig;
            if (!((fragmentManagerViewModel.mRetainedFragments.containsKey(fragment.mWho) && fragmentManagerViewModel.mStateAutomaticallySaved) ? fragmentManagerViewModel.mHasBeenCleared : true)) {
                return;
            }
        }
        if (FragmentManagerImpl.isLoggingEnabled(3)) {
            Log.d("FragmentManager", "initState called for fragment: " + fragment);
        }
        fragment.initState();
    }

    public final void ensureInflatedView() {
        Fragment fragment = this.mFragment;
        if (fragment.mFromLayout && fragment.mInLayout && !fragment.mPerformedCreateView) {
            if (FragmentManagerImpl.isLoggingEnabled(3)) {
                Log.d("FragmentManager", "moveto CREATE_VIEW: " + fragment);
            }
            Bundle bundle = fragment.mSavedFragmentState;
            Bundle bundle2 = bundle != null ? bundle.getBundle("savedInstanceState") : null;
            LayoutInflater layoutInflaterOnGetLayoutInflater = fragment.onGetLayoutInflater(bundle2);
            fragment.mLayoutInflater = layoutInflaterOnGetLayoutInflater;
            fragment.performCreateView(layoutInflaterOnGetLayoutInflater, null, bundle2);
            View view = fragment.mView;
            if (view != null) {
                view.setSaveFromParentEnabled(false);
                fragment.mView.setTag(R.id.fragment_container_view_tag, fragment);
                if (fragment.mHidden) {
                    fragment.mView.setVisibility(8);
                }
                Bundle bundle3 = fragment.mSavedFragmentState;
                fragment.onViewCreated(fragment.mView, bundle3 != null ? bundle3.getBundle("savedInstanceState") : null);
                fragment.mChildFragmentManager.dispatchStateChange(2);
                this.mDispatcher.dispatchOnFragmentViewCreated(false);
                fragment.mState = 2;
            }
        }
    }

    public final void moveToExpectedState() {
        ViewGroup viewGroup;
        DefaultSpecialEffectsController defaultSpecialEffectsController;
        ViewGroup viewGroup2;
        DefaultSpecialEffectsController defaultSpecialEffectsController2;
        ViewGroup viewGroup3;
        DefaultSpecialEffectsController defaultSpecialEffectsController3;
        FragmentStore fragmentStore = this.mFragmentStore;
        Fragment fragment = this.mFragment;
        if (this.mMovingToState) {
            if (FragmentManagerImpl.isLoggingEnabled(2)) {
                Objects.toString(fragment);
                return;
            }
            return;
        }
        try {
            this.mMovingToState = true;
            boolean z = false;
            while (true) {
                int iComputeExpectedState = computeExpectedState();
                int i = fragment.mState;
                if (iComputeExpectedState == i) {
                    if (!z && i == -1 && fragment.mRemoving && !fragment.isInBackStack()) {
                        if (FragmentManagerImpl.isLoggingEnabled(3)) {
                            Log.d("FragmentManager", "Cleaning up state of never attached fragment: " + fragment);
                        }
                        fragmentStore.mNonConfig.clearNonConfigState(fragment, true);
                        fragmentStore.makeInactive(this);
                        if (FragmentManagerImpl.isLoggingEnabled(3)) {
                            Log.d("FragmentManager", "initState called for fragment: " + fragment);
                        }
                        fragment.initState();
                    }
                    if (fragment.mHiddenChanged) {
                        if (fragment.mView != null && (viewGroup = fragment.mContainer) != null) {
                            FragmentManager$4 specialEffectsControllerFactory = fragment.getParentFragmentManager().getSpecialEffectsControllerFactory();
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
                            if (fragment.mHidden) {
                                if (FragmentManagerImpl.isLoggingEnabled(2)) {
                                    Objects.toString(fragment);
                                }
                                defaultSpecialEffectsController.enqueue(SpecialEffectsController$Operation$State.GONE, SpecialEffectsController$Operation$LifecycleImpact.NONE, this);
                            } else {
                                if (FragmentManagerImpl.isLoggingEnabled(2)) {
                                    Objects.toString(fragment);
                                }
                                defaultSpecialEffectsController.enqueue(SpecialEffectsController$Operation$State.VISIBLE, SpecialEffectsController$Operation$LifecycleImpact.NONE, this);
                            }
                        }
                        FragmentManagerImpl fragmentManagerImpl = fragment.mFragmentManager;
                        if (fragmentManagerImpl != null && fragment.mAdded && FragmentManagerImpl.isMenuAvailable(fragment)) {
                            fragmentManagerImpl.mNeedMenuInvalidate = true;
                        }
                        fragment.mHiddenChanged = false;
                        fragment.mChildFragmentManager.dispatchOnHiddenChanged();
                    }
                    this.mMovingToState = false;
                    return;
                }
                if (iComputeExpectedState <= i) {
                    switch (i - 1) {
                        case -1:
                            detach();
                            break;
                        case 0:
                            destroy();
                            break;
                        case 1:
                            destroyFragmentView();
                            fragment.mState = 1;
                            break;
                        case 2:
                            fragment.mInLayout = false;
                            fragment.mState = 2;
                            break;
                        case 3:
                            if (FragmentManagerImpl.isLoggingEnabled(3)) {
                                Log.d("FragmentManager", "movefrom ACTIVITY_CREATED: " + fragment);
                            }
                            if (fragment.mView != null && fragment.mSavedViewState == null) {
                                saveViewState();
                            }
                            if (fragment.mView != null && (viewGroup2 = fragment.mContainer) != null) {
                                FragmentManager$4 specialEffectsControllerFactory2 = fragment.getParentFragmentManager().getSpecialEffectsControllerFactory();
                                Object tag2 = viewGroup2.getTag(R.id.special_effects_controller_view_tag);
                                if (tag2 instanceof DefaultSpecialEffectsController) {
                                    defaultSpecialEffectsController2 = (DefaultSpecialEffectsController) tag2;
                                } else {
                                    specialEffectsControllerFactory2.getClass();
                                    defaultSpecialEffectsController2 = new DefaultSpecialEffectsController();
                                    defaultSpecialEffectsController2.container = viewGroup2;
                                    defaultSpecialEffectsController2.pendingOperations = new ArrayList();
                                    defaultSpecialEffectsController2.runningOperations = new ArrayList();
                                    VarHandle.storeStoreFence();
                                    viewGroup2.setTag(R.id.special_effects_controller_view_tag, defaultSpecialEffectsController2);
                                }
                                if (FragmentManagerImpl.isLoggingEnabled(2)) {
                                    Objects.toString(fragment);
                                }
                                defaultSpecialEffectsController2.enqueue(SpecialEffectsController$Operation$State.REMOVED, SpecialEffectsController$Operation$LifecycleImpact.REMOVING, this);
                            }
                            fragment.mState = 3;
                            break;
                        case 4:
                            stop();
                            break;
                        case 5:
                            fragment.mState = 5;
                            break;
                        case 6:
                            pause();
                            break;
                    }
                } else {
                    switch (i + 1) {
                        case 0:
                            attach();
                            break;
                        case 1:
                            create();
                            break;
                        case 2:
                            ensureInflatedView();
                            createView();
                            break;
                        case 3:
                            activityCreated();
                            break;
                        case 4:
                            if (fragment.mView != null && (viewGroup3 = fragment.mContainer) != null) {
                                FragmentManager$4 specialEffectsControllerFactory3 = fragment.getParentFragmentManager().getSpecialEffectsControllerFactory();
                                Object tag3 = viewGroup3.getTag(R.id.special_effects_controller_view_tag);
                                if (tag3 instanceof DefaultSpecialEffectsController) {
                                    defaultSpecialEffectsController3 = (DefaultSpecialEffectsController) tag3;
                                } else {
                                    specialEffectsControllerFactory3.getClass();
                                    defaultSpecialEffectsController3 = new DefaultSpecialEffectsController();
                                    defaultSpecialEffectsController3.container = viewGroup3;
                                    defaultSpecialEffectsController3.pendingOperations = new ArrayList();
                                    defaultSpecialEffectsController3.runningOperations = new ArrayList();
                                    VarHandle.storeStoreFence();
                                    viewGroup3.setTag(R.id.special_effects_controller_view_tag, defaultSpecialEffectsController3);
                                }
                                int visibility = fragment.mView.getVisibility();
                                SpecialEffectsController$Operation$State.Companion.getClass();
                                SpecialEffectsController$Operation$State specialEffectsController$Operation$StateFrom = SpecialEffectsController$Operation$State.Companion.from(visibility);
                                if (FragmentManagerImpl.isLoggingEnabled(2)) {
                                    Objects.toString(fragment);
                                }
                                defaultSpecialEffectsController3.enqueue(specialEffectsController$Operation$StateFrom, SpecialEffectsController$Operation$LifecycleImpact.ADDING, this);
                            }
                            fragment.mState = 4;
                            break;
                        case 5:
                            start();
                            break;
                        case 6:
                            fragment.mState = 6;
                            break;
                        case 7:
                            resume();
                            break;
                    }
                }
                z = true;
            }
        } catch (Throwable th) {
            this.mMovingToState = false;
            throw th;
        }
    }

    public final void pause() {
        Fragment fragment = this.mFragment;
        if (FragmentManagerImpl.isLoggingEnabled(3)) {
            Log.d("FragmentManager", "movefrom RESUMED: " + fragment);
        }
        fragment.mChildFragmentManager.dispatchStateChange(5);
        if (fragment.mView != null) {
            fragment.mViewLifecycleOwner.handleLifecycleEvent(Lifecycle.Event.ON_PAUSE);
        }
        fragment.mLifecycleRegistry.handleLifecycleEvent(Lifecycle.Event.ON_PAUSE);
        fragment.mState = 6;
        fragment.mCalled = false;
        fragment.onPause();
        if (fragment.mCalled) {
            this.mDispatcher.dispatchOnFragmentPaused(false);
            return;
        }
        throw new SuperNotCalledException("Fragment " + fragment + " did not call through to super.onPause()");
    }

    public final void restoreState(ClassLoader classLoader) {
        Fragment fragment = this.mFragment;
        Bundle bundle = fragment.mSavedFragmentState;
        if (bundle == null) {
            return;
        }
        bundle.setClassLoader(classLoader);
        if (fragment.mSavedFragmentState.getBundle("savedInstanceState") == null) {
            fragment.mSavedFragmentState.putBundle("savedInstanceState", new Bundle());
        }
        try {
            fragment.mSavedViewState = fragment.mSavedFragmentState.getSparseParcelableArray("viewState");
            fragment.mSavedViewRegistryState = fragment.mSavedFragmentState.getBundle("viewRegistryState");
            FragmentState fragmentState = (FragmentState) fragment.mSavedFragmentState.getParcelable(WeatherData.STATE_KEY);
            if (fragmentState != null) {
                fragment.mTargetWho = fragmentState.mTargetWho;
                fragment.mTargetRequestCode = fragmentState.mTargetRequestCode;
                fragment.mUserVisibleHint = fragmentState.mUserVisibleHint;
            }
            if (fragment.mUserVisibleHint) {
                return;
            }
            fragment.mDeferStart = true;
        } catch (BadParcelableException e) {
            throw new IllegalStateException("Failed to restore view hierarchy state for fragment " + fragment, e);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0040  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void resume() {
        /*
            r6 = this;
            androidx.fragment.app.Fragment r0 = r6.mFragment
            r1 = 3
            boolean r1 = androidx.fragment.app.FragmentManagerImpl.isLoggingEnabled(r1)
            if (r1 == 0) goto L1c
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "moveto RESUMED: "
            r1.<init>(r2)
            r1.append(r0)
            java.lang.String r1 = r1.toString()
            java.lang.String r2 = "FragmentManager"
            android.util.Log.d(r2, r1)
        L1c:
            androidx.fragment.app.Fragment$AnimationInfo r1 = r0.mAnimationInfo
            r2 = 0
            if (r1 != 0) goto L23
            r1 = r2
            goto L25
        L23:
            android.view.View r1 = r1.mFocusedView
        L25:
            if (r1 == 0) goto L55
            android.view.View r3 = r0.mView
            if (r1 != r3) goto L2c
            goto L36
        L2c:
            android.view.ViewParent r3 = r1.getParent()
        L30:
            if (r3 == 0) goto L55
            android.view.View r4 = r0.mView
            if (r3 != r4) goto L50
        L36:
            r1.requestFocus()
            r3 = 2
            boolean r3 = androidx.fragment.app.FragmentManagerImpl.isLoggingEnabled(r3)
            if (r3 == 0) goto L55
            r1.toString()
            java.util.Objects.toString(r0)
            android.view.View r1 = r0.mView
            android.view.View r1 = r1.findFocus()
            java.util.Objects.toString(r1)
            goto L55
        L50:
            android.view.ViewParent r3 = r3.getParent()
            goto L30
        L55:
            androidx.fragment.app.Fragment$AnimationInfo r1 = r0.ensureAnimationInfo()
            r1.mFocusedView = r2
            androidx.fragment.app.FragmentManagerImpl r1 = r0.mChildFragmentManager
            r1.noteStateNotSaved()
            androidx.fragment.app.FragmentManagerImpl r1 = r0.mChildFragmentManager
            r3 = 1
            r1.execPendingActions(r3)
            r1 = 7
            r0.mState = r1
            r3 = 0
            r0.mCalled = r3
            r0.onResume()
            boolean r4 = r0.mCalled
            if (r4 == 0) goto La3
            androidx.lifecycle.LifecycleRegistry r4 = r0.mLifecycleRegistry
            androidx.lifecycle.Lifecycle$Event r5 = androidx.lifecycle.Lifecycle.Event.ON_RESUME
            r4.handleLifecycleEvent(r5)
            android.view.View r4 = r0.mView
            if (r4 == 0) goto L83
            androidx.fragment.app.FragmentViewLifecycleOwner r4 = r0.mViewLifecycleOwner
            r4.handleLifecycleEvent(r5)
        L83:
            androidx.fragment.app.FragmentManagerImpl r4 = r0.mChildFragmentManager
            r4.mStateSaved = r3
            r4.mStopped = r3
            androidx.fragment.app.FragmentManagerViewModel r5 = r4.mNonConfig
            r5.mIsStateSaved = r3
            r4.dispatchStateChange(r1)
            androidx.fragment.app.FragmentLifecycleCallbacksDispatcher r1 = r6.mDispatcher
            r1.dispatchOnFragmentResumed(r3)
            androidx.fragment.app.FragmentStore r6 = r6.mFragmentStore
            java.lang.String r1 = r0.mWho
            r6.setSavedState(r2, r1)
            r0.mSavedFragmentState = r2
            r0.mSavedViewState = r2
            r0.mSavedViewRegistryState = r2
            return
        La3:
            androidx.fragment.app.SuperNotCalledException r6 = new androidx.fragment.app.SuperNotCalledException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Fragment "
            r1.<init>(r2)
            r1.append(r0)
            java.lang.String r0 = " did not call through to super.onResume()"
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            r6.<init>(r0)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.FragmentStateManager.resume():void");
    }

    public final void saveViewState() {
        Fragment fragment = this.mFragment;
        if (fragment.mView == null) {
            return;
        }
        if (FragmentManagerImpl.isLoggingEnabled(2)) {
            Objects.toString(fragment);
            Objects.toString(fragment.mView);
        }
        SparseArray<Parcelable> sparseArray = new SparseArray<>();
        fragment.mView.saveHierarchyState(sparseArray);
        if (sparseArray.size() > 0) {
            fragment.mSavedViewState = sparseArray;
        }
        Bundle bundle = new Bundle();
        fragment.mViewLifecycleOwner.mSavedStateRegistryController.performSave(bundle);
        if (bundle.isEmpty()) {
            return;
        }
        fragment.mSavedViewRegistryState = bundle;
    }

    public final void start() {
        Fragment fragment = this.mFragment;
        if (FragmentManagerImpl.isLoggingEnabled(3)) {
            Log.d("FragmentManager", "moveto STARTED: " + fragment);
        }
        fragment.mChildFragmentManager.noteStateNotSaved();
        fragment.mChildFragmentManager.execPendingActions(true);
        fragment.mState = 5;
        fragment.mCalled = false;
        fragment.onStart();
        if (!fragment.mCalled) {
            throw new SuperNotCalledException("Fragment " + fragment + " did not call through to super.onStart()");
        }
        LifecycleRegistry lifecycleRegistry = fragment.mLifecycleRegistry;
        Lifecycle.Event event = Lifecycle.Event.ON_START;
        lifecycleRegistry.handleLifecycleEvent(event);
        if (fragment.mView != null) {
            fragment.mViewLifecycleOwner.handleLifecycleEvent(event);
        }
        FragmentManagerImpl fragmentManagerImpl = fragment.mChildFragmentManager;
        fragmentManagerImpl.mStateSaved = false;
        fragmentManagerImpl.mStopped = false;
        fragmentManagerImpl.mNonConfig.mIsStateSaved = false;
        fragmentManagerImpl.dispatchStateChange(5);
        this.mDispatcher.dispatchOnFragmentStarted(false);
    }

    public final void stop() {
        Fragment fragment = this.mFragment;
        if (FragmentManagerImpl.isLoggingEnabled(3)) {
            Log.d("FragmentManager", "movefrom STARTED: " + fragment);
        }
        FragmentManagerImpl fragmentManagerImpl = fragment.mChildFragmentManager;
        fragmentManagerImpl.mStopped = true;
        fragmentManagerImpl.mNonConfig.mIsStateSaved = true;
        fragmentManagerImpl.dispatchStateChange(4);
        if (fragment.mView != null) {
            fragment.mViewLifecycleOwner.handleLifecycleEvent(Lifecycle.Event.ON_STOP);
        }
        fragment.mLifecycleRegistry.handleLifecycleEvent(Lifecycle.Event.ON_STOP);
        fragment.mState = 4;
        fragment.mCalled = false;
        fragment.onStop();
        if (fragment.mCalled) {
            this.mDispatcher.dispatchOnFragmentStopped(false);
            return;
        }
        throw new SuperNotCalledException("Fragment " + fragment + " did not call through to super.onStop()");
    }

    /* JADX INFO: renamed from: androidx.fragment.app.FragmentStateManager$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements View.OnAttachStateChangeListener {
        public /* synthetic */ View val$fragmentView;

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewAttachedToWindow(View view) {
            this.val$fragmentView.removeOnAttachStateChangeListener(this);
            View view2 = this.val$fragmentView;
            WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
            view2.requestApplyInsets();
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewDetachedFromWindow(View view) {
        }
    }
}
