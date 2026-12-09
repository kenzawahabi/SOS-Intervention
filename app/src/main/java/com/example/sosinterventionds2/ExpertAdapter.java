package com.example.sosinterventionds2;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Paint;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import java.util.ArrayList;

public class ExpertAdapter extends ArrayAdapter<Expert> {

    public ExpertAdapter(Context context, ArrayList<Expert> experts) {
        super(context, 0, experts);
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {

        // إنشاء واجهة السطر إذا لم تكن موجودة
        if (convertView == null) {
            convertView = LayoutInflater.from(getContext())
                    .inflate(R.layout.item_expert, parent, false);
        }

        // ربط العناصر
        LinearLayout ligne = convertView.findViewById(R.id.ligneExpert);
        ImageView img = convertView.findViewById(R.id.imgExpert);
        TextView nom = convertView.findViewById(R.id.txtNom);
        TextView specialite = convertView.findViewById(R.id.txtSpecialite);
        TextView tarif = convertView.findViewById(R.id.txtTarif);
        TextView disponibilite = convertView.findViewById(R.id.txtDisponibilite);

        // جلب الخبير
        Expert expert = getItem(position);

        if (expert != null) {

            // عرض المعلومات
            nom.setText(expert.getNom());
            specialite.setText(expert.getSpecialite());
            tarif.setText(expert.getTarifHoraire() + " DT/h");
            img.setImageResource(expert.getIconeResId());

            // عرض حالة التوفر
            if (expert.isDisponible()) {
                disponibilite.setText("● Disponible");
                disponibilite.setTextColor(Color.GREEN);
            } else {
                disponibilite.setText("● Indisponible");
                disponibilite.setTextColor(Color.RED);
            }

            // إعادة التصميم الافتراضي
            ligne.setBackgroundColor(Color.WHITE);
            tarif.setTextColor(Color.rgb(21, 101, 192));
            tarif.setPaintFlags(
                    tarif.getPaintFlags() & ~Paint.STRIKE_THRU_TEXT_FLAG
            );

            // الشرط الخاص المطلوب في المشروع
            if (!expert.isDisponible()
                    && expert.getTarifHoraire() > 50) {

                // خلفية رمادية فاتحة
                ligne.setBackgroundColor(Color.LTGRAY);

                // السعر باللون الأحمر ومشطوب
                tarif.setTextColor(Color.RED);
                tarif.setPaintFlags(
                        tarif.getPaintFlags() | Paint.STRIKE_THRU_TEXT_FLAG
                );
            }
        }

        return convertView;
    }
}
