package com.android.systemui.keyboard.shortcut.data.repository;

import android.hardware.input.AppLaunchData;
import android.hardware.input.InputGestureData;
import android.hardware.input.InputManager;
import android.util.Log;
import androidx.constraintlayout.widget.ConstraintSet;
import com.android.systemui.keyboard.shared.model.ShortcutCustomizationRequestResult;
import com.android.systemui.keyboard.shortcut.data.repository.AppLaunchDataRepository;
import com.android.systemui.keyboard.shortcut.shared.model.KeyCombination;
import com.android.systemui.keyboard.shortcut.shared.model.ShortcutCategoryType;
import com.android.systemui.keyboard.shortcut.shared.model.ShortcutCommand;
import com.android.systemui.keyboard.shortcut.shared.model.ShortcutCustomizationRequestInfo;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.EmptyList;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$unsafeFlow$1;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StartedLazily;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class CustomShortcutCategoriesRepository implements ShortcutCategoriesRepository {
    public final StateFlowImpl _selectedKeyCombination;
    public final StateFlowImpl _shortcutBeingCustomized;
    public final AppLaunchDataRepository appLaunchDataRepository;
    public final ReadonlyStateFlow categories;
    public final CustomInputGesturesRepository customInputGesturesRepository;
    public final ShortcutHelperInputDeviceRepository inputDeviceRepository;
    public final InputGestureDataAdapter inputGestureDataAdapter;
    public final InputManager inputManager;
    public final ReadonlyStateFlow pressedKeys;
    public final ShortcutCategoriesUtils shortcutCategoriesUtils;

    /* JADX INFO: renamed from: com.android.systemui.keyboard.shortcut.data.repository.CustomShortcutCategoriesRepository$isSelectedKeyCombinationAvailable$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
            return CustomShortcutCategoriesRepository.this.isSelectedKeyCombinationAvailable(this);
        }
    }

    public CustomShortcutCategoriesRepository(ShortcutHelperInputDeviceRepository shortcutHelperInputDeviceRepository, CoroutineScope coroutineScope, ShortcutCategoriesUtils shortcutCategoriesUtils, InputGestureDataAdapter inputGestureDataAdapter, CustomInputGesturesRepository customInputGesturesRepository, InputManager inputManager, AppLaunchDataRepository appLaunchDataRepository) {
        this.inputDeviceRepository = shortcutHelperInputDeviceRepository;
        this.shortcutCategoriesUtils = shortcutCategoriesUtils;
        this.inputGestureDataAdapter = inputGestureDataAdapter;
        this.customInputGesturesRepository = customInputGesturesRepository;
        this.inputManager = inputManager;
        this.appLaunchDataRepository = appLaunchDataRepository;
        StateFlowImpl stateFlowImplMutableStateFlow = StateFlowKt.MutableStateFlow(null);
        this._selectedKeyCombination = stateFlowImplMutableStateFlow;
        this._shortcutBeingCustomized = StateFlowKt.MutableStateFlow(null);
        ReadonlyStateFlow readonlyStateFlow = shortcutHelperInputDeviceRepository.activeInputDevice;
        FlowKt__ZipKt$combine$$inlined$unsafeFlow$1 flowKt__ZipKt$combine$$inlined$unsafeFlow$1FlowCombine = FlowKt.flowCombine(stateFlowImplMutableStateFlow, readonlyStateFlow, new CustomShortcutCategoriesRepository$pressedKeys$1(this, null));
        EmptyList emptyList = EmptyList.INSTANCE;
        StartedLazily startedLazily = SharingStarted.Companion.Lazily;
        this.pressedKeys = FlowKt.stateIn(flowKt__ZipKt$combine$$inlined$unsafeFlow$1FlowCombine, coroutineScope, startedLazily, emptyList);
        this.categories = FlowKt.stateIn(FlowKt.flowCombine(readonlyStateFlow, customInputGesturesRepository.customInputGestures, new CustomShortcutCategoriesRepository$categories$1(this, null)), coroutineScope, startedLazily, emptyList);
    }

    public final InputGestureData.Builder addAppLaunchDataFromShortcutBeingCustomized(InputGestureData.Builder builder) {
        AppLaunchData appLaunchDataCreateLaunchDataForComponent;
        Object value = this._shortcutBeingCustomized.getValue();
        ShortcutCustomizationRequestInfo.SingleShortcutCustomization singleShortcutCustomization = value instanceof ShortcutCustomizationRequestInfo.SingleShortcutCustomization ? (ShortcutCustomizationRequestInfo.SingleShortcutCustomization) value : null;
        if (singleShortcutCustomization != null && Intrinsics.areEqual(singleShortcutCustomization.getCategoryType(), ShortcutCategoryType.AppCategories.INSTANCE)) {
            ShortcutCommand defaultShortcutCommand = singleShortcutCustomization.getDefaultShortcutCommand();
            if (defaultShortcutCommand == null) {
                appLaunchDataCreateLaunchDataForComponent = AppLaunchData.createLaunchDataForComponent(singleShortcutCustomization.getPackageName(), singleShortcutCustomization.getClassName());
            } else {
                AppLaunchDataRepository appLaunchDataRepository = this.appLaunchDataRepository;
                appLaunchDataRepository.getClass();
                appLaunchDataCreateLaunchDataForComponent = (AppLaunchData) ((Map) appLaunchDataRepository.shortcutCommandToAppLaunchDataMap.$$delegate_0.getValue()).get(new AppLaunchDataRepository.ShortcutCommandKey(defaultShortcutCommand));
            }
            if (appLaunchDataCreateLaunchDataForComponent != null) {
                return builder.setAppLaunchData(appLaunchDataCreateLaunchDataForComponent);
            }
        }
        return builder;
    }

    public final InputGestureData buildInputGestureDataForShortcutBeingCustomized() {
        try {
            InputGestureData.Builder builder = new InputGestureData.Builder();
            Integer keyGestureTypeForShortcutBeingCustomized = getKeyGestureTypeForShortcutBeingCustomized();
            if (keyGestureTypeForShortcutBeingCustomized == null) {
                Log.w("CustomShortcutCategoriesRepository", "Could not find KeyGestureType for shortcut " + this._shortcutBeingCustomized.getValue());
            } else {
                builder = builder.setKeyGestureType(keyGestureTypeForShortcutBeingCustomized.intValue());
            }
            return addAppLaunchDataFromShortcutBeingCustomized(builder.setTrigger(buildTriggerFromSelectedKeyCombination())).build();
        } catch (IllegalArgumentException e) {
            Log.w("CustomShortcutCategoriesRepository", "could not add custom shortcut: " + e);
            return null;
        }
    }

    public final InputGestureData.Trigger buildTriggerFromSelectedKeyCombination() {
        KeyCombination keyCombination = (KeyCombination) this._selectedKeyCombination.getValue();
        if ((keyCombination != null ? keyCombination.keyCode : null) == null) {
            Log.w("CustomShortcutCategoriesRepository", "User requested to set shortcut but selected key combination is " + keyCombination);
            return null;
        }
        int iIntValue = keyCombination.keyCode.intValue();
        int i = keyCombination.modifiers;
        Iterator it = ShortcutCategoriesUtils.SUPPORTED_MODIFIERS.iterator();
        if (!it.hasNext()) {
            throw new UnsupportedOperationException("Empty collection can't be reduced.");
        }
        Object next = it.next();
        while (it.hasNext()) {
            next = Integer.valueOf(((Number) next).intValue() | ((Number) it.next()).intValue());
        }
        return InputGestureData.createKeyTrigger(iIntValue, i & ((Number) next).intValue());
    }

    public final Object confirmAndSetShortcutCurrentlyBeingCustomized(Continuation continuation) {
        InputGestureData inputGestureDataBuildInputGestureDataForShortcutBeingCustomized = buildInputGestureDataForShortcutBeingCustomized();
        if (inputGestureDataBuildInputGestureDataForShortcutBeingCustomized == null) {
            return ShortcutCustomizationRequestResult.ERROR_OTHER;
        }
        CustomInputGesturesRepository customInputGesturesRepository = this.customInputGesturesRepository;
        return BuildersKt.withContext(customInputGesturesRepository.bgCoroutineContext, new CustomInputGesturesRepository$addCustomInputGesture$2(customInputGesturesRepository, inputGestureDataBuildInputGestureDataForShortcutBeingCustomized, null), continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00ec A[EDGE_INSN: B:60:0x00ec->B:46:0x00ec BREAK  A[LOOP:1: B:24:0x0077->B:64:?], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:64:? A[LOOP:1: B:24:0x0077->B:64:?, LOOP_END, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object deleteShortcutCurrentlyBeingCustomized(kotlin.coroutines.Continuation r17) {
        /*
            Method dump skipped, instruction units count: 265
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyboard.shortcut.data.repository.CustomShortcutCategoriesRepository.deleteShortcutCurrentlyBeingCustomized(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.android.systemui.keyboard.shortcut.data.repository.ShortcutCategoriesRepository
    public final Flow getCategories() {
        return this.categories;
    }

    public final Integer getKeyGestureTypeForShortcutBeingCustomized() {
        ShortcutCustomizationRequestInfo shortcutCustomizationRequestInfo = (ShortcutCustomizationRequestInfo) this._shortcutBeingCustomized.getValue();
        ShortcutCustomizationRequestInfo.SingleShortcutCustomization singleShortcutCustomization = shortcutCustomizationRequestInfo instanceof ShortcutCustomizationRequestInfo.SingleShortcutCustomization ? (ShortcutCustomizationRequestInfo.SingleShortcutCustomization) shortcutCustomizationRequestInfo : null;
        if (singleShortcutCustomization == null) {
            Log.w("CustomShortcutCategoriesRepository", "Requested key gesture type from label but shortcut being customized is null");
            return null;
        }
        String label = singleShortcutCustomization.getLabel();
        if (Intrinsics.areEqual(singleShortcutCustomization.getCategoryType(), ShortcutCategoryType.AppCategories.INSTANCE)) {
            return 51;
        }
        InputGestureMaps inputGestureMaps = this.inputGestureDataAdapter.inputGestureMaps;
        Set<Map.Entry> setEntrySet = inputGestureMaps.gestureToInternalKeyboardShortcutInfoLabelResIdMap.entrySet();
        int iMapCapacity = MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(setEntrySet, 10));
        if (iMapCapacity < 16) {
            iMapCapacity = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iMapCapacity);
        for (Map.Entry entry : setEntrySet) {
            linkedHashMap.put(inputGestureMaps.context.getString(((Number) entry.getValue()).intValue()), Integer.valueOf(((Number) entry.getKey()).intValue()));
        }
        return (Integer) linkedHashMap.get(label);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object isSelectedKeyCombinationAvailable(kotlin.coroutines.jvm.internal.ContinuationImpl r7) throws java.lang.Throwable {
        /*
            r6 = this;
            boolean r0 = r7 instanceof com.android.systemui.keyboard.shortcut.data.repository.CustomShortcutCategoriesRepository.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r7
            com.android.systemui.keyboard.shortcut.data.repository.CustomShortcutCategoriesRepository$isSelectedKeyCombinationAvailable$1 r0 = (com.android.systemui.keyboard.shortcut.data.repository.CustomShortcutCategoriesRepository.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.keyboard.shortcut.data.repository.CustomShortcutCategoriesRepository$isSelectedKeyCombinationAvailable$1 r0 = new com.android.systemui.keyboard.shortcut.data.repository.CustomShortcutCategoriesRepository$isSelectedKeyCombinationAvailable$1
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            java.lang.Object r6 = r0.L$0
            android.hardware.input.InputGestureData$Trigger r6 = (android.hardware.input.InputGestureData.Trigger) r6
            kotlin.ResultKt.throwOnFailure(r7)
            goto L54
        L2b:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L33:
            kotlin.ResultKt.throwOnFailure(r7)
            android.hardware.input.InputGestureData$Trigger r7 = r6.buildTriggerFromSelectedKeyCombination()
            if (r7 != 0) goto L3f
            java.lang.Boolean r6 = java.lang.Boolean.FALSE
            return r6
        L3f:
            r2 = 0
            r0.L$0 = r2
            r0.label = r3
            com.android.systemui.keyboard.shortcut.data.repository.CustomInputGesturesRepository r6 = r6.customInputGesturesRepository
            kotlin.coroutines.CoroutineContext r4 = r6.bgCoroutineContext
            com.android.systemui.keyboard.shortcut.data.repository.CustomInputGesturesRepository$getInputGestureByTrigger$2 r5 = new com.android.systemui.keyboard.shortcut.data.repository.CustomInputGesturesRepository$getInputGestureByTrigger$2
            r5.<init>(r6, r7, r2)
            java.lang.Object r7 = kotlinx.coroutines.BuildersKt.withContext(r4, r5, r0)
            if (r7 != r1) goto L54
            return r1
        L54:
            if (r7 != 0) goto L57
            goto L58
        L57:
            r3 = 0
        L58:
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r3)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyboard.shortcut.data.repository.CustomShortcutCategoriesRepository.isSelectedKeyCombinationAvailable(kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public final Object resetAllCustomShortcuts(Continuation continuation) {
        CustomInputGesturesRepository customInputGesturesRepository = this.customInputGesturesRepository;
        return BuildersKt.withContext(customInputGesturesRepository.bgCoroutineContext, new CustomInputGesturesRepository$resetAllCustomInputGestures$2(customInputGesturesRepository, null), continuation);
    }
}
