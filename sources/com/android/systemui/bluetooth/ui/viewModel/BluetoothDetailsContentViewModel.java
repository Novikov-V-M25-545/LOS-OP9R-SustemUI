package com.android.systemui.bluetooth.ui.viewModel;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import androidx.collection.MutableObjectList$$ExternalSyntheticOutline0;
import androidx.compose.animation.TransitionData$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.FixedIntInsets$$ExternalSyntheticOutline0;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.constraintlayout.widget.ConstraintSet;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.keyguard.logging.BiometricUnlockLogger$$ExternalSyntheticOutline0;
import com.android.settingslib.volume.domain.interactor.AudioModeInteractor;
import com.android.systemui.accessibility.extradim.ExtraDimDialogManager$dismissKeyguardIfNeededAndShowDialog$1$1$$ExternalSyntheticOutline0;
import com.android.systemui.animation.DialogTransitionAnimator;
import com.android.systemui.animation.Expandable;
import com.android.systemui.bluetooth.qsdialog.AudioSharingInteractor;
import com.android.systemui.bluetooth.qsdialog.BluetoothAutoOnInteractor;
import com.android.systemui.bluetooth.qsdialog.BluetoothDetailsContentManager;
import com.android.systemui.bluetooth.qsdialog.BluetoothDeviceMetadataInteractor;
import com.android.systemui.bluetooth.qsdialog.BluetoothStateInteractor;
import com.android.systemui.bluetooth.qsdialog.BluetoothTileDialogDelegate;
import com.android.systemui.bluetooth.qsdialog.BluetoothTileDialogLogger;
import com.android.systemui.bluetooth.qsdialog.DeviceItemActionInteractor;
import com.android.systemui.bluetooth.qsdialog.DeviceItemInteractor;
import com.android.systemui.dagger.DaggerReferenceGlobalRootComponent;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class BluetoothDetailsContentViewModel {
    public final AudioModeInteractor audioModeInteractor;
    public final DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass59 audioSharingButtonViewModelFactory;
    public final AudioSharingInteractor audioSharingInteractor;
    public final CoroutineDispatcher backgroundDispatcher;
    public final BluetoothAutoOnInteractor bluetoothAutoOnInteractor;
    public final DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass61 bluetoothDetailsContentManagerFactory;
    public final BluetoothDeviceMetadataInteractor bluetoothDeviceMetadataInteractor;
    public final DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass60 bluetoothDialogDelegateFactory;
    public final BluetoothStateInteractor bluetoothStateInteractor;
    public BluetoothDetailsContentManager contentManager;
    public final CoroutineScope coroutineScope;
    public final DeviceItemActionInteractor deviceItemActionInteractor;
    public final DeviceItemInteractor deviceItemInteractor;
    public final DialogTransitionAnimator dialogTransitionAnimator;
    public Job job;
    public final BluetoothTileDialogLogger logger;
    public final CoroutineDispatcher mainDispatcher;
    public final SharedPreferences sharedPreferences;
    public final ParcelableSnapshotMutableState title$delegate = SnapshotStateKt.mutableStateOf$default("");
    public final ParcelableSnapshotMutableState subTitle$delegate = SnapshotStateKt.mutableStateOf$default("");

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AudioSharingButton {
        public final boolean isActive;
        public final String label;
        public final int visibility;

        public AudioSharingButton(int i, String str, boolean z) {
            this.visibility = i;
            this.label = str;
            this.isActive = z;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof AudioSharingButton)) {
                return false;
            }
            AudioSharingButton audioSharingButton = (AudioSharingButton) obj;
            return this.visibility == audioSharingButton.visibility && Intrinsics.areEqual(this.label, audioSharingButton.label) && this.isActive == audioSharingButton.isActive;
        }

        public final int hashCode() {
            int iHashCode = Integer.hashCode(this.visibility) * 31;
            String str = this.label;
            return Boolean.hashCode(this.isActive) + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31);
        }

        public final String toString() {
            return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(BiometricUnlockLogger$$ExternalSyntheticOutline0.m(this.visibility, "AudioSharingButton(visibility=", ", label=", this.label, ", isActive="), this.isActive, ")");
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class BluetoothAutoOn {
        public int infoResId;
        public boolean isEnabled;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof BluetoothAutoOn)) {
                return false;
            }
            BluetoothAutoOn bluetoothAutoOn = (BluetoothAutoOn) obj;
            return this.isEnabled == bluetoothAutoOn.isEnabled && this.infoResId == bluetoothAutoOn.infoResId;
        }

        public final int hashCode() {
            return Integer.hashCode(this.infoResId) + (Boolean.hashCode(this.isEnabled) * 31);
        }

        public final String toString() {
            return "BluetoothAutoOn(isEnabled=" + this.isEnabled + ", infoResId=" + this.infoResId + ")";
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class BluetoothState {
        public boolean isEnabled;
        public UiProperties uiProperties;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof BluetoothState)) {
                return false;
            }
            BluetoothState bluetoothState = (BluetoothState) obj;
            return this.isEnabled == bluetoothState.isEnabled && Intrinsics.areEqual(this.uiProperties, bluetoothState.uiProperties);
        }

        public final int hashCode() {
            return this.uiProperties.hashCode() + (Boolean.hashCode(this.isEnabled) * 31);
        }

        public final String toString() {
            return "BluetoothState(isEnabled=" + this.isEnabled + ", uiProperties=" + this.uiProperties + ")";
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class DetailsUIState {
        public StateFlowImpl audioSharingButton;
        public StateFlowImpl bluetoothAutoOn;
        public StateFlowImpl bluetoothState;
        public StateFlowImpl deviceItem;
        public StateFlowImpl shouldAnimateProgressBar;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof DetailsUIState)) {
                return false;
            }
            DetailsUIState detailsUIState = (DetailsUIState) obj;
            return this.deviceItem.equals(detailsUIState.deviceItem) && this.shouldAnimateProgressBar.equals(detailsUIState.shouldAnimateProgressBar) && this.audioSharingButton.equals(detailsUIState.audioSharingButton) && this.bluetoothState.equals(detailsUIState.bluetoothState) && this.bluetoothAutoOn.equals(detailsUIState.bluetoothAutoOn);
        }

        public final int hashCode() {
            return this.bluetoothAutoOn.hashCode() + ((this.bluetoothState.hashCode() + ((this.audioSharingButton.hashCode() + ((this.shouldAnimateProgressBar.hashCode() + (this.deviceItem.hashCode() * 31)) * 31)) * 31)) * 31);
        }

        public final String toString() {
            return "DetailsUIState(deviceItem=" + this.deviceItem + ", shouldAnimateProgressBar=" + this.shouldAnimateProgressBar + ", audioSharingButton=" + this.audioSharingButton + ", bluetoothState=" + this.bluetoothState + ", bluetoothAutoOn=" + this.bluetoothAutoOn + ")";
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class DeviceItem {
        public List deviceItem;
        public boolean showPairNewDevice;
        public boolean showSeeAll;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof DeviceItem)) {
                return false;
            }
            DeviceItem deviceItem = (DeviceItem) obj;
            return Intrinsics.areEqual(this.deviceItem, deviceItem.deviceItem) && this.showSeeAll == deviceItem.showSeeAll && this.showPairNewDevice == deviceItem.showPairNewDevice;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.showPairNewDevice) + TransitionData$$ExternalSyntheticOutline0.m(this.deviceItem.hashCode() * 31, 31, this.showSeeAll);
        }

        public final String toString() {
            List list = this.deviceItem;
            boolean z = this.showSeeAll;
            boolean z2 = this.showPairNewDevice;
            StringBuilder sb = new StringBuilder("DeviceItem(deviceItem=");
            sb.append(list);
            sb.append(", showSeeAll=");
            sb.append(z);
            sb.append(", showPairNewDevice=");
            return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(sb, z2, ")");
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class UiProperties {
        public static final Companion Companion = new Companion();
        public int autoOnToggleVisibility;
        public int scrollViewMinHeightResId;
        public int subTitleResId;

        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class Companion {
            public static UiProperties build$frameworks__base__packages__SystemUI__android_common__SystemUI_core(boolean z, boolean z2) {
                int i = z ? R.string.quick_settings_bluetooth_tile_subtitle : R.string.bt_is_off;
                int i2 = (!z2 || z) ? 8 : 0;
                int i3 = z2 ? R.dimen.bluetooth_dialog_scroll_view_min_height_with_auto_on : R.dimen.bluetooth_dialog_scroll_view_min_height;
                UiProperties uiProperties = new UiProperties();
                uiProperties.subTitleResId = i;
                uiProperties.autoOnToggleVisibility = i2;
                uiProperties.scrollViewMinHeightResId = i3;
                VarHandle.storeStoreFence();
                return uiProperties;
            }
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof UiProperties)) {
                return false;
            }
            UiProperties uiProperties = (UiProperties) obj;
            return this.subTitleResId == uiProperties.subTitleResId && this.autoOnToggleVisibility == uiProperties.autoOnToggleVisibility && this.scrollViewMinHeightResId == uiProperties.scrollViewMinHeightResId;
        }

        public final int hashCode() {
            return Integer.hashCode(this.scrollViewMinHeightResId) + KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.autoOnToggleVisibility, Integer.hashCode(this.subTitleResId) * 31, 31);
        }

        public final String toString() {
            int i = this.subTitleResId;
            int i2 = this.autoOnToggleVisibility;
            return FixedIntInsets$$ExternalSyntheticOutline0.m(MutableObjectList$$ExternalSyntheticOutline0.m(i, i2, "UiProperties(subTitleResId=", ", autoOnToggleVisibility=", ", scrollViewMinHeightResId="), this.scrollViewMinHeightResId, ")");
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.bluetooth.ui.viewModel.BluetoothDetailsContentViewModel$getUiProperties$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
            return BluetoothDetailsContentViewModel.this.getUiProperties(this);
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.bluetooth.ui.viewModel.BluetoothDetailsContentViewModel$showDialog$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C06051 extends SuspendLambda implements Function2 {
        final /* synthetic */ Expandable $expandable;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C06051(Expandable expandable, Continuation continuation) {
            super(2, continuation);
            this.$expandable = expandable;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            C06051 c06051 = BluetoothDetailsContentViewModel.this.new C06051(this.$expandable, continuation);
            c06051.L$0 = obj;
            return c06051;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C06051) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            DetailsUIState detailsUIState;
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            Unit unit = Unit.INSTANCE;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                BluetoothDetailsContentViewModel.this.getClass();
                StateFlowImpl stateFlowImplMutableStateFlow = StateFlowKt.MutableStateFlow(null);
                StateFlowImpl stateFlowImplMutableStateFlow2 = StateFlowKt.MutableStateFlow(null);
                StateFlowImpl stateFlowImplMutableStateFlow3 = StateFlowKt.MutableStateFlow(null);
                StateFlowImpl stateFlowImplMutableStateFlow4 = StateFlowKt.MutableStateFlow(null);
                StateFlowImpl stateFlowImplMutableStateFlow5 = StateFlowKt.MutableStateFlow(null);
                detailsUIState = new DetailsUIState();
                detailsUIState.deviceItem = stateFlowImplMutableStateFlow;
                detailsUIState.shouldAnimateProgressBar = stateFlowImplMutableStateFlow2;
                detailsUIState.audioSharingButton = stateFlowImplMutableStateFlow3;
                detailsUIState.bluetoothState = stateFlowImplMutableStateFlow4;
                detailsUIState.bluetoothAutoOn = stateFlowImplMutableStateFlow5;
                VarHandle.storeStoreFence();
                BluetoothDetailsContentViewModel bluetoothDetailsContentViewModel = BluetoothDetailsContentViewModel.this;
                this.L$0 = coroutineScope;
                this.L$1 = detailsUIState;
                this.label = 1;
                obj = BluetoothDetailsContentViewModel.access$createBluetoothTileDialog(bluetoothDetailsContentViewModel, this);
                if (obj != coroutineSingletons) {
                }
            }
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            detailsUIState = (DetailsUIState) this.L$1;
            ResultKt.throwOnFailure(obj);
            DetailsUIState detailsUIState2 = detailsUIState;
            BluetoothTileDialogDelegate bluetoothTileDialogDelegate = (BluetoothTileDialogDelegate) obj;
            SystemUIDialog systemUIDialogCreateDialog = bluetoothTileDialogDelegate.createDialog();
            Expandable expandable = this.$expandable;
            DialogTransitionAnimator.Controller controllerM = expandable != null ? ExtraDimDialogManager$dismissKeyguardIfNeededAndShowDialog$1$1$$ExternalSyntheticOutline0.m(58, "bluetooth_tile_dialog", expandable) : null;
            if (controllerM != null) {
                BluetoothDetailsContentViewModel.this.dialogTransitionAnimator.show(systemUIDialogCreateDialog, controllerM, true);
            } else {
                systemUIDialogCreateDialog.show();
            }
            BluetoothDetailsContentViewModel bluetoothDetailsContentViewModel2 = BluetoothDetailsContentViewModel.this;
            BluetoothDetailsContentManager bluetoothDetailsContentManager = bluetoothTileDialogDelegate.contentManager;
            if (bluetoothDetailsContentManager == null) {
                bluetoothDetailsContentManager = null;
            }
            bluetoothDetailsContentViewModel2.contentManager = bluetoothDetailsContentManager;
            if (bluetoothDetailsContentManager == null) {
                bluetoothDetailsContentManager = null;
            }
            bluetoothDetailsContentManager.bind(systemUIDialogCreateDialog.requireViewById(R.id.root), systemUIDialogCreateDialog, coroutineScope, detailsUIState2);
            BluetoothDetailsContentViewModel bluetoothDetailsContentViewModel3 = BluetoothDetailsContentViewModel.this;
            Context context = systemUIDialogCreateDialog.getContext();
            this.L$0 = null;
            this.L$1 = null;
            this.L$2 = null;
            this.L$3 = null;
            this.L$4 = null;
            this.label = 2;
            bluetoothDetailsContentViewModel3.getClass();
            Object objCoroutineScope = CoroutineScopeKt.coroutineScope(this, new BluetoothDetailsContentViewModel$updateDetailsUIState$2(bluetoothDetailsContentViewModel3, context, detailsUIState2, systemUIDialogCreateDialog, null));
            if (objCoroutineScope != coroutineSingletons) {
                objCoroutineScope = unit;
            }
            return objCoroutineScope == coroutineSingletons ? coroutineSingletons : unit;
        }
    }

    public BluetoothDetailsContentViewModel(DeviceItemInteractor deviceItemInteractor, DeviceItemActionInteractor deviceItemActionInteractor, BluetoothStateInteractor bluetoothStateInteractor, BluetoothAutoOnInteractor bluetoothAutoOnInteractor, AudioSharingInteractor audioSharingInteractor, AudioModeInteractor audioModeInteractor, DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass59 anonymousClass59, BluetoothDeviceMetadataInteractor bluetoothDeviceMetadataInteractor, DialogTransitionAnimator dialogTransitionAnimator, BluetoothTileDialogLogger bluetoothTileDialogLogger, CoroutineScope coroutineScope, CoroutineDispatcher coroutineDispatcher, CoroutineDispatcher coroutineDispatcher2, SharedPreferences sharedPreferences, DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass60 anonymousClass60, DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass61 anonymousClass61) {
        this.deviceItemInteractor = deviceItemInteractor;
        this.deviceItemActionInteractor = deviceItemActionInteractor;
        this.bluetoothStateInteractor = bluetoothStateInteractor;
        this.bluetoothAutoOnInteractor = bluetoothAutoOnInteractor;
        this.audioSharingInteractor = audioSharingInteractor;
        this.audioModeInteractor = audioModeInteractor;
        this.audioSharingButtonViewModelFactory = anonymousClass59;
        this.bluetoothDeviceMetadataInteractor = bluetoothDeviceMetadataInteractor;
        this.dialogTransitionAnimator = dialogTransitionAnimator;
        this.logger = bluetoothTileDialogLogger;
        this.coroutineScope = coroutineScope;
        this.mainDispatcher = coroutineDispatcher;
        this.backgroundDispatcher = coroutineDispatcher2;
        this.sharedPreferences = sharedPreferences;
        this.bluetoothDialogDelegateFactory = anonymousClass60;
        this.bluetoothDetailsContentManagerFactory = anonymousClass61;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object access$createBluetoothTileDialog(com.android.systemui.bluetooth.ui.viewModel.BluetoothDetailsContentViewModel r7, kotlin.coroutines.jvm.internal.ContinuationImpl r8) throws java.lang.Throwable {
        /*
            r7.getClass()
            boolean r0 = r8 instanceof com.android.systemui.bluetooth.ui.viewModel.BluetoothDetailsContentViewModel$createBluetoothTileDialog$1
            if (r0 == 0) goto L16
            r0 = r8
            com.android.systemui.bluetooth.ui.viewModel.BluetoothDetailsContentViewModel$createBluetoothTileDialog$1 r0 = (com.android.systemui.bluetooth.ui.viewModel.BluetoothDetailsContentViewModel$createBluetoothTileDialog$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.label = r1
            goto L1b
        L16:
            com.android.systemui.bluetooth.ui.viewModel.BluetoothDetailsContentViewModel$createBluetoothTileDialog$1 r0 = new com.android.systemui.bluetooth.ui.viewModel.BluetoothDetailsContentViewModel$createBluetoothTileDialog$1
            r0.<init>(r7, r8)
        L1b:
            java.lang.Object r8 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L45
            if (r2 == r4) goto L3d
            if (r2 != r3) goto L35
            java.lang.Object r1 = r0.L$1
            com.android.systemui.bluetooth.ui.viewModel.BluetoothDetailsContentViewModel$UiProperties r1 = (com.android.systemui.bluetooth.ui.viewModel.BluetoothDetailsContentViewModel.UiProperties) r1
            java.lang.Object r0 = r0.L$0
            com.android.systemui.dagger.DaggerReferenceGlobalRootComponent$ReferenceSysUIComponentImpl$SwitchingProvider$60 r0 = (com.android.systemui.dagger.DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass60) r0
            kotlin.ResultKt.throwOnFailure(r8)
            goto L72
        L35:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L3d:
            java.lang.Object r2 = r0.L$0
            com.android.systemui.dagger.DaggerReferenceGlobalRootComponent$ReferenceSysUIComponentImpl$SwitchingProvider$60 r2 = (com.android.systemui.dagger.DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass60) r2
            kotlin.ResultKt.throwOnFailure(r8)
            goto L58
        L45:
            kotlin.ResultKt.throwOnFailure(r8)
            com.android.systemui.dagger.DaggerReferenceGlobalRootComponent$ReferenceSysUIComponentImpl$SwitchingProvider$60 r8 = r7.bluetoothDialogDelegateFactory
            r0.L$0 = r8
            r0.label = r4
            java.lang.Object r2 = r7.getUiProperties(r0)
            if (r2 != r1) goto L55
            goto L6e
        L55:
            r6 = r2
            r2 = r8
            r8 = r6
        L58:
            com.android.systemui.bluetooth.ui.viewModel.BluetoothDetailsContentViewModel$UiProperties r8 = (com.android.systemui.bluetooth.ui.viewModel.BluetoothDetailsContentViewModel.UiProperties) r8
            r0.L$0 = r2
            r0.L$1 = r8
            r0.label = r3
            kotlinx.coroutines.CoroutineDispatcher r3 = r7.backgroundDispatcher
            com.android.systemui.bluetooth.ui.viewModel.BluetoothDetailsContentViewModel$getCachedContentHeight$2 r4 = new com.android.systemui.bluetooth.ui.viewModel.BluetoothDetailsContentViewModel$getCachedContentHeight$2
            r5 = 0
            r4.<init>(r7, r5)
            java.lang.Object r0 = kotlinx.coroutines.BuildersKt.withContext(r3, r4, r0)
            if (r0 != r1) goto L6f
        L6e:
            return r1
        L6f:
            r1 = r8
            r8 = r0
            r0 = r2
        L72:
            java.lang.Number r8 = (java.lang.Number) r8
            int r8 = r8.intValue()
            com.android.systemui.bluetooth.ui.viewModel.BluetoothDetailsContentViewModel$createBluetoothTileDialog$2 r2 = new com.android.systemui.bluetooth.ui.viewModel.BluetoothDetailsContentViewModel$createBluetoothTileDialog$2
            r2.<init>()
            r2.this$0 = r7
            java.lang.invoke.VarHandle.storeStoreFence()
            com.android.systemui.bluetooth.qsdialog.BluetoothTileDialogDelegate r7 = r0.create(r1, r8, r2)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.bluetooth.ui.viewModel.BluetoothDetailsContentViewModel.access$createBluetoothTileDialog(com.android.systemui.bluetooth.ui.viewModel.BluetoothDetailsContentViewModel, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object getUiProperties(kotlin.coroutines.jvm.internal.ContinuationImpl r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof com.android.systemui.bluetooth.ui.viewModel.BluetoothDetailsContentViewModel.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r7
            com.android.systemui.bluetooth.ui.viewModel.BluetoothDetailsContentViewModel$getUiProperties$1 r0 = (com.android.systemui.bluetooth.ui.viewModel.BluetoothDetailsContentViewModel.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.bluetooth.ui.viewModel.BluetoothDetailsContentViewModel$getUiProperties$1 r0 = new com.android.systemui.bluetooth.ui.viewModel.BluetoothDetailsContentViewModel$getUiProperties$1
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L40
            if (r2 == r4) goto L38
            if (r2 != r3) goto L30
            boolean r6 = r0.Z$0
            java.lang.Object r0 = r0.L$0
            com.android.systemui.bluetooth.ui.viewModel.BluetoothDetailsContentViewModel$UiProperties$Companion r0 = (com.android.systemui.bluetooth.ui.viewModel.BluetoothDetailsContentViewModel.UiProperties.Companion) r0
            kotlin.ResultKt.throwOnFailure(r7)
            goto L6e
        L30:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L38:
            java.lang.Object r2 = r0.L$0
            com.android.systemui.bluetooth.ui.viewModel.BluetoothDetailsContentViewModel$UiProperties$Companion r2 = (com.android.systemui.bluetooth.ui.viewModel.BluetoothDetailsContentViewModel.UiProperties.Companion) r2
            kotlin.ResultKt.throwOnFailure(r7)
            goto L55
        L40:
            kotlin.ResultKt.throwOnFailure(r7)
            com.android.systemui.bluetooth.ui.viewModel.BluetoothDetailsContentViewModel$UiProperties$Companion r7 = com.android.systemui.bluetooth.ui.viewModel.BluetoothDetailsContentViewModel.UiProperties.Companion
            r0.L$0 = r7
            r0.label = r4
            com.android.systemui.bluetooth.qsdialog.BluetoothStateInteractor r2 = r6.bluetoothStateInteractor
            java.lang.Object r2 = r2.isBluetoothEnabled(r0)
            if (r2 != r1) goto L52
            goto L69
        L52:
            r5 = r2
            r2 = r7
            r7 = r5
        L55:
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r7 = r7.booleanValue()
            r0.L$0 = r2
            r0.Z$0 = r7
            r0.label = r3
            com.android.systemui.bluetooth.qsdialog.BluetoothAutoOnInteractor r6 = r6.bluetoothAutoOnInteractor
            java.lang.Object r6 = r6.isAutoOnSupported(r0)
            if (r6 != r1) goto L6a
        L69:
            return r1
        L6a:
            r0 = r7
            r7 = r6
            r6 = r0
            r0 = r2
        L6e:
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r7 = r7.booleanValue()
            r0.getClass()
            com.android.systemui.bluetooth.ui.viewModel.BluetoothDetailsContentViewModel$UiProperties r6 = com.android.systemui.bluetooth.ui.viewModel.BluetoothDetailsContentViewModel.UiProperties.Companion.build$frameworks__base__packages__SystemUI__android_common__SystemUI_core(r6, r7)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.bluetooth.ui.viewModel.BluetoothDetailsContentViewModel.getUiProperties(kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public final void showDialog(Expandable expandable) {
        Job job = this.job;
        if (job != null) {
            job.cancel(null);
        }
        this.job = null;
        this.job = CoroutineTracingKt.launchTraced$default(this.coroutineScope, null, this.mainDispatcher, null, new C06051(expandable, null), 5);
    }
}
