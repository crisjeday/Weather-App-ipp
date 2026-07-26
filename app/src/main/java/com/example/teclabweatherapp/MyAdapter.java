package com.example.teclabweatherapp;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;

public class MyAdapter extends BaseAdapter {

    private final Context context;
    private final String[] ciudades;
    private final String[] paises;
    private final String[] emojis;
    private final String[] temperaturas;

    public MyAdapter(Context context, String[] ciudades, String[] paises, String[] emojis, String[] temperaturas) {
        this.context = context;
        this.ciudades = ciudades;
        this.paises = paises;
        this.emojis = emojis;
        this.temperaturas = temperaturas;
    }

    @Override
    public int getCount() {
        return ciudades.length;
    }

    @Override
    public Object getItem(int position) {
        return ciudades[position];
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        if (convertView == null) {
            convertView = LayoutInflater.from(context).inflate(R.layout.list_item, parent, false);
        }

        TextView tvEmoji = convertView.findViewById(R.id.tvCiudadEmoji);
        TextView tvNombre = convertView.findViewById(R.id.tvCiudadNombre);
        TextView tvPais = convertView.findViewById(R.id.tvCiudadPais);
        TextView tvTemp = convertView.findViewById(R.id.tvCiudadTemp);

        tvEmoji.setText(emojis[position]);
        tvNombre.setText(ciudades[position]);
        tvPais.setText(paises[position]);
        tvTemp.setText(temperaturas[position]);

        return convertView;
    }
}
