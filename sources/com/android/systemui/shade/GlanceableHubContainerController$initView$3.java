package com.android.systemui.shade;

import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.log.core.Logger;
import com.android.systemui.shade.GlanceableHubContainerController;
import com.android.systemui.util.kotlin.Quad;
import java.util.function.Consumer;
import kotlin.jvm.internal.Ref$BooleanRef;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class GlanceableHubContainerController$initView$3 implements Consumer {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object this$0;

    public /* synthetic */ GlanceableHubContainerController$initView$3(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                Boolean bool = (Boolean) obj;
                ((GlanceableHubContainerController) this.this$0).anyBouncerShowing = bool.booleanValue();
                GlanceableHubContainerController glanceableHubContainerController = (GlanceableHubContainerController) this.this$0;
                if (glanceableHubContainerController.hubShowing) {
                    Logger logger = glanceableHubContainerController.logger;
                    LogMessage logMessageObtain = logger.getBuffer().obtain(logger.getTag(), LogLevel.DEBUG, new GlanceableHubContainerController$$ExternalSyntheticLambda0(4), null);
                    logMessageObtain.setBool1(bool.booleanValue());
                    logger.getBuffer().commit(logMessageObtain);
                }
                GlanceableHubContainerController.access$updateTouchHandlingState((GlanceableHubContainerController) this.this$0);
                break;
            case 1:
                Quad quad = (Quad) obj;
                boolean zBooleanValue = ((Boolean) quad.first).booleanValue();
                boolean zBooleanValue2 = ((Boolean) quad.second).booleanValue();
                boolean zBooleanValue3 = ((Boolean) quad.third).booleanValue();
                boolean zBooleanValue4 = ((Boolean) quad.fourth).booleanValue();
                GlanceableHubContainerController glanceableHubContainerController2 = (GlanceableHubContainerController) this.this$0;
                glanceableHubContainerController2.shadeConsumingTouches = zBooleanValue2;
                boolean z = true;
                glanceableHubContainerController2.shadeShowing = zBooleanValue4 || !zBooleanValue3;
                boolean z2 = zBooleanValue && !zBooleanValue2;
                boolean z3 = !zBooleanValue3 && (glanceableHubContainerController2.userNotInteractiveAtShadeFullyExpanded || z2);
                glanceableHubContainerController2.userNotInteractiveAtShadeFullyExpanded = z3;
                if (!z3 && !z2) {
                    z = false;
                }
                if (z != glanceableHubContainerController2.shadeShowingAndConsumingTouches && glanceableHubContainerController2.hubShowing) {
                    Logger logger2 = glanceableHubContainerController2.logger;
                    LogMessage logMessageObtain2 = logger2.getBuffer().obtain(logger2.getTag(), LogLevel.DEBUG, new GlanceableHubContainerController$$ExternalSyntheticLambda0(3), null);
                    logMessageObtain2.setBool1(z);
                    logger2.getBuffer().commit(logMessageObtain2);
                }
                glanceableHubContainerController2.shadeShowingAndConsumingTouches = z;
                GlanceableHubContainerController.access$updateTouchHandlingState((GlanceableHubContainerController) this.this$0);
                break;
            case 2:
                ((GlanceableHubContainerController) this.this$0).isDreaming = ((Boolean) obj).booleanValue();
                break;
            case 3:
                ((GlanceableHubContainerController) this.this$0).swipeToHubEnabled = ((Boolean) obj).booleanValue();
                break;
            case 4:
                GlanceableHubContainerController.CommunalWrapper communalWrapper = ((GlanceableHubContainerController) this.this$0).communalContainerWrapper;
                communalWrapper.getClass();
                communalWrapper.setTranslationZ(((Boolean) obj).booleanValue() ? 1.0f : 0.0f);
                break;
            case 5:
                ((GlanceableHubContainerController) this.this$0).onLockscreen = ((Boolean) obj).booleanValue();
                break;
            case 6:
                ((GlanceableHubContainerController) this.this$0).hubShowing = ((Boolean) obj).booleanValue();
                GlanceableHubContainerController.access$updateTouchHandlingState((GlanceableHubContainerController) this.this$0);
                break;
            case 7:
                ((GlanceableHubContainerController) this.this$0).inEditModeTransition = ((Boolean) obj).booleanValue();
                GlanceableHubContainerController.access$updateTouchHandlingState((GlanceableHubContainerController) this.this$0);
                break;
            default:
                if (((Boolean) obj).booleanValue()) {
                    ((Ref$BooleanRef) this.this$0).element = true;
                }
                break;
        }
    }
}
