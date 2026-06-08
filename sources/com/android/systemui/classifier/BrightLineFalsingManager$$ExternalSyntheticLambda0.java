package com.android.systemui.classifier;

import com.android.systemui.classifier.FalsingClassifier;
import com.android.systemui.plugins.FalsingManager;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class BrightLineFalsingManager$$ExternalSyntheticLambda0 implements Consumer {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ BrightLineFalsingManager$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                ((FalsingManager.FalsingTapListener) obj).onAdditionalTapRequired();
                break;
            case 1:
                FalsingClassifier falsingClassifier = (FalsingClassifier) obj;
                FalsingDataProvider falsingDataProvider = falsingClassifier.mDataProvider;
                falsingDataProvider.mMotionEventListeners.remove(falsingClassifier.mMotionEventListener);
                break;
            case 2:
                ((FalsingClassifier) obj).onSessionEnded();
                break;
            case 3:
                ((FalsingClassifier) obj).onSessionStarted();
                break;
            case 4:
                ((FalsingManager.FalsingBeliefListener) obj).onFalse();
                break;
            default:
                FalsingClassifier.Result result = (FalsingClassifier.Result) obj;
                if (result.mFalsed) {
                    BrightLineFalsingManager.logInfo(result.getReason());
                }
                break;
        }
    }
}
