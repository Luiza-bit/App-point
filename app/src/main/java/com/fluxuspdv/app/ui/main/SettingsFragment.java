package com.fluxuspdv.app.ui.main;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.Fragment;

import com.fluxuspdv.app.BuildConfig;
import com.fluxuspdv.app.FluxusPdvApp;
import com.fluxuspdv.app.R;
import com.fluxuspdv.app.data.prefs.SessionPrefs;
import com.fluxuspdv.app.ui.auth.LoginActivity;
import com.fluxuspdv.app.ui.operators.OperatorListActivity;

/**
 * Fragment Configurações com conta, operadores, notificações e logout.
 */
public class SettingsFragment extends Fragment {

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_settings, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        SessionPrefs prefs = FluxusPdvApp.getInstance().getSessionPrefs();

        // Conta
        TextView textName = view.findViewById(R.id.textAccountName);
        TextView textEmail = view.findViewById(R.id.textAccountEmail);
        textName.setText(prefs.getFullName());
        textEmail.setText(prefs.getOwnerEmail());

        // Versão
        TextView textVersion = view.findViewById(R.id.textVersion);
        textVersion.setText(getString(R.string.settings_version, BuildConfig.VERSION_NAME));

        // Operadores
        view.findViewById(R.id.cardOperators).setOnClickListener(v -> {
            startActivity(new Intent(requireContext(), OperatorListActivity.class));
        });

        // Logout
        Button btnLogout = view.findViewById(R.id.btnLogout);
        btnLogout.setOnClickListener(v -> {
            new AlertDialog.Builder(requireContext(), R.style.FluxusDialog)
                    .setTitle(getString(R.string.settings_logout))
                    .setMessage("Deseja realmente sair?")
                    .setPositiveButton(getString(R.string.yes), (d, w) -> doLogout())
                    .setNegativeButton(getString(R.string.no), null)
                    .show();
        });
    }

    private void doLogout() {
        FluxusPdvApp.getInstance().getSessionPrefs().clear();
        Intent intent = new Intent(requireContext(), LoginActivity.class);
        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(intent);
        requireActivity().finish();
    }
}
