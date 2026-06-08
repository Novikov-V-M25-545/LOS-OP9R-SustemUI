package com.android.systemui.keyguard.domain.interactor;

import com.android.app.viewcapture.data.ViewNode;
import com.android.systemui.common.shared.model.NotificationContainerBounds;
import com.android.systemui.keyguard.data.repository.ShowWhenLockedActivityInfo;
import com.android.systemui.keyguard.shared.model.BurnInModel;
import com.android.systemui.keyguard.shared.model.CameraLaunchSourceModel;
import com.android.systemui.keyguard.shared.model.DozeTransitionModel;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.power.shared.model.WakefulnessModel;
import java.lang.invoke.VarHandle;
import kotlin.KotlinNothingValueException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class KeyguardTransitionAuditLogger$start$1 extends SuspendLambda implements Function2 {
    int label;
    final /* synthetic */ KeyguardTransitionAuditLogger this$0;

    /* JADX INFO: renamed from: com.android.systemui.keyguard.domain.interactor.KeyguardTransitionAuditLogger$start$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements FlowCollector {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ KeyguardTransitionAuditLogger this$0;

        public /* synthetic */ AnonymousClass1(int i) {
            this.$r8$classId = i;
        }

        @Override // kotlinx.coroutines.flow.FlowCollector
        public final Object emit(Object obj, Continuation continuation) {
            switch (this.$r8$classId) {
                case 0:
                    this.this$0.logger.log(KeyguardTransitionAuditLoggerKt.TAG, LogLevel.VERBOSE, "WakefulnessModel", (WakefulnessModel) obj);
                    break;
                case 1:
                    Boolean bool = (Boolean) obj;
                    bool.booleanValue();
                    this.this$0.logger.log(KeyguardTransitionAuditLoggerKt.TAG, LogLevel.VERBOSE, "isDozing", bool);
                    break;
                case 2:
                    Boolean bool2 = (Boolean) obj;
                    bool2.booleanValue();
                    this.this$0.logger.log(KeyguardTransitionAuditLoggerKt.TAG, LogLevel.VERBOSE, "isDreaming", bool2);
                    break;
                case 3:
                    Boolean bool3 = (Boolean) obj;
                    bool3.booleanValue();
                    this.this$0.logger.log(KeyguardTransitionAuditLoggerKt.TAG, LogLevel.VERBOSE, "isDreamingWithOverlay", bool3);
                    break;
                case 4:
                    Boolean bool4 = (Boolean) obj;
                    bool4.booleanValue();
                    this.this$0.logger.log(KeyguardTransitionAuditLoggerKt.TAG, LogLevel.VERBOSE, "isAbleToDream", bool4);
                    break;
                case 5:
                    Boolean bool5 = (Boolean) obj;
                    bool5.booleanValue();
                    this.this$0.logger.log(KeyguardTransitionAuditLoggerKt.TAG, LogLevel.VERBOSE, "isKeyguardGoingAway", bool5);
                    break;
                case 6:
                    Boolean bool6 = (Boolean) obj;
                    bool6.booleanValue();
                    this.this$0.logger.log(KeyguardTransitionAuditLoggerKt.TAG, LogLevel.VERBOSE, "isOccluded", bool6);
                    break;
                case 7:
                    this.this$0.logger.log(KeyguardTransitionAuditLoggerKt.TAG, LogLevel.VERBOSE, "keyguardTranslationY", new Float(((Number) obj).floatValue()));
                    break;
                case 8:
                    this.this$0.logger.log(KeyguardTransitionAuditLoggerKt.TAG, LogLevel.VERBOSE, "BurnInModel (debounced)", (BurnInModel) obj);
                    break;
                case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
                    Boolean bool7 = (Boolean) obj;
                    bool7.booleanValue();
                    this.this$0.logger.log(KeyguardTransitionAuditLoggerKt.TAG, LogLevel.VERBOSE, "isDismissible", bool7);
                    break;
                case ViewNode.SCROLLY_FIELD_NUMBER /* 10 */:
                    Boolean bool8 = (Boolean) obj;
                    bool8.booleanValue();
                    this.this$0.logger.log(KeyguardTransitionAuditLoggerKt.TAG, LogLevel.VERBOSE, "isShowing", bool8);
                    break;
                case ViewNode.TRANSLATIONX_FIELD_NUMBER /* 11 */:
                    Boolean bool9 = (Boolean) obj;
                    bool9.booleanValue();
                    this.this$0.logger.log(KeyguardTransitionAuditLoggerKt.TAG, LogLevel.VERBOSE, "Notif: isOnLockscreen", bool9);
                    break;
                case ViewNode.TRANSLATIONY_FIELD_NUMBER /* 12 */:
                    this.this$0.logger.log(KeyguardTransitionAuditLoggerKt.TAG, LogLevel.VERBOSE, "Doze transition", (DozeTransitionModel) obj);
                    break;
                case ViewNode.SCALEX_FIELD_NUMBER /* 13 */:
                    this.this$0.logger.log(KeyguardTransitionAuditLoggerKt.TAG, LogLevel.VERBOSE, "onCameraLaunchDetected", (CameraLaunchSourceModel) obj);
                    break;
                case ViewNode.SCALEY_FIELD_NUMBER /* 14 */:
                    this.this$0.logger.log(KeyguardTransitionAuditLoggerKt.TAG, LogLevel.VERBOSE, "showWhenLockedActivityInfo", (ShowWhenLockedActivityInfo) obj);
                    break;
                case ViewNode.ALPHA_FIELD_NUMBER /* 15 */:
                    Boolean bool10 = (Boolean) obj;
                    bool10.booleanValue();
                    this.this$0.logger.log(KeyguardTransitionAuditLoggerKt.TAG, LogLevel.VERBOSE, "Shade: isUserInteracting", bool10);
                    break;
                case 16:
                    this.this$0.logger.log(KeyguardTransitionAuditLoggerKt.TAG, LogLevel.VERBOSE, "Notif: bounds (debounced)", (NotificationContainerBounds) obj);
                    break;
                case ViewNode.CLIPCHILDREN_FIELD_NUMBER /* 17 */:
                    Boolean bool11 = (Boolean) obj;
                    bool11.booleanValue();
                    this.this$0.logger.log(KeyguardTransitionAuditLoggerKt.TAG, LogLevel.VERBOSE, "Notif: isOnLockscreenWithoutShade", bool11);
                    break;
                case ViewNode.VISIBILITY_FIELD_NUMBER /* 18 */:
                    Boolean bool12 = (Boolean) obj;
                    bool12.booleanValue();
                    this.this$0.logger.log(KeyguardTransitionAuditLoggerKt.TAG, LogLevel.VERBOSE, "DeviceEntry isUnlocked", bool12);
                    break;
                case ViewNode.ELEVATION_FIELD_NUMBER /* 19 */:
                    Boolean bool13 = (Boolean) obj;
                    bool13.booleanValue();
                    this.this$0.logger.log(KeyguardTransitionAuditLoggerKt.TAG, LogLevel.VERBOSE, "DeviceEntry isLockscreenEnabled", bool13);
                    break;
                case 20:
                    Boolean bool14 = (Boolean) obj;
                    bool14.booleanValue();
                    this.this$0.logger.log(KeyguardTransitionAuditLoggerKt.TAG, LogLevel.VERBOSE, "Primary bouncer showing", bool14);
                    break;
                default:
                    Boolean bool15 = (Boolean) obj;
                    bool15.booleanValue();
                    this.this$0.logger.log(KeyguardTransitionAuditLoggerKt.TAG, LogLevel.VERBOSE, "Alternate bouncer showing", bool15);
                    break;
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KeyguardTransitionAuditLogger$start$1(KeyguardTransitionAuditLogger keyguardTransitionAuditLogger, Continuation continuation) {
        super(2, continuation);
        this.this$0 = keyguardTransitionAuditLogger;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new KeyguardTransitionAuditLogger$start$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ((KeyguardTransitionAuditLogger$start$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        return CoroutineSingletons.COROUTINE_SUSPENDED;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            KeyguardTransitionAuditLogger keyguardTransitionAuditLogger = this.this$0;
            StateFlow stateFlow = keyguardTransitionAuditLogger.powerInteractor.detailedWakefulness;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(0);
            anonymousClass1.this$0 = keyguardTransitionAuditLogger;
            VarHandle.storeStoreFence();
            this.label = 1;
            if (stateFlow.collect(anonymousClass1, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        throw new KotlinNothingValueException();
    }
}
