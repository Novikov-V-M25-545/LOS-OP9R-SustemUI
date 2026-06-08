package androidx.activity.result;

import android.util.Log;
import androidx.activity.ComponentActivity$activityResultRegistry$1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ActivityResultRegistry$register$3 {
    public /* synthetic */ String $key;
    public /* synthetic */ ComponentActivity$activityResultRegistry$1 this$0;

    public final void unregister() {
        Integer num;
        ComponentActivity$activityResultRegistry$1 componentActivity$activityResultRegistry$1 = this.this$0;
        String str = this.$key;
        if (!componentActivity$activityResultRegistry$1.launchedKeys.contains(str) && (num = (Integer) componentActivity$activityResultRegistry$1.keyToRc.remove(str)) != null) {
            componentActivity$activityResultRegistry$1.rcToKey.remove(num);
        }
        componentActivity$activityResultRegistry$1.keyToCallback.remove(str);
        if (componentActivity$activityResultRegistry$1.parsedPendingResults.containsKey(str)) {
            StringBuilder sbM = ActivityResultRegistry$register$3$$ExternalSyntheticOutline0.m("Dropping pending result for request ", str, ": ");
            sbM.append(componentActivity$activityResultRegistry$1.parsedPendingResults.get(str));
            Log.w("ActivityResultRegistry", sbM.toString());
            componentActivity$activityResultRegistry$1.parsedPendingResults.remove(str);
        }
        if (componentActivity$activityResultRegistry$1.pendingResults.containsKey(str)) {
            Log.w("ActivityResultRegistry", "Dropping pending result for request " + str + ": " + ((ActivityResult) componentActivity$activityResultRegistry$1.pendingResults.getParcelable(str, ActivityResult.class)));
            componentActivity$activityResultRegistry$1.pendingResults.remove(str);
        }
        if (componentActivity$activityResultRegistry$1.keyToLifecycleContainers.get(str) != null) {
            throw new ClassCastException();
        }
    }
}
