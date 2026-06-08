package com.android.systemui.tuner;

import android.app.DialogFragment;
import android.app.Fragment;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.content.res.TypedArrayUtils;
import androidx.core.view.ViewCompat;
import androidx.preference.DialogPreference;
import androidx.preference.EditTextPreference;
import androidx.preference.EditTextPreferenceDialogFragment;
import androidx.preference.ListPreference;
import androidx.preference.ListPreferenceDialogFragment;
import androidx.preference.MultiSelectListPreference;
import androidx.preference.MultiSelectListPreferenceDialogFragment;
import androidx.preference.Preference;
import androidx.preference.PreferenceFragment$1;
import androidx.preference.PreferenceFragment$2;
import androidx.preference.PreferenceFragment$DividerDecoration;
import androidx.preference.PreferenceGroupAdapter;
import androidx.preference.PreferenceManager;
import androidx.preference.PreferenceRecyclerViewAccessibilityDelegate;
import androidx.preference.PreferenceScreen;
import androidx.preference.R$styleable;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.android.systemui.tuner.CustomListPreference;
import com.android.systemui.tuner.TunerPreferenceFragment;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class TunerPreferenceFragment extends Fragment implements PreferenceManager.OnPreferenceTreeClickListener, PreferenceManager.OnDisplayPreferenceDialogListener, PreferenceManager.OnNavigateToScreenListener, DialogPreference.TargetFragment {
    public final PreferenceFragment$DividerDecoration mDividerDecoration;
    public final PreferenceFragment$1 mHandler;
    public boolean mHavePrefs;
    public boolean mInitDone;
    public int mLayoutResId;
    public RecyclerView mList;
    public PreferenceManager mPreferenceManager;
    public final PreferenceFragment$2 mRequestFocus;
    public Context mStyledContext;

    /* JADX WARN: Type inference failed for: r0v2, types: [androidx.preference.PreferenceFragment$1] */
    public TunerPreferenceFragment() {
        PreferenceFragment$DividerDecoration preferenceFragment$DividerDecoration = new PreferenceFragment$DividerDecoration();
        preferenceFragment$DividerDecoration.this$0 = this;
        preferenceFragment$DividerDecoration.mAllowDividerAfterLastItem = true;
        VarHandle.storeStoreFence();
        this.mDividerDecoration = preferenceFragment$DividerDecoration;
        this.mLayoutResId = R.layout.preference_list_fragment;
        this.mHandler = new Handler() { // from class: androidx.preference.PreferenceFragment$1
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                if (message.what != 1) {
                    return;
                }
                TunerPreferenceFragment tunerPreferenceFragment = this.this$0;
                PreferenceScreen preferenceScreen = tunerPreferenceFragment.mPreferenceManager.mPreferenceScreen;
                if (preferenceScreen != null) {
                    tunerPreferenceFragment.mList.setAdapter(new PreferenceGroupAdapter(preferenceScreen));
                    preferenceScreen.onAttached();
                }
            }
        };
        PreferenceFragment$2 preferenceFragment$2 = new PreferenceFragment$2();
        preferenceFragment$2.this$0 = this;
        VarHandle.storeStoreFence();
        this.mRequestFocus = preferenceFragment$2;
    }

    @Override // androidx.preference.DialogPreference.TargetFragment
    public final Preference findPreference(CharSequence charSequence) {
        PreferenceScreen preferenceScreen;
        PreferenceManager preferenceManager = this.mPreferenceManager;
        if (preferenceManager == null || (preferenceScreen = preferenceManager.mPreferenceScreen) == null) {
            return null;
        }
        return preferenceScreen.findPreference(charSequence);
    }

    @Override // android.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        TypedValue typedValue = new TypedValue();
        getActivity().getTheme().resolveAttribute(R.attr.preferenceTheme, typedValue, true);
        int i = typedValue.resourceId;
        if (i == 0) {
            i = R.style.PreferenceThemeOverlay;
        }
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(getActivity(), i);
        this.mStyledContext = contextThemeWrapper;
        PreferenceManager preferenceManager = new PreferenceManager(contextThemeWrapper);
        this.mPreferenceManager = preferenceManager;
        preferenceManager.mOnNavigateToScreenListener = this;
        onCreatePreferences(getArguments() != null ? getArguments().getString("androidx.preference.PreferenceFragmentCompat.PREFERENCE_ROOT") : null);
    }

    public abstract void onCreatePreferences(String str);

    @Override // android.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        RecyclerView recyclerView;
        Context context = this.mStyledContext;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(null, R$styleable.PreferenceFragment, TypedArrayUtils.getAttr(R.attr.preferenceFragmentStyle, android.R.attr.preferenceFragmentStyle, context), 0);
        this.mLayoutResId = typedArrayObtainStyledAttributes.getResourceId(0, this.mLayoutResId);
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(1);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(2, -1);
        boolean z = typedArrayObtainStyledAttributes.getBoolean(3, true);
        typedArrayObtainStyledAttributes.recycle();
        LayoutInflater layoutInflaterCloneInContext = layoutInflater.cloneInContext(this.mStyledContext);
        View viewInflate = layoutInflaterCloneInContext.inflate(this.mLayoutResId, viewGroup, false);
        View viewFindViewById = viewInflate.findViewById(android.R.id.list_container);
        if (!(viewFindViewById instanceof ViewGroup)) {
            throw new RuntimeException("Content has view with id attribute 'android.R.id.list_container' that is not a ViewGroup class");
        }
        ViewGroup viewGroup2 = (ViewGroup) viewFindViewById;
        if (!this.mStyledContext.getPackageManager().hasSystemFeature("android.hardware.type.automotive") || (recyclerView = (RecyclerView) viewGroup2.findViewById(R.id.recycler_view)) == null) {
            recyclerView = (RecyclerView) layoutInflaterCloneInContext.inflate(R.layout.preference_recyclerview, viewGroup2, false);
            getActivity();
            recyclerView.setLayoutManager(new LinearLayoutManager(1));
            PreferenceRecyclerViewAccessibilityDelegate preferenceRecyclerViewAccessibilityDelegate = new PreferenceRecyclerViewAccessibilityDelegate(recyclerView);
            recyclerView.mAccessibilityDelegate = preferenceRecyclerViewAccessibilityDelegate;
            ViewCompat.setAccessibilityDelegate(recyclerView, preferenceRecyclerViewAccessibilityDelegate);
        }
        this.mList = recyclerView;
        recyclerView.addItemDecoration(this.mDividerDecoration);
        PreferenceFragment$DividerDecoration preferenceFragment$DividerDecoration = this.mDividerDecoration;
        if (drawable != null) {
            preferenceFragment$DividerDecoration.getClass();
            preferenceFragment$DividerDecoration.mDividerHeight = drawable.getIntrinsicHeight();
        } else {
            preferenceFragment$DividerDecoration.mDividerHeight = 0;
        }
        preferenceFragment$DividerDecoration.mDivider = drawable;
        preferenceFragment$DividerDecoration.this$0.mList.invalidateItemDecorations();
        if (dimensionPixelSize != -1) {
            PreferenceFragment$DividerDecoration preferenceFragment$DividerDecoration2 = this.mDividerDecoration;
            preferenceFragment$DividerDecoration2.mDividerHeight = dimensionPixelSize;
            preferenceFragment$DividerDecoration2.this$0.mList.invalidateItemDecorations();
        }
        this.mDividerDecoration.mAllowDividerAfterLastItem = z;
        if (this.mList.getParent() == null) {
            viewGroup2.addView(this.mList);
        }
        post(this.mRequestFocus);
        return viewInflate;
    }

    @Override // android.app.Fragment
    public final void onDestroyView() {
        PreferenceScreen preferenceScreen;
        removeCallbacks(this.mRequestFocus);
        removeMessages(1);
        if (this.mHavePrefs && (preferenceScreen = this.mPreferenceManager.mPreferenceScreen) != null) {
            preferenceScreen.onDetached();
        }
        this.mList = null;
        super.onDestroyView();
    }

    @Override // androidx.preference.PreferenceManager.OnDisplayPreferenceDialogListener
    public final void onDisplayPreferenceDialog(DialogPreference dialogPreference) {
        CustomListPreference.CustomListPreferenceDialogFragment customListPreferenceDialogFragment;
        DialogFragment multiSelectListPreferenceDialogFragment;
        if (dialogPreference instanceof CustomListPreference) {
            String str = dialogPreference.mKey;
            customListPreferenceDialogFragment = new CustomListPreference.CustomListPreferenceDialogFragment();
            Bundle bundle = new Bundle(1);
            bundle.putString("key", str);
            customListPreferenceDialogFragment.setArguments(bundle);
        } else {
            getActivity();
            if (getFragmentManager().findFragmentByTag("androidx.preference.PreferenceFragment.DIALOG") == null) {
                if (dialogPreference instanceof EditTextPreference) {
                    String str2 = dialogPreference.mKey;
                    multiSelectListPreferenceDialogFragment = new EditTextPreferenceDialogFragment();
                    Bundle bundle2 = new Bundle(1);
                    bundle2.putString("key", str2);
                    multiSelectListPreferenceDialogFragment.setArguments(bundle2);
                } else if (dialogPreference instanceof ListPreference) {
                    String str3 = dialogPreference.mKey;
                    multiSelectListPreferenceDialogFragment = new ListPreferenceDialogFragment();
                    Bundle bundle3 = new Bundle(1);
                    bundle3.putString("key", str3);
                    multiSelectListPreferenceDialogFragment.setArguments(bundle3);
                } else {
                    if (!(dialogPreference instanceof MultiSelectListPreference)) {
                        throw new IllegalArgumentException("Tried to display dialog for unknown preference type. Did you forget to override onDisplayPreferenceDialog()?");
                    }
                    String str4 = dialogPreference.mKey;
                    multiSelectListPreferenceDialogFragment = new MultiSelectListPreferenceDialogFragment();
                    Bundle bundle4 = new Bundle(1);
                    bundle4.putString("key", str4);
                    multiSelectListPreferenceDialogFragment.setArguments(bundle4);
                }
                multiSelectListPreferenceDialogFragment.setTargetFragment(this, 0);
                multiSelectListPreferenceDialogFragment.show(getFragmentManager(), "androidx.preference.PreferenceFragment.DIALOG");
            }
            customListPreferenceDialogFragment = null;
        }
        customListPreferenceDialogFragment.setTargetFragment(this, 0);
        customListPreferenceDialogFragment.show(getFragmentManager(), "dialog_preference");
    }

    @Override // androidx.preference.PreferenceManager.OnNavigateToScreenListener
    public final void onNavigateToScreen(PreferenceScreen preferenceScreen) {
        getActivity();
    }

    public boolean onPreferenceTreeClick(Preference preference) {
        if (preference.mFragment != null) {
            getActivity();
        }
        return false;
    }

    @Override // android.app.Fragment
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        PreferenceScreen preferenceScreen = this.mPreferenceManager.mPreferenceScreen;
        if (preferenceScreen != null) {
            Bundle bundle2 = new Bundle();
            preferenceScreen.dispatchSaveInstanceState(bundle2);
            bundle.putBundle("android:preferences", bundle2);
        }
    }

    @Override // android.app.Fragment
    public final void onStart() {
        super.onStart();
        PreferenceManager preferenceManager = this.mPreferenceManager;
        preferenceManager.mOnPreferenceTreeClickListener = this;
        preferenceManager.mOnDisplayPreferenceDialogListener = this;
    }

    @Override // android.app.Fragment
    public final void onStop() {
        super.onStop();
        PreferenceManager preferenceManager = this.mPreferenceManager;
        preferenceManager.mOnPreferenceTreeClickListener = null;
        preferenceManager.mOnDisplayPreferenceDialogListener = null;
    }

    @Override // android.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        PreferenceScreen preferenceScreen;
        Bundle bundle2;
        PreferenceScreen preferenceScreen2;
        super.onViewCreated(view, bundle);
        if (bundle != null && (bundle2 = bundle.getBundle("android:preferences")) != null && (preferenceScreen2 = this.mPreferenceManager.mPreferenceScreen) != null) {
            preferenceScreen2.dispatchRestoreInstanceState(bundle2);
        }
        if (this.mHavePrefs && (preferenceScreen = this.mPreferenceManager.mPreferenceScreen) != null) {
            this.mList.setAdapter(new PreferenceGroupAdapter(preferenceScreen));
            preferenceScreen.onAttached();
        }
        this.mInitDone = true;
    }

    public final void setPreferenceScreen(PreferenceScreen preferenceScreen) {
        PreferenceManager preferenceManager = this.mPreferenceManager;
        PreferenceScreen preferenceScreen2 = preferenceManager.mPreferenceScreen;
        if (preferenceScreen != preferenceScreen2) {
            if (preferenceScreen2 != null) {
                preferenceScreen2.onDetached();
            }
            preferenceManager.mPreferenceScreen = preferenceScreen;
            this.mHavePrefs = true;
            if (!this.mInitDone || hasMessages(1)) {
                return;
            }
            obtainMessage(1).sendToTarget();
        }
    }
}
