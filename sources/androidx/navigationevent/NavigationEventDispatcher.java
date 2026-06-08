package androidx.navigationevent;

import androidx.activity.OnBackPressedDispatcher$$ExternalSyntheticLambda0;
import java.util.Set;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class NavigationEventDispatcher {
    public Set callbacks;
    public OnBackPressedDispatcher$$ExternalSyntheticLambda0 fallbackOnBackPressed;
    public Set inputs;
    public NavigationEventProcessor sharedProcessor;

    public final void addInput(NavigationEventInput navigationEventInput) {
        if (this.inputs.add(navigationEventInput)) {
            if (navigationEventInput.dispatcher == null) {
                this.sharedProcessor.inputs.add(navigationEventInput);
                navigationEventInput.dispatcher = this;
                navigationEventInput.onAdded(this);
            } else {
                throw new IllegalStateException(("This input is already added to dispatcher " + navigationEventInput.dispatcher + '.').toString());
            }
        }
    }
}
