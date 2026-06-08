package com.android.systemui.accessibility.hearingaid;

import android.app.Dialog;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothHapClient;
import android.bluetooth.BluetoothHapPresetInfo;
import android.content.Intent;
import android.media.AudioManager;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.Spinner;
import com.android.settingslib.bluetooth.BluetoothCallback;
import com.android.settingslib.bluetooth.CachedBluetoothDevice;
import com.android.settingslib.bluetooth.HapClientProfile;
import com.android.settingslib.bluetooth.LocalBluetoothManager;
import com.android.settingslib.bluetooth.LocalBluetoothProfileManager;
import com.android.settingslib.bluetooth.hearingdevices.ui.AmbientVolumeUiController;
import com.android.settingslib.bluetooth.hearingdevices.ui.HearingDevicesSpinnerAdapter;
import com.android.systemui.accessibility.hearingaid.HearingDevicesInputRoutingController;
import com.android.systemui.animation.DialogTransitionAnimator;
import com.android.systemui.dagger.DaggerReferenceGlobalRootComponent;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.qs.shared.QSSettingsPackageRepository;
import com.android.systemui.shade.domain.interactor.ShadeDialogContextInteractorImpl;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class HearingDevicesDialogDelegate implements SystemUIDialog.Delegate, BluetoothCallback {
    static final String ACTION_BLUETOOTH_DEVICE_DETAILS = "com.android.settings.BLUETOOTH_DEVICE_DETAIL_SETTINGS";
    static final Intent LIVE_CAPTION_INTENT = new Intent("com.android.settings.action.live_caption");
    public ActivityStarter mActivityStarter;
    public AmbientVolumeUiController mAmbientUiController;
    public AudioManager mAudioManager;
    public Executor mBgExecutor;
    public HearingDevicesListAdapter mDeviceListAdapter;
    public SystemUIDialog mDialog;
    public DialogTransitionAnimator mDialogTransitionAnimator;
    public List mHearingDeviceItemFactoryList;
    public HearingDevicesSpinnerAdapter mInputRoutingAdapter;
    public HearingDevicesInputRoutingController mInputRoutingController;
    public DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass46 mInputRoutingControllerFactory;
    public View mInputRoutingLayout;
    public int mLaunchSourceId;
    public LocalBluetoothManager mLocalBluetoothManager;
    public Executor mMainExecutor;
    public AnonymousClass1 mPresetCallback;
    public HearingDevicesPresetsController mPresetController;
    public HearingDevicesSpinnerAdapter mPresetInfoAdapter;
    public View mPresetLayout;
    public Spinner mPresetSpinner;
    public LocalBluetoothProfileManager mProfileManager;
    public QSSettingsPackageRepository mQSSettingsPackageRepository;
    public ShadeDialogContextInteractorImpl mShadeDialogContextInteractor;
    public boolean mShowPairNewDevice;
    public SystemUIDialog.Factory mSystemUIDialogFactory;
    public HearingDevicesUiEventLogger mUiEventLogger;

    /* JADX INFO: renamed from: com.android.systemui.accessibility.hearingaid.HearingDevicesDialogDelegate$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 {
        public /* synthetic */ HearingDevicesDialogDelegate this$0;

        public final void onPresetCommandFailed() {
            HearingDevicesDialogDelegate hearingDevicesDialogDelegate = this.this$0;
            hearingDevicesDialogDelegate.mPresetController.refreshPresetInfo();
            Executor executor = hearingDevicesDialogDelegate.mMainExecutor;
            HearingDevicesDialogDelegate$$ExternalSyntheticLambda2 hearingDevicesDialogDelegate$$ExternalSyntheticLambda2 = new HearingDevicesDialogDelegate$$ExternalSyntheticLambda2(3);
            hearingDevicesDialogDelegate$$ExternalSyntheticLambda2.f$0 = this;
            VarHandle.storeStoreFence();
            executor.execute(hearingDevicesDialogDelegate$$ExternalSyntheticLambda2);
        }
    }

    public static CachedBluetoothDevice getActiveHearingDevice(List list) {
        return (CachedBluetoothDevice) list.stream().filter(new HearingDevicesDialogDelegate$$ExternalSyntheticLambda8(1)).map(new HearingDevicesDialogDelegate$$ExternalSyntheticLambda12(0)).findFirst().orElse(null);
    }

    @Override // com.android.systemui.statusbar.phone.DialogDelegate
    public final void beforeCreate(Dialog dialog) {
        SystemUIDialog systemUIDialog = (SystemUIDialog) dialog;
        systemUIDialog.setTitle(R.string.quick_settings_hearing_devices_dialog_title);
        systemUIDialog.setView(LayoutInflater.from(systemUIDialog.getContext()).inflate(R.layout.hearing_devices_tile_dialog, (ViewGroup) null));
        HearingDevicesDialogDelegate$$ExternalSyntheticLambda0 hearingDevicesDialogDelegate$$ExternalSyntheticLambda0 = new HearingDevicesDialogDelegate$$ExternalSyntheticLambda0();
        hearingDevicesDialogDelegate$$ExternalSyntheticLambda0.f$0 = this;
        hearingDevicesDialogDelegate$$ExternalSyntheticLambda0.f$1 = systemUIDialog;
        VarHandle.storeStoreFence();
        systemUIDialog.setNegativeButton(R.string.hearing_devices_settings_button, hearingDevicesDialogDelegate$$ExternalSyntheticLambda0, false);
        systemUIDialog.setButton(-1, R.string.quick_settings_done, null, true);
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate
    public final SystemUIDialog createDialog() {
        SystemUIDialog systemUIDialogCreate = this.mSystemUIDialogFactory.create(this.mShadeDialogContextInteractor.getContext(), this);
        SystemUIDialog systemUIDialog = this.mDialog;
        if (systemUIDialog != null) {
            systemUIDialog.dismiss();
        }
        this.mDialog = systemUIDialogCreate;
        return systemUIDialogCreate;
    }

    public final List getHearingDeviceItemList() {
        LocalBluetoothManager localBluetoothManager = this.mLocalBluetoothManager;
        if (localBluetoothManager == null || !localBluetoothManager.mLocalAdapter.mAdapter.isEnabled()) {
            return Collections.EMPTY_LIST;
        }
        Stream stream = localBluetoothManager.mCachedDeviceManager.getCachedDevicesCopy().stream();
        HearingDevicesDialogDelegate$$ExternalSyntheticLambda7 hearingDevicesDialogDelegate$$ExternalSyntheticLambda7 = new HearingDevicesDialogDelegate$$ExternalSyntheticLambda7();
        hearingDevicesDialogDelegate$$ExternalSyntheticLambda7.f$0 = this;
        VarHandle.storeStoreFence();
        return (List) stream.map(hearingDevicesDialogDelegate$$ExternalSyntheticLambda7).filter(new HearingDevicesDialogDelegate$$ExternalSyntheticLambda8(0)).collect(Collectors.toList());
    }

    @Override // com.android.settingslib.bluetooth.BluetoothCallback
    public final void onAclConnectionStateChanged(CachedBluetoothDevice cachedBluetoothDevice, int i) {
        refreshDeviceUi(getHearingDeviceItemList());
    }

    @Override // com.android.settingslib.bluetooth.BluetoothCallback
    public final void onActiveDeviceChanged(CachedBluetoothDevice cachedBluetoothDevice, int i) {
        List hearingDeviceItemList = getHearingDeviceItemList();
        refreshDeviceUi(hearingDeviceItemList);
        Executor executor = this.mMainExecutor;
        HearingDevicesDialogDelegate$$ExternalSyntheticLambda3 hearingDevicesDialogDelegate$$ExternalSyntheticLambda3 = new HearingDevicesDialogDelegate$$ExternalSyntheticLambda3(0);
        hearingDevicesDialogDelegate$$ExternalSyntheticLambda3.f$0 = this;
        hearingDevicesDialogDelegate$$ExternalSyntheticLambda3.f$1 = hearingDeviceItemList;
        VarHandle.storeStoreFence();
        executor.execute(hearingDevicesDialogDelegate$$ExternalSyntheticLambda3);
    }

    @Override // com.android.systemui.statusbar.phone.DialogDelegate
    public final void onCreate(Dialog dialog, Bundle bundle) {
        SystemUIDialog systemUIDialog = (SystemUIDialog) dialog;
        if (this.mLocalBluetoothManager == null) {
            return;
        }
        View viewFindViewById = systemUIDialog.findViewById(android.R.id.custom);
        if (viewFindViewById != null && viewFindViewById.getParent() != null) {
            ((View) viewFindViewById.getParent()).setPadding(0, 0, 0, 0);
        }
        this.mUiEventLogger.log(HearingDevicesUiEvent.HEARING_DEVICES_DIALOG_SHOW, this.mLaunchSourceId, null);
        Executor executor = this.mBgExecutor;
        HearingDevicesDialogDelegate$$ExternalSyntheticLambda3 hearingDevicesDialogDelegate$$ExternalSyntheticLambda3 = new HearingDevicesDialogDelegate$$ExternalSyntheticLambda3(2);
        hearingDevicesDialogDelegate$$ExternalSyntheticLambda3.f$0 = this;
        hearingDevicesDialogDelegate$$ExternalSyntheticLambda3.f$1 = systemUIDialog;
        VarHandle.storeStoreFence();
        executor.execute(hearingDevicesDialogDelegate$$ExternalSyntheticLambda3);
    }

    @Override // com.android.settingslib.bluetooth.BluetoothCallback
    public final void onProfileConnectionStateChanged(CachedBluetoothDevice cachedBluetoothDevice, int i, int i2) {
        refreshDeviceUi(getHearingDeviceItemList());
    }

    @Override // com.android.systemui.statusbar.phone.DialogDelegate
    public final void onStop(Dialog dialog) {
        Executor executor = this.mBgExecutor;
        HearingDevicesDialogDelegate$$ExternalSyntheticLambda2 hearingDevicesDialogDelegate$$ExternalSyntheticLambda2 = new HearingDevicesDialogDelegate$$ExternalSyntheticLambda2(0);
        hearingDevicesDialogDelegate$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        executor.execute(hearingDevicesDialogDelegate$$ExternalSyntheticLambda2);
    }

    public final void refreshDeviceUi(List list) {
        Executor executor = this.mMainExecutor;
        HearingDevicesDialogDelegate$$ExternalSyntheticLambda3 hearingDevicesDialogDelegate$$ExternalSyntheticLambda3 = new HearingDevicesDialogDelegate$$ExternalSyntheticLambda3(1);
        hearingDevicesDialogDelegate$$ExternalSyntheticLambda3.f$0 = this;
        hearingDevicesDialogDelegate$$ExternalSyntheticLambda3.f$1 = list;
        VarHandle.storeStoreFence();
        executor.execute(hearingDevicesDialogDelegate$$ExternalSyntheticLambda3);
    }

    public final void refreshPresetUi(int i, List list) {
        this.mPresetInfoAdapter.clear();
        this.mPresetInfoAdapter.addAll(list.stream().map(new HearingDevicesDialogDelegate$$ExternalSyntheticLambda12(1)).toList());
        if (i != 0) {
            int count = this.mPresetInfoAdapter.getCount();
            for (int i2 = 0; i2 < count; i2++) {
                if (((BluetoothHapPresetInfo) list.get(i2)).getIndex() == i) {
                    this.mPresetSpinner.setSelection(i2, false);
                    this.mPresetInfoAdapter.setSelected(i2);
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.accessibility.hearingaid.HearingDevicesDialogDelegate$3, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass3 implements AdapterView.OnItemSelectedListener {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ HearingDevicesDialogDelegate this$0;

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
        @Override // android.widget.AdapterView.OnItemSelectedListener
        public final void onItemSelected(AdapterView adapterView, View view, int i, long j) {
            HapClientProfile hapClientProfile;
            HapClientProfile hapClientProfile2;
            switch (this.$r8$classId) {
                case 0:
                    this.this$0.mPresetInfoAdapter.setSelected(i);
                    HearingDevicesDialogDelegate hearingDevicesDialogDelegate = this.this$0;
                    hearingDevicesDialogDelegate.mUiEventLogger.log(HearingDevicesUiEvent.HEARING_DEVICES_PRESET_SELECT, hearingDevicesDialogDelegate.mLaunchSourceId, null);
                    HearingDevicesPresetsController hearingDevicesPresetsController = this.this$0.mPresetController;
                    int index = ((BluetoothHapPresetInfo) ((hearingDevicesPresetsController.mDevice == null || hearingDevicesPresetsController.mHapClientProfile == null) ? Collections.EMPTY_LIST : hearingDevicesPresetsController.mPresetInfos).get(i)).getIndex();
                    CachedBluetoothDevice cachedBluetoothDevice = hearingDevicesPresetsController.mDevice;
                    if (cachedBluetoothDevice != null && (hapClientProfile = hearingDevicesPresetsController.mHapClientProfile) != null) {
                        hearingDevicesPresetsController.mSelectedPresetIndex = index;
                        BluetoothDevice bluetoothDevice = cachedBluetoothDevice.mDevice;
                        BluetoothHapClient bluetoothHapClient = hapClientProfile.mService;
                        boolean zSupportsSynchronizedPresets = bluetoothHapClient != null ? bluetoothHapClient.supportsSynchronizedPresets(bluetoothDevice) : false;
                        int hapGroup = hearingDevicesPresetsController.mHapClientProfile.getHapGroup(hearingDevicesPresetsController.mDevice.mDevice);
                        if (!zSupportsSynchronizedPresets) {
                            hearingDevicesPresetsController.selectPresetIndependently(index);
                            break;
                        } else if (hapGroup == -1) {
                            Log.w("HearingDevicesPresetsController", "supportSynchronizedPresets but hapGroupId is invalid.");
                            hearingDevicesPresetsController.selectPresetIndependently(index);
                            break;
                        } else if (hearingDevicesPresetsController.mDevice != null && (hapClientProfile2 = hearingDevicesPresetsController.mHapClientProfile) != null) {
                            BluetoothHapClient bluetoothHapClient2 = hapClientProfile2.mService;
                            if (bluetoothHapClient2 != null) {
                                bluetoothHapClient2.selectPresetForGroup(hapGroup, index);
                            } else {
                                Log.w("HapClientProfile", "Proxy not attached to service. Cannot select preset for group.");
                            }
                            break;
                        }
                    }
                    break;
                default:
                    this.this$0.mInputRoutingAdapter.setSelected(i);
                    HearingDevicesDialogDelegate hearingDevicesDialogDelegate2 = this.this$0;
                    hearingDevicesDialogDelegate2.mUiEventLogger.log(HearingDevicesUiEvent.HEARING_DEVICES_INPUT_ROUTING_SELECT, hearingDevicesDialogDelegate2.mLaunchSourceId, null);
                    HearingDevicesInputRoutingController hearingDevicesInputRoutingController = this.this$0.mInputRoutingController;
                    CachedBluetoothDevice cachedBluetoothDevice2 = hearingDevicesInputRoutingController.cachedDevice;
                    if (cachedBluetoothDevice2 != null) {
                        HearingDevicesInputRoutingController.InputRoutingValue[] inputRoutingValueArr = HearingDevicesInputRoutingController.InputRoutingValue.$VALUES;
                        boolean z = i == 1;
                        if (!hearingDevicesInputRoutingController.audioRoutingHelper.setPreferredInputDeviceForCalls(cachedBluetoothDevice2, z ? 2 : 0)) {
                            Log.d("HearingDevicesInputRoutingController", "Fail to configure setPreferredInputDeviceForCalls");
                        }
                        boolean z2 = !z;
                        cachedBluetoothDevice2.mDevice.setMicrophonePreferredForCalls(z2);
                        Set set = cachedBluetoothDevice2.mMemberDevices;
                        set.getClass();
                        if (!set.isEmpty()) {
                            Iterator it = set.iterator();
                            while (it.hasNext()) {
                                ((CachedBluetoothDevice) it.next()).mDevice.setMicrophonePreferredForCalls(z2);
                            }
                        }
                        break;
                    }
                    break;
            }
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public final void onNothingSelected(AdapterView adapterView) {
            int i = this.$r8$classId;
        }

        private final void onNothingSelected$com$android$systemui$accessibility$hearingaid$HearingDevicesDialogDelegate$3(AdapterView adapterView) {
        }

        private final void onNothingSelected$com$android$systemui$accessibility$hearingaid$HearingDevicesDialogDelegate$5(AdapterView adapterView) {
        }
    }
}
