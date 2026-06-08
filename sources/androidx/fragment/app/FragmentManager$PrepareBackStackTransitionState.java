package androidx.fragment.app;

import android.util.Log;
import androidx.appcompat.view.menu.CascadingMenuPopup$$ExternalSyntheticOutline0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Objects;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class FragmentManager$PrepareBackStackTransitionState implements FragmentManager$OpGenerator {
    public /* synthetic */ FragmentManagerImpl this$0;

    @Override // androidx.fragment.app.FragmentManager$OpGenerator
    public final boolean generateOps(ArrayList arrayList, ArrayList arrayList2) {
        boolean zPopBackStackState;
        FragmentManagerImpl fragmentManagerImpl = this.this$0;
        if (FragmentManagerImpl.isLoggingEnabled(2)) {
            Objects.toString(fragmentManagerImpl.mPendingActions);
        }
        int i = 0;
        if (fragmentManagerImpl.mBackStack.isEmpty()) {
            Log.i("FragmentManager", "Ignoring call to start back stack pop because the back stack is empty.");
            zPopBackStackState = false;
        } else {
            BackStackRecord backStackRecord = (BackStackRecord) CascadingMenuPopup$$ExternalSyntheticOutline0.m(fragmentManagerImpl.mBackStack, 1);
            fragmentManagerImpl.mTransitioningOp = backStackRecord;
            ArrayList arrayList3 = backStackRecord.mOps;
            int size = arrayList3.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList3.get(i2);
                i2++;
                Fragment fragment = ((FragmentTransaction$Op) obj).mFragment;
                if (fragment != null) {
                    fragment.mTransitioning = true;
                }
            }
            zPopBackStackState = fragmentManagerImpl.popBackStackState(arrayList, arrayList2, -1, 0);
        }
        if (!fragmentManagerImpl.mBackStackChangeListeners.isEmpty() && arrayList.size() > 0) {
            ((Boolean) arrayList2.get(arrayList.size() - 1)).getClass();
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            int size2 = arrayList.size();
            int i3 = 0;
            while (i3 < size2) {
                Object obj2 = arrayList.get(i3);
                i3++;
                linkedHashSet.addAll(FragmentManagerImpl.fragmentsFromRecord((BackStackRecord) obj2));
            }
            ArrayList arrayList4 = fragmentManagerImpl.mBackStackChangeListeners;
            int size3 = arrayList4.size();
            while (i < size3) {
                Object obj3 = arrayList4.get(i);
                i++;
                if (obj3 != null) {
                    throw new ClassCastException();
                }
                Iterator it = linkedHashSet.iterator();
                if (it.hasNext()) {
                    throw null;
                }
            }
        }
        return zPopBackStackState;
    }
}
