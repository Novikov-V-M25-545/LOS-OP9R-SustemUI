package com.android.systemui.biometrics.ui.viewmodel;

import androidx.compose.foundation.text.input.internal.AndroidLegacyPlatformTextInputServiceAdapter$startInput$2$1$1$$ExternalSyntheticOutline0;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.constraintlayout.widget.ConstraintSet;
import com.android.systemui.display.domain.interactor.DisplayStateInteractor;
import com.android.systemui.display.shared.model.DisplayRotation;
import com.android.systemui.lifecycle.HydratedActivatable;
import com.android.systemui.securelockdevice.ui.viewmodel.SecureLockDeviceBiometricAuthContentViewModel;
import com.android.wm.shell.R;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1;
import kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$unsafeFlow$1;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class BiometricAuthIconViewModel extends HydratedActivatable {
    public final Flow activeBiometricAuthType;
    public final List assetsReusedAcrossRotations;
    public final ChannelFlowTransformLatest contentDescriptionId;
    public final DisplayStateInteractor displayStateInteractor;
    public final int faceIconHeight;
    public final int faceIconWidth;
    public final int fingerprintIconHeight;
    public final int fingerprintIconWidth;
    public final Flow hasSfps;
    public final ParcelableSnapshotMutableState hasUdfpsState$delegate;
    public final ParcelableSnapshotMutableState hydratedIconState$delegate;
    public final ChannelFlowTransformLatest iconAsset;
    public final FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1 iconSize;
    public final ParcelableSnapshotMutableState iconSizeState$delegate;
    public final Flow iconState;
    public final FlowKt__ZipKt$combine$$inlined$unsafeFlow$1 iconViewRotation;
    public final Flow isAuthenticated;
    public final Flow isAuthenticating;
    public final BiometricAuthIconViewModel$special$$inlined$map$1 isPendingConfirmation;
    public final ParcelableSnapshotMutableState isPendingConfirmationState$delegate;
    public final StateFlowImpl previousIconWasError;
    public final SecureLockDeviceBiometricAuthContentViewModel secureLockDeviceViewModel;
    public final ChannelFlowTransformLatest shouldAnimateIconView;
    public final ChannelFlowTransformLatest shouldLoopIconView;
    public final Flow showingError;
    public final ParcelableSnapshotMutableState showingErrorState$delegate;
    public final ParcelableSnapshotMutableState udfpsLocation$delegate;
    public final ReadonlyStateFlow udfpsOverlayParams;
    public final Flow udfpsSensorBounds;
    public final BiometricAuthIconViewModel$special$$inlined$map$2 udfpsSensorHeight;
    public final BiometricAuthIconViewModel$special$$inlined$map$2 udfpsSensorWidth;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class BiometricAuthModalities {
        public static final /* synthetic */ BiometricAuthModalities[] $VALUES;
        public static final BiometricAuthModalities Face;
        public static final BiometricAuthModalities NonSfps;
        public static final BiometricAuthModalities NonSfpsCoex;
        public static final BiometricAuthModalities None;
        public static final BiometricAuthModalities Sfps;
        public static final BiometricAuthModalities SfpsCoex;

        static {
            BiometricAuthModalities biometricAuthModalities = new BiometricAuthModalities("Sfps", 0);
            Sfps = biometricAuthModalities;
            BiometricAuthModalities biometricAuthModalities2 = new BiometricAuthModalities("NonSfps", 1);
            NonSfps = biometricAuthModalities2;
            BiometricAuthModalities biometricAuthModalities3 = new BiometricAuthModalities("Face", 2);
            Face = biometricAuthModalities3;
            BiometricAuthModalities biometricAuthModalities4 = new BiometricAuthModalities("SfpsCoex", 3);
            SfpsCoex = biometricAuthModalities4;
            BiometricAuthModalities biometricAuthModalities5 = new BiometricAuthModalities("NonSfpsCoex", 4);
            NonSfpsCoex = biometricAuthModalities5;
            BiometricAuthModalities biometricAuthModalities6 = new BiometricAuthModalities("None", 5);
            None = biometricAuthModalities6;
            BiometricAuthModalities[] biometricAuthModalitiesArr = {biometricAuthModalities, biometricAuthModalities2, biometricAuthModalities3, biometricAuthModalities4, biometricAuthModalities5, biometricAuthModalities6};
            $VALUES = biometricAuthModalitiesArr;
            EnumEntriesKt.enumEntries(biometricAuthModalitiesArr);
        }

        public static BiometricAuthModalities valueOf(String str) {
            return (BiometricAuthModalities) Enum.valueOf(BiometricAuthModalities.class, str);
        }

        public static BiometricAuthModalities[] values() {
            return (BiometricAuthModalities[]) $VALUES.clone();
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public interface Factory {
        BiometricAuthIconViewModel create(PromptViewModel promptViewModel, SecureLockDeviceBiometricAuthContentViewModel secureLockDeviceBiometricAuthContentViewModel);
    }

    /* JADX INFO: renamed from: com.android.systemui.biometrics.ui.viewmodel.BiometricAuthIconViewModel$onActivated$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
            BiometricAuthIconViewModel.this.onActivated(this);
            return CoroutineSingletons.COROUTINE_SUSPENDED;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.biometrics.ui.viewmodel.BiometricAuthIconViewModel$onActivated$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        int label;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass2(2, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            return CoroutineSingletons.COROUTINE_SUSPENDED;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                throw AndroidLegacyPlatformTextInputServiceAdapter$startInput$2$1$1$$ExternalSyntheticOutline0.m(obj);
            }
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            DelayKt.awaitCancellation(this);
            return coroutineSingletons;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00dd  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public BiometricAuthIconViewModel(com.android.systemui.biometrics.ui.viewmodel.PromptViewModel r18, com.android.systemui.securelockdevice.ui.viewmodel.SecureLockDeviceBiometricAuthContentViewModel r19, android.content.Context r20, com.android.systemui.display.domain.interactor.DisplayStateInteractor r21, com.android.systemui.deviceentry.domain.interactor.DeviceEntryUdfpsInteractor r22, com.android.systemui.biometrics.domain.interactor.UdfpsOverlayInteractor r23) {
        /*
            Method dump skipped, instruction units count: 512
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.biometrics.ui.viewmodel.BiometricAuthIconViewModel.<init>(com.android.systemui.biometrics.ui.viewmodel.PromptViewModel, com.android.systemui.securelockdevice.ui.viewmodel.SecureLockDeviceBiometricAuthContentViewModel, android.content.Context, com.android.systemui.display.domain.interactor.DisplayStateInteractor, com.android.systemui.deviceentry.domain.interactor.DeviceEntryUdfpsInteractor, com.android.systemui.biometrics.domain.interactor.UdfpsOverlayInteractor):void");
    }

    public static int getSfpsAsset_errorToFingerprint(DisplayRotation displayRotation, boolean z) {
        if (z) {
            int iOrdinal = displayRotation.ordinal();
            if (iOrdinal == 0) {
                return R.raw.biometricprompt_sfps_rear_display_error_to_fingerprint;
            }
            if (iOrdinal == 1) {
                return R.raw.biometricprompt_sfps_rear_display_error_to_fingerprint_90;
            }
            if (iOrdinal == 2) {
                return R.raw.biometricprompt_sfps_rear_display_error_to_fingerprint_180;
            }
            if (iOrdinal == 3) {
                return R.raw.biometricprompt_sfps_rear_display_error_to_fingerprint_270;
            }
            throw new NoWhenBranchMatchedException();
        }
        int iOrdinal2 = displayRotation.ordinal();
        if (iOrdinal2 == 0) {
            return R.raw.biometricprompt_sfps_error_to_fingerprint;
        }
        if (iOrdinal2 == 1) {
            return R.raw.biometricprompt_sfps_error_to_fingerprint_90;
        }
        if (iOrdinal2 == 2) {
            return R.raw.biometricprompt_sfps_error_to_fingerprint_180;
        }
        if (iOrdinal2 == 3) {
            return R.raw.biometricprompt_sfps_error_to_fingerprint_270;
        }
        throw new NoWhenBranchMatchedException();
    }

    public static int getSfpsAsset_fingerprintToError(DisplayRotation displayRotation, boolean z) {
        if (z) {
            int iOrdinal = displayRotation.ordinal();
            if (iOrdinal == 0) {
                return R.raw.biometricprompt_sfps_rear_display_fingerprint_to_error;
            }
            if (iOrdinal == 1) {
                return R.raw.biometricprompt_sfps_rear_display_fingerprint_to_error_90;
            }
            if (iOrdinal == 2) {
                return R.raw.biometricprompt_sfps_rear_display_fingerprint_to_error_180;
            }
            if (iOrdinal == 3) {
                return R.raw.biometricprompt_sfps_rear_display_fingerprint_to_error_270;
            }
            throw new NoWhenBranchMatchedException();
        }
        int iOrdinal2 = displayRotation.ordinal();
        if (iOrdinal2 == 0) {
            return R.raw.biometricprompt_sfps_fingerprint_to_error;
        }
        if (iOrdinal2 == 1) {
            return R.raw.biometricprompt_sfps_fingerprint_to_error_90;
        }
        if (iOrdinal2 == 2) {
            return R.raw.biometricprompt_sfps_fingerprint_to_error_180;
        }
        if (iOrdinal2 == 3) {
            return R.raw.biometricprompt_sfps_fingerprint_to_error_270;
        }
        throw new NoWhenBranchMatchedException();
    }

    public static int getSfpsAsset_fingerprintToSuccess(DisplayRotation displayRotation, boolean z) {
        if (z) {
            int iOrdinal = displayRotation.ordinal();
            if (iOrdinal == 0) {
                return R.raw.biometricprompt_sfps_rear_display_fingerprint_to_success;
            }
            if (iOrdinal == 1) {
                return R.raw.biometricprompt_sfps_rear_display_fingerprint_to_success_90;
            }
            if (iOrdinal == 2) {
                return R.raw.biometricprompt_sfps_rear_display_fingerprint_to_success_180;
            }
            if (iOrdinal == 3) {
                return R.raw.biometricprompt_sfps_rear_display_fingerprint_to_success_270;
            }
            throw new NoWhenBranchMatchedException();
        }
        int iOrdinal2 = displayRotation.ordinal();
        if (iOrdinal2 == 0) {
            return R.raw.biometricprompt_sfps_fingerprint_to_success;
        }
        if (iOrdinal2 == 1) {
            return R.raw.biometricprompt_sfps_fingerprint_to_success_90;
        }
        if (iOrdinal2 == 2) {
            return R.raw.biometricprompt_sfps_fingerprint_to_success_180;
        }
        if (iOrdinal2 == 3) {
            return R.raw.biometricprompt_sfps_fingerprint_to_success_270;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.android.systemui.lifecycle.HydratedActivatable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object onActivated(kotlin.coroutines.Continuation r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof com.android.systemui.biometrics.ui.viewmodel.BiometricAuthIconViewModel.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r5
            com.android.systemui.biometrics.ui.viewmodel.BiometricAuthIconViewModel$onActivated$1 r0 = (com.android.systemui.biometrics.ui.viewmodel.BiometricAuthIconViewModel.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L1a
        L13:
            com.android.systemui.biometrics.ui.viewmodel.BiometricAuthIconViewModel$onActivated$1 r0 = new com.android.systemui.biometrics.ui.viewmodel.BiometricAuthIconViewModel$onActivated$1
            kotlin.coroutines.jvm.internal.ContinuationImpl r5 = (kotlin.coroutines.jvm.internal.ContinuationImpl) r5
            r0.<init>(r5)
        L1a:
            java.lang.Object r4 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r5 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r0.label
            r2 = 1
            if (r1 == 0) goto L31
            if (r1 == r2) goto L2d
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L2d:
            kotlin.ResultKt.throwOnFailure(r4)
            goto L44
        L31:
            kotlin.ResultKt.throwOnFailure(r4)
            com.android.systemui.biometrics.ui.viewmodel.BiometricAuthIconViewModel$onActivated$2 r4 = new com.android.systemui.biometrics.ui.viewmodel.BiometricAuthIconViewModel$onActivated$2
            r1 = 0
            r3 = 2
            r4.<init>(r3, r1)
            r0.label = r2
            java.lang.Object r4 = kotlinx.coroutines.CoroutineScopeKt.coroutineScope(r0, r4)
            if (r4 != r5) goto L44
            return r5
        L44:
            kotlin.KotlinNothingValueException r4 = new kotlin.KotlinNothingValueException
            r4.<init>()
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.biometrics.ui.viewmodel.BiometricAuthIconViewModel.onActivated(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
