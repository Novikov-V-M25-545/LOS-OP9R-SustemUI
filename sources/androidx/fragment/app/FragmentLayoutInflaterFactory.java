package androidx.fragment.app;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.foundation.gestures.ContentInViewNode$Request$$ExternalSyntheticOutline0;
import androidx.fragment.R$styleable;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.strictmode.FragmentStrictMode;
import androidx.fragment.app.strictmode.FragmentTagUsageViolation;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class FragmentLayoutInflaterFactory implements LayoutInflater.Factory2 {
    public FragmentManagerImpl mFragmentManager;

    @Override // android.view.LayoutInflater.Factory
    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }

    @Override // android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        boolean zIsAssignableFrom;
        FragmentStateManager fragmentStateManagerCreateOrGetFragmentStateManager;
        View view2;
        if (FragmentContainerView.class.getName().equals(str)) {
            FragmentManagerImpl fragmentManagerImpl = this.mFragmentManager;
            FragmentContainerView fragmentContainerView = new FragmentContainerView(context, attributeSet);
            fragmentContainerView.disappearingFragmentChildren = new ArrayList();
            fragmentContainerView.transitioningFragmentViews = new ArrayList();
            fragmentContainerView.drawDisappearingViewsFirst = true;
            String classAttribute = attributeSet.getClassAttribute();
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.FragmentContainerView, 0, 0);
            if (classAttribute == null) {
                classAttribute = typedArrayObtainStyledAttributes.getString(0);
            }
            String string = typedArrayObtainStyledAttributes.getString(1);
            typedArrayObtainStyledAttributes.recycle();
            int id = fragmentContainerView.getId();
            Fragment fragmentFindFragmentById = fragmentManagerImpl.findFragmentById(id);
            if (classAttribute != null && fragmentFindFragmentById == null) {
                if (id == -1) {
                    throw new IllegalStateException(ContentInViewNode$Request$$ExternalSyntheticOutline0.m("FragmentContainerView must have an android:id to add Fragment ", classAttribute, string != null ? " with tag ".concat(string) : ""));
                }
                FragmentManager$3 fragmentFactory = fragmentManagerImpl.getFragmentFactory();
                context.getClassLoader();
                Fragment fragmentInstantiate = fragmentFactory.instantiate(classAttribute);
                fragmentInstantiate.mFragmentId = id;
                fragmentInstantiate.mContainerId = id;
                fragmentInstantiate.mTag = string;
                fragmentInstantiate.mFragmentManager = fragmentManagerImpl;
                FragmentActivity.HostCallbacks hostCallbacks = fragmentManagerImpl.mHost;
                fragmentInstantiate.mHost = hostCallbacks;
                fragmentInstantiate.mCalled = true;
                if ((hostCallbacks == null ? null : hostCallbacks.activity) != null) {
                    fragmentInstantiate.mCalled = true;
                }
                BackStackRecord backStackRecord = new BackStackRecord(fragmentManagerImpl);
                backStackRecord.mReorderingAllowed = true;
                fragmentInstantiate.mContainer = fragmentContainerView;
                fragmentInstantiate.mInDynamicContainer = true;
                backStackRecord.doAddOp(fragmentContainerView.getId(), fragmentInstantiate, string, 1);
                if (backStackRecord.mAddToBackStack) {
                    throw new IllegalStateException("This transaction is already being added to the back stack");
                }
                backStackRecord.mAllowAddToBackStack = false;
                FragmentManagerImpl fragmentManagerImpl2 = backStackRecord.mManager;
                if (fragmentManagerImpl2.mHost != null && !fragmentManagerImpl2.mDestroyed) {
                    fragmentManagerImpl2.ensureExecReady(true);
                    BackStackRecord backStackRecord2 = fragmentManagerImpl2.mTransitioningOp;
                    if (backStackRecord2 != null) {
                        backStackRecord2.mCommitted = false;
                        backStackRecord2.collapseOps();
                        if (FragmentManagerImpl.isLoggingEnabled(3)) {
                            Log.d("FragmentManager", "Reversing mTransitioningOp " + fragmentManagerImpl2.mTransitioningOp + " as part of execSingleAction for action " + backStackRecord);
                        }
                        fragmentManagerImpl2.mTransitioningOp.commitInternal(false, false);
                        fragmentManagerImpl2.mTransitioningOp.generateOps(fragmentManagerImpl2.mTmpRecords, fragmentManagerImpl2.mTmpIsPop);
                        ArrayList arrayList = fragmentManagerImpl2.mTransitioningOp.mOps;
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
                        fragmentManagerImpl2.mTransitioningOp = null;
                    }
                    backStackRecord.generateOps(fragmentManagerImpl2.mTmpRecords, fragmentManagerImpl2.mTmpIsPop);
                    fragmentManagerImpl2.mExecutingActions = true;
                    try {
                        fragmentManagerImpl2.removeRedundantOperationsAndExecute(fragmentManagerImpl2.mTmpRecords, fragmentManagerImpl2.mTmpIsPop);
                        fragmentManagerImpl2.cleanupExec();
                        fragmentManagerImpl2.updateOnBackPressedCallbackEnabled();
                        if (fragmentManagerImpl2.mHavePendingDeferredStart) {
                            fragmentManagerImpl2.mHavePendingDeferredStart = false;
                            fragmentManagerImpl2.startPendingDeferredFragments();
                        }
                        fragmentManagerImpl2.mFragmentStore.mActive.values().removeAll(Collections.singleton(null));
                    } catch (Throwable th) {
                        fragmentManagerImpl2.cleanupExec();
                        throw th;
                    }
                }
            }
            for (FragmentStateManager fragmentStateManager : fragmentManagerImpl.mFragmentStore.getActiveFragmentStateManagers()) {
                Fragment fragment2 = fragmentStateManager.mFragment;
                if (fragment2.mContainerId == fragmentContainerView.getId() && (view2 = fragment2.mView) != null && view2.getParent() == null) {
                    fragment2.mContainer = fragmentContainerView;
                    fragmentStateManager.addViewToContainer();
                    fragmentStateManager.moveToExpectedState();
                }
            }
            VarHandle.storeStoreFence();
            return fragmentContainerView;
        }
        if ("fragment".equals(str)) {
            String attributeValue = attributeSet.getAttributeValue(null, "class");
            TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, R$styleable.Fragment);
            if (attributeValue == null) {
                attributeValue = typedArrayObtainStyledAttributes2.getString(0);
            }
            int resourceId = typedArrayObtainStyledAttributes2.getResourceId(1, -1);
            String string2 = typedArrayObtainStyledAttributes2.getString(2);
            typedArrayObtainStyledAttributes2.recycle();
            if (attributeValue != null) {
                try {
                    zIsAssignableFrom = Fragment.class.isAssignableFrom(FragmentManager$3.loadClass(context.getClassLoader(), attributeValue));
                } catch (ClassNotFoundException unused) {
                    zIsAssignableFrom = false;
                }
                if (zIsAssignableFrom) {
                    int id2 = view != null ? view.getId() : 0;
                    if (id2 == -1 && resourceId == -1 && string2 == null) {
                        throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Must specify unique android:id, android:tag, or have a parent with an id for " + attributeValue);
                    }
                    Fragment fragmentFindFragmentById2 = resourceId != -1 ? this.mFragmentManager.findFragmentById(resourceId) : null;
                    if (fragmentFindFragmentById2 == null && string2 != null) {
                        fragmentFindFragmentById2 = this.mFragmentManager.findFragmentByTag(string2);
                    }
                    if (fragmentFindFragmentById2 == null && id2 != -1) {
                        fragmentFindFragmentById2 = this.mFragmentManager.findFragmentById(id2);
                    }
                    if (fragmentFindFragmentById2 == null) {
                        FragmentManager$3 fragmentFactory2 = this.mFragmentManager.getFragmentFactory();
                        context.getClassLoader();
                        fragmentFindFragmentById2 = fragmentFactory2.instantiate(attributeValue);
                        fragmentFindFragmentById2.mFromLayout = true;
                        fragmentFindFragmentById2.mFragmentId = resourceId != 0 ? resourceId : id2;
                        fragmentFindFragmentById2.mContainerId = id2;
                        fragmentFindFragmentById2.mTag = string2;
                        fragmentFindFragmentById2.mInLayout = true;
                        FragmentManagerImpl fragmentManagerImpl3 = this.mFragmentManager;
                        fragmentFindFragmentById2.mFragmentManager = fragmentManagerImpl3;
                        FragmentActivity.HostCallbacks hostCallbacks2 = fragmentManagerImpl3.mHost;
                        fragmentFindFragmentById2.mHost = hostCallbacks2;
                        FragmentActivity fragmentActivity = hostCallbacks2.context;
                        fragmentFindFragmentById2.mCalled = true;
                        if ((hostCallbacks2 != null ? hostCallbacks2.activity : null) != null) {
                            fragmentFindFragmentById2.mCalled = true;
                        }
                        fragmentStateManagerCreateOrGetFragmentStateManager = fragmentManagerImpl3.addFragment(fragmentFindFragmentById2);
                        if (FragmentManagerImpl.isLoggingEnabled(2)) {
                            fragmentFindFragmentById2.toString();
                            Integer.toHexString(resourceId);
                        }
                    } else {
                        if (fragmentFindFragmentById2.mInLayout) {
                            throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Duplicate id 0x" + Integer.toHexString(resourceId) + ", tag " + string2 + ", or parent id 0x" + Integer.toHexString(id2) + " with another fragment for " + attributeValue);
                        }
                        fragmentFindFragmentById2.mInLayout = true;
                        FragmentManagerImpl fragmentManagerImpl4 = this.mFragmentManager;
                        fragmentFindFragmentById2.mFragmentManager = fragmentManagerImpl4;
                        FragmentActivity.HostCallbacks hostCallbacks3 = fragmentManagerImpl4.mHost;
                        fragmentFindFragmentById2.mHost = hostCallbacks3;
                        FragmentActivity fragmentActivity2 = hostCallbacks3.context;
                        fragmentFindFragmentById2.mCalled = true;
                        if ((hostCallbacks3 != null ? hostCallbacks3.activity : null) != null) {
                            fragmentFindFragmentById2.mCalled = true;
                        }
                        fragmentStateManagerCreateOrGetFragmentStateManager = fragmentManagerImpl4.createOrGetFragmentStateManager(fragmentFindFragmentById2);
                        if (FragmentManagerImpl.isLoggingEnabled(2)) {
                            fragmentFindFragmentById2.toString();
                            Integer.toHexString(resourceId);
                        }
                    }
                    ViewGroup viewGroup = (ViewGroup) view;
                    FragmentStrictMode.Policy policy = FragmentStrictMode.defaultPolicy;
                    FragmentTagUsageViolation fragmentTagUsageViolation = new FragmentTagUsageViolation(fragmentFindFragmentById2, viewGroup);
                    FragmentStrictMode.logIfDebuggingEnabled(fragmentTagUsageViolation);
                    FragmentStrictMode.Policy nearestPolicy = FragmentStrictMode.getNearestPolicy(fragmentFindFragmentById2);
                    if (nearestPolicy.flags.contains(FragmentStrictMode.Flag.DETECT_FRAGMENT_TAG_USAGE) && FragmentStrictMode.shouldHandlePolicyViolation(nearestPolicy, fragmentFindFragmentById2.getClass(), FragmentTagUsageViolation.class)) {
                        FragmentStrictMode.handlePolicyViolation(nearestPolicy, fragmentTagUsageViolation);
                    }
                    fragmentFindFragmentById2.mContainer = viewGroup;
                    fragmentStateManagerCreateOrGetFragmentStateManager.moveToExpectedState();
                    fragmentStateManagerCreateOrGetFragmentStateManager.ensureInflatedView();
                    View view3 = fragmentFindFragmentById2.mView;
                    if (view3 == null) {
                        throw new IllegalStateException(ContentInViewNode$Request$$ExternalSyntheticOutline0.m("Fragment ", attributeValue, " did not create a view."));
                    }
                    if (resourceId != 0) {
                        view3.setId(resourceId);
                    }
                    if (fragmentFindFragmentById2.mView.getTag() == null) {
                        fragmentFindFragmentById2.mView.setTag(string2);
                    }
                    View view4 = fragmentFindFragmentById2.mView;
                    AnonymousClass1 anonymousClass1 = new AnonymousClass1();
                    anonymousClass1.this$0 = this;
                    anonymousClass1.val$fragmentStateManager = fragmentStateManagerCreateOrGetFragmentStateManager;
                    VarHandle.storeStoreFence();
                    view4.addOnAttachStateChangeListener(anonymousClass1);
                    return fragmentFindFragmentById2.mView;
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: androidx.fragment.app.FragmentLayoutInflaterFactory$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements View.OnAttachStateChangeListener {
        public /* synthetic */ FragmentLayoutInflaterFactory this$0;
        public /* synthetic */ FragmentStateManager val$fragmentStateManager;

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewAttachedToWindow(View view) {
            DefaultSpecialEffectsController defaultSpecialEffectsController;
            FragmentStateManager fragmentStateManager = this.val$fragmentStateManager;
            Fragment fragment = fragmentStateManager.mFragment;
            fragmentStateManager.moveToExpectedState();
            ViewGroup viewGroup = (ViewGroup) fragment.mView.getParent();
            FragmentManager$4 specialEffectsControllerFactory = this.this$0.mFragmentManager.getSpecialEffectsControllerFactory();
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
            defaultSpecialEffectsController.forceCompleteAllOperations();
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewDetachedFromWindow(View view) {
        }
    }
}
