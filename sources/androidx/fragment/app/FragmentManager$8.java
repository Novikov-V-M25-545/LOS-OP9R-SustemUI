package androidx.fragment.app;

import android.content.Intent;
import android.util.Log;
import androidx.activity.result.ActivityResult;
import androidx.constraintlayout.motion.widget.MotionLayout$$ExternalSyntheticOutline0;
import java.util.ArrayList;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class FragmentManager$8 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ FragmentManagerImpl this$0;

    public /* synthetic */ FragmentManager$8(int i) {
        this.$r8$classId = i;
    }

    public final void onActivityResult(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                ActivityResult activityResult = (ActivityResult) obj;
                FragmentManagerImpl fragmentManagerImpl = this.this$0;
                FragmentManager$LaunchedFragmentInfo fragmentManager$LaunchedFragmentInfo = (FragmentManager$LaunchedFragmentInfo) fragmentManagerImpl.mLaunchedFragments.pollLast();
                if (fragmentManager$LaunchedFragmentInfo == null) {
                    Log.w("FragmentManager", "No Activities were started for result for " + this);
                } else {
                    String str = fragmentManager$LaunchedFragmentInfo.mWho;
                    Fragment fragmentFindFragmentByWho = fragmentManagerImpl.mFragmentStore.findFragmentByWho(str);
                    if (fragmentFindFragmentByWho == null) {
                        MotionLayout$$ExternalSyntheticOutline0.m("Activity result delivered for unknown Fragment ", str, "FragmentManager");
                    } else {
                        int i = activityResult.resultCode;
                        Intent intent = activityResult.data;
                        if (FragmentManagerImpl.isLoggingEnabled(2)) {
                            fragmentFindFragmentByWho.toString();
                            Objects.toString(intent);
                        }
                    }
                }
                break;
            case 1:
                Map map = (Map) obj;
                FragmentManagerImpl fragmentManagerImpl2 = this.this$0;
                ArrayList arrayList = new ArrayList(map.values());
                int[] iArr = new int[arrayList.size()];
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    iArr[i2] = ((Boolean) arrayList.get(i2)).booleanValue() ? 0 : -1;
                }
                FragmentManager$LaunchedFragmentInfo fragmentManager$LaunchedFragmentInfo2 = (FragmentManager$LaunchedFragmentInfo) fragmentManagerImpl2.mLaunchedFragments.pollFirst();
                if (fragmentManager$LaunchedFragmentInfo2 == null) {
                    Log.w("FragmentManager", "No permissions were requested for " + this);
                } else {
                    String str2 = fragmentManager$LaunchedFragmentInfo2.mWho;
                    if (fragmentManagerImpl2.mFragmentStore.findFragmentByWho(str2) == null) {
                        MotionLayout$$ExternalSyntheticOutline0.m("Permission request result delivered for unknown Fragment ", str2, "FragmentManager");
                    }
                }
                break;
            default:
                ActivityResult activityResult2 = (ActivityResult) obj;
                FragmentManagerImpl fragmentManagerImpl3 = this.this$0;
                FragmentManager$LaunchedFragmentInfo fragmentManager$LaunchedFragmentInfo3 = (FragmentManager$LaunchedFragmentInfo) fragmentManagerImpl3.mLaunchedFragments.pollFirst();
                if (fragmentManager$LaunchedFragmentInfo3 == null) {
                    Log.w("FragmentManager", "No IntentSenders were started for " + this);
                } else {
                    String str3 = fragmentManager$LaunchedFragmentInfo3.mWho;
                    Fragment fragmentFindFragmentByWho2 = fragmentManagerImpl3.mFragmentStore.findFragmentByWho(str3);
                    if (fragmentFindFragmentByWho2 == null) {
                        MotionLayout$$ExternalSyntheticOutline0.m("Intent Sender result delivered for unknown Fragment ", str3, "FragmentManager");
                    } else {
                        int i3 = activityResult2.resultCode;
                        Intent intent2 = activityResult2.data;
                        if (FragmentManagerImpl.isLoggingEnabled(2)) {
                            fragmentFindFragmentByWho2.toString();
                            Objects.toString(intent2);
                        }
                    }
                }
                break;
        }
    }
}
