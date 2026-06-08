package androidx.profileinstaller;

import android.content.Context;
import android.view.Choreographer;
import androidx.startup.Initializer;
import java.lang.invoke.VarHandle;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public class ProfileInstallerInitializer implements Initializer {

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Result {
    }

    @Override // androidx.startup.Initializer
    public final Object create(Context context) {
        Context applicationContext = context.getApplicationContext();
        Choreographer choreographer = Choreographer.getInstance();
        ProfileInstallerInitializer$$ExternalSyntheticLambda0 profileInstallerInitializer$$ExternalSyntheticLambda0 = new ProfileInstallerInitializer$$ExternalSyntheticLambda0();
        profileInstallerInitializer$$ExternalSyntheticLambda0.f$0 = this;
        profileInstallerInitializer$$ExternalSyntheticLambda0.f$1 = applicationContext;
        VarHandle.storeStoreFence();
        choreographer.postFrameCallback(profileInstallerInitializer$$ExternalSyntheticLambda0);
        return new Result();
    }

    @Override // androidx.startup.Initializer
    public final List dependencies() {
        return Collections.EMPTY_LIST;
    }
}
