package com.android.systemui.tuner;

import android.app.ActionBar;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.Toolbar;
import androidx.activity.EdgeToEdge;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.os.BuildCompat;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.BackStackRecord;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentLifecycleCallbacksDispatcher;
import androidx.fragment.app.FragmentManagerImpl;
import androidx.preference.Preference;
import androidx.preference.PreferenceFragmentCompat;
import androidx.preference.PreferenceManager;
import androidx.preference.PreferenceScreen;
import com.android.settingslib.collapsingtoolbar.CollapsingToolbarBaseActivity$DelegateCallback;
import com.android.settingslib.collapsingtoolbar.CollapsingToolbarDelegate;
import com.android.settingslib.collapsingtoolbar.CollapsingToolbarDelegate$$ExternalSyntheticLambda0;
import com.android.settingslib.collapsingtoolbar.EdgeToEdgeUtils$$ExternalSyntheticLambda0;
import com.android.settingslib.widget.SettingsThemeHelper;
import com.android.systemui.Dependency;
import com.android.systemui.Dumpable;
import com.android.systemui.demomode.DemoModeController;
import com.android.systemui.fragments.FragmentService;
import com.android.systemui.util.settings.GlobalSettings;
import com.android.wm.shell.R;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.CollapsingToolbarLayout;
import com.google.android.material.color.DynamicColors;
import com.google.android.material.internal.CollapsingTextHelper;
import java.lang.invoke.VarHandle;
import java.util.WeakHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public class TunerActivity extends FragmentActivity {
    public static final /* synthetic */ int $r8$clinit = 0;
    public final DemoModeController mDemoModeController;
    public final GlobalSettings mGlobalSettings;
    public CollapsingToolbarDelegate mToolbardelegate;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public class SubSettingsFragment extends PreferenceFragmentCompat {
        public PreferenceScreen mParentScreen;

        @Override // androidx.preference.PreferenceFragmentCompat
        public final void onCreatePreferences(String str) {
            this.mParentScreen = (PreferenceScreen) ((PreferenceFragmentCompat) getTargetFragment(true)).getPreferenceScreen().findPreference(str);
            PreferenceManager preferenceManager = this.mPreferenceManager;
            PreferenceScreen preferenceScreen = new PreferenceScreen(preferenceManager.mContext, null);
            preferenceScreen.onAttachedToHierarchy(preferenceManager);
            setPreferenceScreen(preferenceScreen);
            while (this.mParentScreen.getPreferenceCount() > 0) {
                Preference preference = this.mParentScreen.getPreference(0);
                this.mParentScreen.removePreference(preference);
                preferenceScreen.addPreference(preference);
            }
        }

        @Override // androidx.fragment.app.Fragment
        public final void onDestroy() {
            this.mCalled = true;
            PreferenceScreen preferenceScreen = getPreferenceScreen();
            while (preferenceScreen.getPreferenceCount() > 0) {
                Preference preference = preferenceScreen.getPreference(0);
                preferenceScreen.removePreference(preference);
                this.mParentScreen.addPreference(preference);
            }
        }
    }

    public TunerActivity(DemoModeController demoModeController, GlobalSettings globalSettings) {
        this.mDemoModeController = demoModeController;
        this.mGlobalSettings = globalSettings;
    }

    @Override // android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public final Resources.Theme getTheme() {
        Resources.Theme theme = super.getTheme();
        if (SettingsThemeHelper.isExpressiveTheme(this)) {
            theme.applyStyle(R.style.Theme_SubSettingsBase_Expressive, true);
        }
        return theme;
    }

    public final CollapsingToolbarDelegate getToolbarDelegate() {
        if (this.mToolbardelegate == null) {
            CollapsingToolbarBaseActivity$DelegateCallback collapsingToolbarBaseActivity$DelegateCallback = new CollapsingToolbarBaseActivity$DelegateCallback();
            collapsingToolbarBaseActivity$DelegateCallback.this$0 = this;
            VarHandle.storeStoreFence();
            CollapsingToolbarDelegate collapsingToolbarDelegate = new CollapsingToolbarDelegate();
            collapsingToolbarDelegate.mHostCallback = collapsingToolbarBaseActivity$DelegateCallback;
            VarHandle.storeStoreFence();
            this.mToolbardelegate = collapsingToolbarDelegate;
        }
        return this.mToolbardelegate;
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        if (getSupportFragmentManager().popBackStackImmediate$1()) {
            return;
        }
        onBackPressed$com$android$settingslib$collapsingtoolbar$CollapsingToolbarBaseActivity();
    }

    public final void onBackPressed$com$android$settingslib$collapsingtoolbar$CollapsingToolbarBaseActivity() {
        super.onBackPressed();
        if (getSupportFragmentManager().getBackStackEntryCount() == 0) {
            finishAfterTransition();
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        Fragment statusBarTuner;
        View viewPeekDecorView;
        Context context;
        onCreate$com$android$settingslib$collapsingtoolbar$CollapsingToolbarBaseActivity(bundle);
        setContentView(R.layout.tuner_activity);
        int[] iArr = DynamicColors.DYNAMIC_COLOR_THEME_OVERLAY_ATTRIBUTE;
        int i = BuildCompat.$r8$clinit;
        TypedArray typedArrayObtainStyledAttributes = obtainStyledAttributes(DynamicColors.DYNAMIC_COLOR_THEME_OVERLAY_ATTRIBUTE);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        getTheme().applyStyle(resourceId, true);
        Window window = getWindow();
        Resources.Theme theme = (window == null || (viewPeekDecorView = window.peekDecorView()) == null || (context = viewPeekDecorView.getContext()) == null) ? null : context.getTheme();
        if (theme != null) {
            theme.applyStyle(resourceId, true);
        }
        View viewFindViewById = findViewById(R.id.content_frame);
        TunerActivity$$ExternalSyntheticLambda0 tunerActivity$$ExternalSyntheticLambda0 = new TunerActivity$$ExternalSyntheticLambda0();
        WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
        ViewCompat.Api21Impl.setOnApplyWindowInsetsListener(viewFindViewById, tunerActivity$$ExternalSyntheticLambda0);
        if (getSupportFragmentManager().findFragmentByTag("tuner") == null) {
            String action = getIntent().getAction();
            if ("com.android.settings.action.DEMO_MODE".equals(action)) {
                DemoModeFragment demoModeFragment = new DemoModeFragment();
                demoModeFragment.mDemoModeController = this.mDemoModeController;
                demoModeFragment.mGlobalSettings = this.mGlobalSettings;
                statusBarTuner = demoModeFragment;
            } else {
                statusBarTuner = "com.android.settings.action.STATUS_BAR_TUNER".equals(action) ? new StatusBarTuner() : new TunerFragment();
            }
            FragmentManagerImpl supportFragmentManager = getSupportFragmentManager();
            supportFragmentManager.getClass();
            BackStackRecord backStackRecord = new BackStackRecord(supportFragmentManager);
            backStackRecord.replace(R.id.content_frame, statusBarTuner, "tuner");
            backStackRecord.commit();
        }
    }

    public final void onCreate$com$android$settingslib$collapsingtoolbar$CollapsingToolbarBaseActivity(Bundle bundle) {
        Intent intent = getIntent();
        if (!(intent == null ? false : intent.getBooleanExtra("isSetupFlow", false))) {
            EdgeToEdge.enable$default(this);
            View viewFindViewById = findViewById(android.R.id.content);
            EdgeToEdgeUtils$$ExternalSyntheticLambda0 edgeToEdgeUtils$$ExternalSyntheticLambda0 = new EdgeToEdgeUtils$$ExternalSyntheticLambda0();
            edgeToEdgeUtils$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
            ViewCompat.Api21Impl.setOnApplyWindowInsetsListener(viewFindViewById, edgeToEdgeUtils$$ExternalSyntheticLambda0);
        }
        super.onCreate(bundle);
        CollapsingToolbarDelegate toolbarDelegate = getToolbarDelegate();
        toolbarDelegate.getClass();
        FragmentManagerImpl supportFragmentManager = getSupportFragmentManager();
        CollapsingToolbarDelegate.AnonymousClass1 anonymousClass1 = new CollapsingToolbarDelegate.AnonymousClass1();
        anonymousClass1.this$0 = toolbarDelegate;
        anonymousClass1.val$activity = this;
        VarHandle.storeStoreFence();
        CopyOnWriteArrayList copyOnWriteArrayList = supportFragmentManager.mLifecycleCallbacksDispatcher.lifecycleCallbacks;
        FragmentLifecycleCallbacksDispatcher.FragmentLifecycleCallbacksHolder fragmentLifecycleCallbacksHolder = new FragmentLifecycleCallbacksDispatcher.FragmentLifecycleCallbacksHolder();
        fragmentLifecycleCallbacksHolder.callback = anonymousClass1;
        VarHandle.storeStoreFence();
        copyOnWriteArrayList.add(fragmentLifecycleCallbacksHolder);
        if (SettingsThemeHelper.isExpressiveTheme(this)) {
            setTheme(R.style.Theme_SubSettingsBase_Expressive);
        }
        CollapsingToolbarDelegate toolbarDelegate2 = getToolbarDelegate();
        LayoutInflater layoutInflater = getLayoutInflater();
        CollapsingToolbarBaseActivity$DelegateCallback collapsingToolbarBaseActivity$DelegateCallback = toolbarDelegate2.mHostCallback;
        boolean zIsExpressiveTheme = SettingsThemeHelper.isExpressiveTheme(this);
        toolbarDelegate2.mIsExpressiveTheme = zIsExpressiveTheme;
        View viewInflate = layoutInflater.inflate(zIsExpressiveTheme ? R.layout.settingslib_expressive_collapsing_toolbar_base_layout : R.layout.collapsing_toolbar_base_layout, (ViewGroup) null, false);
        if (viewInflate instanceof CoordinatorLayout) {
        }
        toolbarDelegate2.mCollapsingToolbarLayout = (CollapsingToolbarLayout) viewInflate.findViewById(R.id.collapsing_toolbar);
        AppBarLayout appBarLayout = (AppBarLayout) viewInflate.findViewById(R.id.app_bar);
        toolbarDelegate2.mAppBarLayout = appBarLayout;
        CollapsingToolbarLayout collapsingToolbarLayout = toolbarDelegate2.mCollapsingToolbarLayout;
        if (collapsingToolbarLayout != null) {
            CollapsingTextHelper collapsingTextHelper = collapsingToolbarLayout.collapsingTitleHelper;
            collapsingTextHelper.lineSpacingMultiplier = 1.1f;
            collapsingTextHelper.hyphenationFrequency = 3;
            CollapsingToolbarDelegate$$ExternalSyntheticLambda0 collapsingToolbarDelegate$$ExternalSyntheticLambda0 = new CollapsingToolbarDelegate$$ExternalSyntheticLambda0();
            if (collapsingTextHelper.staticLayoutBuilderConfigurer != collapsingToolbarDelegate$$ExternalSyntheticLambda0) {
                collapsingTextHelper.staticLayoutBuilderConfigurer = collapsingToolbarDelegate$$ExternalSyntheticLambda0;
                collapsingTextHelper.recalculate(true);
            }
        }
        if (appBarLayout != null) {
            CoordinatorLayout.LayoutParams layoutParams = (CoordinatorLayout.LayoutParams) appBarLayout.getLayoutParams();
            AppBarLayout.Behavior behavior = new AppBarLayout.Behavior();
            behavior.onDragCallback = new CollapsingToolbarDelegate.AnonymousClass2();
            layoutParams.setBehavior(behavior);
        }
        toolbarDelegate2.mContentFrameLayout = (FrameLayout) viewInflate.findViewById(R.id.content_frame);
        Log.d("CTBdelegate", "onCreateView: from NonAppCompatActivity.");
        Toolbar toolbar = (Toolbar) viewInflate.findViewById(R.id.action_bar);
        TunerActivity tunerActivity = collapsingToolbarBaseActivity$DelegateCallback.this$0;
        super.setActionBar(toolbar);
        ActionBar actionBar = super.getActionBar();
        if (actionBar != null) {
            actionBar.setDisplayHomeAsUpEnabled(true);
            actionBar.setHomeButtonEnabled(true);
            if (toolbarDelegate2.mIsExpressiveTheme) {
                actionBar.setHomeAsUpIndicator(R.drawable.settingslib_expressive_icon_back);
            }
            actionBar.setDisplayShowTitleEnabled(true);
        }
        super.setContentView(viewInflate);
        Intent intent2 = getIntent();
        if (intent2 == null ? false : intent2.getBooleanExtra("isSetupFlow", false)) {
            findViewById(R.id.content_parent).setFitsSystemWindows(false);
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        TunerActivity$$ExternalSyntheticLambda1 tunerActivity$$ExternalSyntheticLambda1 = new TunerActivity$$ExternalSyntheticLambda1();
        Dependency dependency = Dependency.sDependency;
        Object objRemove = dependency.mDependencies.remove(FragmentService.class);
        if (objRemove instanceof Dumpable) {
            dependency.mDumpManager.unregisterDumpable(objRemove.getClass().getName());
        }
        if (objRemove != null) {
            tunerActivity$$ExternalSyntheticLambda1.accept(objRemove);
        }
    }

    @Override // android.app.Activity
    public final boolean onNavigateUp() {
        if (getSupportFragmentManager().getBackStackEntryCount() > 0) {
            getSupportFragmentManager().popBackStackImmediate$1();
        }
        if (getSupportFragmentManager().getBackStackEntryCount() != 0) {
            return true;
        }
        finishAfterTransition();
        return true;
    }

    public final boolean onPreferenceStartFragment(Preference preference) {
        try {
            PreferenceFragmentCompat preferenceFragmentCompat = (PreferenceFragmentCompat) Class.forName(preference.mFragment).newInstance();
            Bundle bundle = new Bundle(1);
            bundle.putString("androidx.preference.PreferenceFragmentCompat.PREFERENCE_ROOT", preference.mKey);
            preferenceFragmentCompat.setArguments(bundle);
            FragmentManagerImpl supportFragmentManager = getSupportFragmentManager();
            supportFragmentManager.getClass();
            BackStackRecord backStackRecord = new BackStackRecord(supportFragmentManager);
            setTitle(preference.getTitle());
            backStackRecord.replace(R.id.content_frame, preferenceFragmentCompat, null);
            backStackRecord.commit();
            return true;
        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException e) {
            Log.d("TunerActivity", "Problem launching fragment", e);
            return false;
        }
    }

    public final void onPreferenceStartScreen(PreferenceFragmentCompat preferenceFragmentCompat, PreferenceScreen preferenceScreen) {
        FragmentManagerImpl supportFragmentManager = getSupportFragmentManager();
        supportFragmentManager.getClass();
        BackStackRecord backStackRecord = new BackStackRecord(supportFragmentManager);
        SubSettingsFragment subSettingsFragment = new SubSettingsFragment();
        Bundle bundle = new Bundle(1);
        bundle.putString("androidx.preference.PreferenceFragmentCompat.PREFERENCE_ROOT", preferenceScreen.mKey);
        subSettingsFragment.setArguments(bundle);
        subSettingsFragment.setTargetFragment(preferenceFragmentCompat);
        backStackRecord.replace(R.id.content_frame, subSettingsFragment, null);
        backStackRecord.commit();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void setContentView(int i) {
        CollapsingToolbarDelegate collapsingToolbarDelegate = this.mToolbardelegate;
        ViewGroup viewGroup = collapsingToolbarDelegate == null ? (ViewGroup) findViewById(R.id.content_frame) : collapsingToolbarDelegate.mContentFrameLayout;
        if (viewGroup != null) {
            viewGroup.removeAllViews();
        }
        LayoutInflater.from(this).inflate(i, viewGroup);
    }

    @Override // android.app.Activity
    public final void setTitle(CharSequence charSequence) {
        CollapsingToolbarDelegate toolbarDelegate = getToolbarDelegate();
        CollapsingToolbarLayout collapsingToolbarLayout = toolbarDelegate.mCollapsingToolbarLayout;
        if (collapsingToolbarLayout != null) {
            collapsingToolbarLayout.setTitle(charSequence);
        }
        super.setTitle(charSequence);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void setContentView(View view) {
        CollapsingToolbarDelegate collapsingToolbarDelegate = this.mToolbardelegate;
        ViewGroup viewGroup = collapsingToolbarDelegate == null ? (ViewGroup) findViewById(R.id.content_frame) : collapsingToolbarDelegate.mContentFrameLayout;
        if (viewGroup != null) {
            viewGroup.addView(view);
        }
    }

    @Override // android.app.Activity
    public final void setTitle(int i) {
        setTitle(getText(i));
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        CollapsingToolbarDelegate collapsingToolbarDelegate = this.mToolbardelegate;
        ViewGroup viewGroup = collapsingToolbarDelegate == null ? (ViewGroup) findViewById(R.id.content_frame) : collapsingToolbarDelegate.mContentFrameLayout;
        if (viewGroup != null) {
            viewGroup.addView(view, layoutParams);
        }
    }
}
