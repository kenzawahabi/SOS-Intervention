
package com.example.sosintervention;

import android.content.Intent;
import android.os.Bundle;
import android.widget.CheckBox;
import android.widget.ListView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
// Initialisation de l'application SOS Intervention
public class MainActivity extends AppCompatActivity {

    private ArrayList<Expert> listeExperts;
    private ArrayList<Expert> listeAffichee;
    private ExpertAdapter adapter;

    private CheckBox cbDisponibles;
    private ListView lvExperts;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // ربط عناصر الواجهة
        cbDisponibles = findViewById(R.id.cbDisponibles);
        lvExperts = findViewById(R.id.lvExperts);

        // إنشاء القوائم
        listeExperts = new ArrayList<>();
        listeAffichee = new ArrayList<>();

        // تحميل الخبراء
        chargerExperts();

        // عرض جميع الخبراء
        listeAffichee.addAll(listeExperts);

        // إنشاء Adapter مرة واحدة
        adapter = new ExpertAdapter(this, listeAffichee);
        lvExperts.setAdapter(adapter);

        // فلترة الخبراء المتوفرين
        cbDisponibles.setOnCheckedChangeListener(
                (buttonView, isChecked) -> filtrerExperts(isChecked)
        );

        // عند الضغط على خبير
        lvExperts.setOnItemClickListener((parent, view, position, id) -> {

            Expert expert = adapter.getItem(position);

            if (expert != null) {

                Intent intent = new Intent(
                        MainActivity.this,
                        DetailActivity.class
                );

                // إرسال معلومات الخبير
                intent.putExtra("KW_EXPERT_NOM", expert.getNom());
                intent.putExtra("KW_EXPERT_SPECIALITE", expert.getSpecialite());
                intent.putExtra("KW_EXPERT_TARIF", expert.getTarifHoraire());
                intent.putExtra("KW_EXPERT_TELEPHONE", expert.getTelephone());
                intent.putExtra("KW_EXPERT_EMAIL", expert.getEmail());
                intent.putExtra("KW_EXPERT_LATITUDE", expert.getLatitude());
                intent.putExtra("KW_EXPERT_LONGITUDE", expert.getLongitude());
                intent.putExtra("KW_EXPERT_DISPONIBLE", expert.isDisponible());
                intent.putExtra("KW_EXPERT_ICONE", expert.getIconeResId());

                // Position dans la liste affichée
                intent.putExtra("KW_EXPERT_POSITION", position + 1);
                intent.putExtra("KW_EXPERT_TOTAL", adapter.getCount());

                startActivity(intent);
            }
        });
    }

    // إضافة 12 خبير
    private void chargerExperts() {

        listeExperts.add(new Expert("Ahmed", "Plombier",
                45, "22123456", "ahmed@gmail.com",
                36.8, 10.1, true, R.drawable.ic_plombier));

        listeExperts.add(new Expert("Sami", "Serrurier",
                60, "22123457", "sami@gmail.com",
                36.9, 10.2, false, R.drawable.ic_serrurier));

        listeExperts.add(new Expert("Youssef", "Electricien",
                40, "22123458", "youssef@gmail.com",
                36.7, 10.1, true, R.drawable.ic_electricien));

        listeExperts.add(new Expert("Mohamed", "Reparateur Telecom",
                55, "22123459", "mohamed@gmail.com",
                36.8, 10.3, false, R.drawable.ic_technicien));

        listeExperts.add(new Expert("Ali", "Reparateur machine cafe",
                70, "22123460", "ali@gmail.com",
                36.8, 10.2, false, R.drawable.ic_technicien));

        listeExperts.add(new Expert("Karim", "Peintre",
                35, "22123461", "karim@gmail.com",
                36.9, 10.1, true, R.drawable.ic_peintre));

        listeExperts.add(new Expert("Walid", "Menuisier",
                50, "22123462", "walid@gmail.com",
                36.7, 10.2, true, R.drawable.ic_menuisier));

        listeExperts.add(new Expert("Nour", "Climatisation",
                65, "22123463", "nour@gmail.com",
                36.8, 10.4, false, R.drawable.ic_climatisation));

        listeExperts.add(new Expert("Hatem", "Reparateur TV",
                45, "22123464", "hatem@gmail.com",
                36.9, 10.3, true, R.drawable.ic_technicien));

        listeExperts.add(new Expert("Amine", "Jardinier",
                30, "22123465", "amine@gmail.com",
                36.7, 10.3, false, R.drawable.ic_jardinier));

        listeExperts.add(new Expert("Salah", "Technicien gaz",
                80, "22123466", "salah@gmail.com",
                36.8, 10.1, true, R.drawable.ic_technicien));

        listeExperts.add(new Expert("Omar", "Reparateur electromenager",
                55, "22123467", "omar@gmail.com",
                36.9, 10.2, false, R.drawable.ic_technicien));
    }

    // تحديث القائمة دون إنشاء Adapter جديد
    private void filtrerExperts(boolean afficherDisponibles) {

        listeAffichee.clear();

        for (Expert expert : listeExperts) {

            if (!afficherDisponibles || expert.isDisponible()) {
                listeAffichee.add(expert);
            }
        }

        adapter.notifyDataSetChanged();
    }
}

