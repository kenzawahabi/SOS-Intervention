
package com.example.sosintervention;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Locale;

public class DetailActivity extends AppCompatActivity {

    private TextView txtNom, txtSpecialite, txtTarif;
    private TextView txtTelephone, txtEmail, txtCoordonnees;
    private TextView txtDisponibilite, txtPosition;

    private ImageView imgDetail;

    private Button btnAppeler, btnLocaliser, btnDevis;

    private String nom, specialite, telephone, email;
    private double tarif, latitude, longitude;
    private boolean disponible;
    private int icone, position, total;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);

        // ١- ربط عناصر الواجهة
        txtNom = findViewById(R.id.txtNom);
        txtSpecialite = findViewById(R.id.txtSpecialite);
        txtTarif = findViewById(R.id.txtTarif);
        txtTelephone = findViewById(R.id.txtTelephone);
        txtEmail = findViewById(R.id.txtEmail);
        txtCoordonnees = findViewById(R.id.txtCoordonnees);
        txtDisponibilite = findViewById(R.id.txtDisponibilite);
        txtPosition = findViewById(R.id.txtPosition);

        imgDetail = findViewById(R.id.imgDetail);

        btnAppeler = findViewById(R.id.btnAppeler);
        btnLocaliser = findViewById(R.id.btnLocaliser);
        btnDevis = findViewById(R.id.btnDevis);

        // ٢- استقبال معلومات الخبير
        Intent intent = getIntent();

        nom = intent.getStringExtra("KW_EXPERT_NOM");
        specialite = intent.getStringExtra("KW_EXPERT_SPECIALITE");
        tarif = intent.getDoubleExtra("KW_EXPERT_TARIF", 0);
        telephone = intent.getStringExtra("KW_EXPERT_TELEPHONE");
        email = intent.getStringExtra("KW_EXPERT_EMAIL");

        latitude = intent.getDoubleExtra("KW_EXPERT_LATITUDE", 0);
        longitude = intent.getDoubleExtra("KW_EXPERT_LONGITUDE", 0);

        disponible = intent.getBooleanExtra("KW_EXPERT_DISPONIBLE", false);
        icone = intent.getIntExtra("KW_EXPERT_ICONE", 0);

        position = intent.getIntExtra("KW_EXPERT_POSITION", 1);
        total = intent.getIntExtra("KW_EXPERT_TOTAL", 12);

        // ٣- عرض معلومات الخبير
        afficherInformations();

        // ٤- إعداد الأزرار
        btnAppeler.setOnClickListener(v -> appelerExpert());

        btnLocaliser.setOnClickListener(v -> localiserExpert());

        btnDevis.setOnClickListener(v -> demanderDevis());
    }

    // ٥- عرض المعلومات
    private void afficherInformations() {

        txtNom.setText(nom);
        txtSpecialite.setText(specialite);

        txtTarif.setText(String.format(
                Locale.getDefault(), "Tarif : %.2f DT/h", tarif));

        txtTelephone.setText("Téléphone : " + telephone);
        txtEmail.setText("Email : " + email);

        txtCoordonnees.setText(
                "Latitude : " + latitude +
                        "\nLongitude : " + longitude
        );

        if (disponible) {
            txtDisponibilite.setText("Disponible");
            txtDisponibilite.setTextColor(
                    android.graphics.Color.GREEN);
        } else {
            txtDisponibilite.setText("Indisponible");
            txtDisponibilite.setTextColor(
                    android.graphics.Color.RED);
        }

        txtPosition.setText(
                "Intervenant n°" + position + " sur " + total);

        if (icone != 0) {
            imgDetail.setImageResource(icone);
        }
    }

    // ٦- الاتصال بالخبير
    private void appelerExpert() {

        if (telephone == null || telephone.trim().isEmpty()) {
            Toast.makeText(this,
                    "Numéro de téléphone indisponible",
                    Toast.LENGTH_SHORT).show();
            return;
        }

        Intent intent = new Intent(
                Intent.ACTION_DIAL,
                Uri.parse("tel:" + telephone)
        );

        try {
            startActivity(intent);
        } catch (ActivityNotFoundException e) {
            Toast.makeText(this,
                    "Impossible d'ouvrir le composeur téléphonique",
                    Toast.LENGTH_LONG).show();
        }
    }

    // ٧- تحديد موقع الخبير
    private void localiserExpert() {

        Uri location = Uri.parse(
                "geo:" + latitude + "," + longitude +
                        "?q=" + latitude + "," + longitude +
                        "(" + Uri.encode(nom == null ? "Expert" : nom) + ")"
        );

        Intent intent = new Intent(
                Intent.ACTION_VIEW, location);

        try {
            startActivity(intent);
        } catch (ActivityNotFoundException e) {
            Toast.makeText(this,
                    "Aucune application de cartographie disponible",
                    Toast.LENGTH_LONG).show();
        }
    }

    // ٨- إرسال طلب عرض السعر عبر البريد الإلكتروني
    private void demanderDevis() {

        if (email == null || email.trim().isEmpty()) {
            Toast.makeText(this,
                    "Adresse email indisponible",
                    Toast.LENGTH_SHORT).show();
            return;
        }

        String sujet = "Demande de devis - SOS Intervention";

        String corps =
                "Bonjour " + nom + ",\n\n" +
                        "Je souhaite obtenir un devis pour votre service : "
                        + specialite + ".\n\n" +
                        "Merci de me communiquer vos disponibilités et votre tarif.\n\n" +
                        "Cordialement,\n" +
                        "Takwa Ben Salem";

        Uri uri = Uri.parse(
                "mailto:" + Uri.encode(email) +
                        "?subject=" + Uri.encode(sujet) +
                        "&body=" + Uri.encode(corps)
        );

        Intent intent = new Intent(
                Intent.ACTION_SENDTO, uri);

        try {
            startActivity(intent);
        } catch (ActivityNotFoundException e) {
            Toast.makeText(this,
                    "Aucune application email disponible",
                    Toast.LENGTH_LONG).show();
        }
    }
}
