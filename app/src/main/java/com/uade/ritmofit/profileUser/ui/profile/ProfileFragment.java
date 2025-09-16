package com.uade.ritmofit.profileUser.ui.profile;

import com.uade.ritmofit.R;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;

public class ProfileFragment extends Fragment {

    private ImageView imgProfile;
    private EditText etFirstName, etLastName, etEmail;
    private Button btnSave;

    public ProfileFragment() {
        // Constructor vacío requerido
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_profile, container, false);
        imgProfile = view.findViewById(R.id.imgProfile);
        etFirstName = view.findViewById(R.id.etFirstName);
        etLastName = view.findViewById(R.id.etLastName);
        etEmail = view.findViewById(R.id.etEmail);
        btnSave = view.findViewById(R.id.btnSave);

        // Ejemplo: cargar datos existentes
        etFirstName.setText("Ramiro");
        etLastName.setText("Garcia");
        etEmail.setText("correo@ejemplo.com");

        btnSave.setOnClickListener(v -> {
            String nombre = etFirstName.getText().toString();
            String apellido = etLastName.getText().toString();
            String email = etEmail.getText().toString();

            Toast.makeText(getActivity(), "Guardado: " + nombre + " " + apellido, Toast.LENGTH_SHORT).show();
        });

        return view;
    }
}
