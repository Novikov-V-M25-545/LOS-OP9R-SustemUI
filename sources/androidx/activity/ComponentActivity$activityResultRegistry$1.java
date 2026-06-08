package androidx.activity;

import android.content.Intent;
import android.os.Bundle;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultRegistry$$ExternalSyntheticLambda0;
import androidx.activity.result.ActivityResultRegistry$CallbackAndContract;
import androidx.activity.result.ActivityResultRegistry$register$3;
import androidx.activity.result.contract.ActivityResultContract;
import androidx.fragment.app.FragmentManager$8;
import java.lang.invoke.VarHandle;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.sequences.ConstrainedOnceSequence;
import kotlin.sequences.GeneratorSequence;
import kotlin.sequences.SequencesKt__SequencesKt$$ExternalSyntheticLambda1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ComponentActivity$activityResultRegistry$1 {
    public transient Map keyToCallback;
    public Map keyToLifecycleContainers;
    public Map keyToRc;
    public List launchedKeys;
    public Map parsedPendingResults;
    public Bundle pendingResults;
    public Map rcToKey;

    public final boolean dispatchResult(int i, int i2, Intent intent) {
        String str = (String) this.rcToKey.get(Integer.valueOf(i));
        if (str == null) {
            return false;
        }
        ActivityResultRegistry$CallbackAndContract activityResultRegistry$CallbackAndContract = (ActivityResultRegistry$CallbackAndContract) this.keyToCallback.get(str);
        if ((activityResultRegistry$CallbackAndContract != null ? activityResultRegistry$CallbackAndContract.callback : null) == null || !this.launchedKeys.contains(str)) {
            this.parsedPendingResults.remove(str);
            this.pendingResults.putParcelable(str, new ActivityResult(intent, i2));
            return true;
        }
        activityResultRegistry$CallbackAndContract.callback.onActivityResult(activityResultRegistry$CallbackAndContract.contract.parseResult(intent, i2));
        this.launchedKeys.remove(str);
        return true;
    }

    public final ActivityResultRegistry$register$3 register(String str, ActivityResultContract activityResultContract, FragmentManager$8 fragmentManager$8) {
        if (((Integer) this.keyToRc.get(str)) == null) {
            ActivityResultRegistry$$ExternalSyntheticLambda0 activityResultRegistry$$ExternalSyntheticLambda0 = new ActivityResultRegistry$$ExternalSyntheticLambda0();
            SequencesKt__SequencesKt$$ExternalSyntheticLambda1 sequencesKt__SequencesKt$$ExternalSyntheticLambda1 = new SequencesKt__SequencesKt$$ExternalSyntheticLambda1();
            sequencesKt__SequencesKt$$ExternalSyntheticLambda1.f$0 = activityResultRegistry$$ExternalSyntheticLambda0;
            VarHandle.storeStoreFence();
            GeneratorSequence generatorSequence = new GeneratorSequence(activityResultRegistry$$ExternalSyntheticLambda0, sequencesKt__SequencesKt$$ExternalSyntheticLambda1);
            ConstrainedOnceSequence<Number> constrainedOnceSequence = new ConstrainedOnceSequence();
            constrainedOnceSequence.sequenceRef = new AtomicReference(generatorSequence);
            VarHandle.storeStoreFence();
            for (Number number : constrainedOnceSequence) {
                if (!this.rcToKey.containsKey(Integer.valueOf(number.intValue()))) {
                    int iIntValue = number.intValue();
                    this.rcToKey.put(Integer.valueOf(iIntValue), str);
                    this.keyToRc.put(str, Integer.valueOf(iIntValue));
                }
            }
            throw new NoSuchElementException("Sequence contains no element matching the predicate.");
        }
        Map map = this.keyToCallback;
        ActivityResultRegistry$CallbackAndContract activityResultRegistry$CallbackAndContract = new ActivityResultRegistry$CallbackAndContract();
        activityResultRegistry$CallbackAndContract.callback = fragmentManager$8;
        activityResultRegistry$CallbackAndContract.contract = activityResultContract;
        VarHandle.storeStoreFence();
        map.put(str, activityResultRegistry$CallbackAndContract);
        if (this.parsedPendingResults.containsKey(str)) {
            Object obj = this.parsedPendingResults.get(str);
            this.parsedPendingResults.remove(str);
            fragmentManager$8.onActivityResult(obj);
        }
        ActivityResult activityResult = (ActivityResult) this.pendingResults.getParcelable(str, ActivityResult.class);
        if (activityResult != null) {
            this.pendingResults.remove(str);
            fragmentManager$8.onActivityResult(activityResultContract.parseResult(activityResult.data, activityResult.resultCode));
        }
        ActivityResultRegistry$register$3 activityResultRegistry$register$3 = new ActivityResultRegistry$register$3();
        activityResultRegistry$register$3.this$0 = this;
        activityResultRegistry$register$3.$key = str;
        VarHandle.storeStoreFence();
        return activityResultRegistry$register$3;
    }
}
