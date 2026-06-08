package com.android.systemui.complication;

import android.widget.TextClock;
import com.android.systemui.dagger.DaggerReferenceGlobalRootComponent;
import com.android.systemui.dreams.DreamOverlayStateController;
import com.android.systemui.dreams.DreamOverlayStateController$addComplication$1;
import com.android.systemui.shared.condition.Monitor;
import com.android.systemui.util.ViewController;
import com.android.systemui.util.condition.ConditionalCoreStartable;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;
import javax.inject.Provider;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DreamClockTimeComplication implements Complication {
    public DaggerReferenceGlobalRootComponent.DreamClockTimeComplicationComponentFactory mComponentFactory;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class DreamClockTimeViewHolder {
        public Provider mLayoutParamsProvider;
        public TextClock mView;
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Registrant extends ConditionalCoreStartable {
        public final DreamClockTimeComplication mComplication;
        public final DreamOverlayStateController mDreamOverlayStateController;

        public Registrant(DreamOverlayStateController dreamOverlayStateController, DreamClockTimeComplication dreamClockTimeComplication, Monitor monitor) {
            super(monitor);
            this.mDreamOverlayStateController = dreamOverlayStateController;
            this.mComplication = dreamClockTimeComplication;
        }

        @Override // com.android.systemui.util.condition.ConditionalCoreStartable
        public final void onStart() {
            DreamOverlayStateController dreamOverlayStateController = this.mDreamOverlayStateController;
            Executor executor = dreamOverlayStateController.executor;
            DreamOverlayStateController$addComplication$1 dreamOverlayStateController$addComplication$1 = new DreamOverlayStateController$addComplication$1(0);
            dreamOverlayStateController$addComplication$1.this$0 = dreamOverlayStateController;
            dreamOverlayStateController$addComplication$1.$complication = this.mComplication;
            VarHandle.storeStoreFence();
            executor.execute(dreamOverlayStateController$addComplication$1);
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class DreamClockTimeViewController extends ViewController {
        @Override // com.android.systemui.util.ViewController
        public final void onViewAttached() {
        }

        @Override // com.android.systemui.util.ViewController
        public final void onViewDetached() {
        }
    }
}
