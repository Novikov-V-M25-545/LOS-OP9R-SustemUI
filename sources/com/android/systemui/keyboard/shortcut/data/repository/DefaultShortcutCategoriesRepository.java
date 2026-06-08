package com.android.systemui.keyboard.shortcut.data.repository;

import com.android.systemui.keyboard.shortcut.data.source.AccessibilityShortcutsSource;
import com.android.systemui.keyboard.shortcut.data.source.AppCategoriesShortcutsSource;
import com.android.systemui.keyboard.shortcut.data.source.CurrentAppShortcutsSource;
import com.android.systemui.keyboard.shortcut.data.source.InputShortcutsSource;
import com.android.systemui.keyboard.shortcut.data.source.KeyboardShortcutGroupsSource;
import com.android.systemui.keyboard.shortcut.data.source.MultitaskingShortcutsSource;
import com.android.systemui.keyboard.shortcut.data.source.SystemShortcutsSource;
import com.android.systemui.keyboard.shortcut.shared.model.ShortcutCategoryType;
import java.lang.invoke.VarHandle;
import java.util.Arrays;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SharingStarted;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DefaultShortcutCategoriesRepository implements ShortcutCategoriesRepository {
    public final ReadonlyStateFlow categories;
    public final List sources;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class InternalGroupsSource {
        public final KeyboardShortcutGroupsSource source;
        public final Function1 typeProvider;

        public InternalGroupsSource(KeyboardShortcutGroupsSource keyboardShortcutGroupsSource, Function1 function1) {
            this.source = keyboardShortcutGroupsSource;
            this.typeProvider = function1;
        }
    }

    public DefaultShortcutCategoriesRepository(CoroutineScope coroutineScope, SystemShortcutsSource systemShortcutsSource, MultitaskingShortcutsSource multitaskingShortcutsSource, AppCategoriesShortcutsSource appCategoriesShortcutsSource, InputShortcutsSource inputShortcutsSource, CurrentAppShortcutsSource currentAppShortcutsSource, AccessibilityShortcutsSource accessibilityShortcutsSource, ShortcutHelperInputDeviceRepository shortcutHelperInputDeviceRepository, ShortcutCategoriesUtils shortcutCategoriesUtils) {
        final int i = 0;
        InternalGroupsSource internalGroupsSource = new InternalGroupsSource(systemShortcutsSource, new Function1() { // from class: com.android.systemui.keyboard.shortcut.data.repository.DefaultShortcutCategoriesRepository$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                switch (i) {
                    case 0:
                        return ShortcutCategoryType.System.INSTANCE;
                    case 1:
                        return ShortcutCategoryType.MultiTasking.INSTANCE;
                    case 2:
                        return ShortcutCategoryType.AppCategories.INSTANCE;
                    case 3:
                        return ShortcutCategoryType.InputMethodEditor.INSTANCE;
                    default:
                        return ShortcutCategoryType.Accessibility.INSTANCE;
                }
            }
        });
        final int i2 = 1;
        InternalGroupsSource internalGroupsSource2 = new InternalGroupsSource(multitaskingShortcutsSource, new Function1() { // from class: com.android.systemui.keyboard.shortcut.data.repository.DefaultShortcutCategoriesRepository$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                switch (i2) {
                    case 0:
                        return ShortcutCategoryType.System.INSTANCE;
                    case 1:
                        return ShortcutCategoryType.MultiTasking.INSTANCE;
                    case 2:
                        return ShortcutCategoryType.AppCategories.INSTANCE;
                    case 3:
                        return ShortcutCategoryType.InputMethodEditor.INSTANCE;
                    default:
                        return ShortcutCategoryType.Accessibility.INSTANCE;
                }
            }
        });
        final int i3 = 2;
        InternalGroupsSource internalGroupsSource3 = new InternalGroupsSource(appCategoriesShortcutsSource, new Function1() { // from class: com.android.systemui.keyboard.shortcut.data.repository.DefaultShortcutCategoriesRepository$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                switch (i3) {
                    case 0:
                        return ShortcutCategoryType.System.INSTANCE;
                    case 1:
                        return ShortcutCategoryType.MultiTasking.INSTANCE;
                    case 2:
                        return ShortcutCategoryType.AppCategories.INSTANCE;
                    case 3:
                        return ShortcutCategoryType.InputMethodEditor.INSTANCE;
                    default:
                        return ShortcutCategoryType.Accessibility.INSTANCE;
                }
            }
        });
        final int i4 = 3;
        InternalGroupsSource internalGroupsSource4 = new InternalGroupsSource(inputShortcutsSource, new Function1() { // from class: com.android.systemui.keyboard.shortcut.data.repository.DefaultShortcutCategoriesRepository$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                switch (i4) {
                    case 0:
                        return ShortcutCategoryType.System.INSTANCE;
                    case 1:
                        return ShortcutCategoryType.MultiTasking.INSTANCE;
                    case 2:
                        return ShortcutCategoryType.AppCategories.INSTANCE;
                    case 3:
                        return ShortcutCategoryType.InputMethodEditor.INSTANCE;
                    default:
                        return ShortcutCategoryType.Accessibility.INSTANCE;
                }
            }
        });
        final int i5 = 4;
        InternalGroupsSource internalGroupsSource5 = new InternalGroupsSource(accessibilityShortcutsSource, new Function1() { // from class: com.android.systemui.keyboard.shortcut.data.repository.DefaultShortcutCategoriesRepository$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                switch (i5) {
                    case 0:
                        return ShortcutCategoryType.System.INSTANCE;
                    case 1:
                        return ShortcutCategoryType.MultiTasking.INSTANCE;
                    case 2:
                        return ShortcutCategoryType.AppCategories.INSTANCE;
                    case 3:
                        return ShortcutCategoryType.InputMethodEditor.INSTANCE;
                    default:
                        return ShortcutCategoryType.Accessibility.INSTANCE;
                }
            }
        });
        DefaultShortcutCategoriesRepository$$ExternalSyntheticLambda5 defaultShortcutCategoriesRepository$$ExternalSyntheticLambda5 = new DefaultShortcutCategoriesRepository$$ExternalSyntheticLambda5();
        defaultShortcutCategoriesRepository$$ExternalSyntheticLambda5.f$0 = this;
        VarHandle.storeStoreFence();
        this.sources = Arrays.asList(internalGroupsSource, internalGroupsSource2, internalGroupsSource3, internalGroupsSource4, internalGroupsSource5, new InternalGroupsSource(currentAppShortcutsSource, defaultShortcutCategoriesRepository$$ExternalSyntheticLambda5));
        ReadonlyStateFlow readonlyStateFlow = shortcutHelperInputDeviceRepository.activeInputDevice;
        DefaultShortcutCategoriesRepository$special$$inlined$map$1 defaultShortcutCategoriesRepository$special$$inlined$map$1 = new DefaultShortcutCategoriesRepository$special$$inlined$map$1();
        defaultShortcutCategoriesRepository$special$$inlined$map$1.$this_unsafeTransform$inlined = readonlyStateFlow;
        defaultShortcutCategoriesRepository$special$$inlined$map$1.this$0 = this;
        defaultShortcutCategoriesRepository$special$$inlined$map$1.$shortcutCategoriesUtils$inlined = shortcutCategoriesUtils;
        VarHandle.storeStoreFence();
        this.categories = FlowKt.stateIn(defaultShortcutCategoriesRepository$special$$inlined$map$1, coroutineScope, SharingStarted.Companion.Lazily, EmptyList.INSTANCE);
    }

    @Override // com.android.systemui.keyboard.shortcut.data.repository.ShortcutCategoriesRepository
    public final Flow getCategories() {
        return this.categories;
    }
}
