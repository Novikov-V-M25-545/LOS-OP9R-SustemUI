package androidx.activity;

import androidx.navigationevent.DirectNavigationEventInput;
import androidx.navigationevent.NavigationEventDispatcher;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ComponentDialog$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ComponentDialog f$0;

    public /* synthetic */ ComponentDialog$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        ComponentDialog componentDialog = this.f$0;
        switch (i) {
            case 0:
                DirectNavigationEventInput directNavigationEventInput = new DirectNavigationEventInput();
                ((NavigationEventDispatcher) componentDialog.getOnBackPressedDispatcher().eventDispatcher$delegate.getValue()).addInput(directNavigationEventInput);
                return directNavigationEventInput;
            default:
                ComponentDialog$$ExternalSyntheticLambda2 componentDialog$$ExternalSyntheticLambda2 = new ComponentDialog$$ExternalSyntheticLambda2();
                componentDialog$$ExternalSyntheticLambda2.f$0 = componentDialog;
                VarHandle.storeStoreFence();
                return new OnBackPressedDispatcher(componentDialog$$ExternalSyntheticLambda2);
        }
    }
}
