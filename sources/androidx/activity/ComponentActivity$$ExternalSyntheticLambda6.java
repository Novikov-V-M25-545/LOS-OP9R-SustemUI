package androidx.activity;

import android.os.Bundle;
import androidx.activity.contextaware.OnContextAvailableListener;
import java.util.ArrayList;
import kotlin.jvm.internal.TypeIntrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ComponentActivity$$ExternalSyntheticLambda6 implements OnContextAvailableListener {
    public /* synthetic */ ComponentActivity f$0;

    @Override // androidx.activity.contextaware.OnContextAvailableListener
    public final void onContextAvailable() {
        ComponentActivity componentActivity = this.f$0;
        Bundle bundleConsumeRestoredStateForKey = componentActivity.savedStateRegistryController.savedStateRegistry.consumeRestoredStateForKey("android:support:activity-result");
        if (bundleConsumeRestoredStateForKey != null) {
            ComponentActivity$activityResultRegistry$1 componentActivity$activityResultRegistry$1 = componentActivity.activityResultRegistry;
            componentActivity$activityResultRegistry$1.getClass();
            ArrayList<Integer> integerArrayList = bundleConsumeRestoredStateForKey.getIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS");
            ArrayList<String> stringArrayList = bundleConsumeRestoredStateForKey.getStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS");
            if (stringArrayList == null || integerArrayList == null) {
                return;
            }
            ArrayList<String> stringArrayList2 = bundleConsumeRestoredStateForKey.getStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS");
            if (stringArrayList2 != null) {
                componentActivity$activityResultRegistry$1.launchedKeys.addAll(stringArrayList2);
            }
            Bundle bundle = bundleConsumeRestoredStateForKey.getBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT");
            if (bundle != null) {
                componentActivity$activityResultRegistry$1.pendingResults.putAll(bundle);
            }
            int size = stringArrayList.size();
            for (int i = 0; i < size; i++) {
                String str = stringArrayList.get(i);
                if (componentActivity$activityResultRegistry$1.keyToRc.containsKey(str)) {
                    Integer num = (Integer) componentActivity$activityResultRegistry$1.keyToRc.remove(str);
                    if (!componentActivity$activityResultRegistry$1.pendingResults.containsKey(str)) {
                        TypeIntrinsics.asMutableMap(componentActivity$activityResultRegistry$1.rcToKey).remove(num);
                    }
                }
                int iIntValue = integerArrayList.get(i).intValue();
                String str2 = stringArrayList.get(i);
                componentActivity$activityResultRegistry$1.rcToKey.put(Integer.valueOf(iIntValue), str2);
                componentActivity$activityResultRegistry$1.keyToRc.put(str2, Integer.valueOf(iIntValue));
            }
        }
    }
}
