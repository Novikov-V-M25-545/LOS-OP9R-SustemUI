package androidx.fragment.app;

import java.util.ArrayList;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class FragmentManager$PopBackStackState implements FragmentManager$OpGenerator {
    public int mId;
    public /* synthetic */ FragmentManagerImpl this$0;

    @Override // androidx.fragment.app.FragmentManager$OpGenerator
    public final boolean generateOps(ArrayList arrayList, ArrayList arrayList2) {
        int i = this.mId;
        FragmentManagerImpl fragmentManagerImpl = this.this$0;
        Fragment fragment = fragmentManagerImpl.mPrimaryNav;
        if (fragment == null || i >= 0 || !fragment.getChildFragmentManager().popBackStackImmediate$1()) {
            return fragmentManagerImpl.popBackStackState(arrayList, arrayList2, i, 1);
        }
        return false;
    }
}
